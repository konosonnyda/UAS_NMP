    <?php
    header("Access-Control-Allow-Origin: *");
    header("Content-Type: application/json; charset=utf-8");

    require 'setup.php';

    try {
        $mysqli = new mysqli($HOSTNAME, $USERNAME, $PASSWORD, $DATABASE);
    } catch (Exception $e) {
        $info = array(
            "result" => "Error",
            "message" => $e->getMessage()
        );
        echo json_encode($info);
        die();
    }

    $quiz_id = $_POST['quiz_id'];

    $sql = "SELECT * FROM soal WHERE quiz_id=?";
    $stmt = $mysqli->prepare($sql);
    $stmt->bind_param("i", $quiz_id);
    $stmt->execute();
    $result = $stmt->get_result();
    $array = array();
    if ($result->num_rows > 0) {
        while ($row = $result->fetch_assoc()) {
            if ($row['image'])
                $row['image'] = $url_api . "/img/" . $row['image'];
            else
                $row['image'] = $url_api . "/img/default.png";
            $row['pilihan'] = array();
            $sql = "SELECT * FROM pilihan_jawaban WHERE soal_id=" . $row['id'];
            $stmt = $mysqli->prepare($sql);
            $stmt->execute();
            $pilihan = $stmt->get_result();
            while($dataPilihan = $pilihan->fetch_assoc()) {
                $row['pilihan'][] = $dataPilihan;
            }

            $array[] = $row;
        }
        echo json_encode(array('result' => 'SUCCESS', 'data' => $array));
    } else {
        echo json_encode(array('result' => 'ERROR', 'message' => 'No data found'));
        die();
    }
    ?>