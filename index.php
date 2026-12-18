<?php
include "koneksi.php";
$siswa_query=$koneksi->query("select NIS,Nama,Alamat,Jenis_Kelamin,Telepon,Kelas from siswa");
$mapel_query=$koneksi->query("select Kode_mapel,Nama_mapel from mata_pelajaran");
$nilai_query=$koneksi->query("select nilai.Kode_nilai,siswa.Nama,mata_pelajaran.Nama_mapel,nilai.nilai from nilai join siswa on nilai.NIS=siswa.NIS
join mata_pelajaran on nilai.Kode_mapel=mata_pelajaran.Kode_mapel");
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Latihan</title>
</head>
<body>
</h2> Form Input Nilai</h2>
<form method="POST" action="simpan.php">
    <label>Pilih Siswa</label>
    <select  name="NIS" required>
    <option value="">-Pilih Siswa-</option>
    <?php
    while($s=$siswa_query->fetch_assoc())
    {?>
    <option value="<?=$s['nis'];?>"> <?=$s['nama'];?></option>
    <?php
    }?>
    </select><br><br>
    <label>Pilih Mata Pelajaran</label>
    <select name="Kode_mapel" required>
    <option value="">-Pilih Mata_pelajaran-</option>
    <?php
    while($m=$mapel_query->fetch_assoc())
    {?>
    <option value="<?=$m['Kode_mapel'];?>"> <?=$m['Nama_mapel'];?></option>
    <?php
    }?>
    </select><br><br>
    <label>Nilai:</label>
    <input type="number" name="nilai" min="0" max="100" required><br><br>
    <button type="submit" name="simpan">Simpan</button>
    </form>
    <h2> Data Nilai Siswa </h2>
    <table>
    <tr>
        <th> Kode Nilai </th>    
        <th> Nama Siswa </th>
        <th> Mata Pelajaran </th>
        <th> Nilai </th>
    </tr>
    <?php while($n=$nilai->query->fetch_assoc()){?>
        <tr>
            <td><?-$n['Kode_nilai'];?></td>
            <td><?-$n['Nama'];?></td>
            <td><?-$n['Nama_mapel'];?></td>
            <td><?-$n['nilai'];?></td>
        </tr>
    <?php }?>
</body>
</html>