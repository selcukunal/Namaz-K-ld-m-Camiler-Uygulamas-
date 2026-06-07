package com.example.data

data class Mosque(
    val id: String,
    val name: String,
    val neighborhood: String,
    val description: String,
    val established: String,
    val aestheticTag: String
)

object MosqueData {
    val mosques = listOf(
        Mosque(
            id = "ortacesme",
            name = "Ortaçeşme Camii",
            neighborhood = "Ortaçeşme",
            description = "Tarihi çınar ağaçları gölgesinde, meydanın kalbinde yer alan samimi ve huzurlu bir mahalle camisi.",
            established = "1960",
            aestheticTag = "çınar_gölgesi"
        ),
        Mosque(
            id = "gumussuyu",
            name = "Gümüşsuyu Camii",
            neighborhood = "Gümüşsuyu",
            description = "Boğaz esintisini hissettiren eşsiz konumu ve manzarasıyla, manevi atmosferi yüksek ve geleneksel mimarili cami.",
            established = "1983",
            aestheticTag = "boğaz_esintisi"
        ),
        Mosque(
            id = "kavacik",
            name = "Kavacık Camii",
            neighborhood = "Kavacık",
            description = "Kavacık merkezinde, modern yaşamın ortasında cemaatin yoğun katılım sağladığı geniş ve ulaşımı kolay merkez camii.",
            established = "1992",
            aestheticTag = "merkez_dinamik"
        ),
        Mosque(
            id = "nun",
            name = "NUN Camii",
            neighborhood = "Elmalı (NUN Kampüsü)",
            description = "Modern ahşap işçiliği, sade ve derin sükuneti tasarlayan çağdaş mimarisiyle doğayla iç içe eşsiz bir ibadet alanı.",
            established = "2015",
            aestheticTag = "doğal_ahşap"
        ),
        Mosque(
            id = "akbaba",
            name = "Akbaba Camii",
            neighborhood = "Akbaba Köyü",
            description = "Canfeda Hatun tarafından yaptırılan, tarihi köy dokusu içinde, asırlık çınarlar ve sessiz doğayla çevrili kadim mabet.",
            established = "1585",
            aestheticTag = "tarihi_doğa"
        )
    )
}
