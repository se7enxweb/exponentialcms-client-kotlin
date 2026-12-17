package earth.exponential.sample

import android.app.Activity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import earth.exponential.client.ExponentialApiException
import earth.exponential.client.ExponentialClient
import earth.exponential.client.models.Content
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.serialization.json.jsonObject
import java.io.IOException

/**
 * A tiny reader: the children of one location of an Exponential installation, newest first; a tap shows the
 * plain text of the item's fields. The installation is BuildConfig.BASE_URL (see build.gradle.kts).
 */
class MainActivity : Activity() {
    private val scope = MainScope()
    private val client by lazy { ExponentialClient(BuildConfig.BASE_URL) }
    private lateinit var status: TextView
    private lateinit var list: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        status = TextView(this).apply { setPadding(32, 32, 32, 16) }
        list = ListView(this)
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(status)
            addView(list)
        })
        load()
    }

    private fun load() {
        status.text = "Loading"
        scope.launch {
            try {
                val version = client.version()
                val page = client.children(BuildConfig.ROOT_LOCATION, limit = 25)
                status.text = "Exponential ${version.kernel}, ${page.total} items"
                show(page.items)
            } catch (e: ExponentialApiException) {
                status.text = e.message
            } catch (e: IOException) {
                status.text = e.message ?: e.toString()
            }
        }
    }

    private fun show(items: List<Content>) {
        list.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items.map { it.name })
        list.setOnItemClickListener { _, _, position, _ ->
            val item = items[position]
            scope.launch {
                try {
                    val content = client.content(item.id)
                    status.text = content.name + "\n" + content.fields.jsonObject.entries.joinToString("\n") { (name, value) ->
                        "$name: " + value.toString().take(120)
                    }
                } catch (e: ExponentialApiException) {
                    status.text = e.message
                }
            }
        }
    }

    override fun onDestroy() {
        scope.cancel()
        client.close()
        super.onDestroy()
    }
}
