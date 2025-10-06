package en.snowtranslator

import eu.kanade.tachiyomi.source.*
import eu.kanade.tachiyomi.source.model.*
import eu.kanade.tachiyomi.network.GET
import okhttp3.Request
import org.json.JSONArray

class SnowTranslator : ParsedHttpSource() {

    override val name = "Snow Translator (AI)"
    override val baseUrl = "https://translate.googleapis.com"
    override val lang = "en"
    override val supportsLatest = false

    override fun popularMangaRequest(page: Int): Request =
        GET("$baseUrl/translate_a/single?client=gtx&sl=ja&tl=ar&dt=t&q=こんにちは")

    override fun popularMangaParse(response: okhttp3.Response): MangasPage {
        val body = response.body?.string() ?: return MangasPage(emptyList(), false)
        val arr = JSONArray(body)
        val translated = arr.getJSONArray(0).getJSONArray(0).getString(0)
        val manga = SManga.create().apply {
            title = "Translated sample: $translated"
            url = "demo"
        }
        return MangasPage(listOf(manga), false)
    }

    override fun mangaDetailsRequest(manga: SManga): Request = GET(baseUrl)

    override fun mangaDetailsParse(response: okhttp3.Response): SManga = SManga.create().apply {
        title = "Translation test"
        author = "SnowTranslator AI"
        description = "This is a test source that translates text using Google Translate API."
    }

    override fun chapterListRequest(manga: SManga): Request = GET(baseUrl)
    override fun chapterListParse(response: okhttp3.Response): List<SChapter> = emptyList()

    override fun pageListRequest(chapter: SChapter): Request = GET(baseUrl)
    override fun pageListParse(response: okhttp3.Response): List<Page> = emptyList()
}
