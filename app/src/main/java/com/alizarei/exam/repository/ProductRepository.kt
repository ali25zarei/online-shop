package com.alizarei.exam.repository


import android.util.Log
import com.alizarei.exam.data.remote.ApiService
import com.alizarei.exam.model.ProductUiModel
import jakarta.inject.Inject
import org.jsoup.Jsoup

class ProductRepository @Inject constructor(
    private val apiService: ApiService
) {

    suspend fun fetchProducts(): List<ProductUiModel> {
        val products = apiService.getProduct() // Retrofit call
        return products.map { p ->
            val imageUrl = extractFirstImageUrlFromHtml(p.content?.rendered)



            ProductUiModel(
                id = p.id,
                title = p.title?.rendered ?: "بدون عنوان",
                slug = p.slug,
                link = p.link,
                date = p.date,
                imageUrl = imageUrl
            )
        }
    }

    private fun extractFirstImageUrlFromHtml(html: String?): String? {
        if (html.isNullOrBlank()) return null
        val doc = Jsoup.parse(html)
        val img = doc.selectFirst("img")
        return when {
            img?.hasAttr("src")!! && img.attr("src").startsWith("http") ->
                img.attr("src")

            img.hasAttr("data-src") ->
                img.attr("data-src")

            img.hasAttr("data-lazy-src") ->
                img.attr("data-lazy-src")

            img.hasAttr("srcset") ->
                img.attr("srcset").split(",").first().trim().split(" ").first()

            else -> null
        }
}
}



