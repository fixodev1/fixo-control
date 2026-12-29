package com.fixo.control.net

import android.os.Handler
import android.os.Looper
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

object Api {
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .build()

    private val JSON = "application/json; charset=utf-8".toMediaType()
    private val handler = Handler(Looper.getMainLooper())

    // Server URL — Cloudflare Worker
    const val BASE_URL = "https://server.yasasdewmina3.workers.dev"
    const val WS_BASE = "wss://server.yasasdewmina3.workers.dev"

    private fun post(path: String, body: JSONObject, cb: (JSONObject?) -> Unit) {
        val req = Request.Builder()
            .url("$BASE_URL$path")
            .post(body.toString().toRequestBody(JSON))
            .build()
        client.newCall(req).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                handler.post { cb(null) }
            }
            override fun onResponse(call: Call, response: Response) {
                val json = try {
                    JSONObject(response.body?.string() ?: "{}")
                } catch (e: Exception) {
                    JSONObject()
                }
                handler.post { cb(json) }
            }
        })
    }

    fun register(email: String, username: String, password: String, cb: (String?) -> Unit) {
        val body = JSONObject().apply {
            put("email", email); put("username", username); put("password", password)
        }
        post("/api/register", body) { j ->
            cb(j?.optString("key")?.takeIf { it.isNotEmpty() && it != "null" })
        }
    }

    fun login(email: String, password: String, cb: (String?) -> Unit) {
        val body = JSONObject().apply { put("email", email); put("password", password) }
        post("/api/login", body) { j ->
            cb(j?.optString("key")?.takeIf { it.isNotEmpty() && it != "null" })
        }
    }
}