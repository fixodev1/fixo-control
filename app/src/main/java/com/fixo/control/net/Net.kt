package com.fixo.control.net

import android.util.Log
import okhttp3.*
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class Net(
    private val key: String,
    private val onMessage: (JSONObject) -> Unit,
    private val onOpen: () -> Unit = {},
    private val onClose: () -> Unit = {}
) {
    private var ws: WebSocket? = null
    private val client = OkHttpClient.Builder()
        .pingInterval(25, TimeUnit.SECONDS)
        .build()

    private val url = "${Api.WS_BASE}/ws/admin/$key"

    fun connect() {
        val req = Request.Builder().url(url).build()
        ws = client.newWebSocket(req, object : WebSocketListener() {
            override fun onOpen(w: WebSocket, r: Response) { onOpen() }
            override fun onMessage(w: WebSocket, text: String) {
                try { onMessage(JSONObject(text)) } catch (e: Exception) { Log.e("NET", e.toString()) }
            }
            override fun onFailure(w: WebSocket, t: Throwable, r: Response?) { onClose() }
            override fun onClosed(w: WebSocket, code: Int, reason: String) { onClose() }
        })
    }

    fun send(o: JSONObject) {
        ws?.send(o.toString())
    }

    fun send(obj: Map<String, Any>) {
        ws?.send(JSONObject(obj).toString())
    }

    fun disconnect() {
        ws?.close(1000, "bye")
        ws = null
    }
}