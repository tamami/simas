package lab.aikibo.simasganteng.services

import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class GetDaftarKegiatan {

    fun fetchRangeDate(start: LocalDate, end: LocalDate) {
        val client = OkHttpClient()
        var current = start
        while (!current.isAfter(end)) {
            val url = HttpUrl.Builder()
                .scheme("https")
                .host("simasganteng-app4.brebeskab.go.id")
                .addPathSegment("target-kinerja")
                .addQueryParameter("KinHarianSearch[tanggal]", current.dayOfMonth.toString())
                .addQueryParameter("KinHarianSearch[bulan]", current.monthValue.toString())
                .addQueryParameter("KinHarianSearch[tahun]", current.year.toString())
                .build()

            val request = Request.Builder()
                .url(url)
                .build()

            client.newCall(request).execute().use { response ->
                println("GET $url → Status: ${response.code}")
                // kalau mau baca body:
                // println(response.body?.string())
            }

            // next day
            current = current.plusDays(1)
        }
    }

}