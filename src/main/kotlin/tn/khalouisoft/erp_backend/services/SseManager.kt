package tn.khalouisoft.erp_backend.services

import com.fasterxml.jackson.databind.ObjectMapper
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.collections.forEach


@Component
class SseManager {

    private val log    = LoggerFactory.getLogger(SseManager::class.java)
    private val mapper = ObjectMapper()

    private val clients = ConcurrentHashMap<String, CopyOnWriteArrayList<SseEmitter>>()

    fun register(userId: String, emitter: SseEmitter) {
        clients.getOrPut(userId) { CopyOnWriteArrayList() }.add(emitter)
        log.info("[SSE] Nouveau client — userId=$userId (total: ${countAll()})")
        emitter.onCompletion { remove(userId, emitter) }
        emitter.onTimeout    { remove(userId, emitter); emitter.complete() }
        emitter.onError      { remove(userId, emitter) }
    }

    private fun remove(userId: String, emitter: SseEmitter) {
        clients[userId]?.remove(emitter)
        if (clients[userId]?.isEmpty() == true) clients.remove(userId)
        log.debug("[SSE] Client déconnecté — userId=$userId")
    }

    fun sendToUser(userId: String, eventName: String, data: Any) {
        val emitters = clients[userId] ?: return
        val json     = mapper.writeValueAsString(data)
        val dead     = mutableListOf<SseEmitter>()

        emitters.forEach { emitter ->
            try {
                emitter.send(
                    SseEmitter.event()
                        .name(eventName)
                        .data(json, MediaType.APPLICATION_JSON)
                        .build()
                )
            } catch (e: Exception) {
                log.debug("[SSE] Emitter mort userId=$userId — ${e.message}")
                dead.add(emitter)
            }
        }
        dead.forEach { remove(userId, it) }
    }

    fun broadcast(eventName: String, data: Any) {
        clients.keys.forEach { userId -> sendToUser(userId, eventName, data) }
    }

    fun heartbeatAll() {
        val event = SseEmitter.event().name("heartbeat").data("ping").build()
        val dead  = mutableListOf<Pair<String, SseEmitter>>()

        clients.forEach { (userId, emitters) ->
            emitters.forEach { emitter ->
                try { emitter.send(event) }
                catch (e: Exception) { dead.add(Pair(userId, emitter)) }
            }
        }
        dead.forEach { (uid, e) -> remove(uid, e) }
        if (clients.isNotEmpty())
            log.debug("[SSE] Heartbeat → ${countAll()} client(s)")
    }

    fun countAll()            = clients.values.sumOf { it.size }
    fun isConnected(userId: String) = clients.containsKey(userId)
}
