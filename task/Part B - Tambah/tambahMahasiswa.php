<?php
header('Access-Control-Allow-Origin: *');

require_once "global.php";

$nim = $_GET["nim"];
$nama = $_GET["nama"];
$jenisKelamin = $_GET["jenisKelamin"];
$tempatLahir = $_GET["tempatLahir"];
$tanggalLahir = $_GET["tanggalLahir"];
$statusPernikahan = $_GET["statusPernikahan"];
$alamat = $_GET["alamat"];
$jp = $_GET["jp"];
$tahunMasuk = (int)$_GET["tahunMasuk"];

if (strlen($nim) == 0) {
	$response["message"] = "NIM belum diisi.";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

if (strlen($nama) == 0) {
	$response["message"] = "Nama belum diisi.";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

if (strlen($jenisKelamin) == 0) {
	$response["message"] = "[Jenis kelamin] belum diisi.";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

if (strlen($tempatLahir) == 0) {
	$response["message"] = "[Tempat lahir] belum diisi.";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

if (strlen($tanggalLahir) == 0) {
	$response["message"] = "[Tanggal lahir] belum diisi.";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

if (strlen($statusPernikahan) == 0) {
	$response["message"] = "[Status pernikahan] belum diisi. (Parameter: 'statusPernikahan')";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

if (strlen($alamat) == 0) {
	$response["message"] = "Alamat belum diisi.";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

if (strlen($jp) == 0) {
	$response["message"] = "[Jurusan / Prodi] belum diisi. (Parameter: 'jp')";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

if (strlen($tahunMasuk) == 0) {
	$response["message"] = "[Tahun masuk] belum diisi.";
	$response["status"] = "error";

	echo json_encode($response);
	return;
}

$connection = new mysqli($databaseAddress, $databaseUsername, $databasePassword, $databaseName);

	$sql = "select NIM from mahasiswa where NIM = '" . $nim . "'";
	$result = $connection->query($sql);
	$count = $result->num_rows;

	if ($count > 0) {
    	$response["message"] = "Record dengan NIM: " . $nim . " sudah ada di sistem";
	    $response["status"] = "error";

		echo json_encode($response);
		return;
    } else {
		$sql = "INSERT INTO `mahasiswa`(`Alamat`,`JenisKelamin`,`JP`,`Nama`,`NIM`,`StatusNikah`,`TahunMasuk`,`TanggalLahir`,`TempatLahir`) ".
    		"VALUES('$alamat', '$jenisKelamin', '$jp', '$nama', '$nim', '$statusPernikahan', $tahunMasuk, '$tanggalLahir', '$tempatLahir')";

		$response = [];

		if ($connection->query($sql) === TRUE) {
    		$response["message"] = "Record berhasil disimpan";
		    $response["status"] = "ok";
		} else {
    		$response["message"] = "Error: " . $sql . "<br>" . $connection->error . $connection->connect_error;
		    $response["status"] = "error";
		}
    }

$connection->close();

echo json_encode($response);
?>