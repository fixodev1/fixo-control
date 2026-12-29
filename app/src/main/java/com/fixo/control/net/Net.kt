package com.fixo.control.net

import android.os.Handler
import android.os.Looper
import android.util.Log
import okhttp3.*
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class Net(
    private val key: String,
    private val onMessage: (JSONObject) -> Unit,
    private val onOpen: () -> Unit = {},
    private val onClose: () -> Unit = {},
    private val onStatus: (String) -> Unit = {}
) {
    private var ws: WebSocket? = null
    private val client = OkHttpClient.Builder()
        .pingInterval(25, TimeUnit.SECONDS)
        .build()

    private val url = "${Api.WS_BASE}/ws/admin/$key"
    private val handler = Handler(Looper.getMainLooper())
    private var stopped = false

    fun connect() {
        if (stopped) return
        onStatus("connecting: $url")
        Log.d("NET", "URL = $url")

        val req = Request.Builder().url(url).build()
        ws = client.newWebSocket(req, object : WebSocketListener() {
            override fun onOpen(w: WebSocket, r: Response) {
                onStatus("OPEN")
                Log.d("NET", "OPEN")
                onOpen()
            }

            override fun onMessage(w: WebSocket, text: String) {
                try {
                    val msg = JSONObject(text)
                    onStatus("msg: ${msg.optString("type")}")
                    onMessage(msg)
                } catch (e: Exception) {
                    onStatus("parse err: ${e.message}")
                    Log.e("NET", e.toString())
                }
            }

            override fun onFailure(w: WebSocket, t: Throwable, r: Response?) {
                onStatus("FAIL: ${t.message}")
                Log.e("NET", "FAIL: ${t.message}", t)
                onClose()
                if (!stopped) handler.postDelayed({ connect() }, 3000)
            }

            override fun onClosed(w: WebSocket, code: Int, reason: String) {
                onStatus("CLOSED: $code $reason")
                onClose()
                if (!stopped) handler.postDelayed({ connect() }, 3000)
            }
        })
    }

    fun send(o: JSONObject) { ws?.send(o.toString()) }
    fun send(obj: Map<String, Any>) { ws?.send(JSONObject(obj).toString()) }

    fun disconnect() {
        stopped = true
        ws?.close(1000, "bye")
        ws = null
    }
}
