package com.example.rota_drive.data.service

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.example.rota_drive.data.RiscoData
import com.example.rota_drive.data.ui.OverlayAlert

class MyAccessibilityService : AccessibilityService() {

    companion object {
        private const val TAG = "MyAccessibilityService"
        var isAlertShowing = false
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.i(TAG, "Serviço de Acessibilidade Conectado e Pronto.")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        Log.d(TAG, "--- Evento Recebido (${AccessibilityEvent.eventTypeToString(event?.eventType ?: -1)}) ---")

        // NOVA ESTRATÉGIA: Ignorar o evento e inspecionar TODAS as janelas ativas.
        Log.d(TAG, "--- Inspecionando Janelas Atuais ---")
        val activeWindows = this.windows
        if (activeWindows.isNullOrEmpty()) {
            Log.d(TAG, "Nenhuma janela ativa encontrada.")
            return
        }

        activeWindows.forEachIndexed { index, window ->
            Log.d(TAG, "Janela[$index]: Tipo=${window.type}, Layer=${window.layer}, Focada=${window.isFocused}")

            // Para cada janela, tentamos obter sua raiz e ler o conteúdo.
            val root = window.root
            if (root != null) {
                Log.d(TAG, "  -> Lendo conteúdo da Janela[$index]...")
                logViewHierarchy(root, 0)
                // A lógica de captura agora deve ser tentada em cada janela
                captureTripDetails(root)
                root.recycle()
            } else {
                Log.d(TAG, "  -> Janela[$index] não tem conteúdo legível (raiz nula).")
            }
        }
        Log.d(TAG, "--- Fim da Inspeção de Janelas ---")
    }

    private fun captureTripDetails(rootNode: AccessibilityNodeInfo) {
        // Os IDs que encontramos anteriormente
        val destinationNode = rootNode.findAccessibilityNodeInfosByViewId("com.ubercab.driver:id/ub__drop_off_text").firstOrNull()
        val fareNode = rootNode.findAccessibilityNodeInfosByViewId("com.ubercab.driver:id/ub__styled_icon_link_title").firstOrNull()

        if (destinationNode != null && fareNode != null) {
            val destination = destinationNode.text?.toString()
            val fare = fareNode.text?.toString()

            if (!isAlertShowing && !destination.isNullOrEmpty()) {
                Log.i(TAG, "!!! ALVO ENCONTRADO NA JANELA ATUAL !!!")
                isAlertShowing = true // Trava para não abrir outro alerta
                // Lógica de verificação de risco e lançamento do alerta...
                 val riscoEncontrado = RiscoData.verificarRisco(destination)
                 if (riscoEncontrado != null) {
                     Log.e(TAG, "RISCO ENCONTRADO! Bairro: ${riscoEncontrado.nome}, Nível: ${riscoEncontrado.nivelRisco}")
                     launchOverlayAlert(destination, fare ?: "--", "Info...", riscoEncontrado.nivelRisco.name)
                 } else {
                     Log.i(TAG, "Destino seguro. Nenhum alerta necessário.")
                     isAlertShowing = false // Libera a trava se não for de risco
                 }
            }
        }
    }

    private fun logViewHierarchy(nodeInfo: AccessibilityNodeInfo, depth: Int) {
        val padding = "  ".repeat(depth)
        val text = nodeInfo.text?.toString()
        val viewId = nodeInfo.viewIdResourceName

        if (!text.isNullOrBlank() || viewId != null) {
            Log.d(TAG, "$padding Texto: '$text', ID: '$viewId'")
        }

        for (i in 0 until nodeInfo.childCount) {
            nodeInfo.getChild(i)?.let { logViewHierarchy(it, depth + 1) }
        }
    }

    private fun launchOverlayAlert(destination: String, fare: String, tripInfo: String, riskLevel: String) {
        mainExecutor.execute {
            val intent = Intent(applicationContext, OverlayAlert::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                putExtra("EXTRA_DESTINATION", destination)
                putExtra("EXTRA_FARE", fare)
                putExtra("EXTRA_TRIP_INFO", tripInfo)
                putExtra("EXTRA_RISK_LEVEL", riskLevel)
            }
            startActivity(intent)
        }
    }

    override fun onInterrupt() {
        Log.w(TAG, "Serviço interrompido.")
    }
}
