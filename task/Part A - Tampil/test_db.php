<?php
$idDatabase = "root";
$namaAtauIpServer = "localhost";
$namaDatabase = "stmik011100862";
$passwordDatabase = "syn666";

$connection = new mysqli($namaAtauIpServer, $idDatabase, $passwordDatabase, $namaDatabase);

if ($connection->connect_error) {
    die("Koneksi Gagal: " . $connection->connect_error);
}
echo "Koneksi Berhasil ke database: " . $namaDatabase;

$sql = "SELECT COUNT(*) as total FROM mahasiswa";
$result = $connection->query($sql);
if ($result) {
    $row = $result->fetch_assoc();
    echo " | Jumlah data mahasiswa: " . $row['total'];
} else {
    echo " | Error query: " . $connection->error;
}
?>