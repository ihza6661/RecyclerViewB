<?php

$idDatabase = "root";
$namaAtauIpServer = "localhost";
$namaDatabase = "stmik011100862";
$passwordDatabase = "syn666";

$connection = new mysqli($namaAtauIpServer, $idDatabase, $passwordDatabase, $namaDatabase);

if ($connection->connect_errno) {
   echo $connection->connect_error;
   exit;
}

$sql = "SELECT * FROM mahasiswa";
$recordList = $connection->query($sql);

$connection->close();

if (!$recordList) {
   echo $connection->error;
   exit;
}

if ($recordList->num_rows == 0) {
   echo "Tidak ada data.";
   exit;
}

$arrOutput = array();
while($record = $recordList->fetch_assoc()) {
   $arrOutput[] = $record;
}

echo json_encode($arrOutput);

$recordList->free();

?>