package org.delcom.pam_2026_p3_ifs23013_hewan.data

import org.delcom.pam_2026_p3_ifs23013_hewan.R

object DummyData {
    fun getAnimalsData(): List<AnimalData> {
        return listOf(
            AnimalData(
                nama = "Badak",
                gambar = R.drawable.img_badak,
                deskripsi = "Badak adalah mamalia besar herbivora yang memiliki kulit tebal seperti baju zirah dan cula yang khas di atas hidungnya.",
                habitat = "Padang Rumput dan Hutan Tropis",
                makananFavorit = "Rumput dan Tunas Daun"
            ),
            AnimalData(
                nama = "Buaya",
                gambar = R.drawable.img_buaya,
                deskripsi = "Buaya adalah reptil pemangsa besar semi-akuatik yang memiliki rahang sangat kuat dan kulit yang keras.",
                habitat = "Sungai, Danau, dan Rawa",
                makananFavorit = "Ikan, Burung, dan Mamalia Kecil"
            ),
            AnimalData(
                nama = "Citah",
                gambar = R.drawable.img_citah,
                deskripsi = "Citah adalah kucing besar yang terkenal sebagai hewan darat tercepat di dunia dengan pola bintik hitam yang khas.",
                habitat = "Padang Rumput Savana",
                makananFavorit = "Rusa dan Kijang"
            ),
            AnimalData(
                nama = "Gajah",
                gambar = R.drawable.img_gajah,
                deskripsi = "Gajah adalah mamalia darat terbesar yang memiliki belalai panjang serbaguna dan gading yang kuat.",
                habitat = "Hutan dan Padang Rumput",
                makananFavorit = "Rumput, Buah, dan Kulit Kayu"
            ),
            AnimalData(
                nama = "Gorilla",
                gambar = R.drawable.img_gorilla,
                deskripsi = "Gorilla adalah primata terbesar yang hidup berkelompok dan memiliki DNA yang sangat mirip dengan manusia.",
                habitat = "Hutan Hujan Tropis",
                makananFavorit = "Daun, Batang, dan Buah-buahan"
            ),
            AnimalData(
                nama = "Harimau",
                gambar = R.drawable.img_harimau,
                deskripsi = "Harimau adalah spesies kucing terbesar yang dikenal dengan motif loreng oranye dan hitam pada tubuhnya.",
                habitat = "Hutan Hujan dan Hutan Bakau",
                makananFavorit = "Rusa, Babi Hutan, dan Kerbau"
            ),
            AnimalData(
                nama = "Jerapah",
                gambar = R.drawable.img_jerapah,
                deskripsi = "Jerapah adalah hewan darat tertinggi di dunia dengan leher panjang yang memudahkannya menjangkau pohon tinggi.",
                habitat = "Padang Rumput Savana",
                makananFavorit = "Daun Pohon Akasia"
            ),
            AnimalData(
                nama = "Kuda Nil",
                gambar = R.drawable.img_kudanil,
                deskripsi = "Kuda nil adalah mamalia besar yang menghabiskan sebagian besar waktunya di air untuk menjaga kelembapan kulitnya.",
                habitat = "Sungai dan Danau di Afrika",
                makananFavorit = "Rumput Pendek"
            ),
            AnimalData(
                nama = "Singa",
                gambar = R.drawable.img_singa,
                deskripsi = "Singa dikenal sebagai 'Raja Hutan', hidup dalam kelompok sosial dan memiliki surai lebat pada pejantan.",
                habitat = "Padang Rumput Terbuka",
                makananFavorit = "Zebra, Wildebeest, dan Kerbau"
            ),
            AnimalData(
                nama = "Ular",
                gambar = R.drawable.img_ular,
                deskripsi = "Ular adalah reptil karnivora tak berkaki yang memiliki tubuh panjang dan lentur, beberapa spesies memiliki bisa mematikan.",
                habitat = "Hutan, Gurun, dan Rawa",
                makananFavorit = "Tikus, Burung, dan Telur"
            )
        )
    }
}