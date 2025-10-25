package com.example.rota_drive.data.ui

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.example.rota_drive.R
import com.example.rota_drive.data.NivelRisco
import com.example.rota_drive.data.service.MyAccessibilityService

class OverlayAlert : Activity() {

    private val TAG = "OverlayAlert"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.alert_overlay_layout)
        Log.d(TAG, "OverlayAlert.onCreate chamado.")

        // Pega todos os dados passados pelo serviço
        val destination = intent.getStringExtra("EXTRA_DESTINATION") ?: "Não encontrado"
        val fare = intent.getStringExtra("EXTRA_FARE") ?: "--"
        val tripInfo = intent.getStringExtra("EXTRA_TRIP_INFO") ?: "--"
        val riskLevel = intent.getStringExtra("EXTRA_RISK_LEVEL") ?: NivelRisco.MODERADO.name

        // Vincula os componentes de UI
        val mainLayout: LinearLayout = findViewById(R.id.alert_main_layout)
        val tvDestination: TextView = findViewById(R.id.tv_alert_destination)
        val tvFare: TextView = findViewById(R.id.tv_alert_fare)
        val tvTripInfo: TextView = findViewById(R.id.tv_alert_trip_info)
        val btnClose: Button = findViewById(R.id.btn_alert_close)

        // Exibe os dados capturados
        tvDestination.text = destination
        tvFare.text = fare
        tvTripInfo.text = tripInfo

        // Muda a cor do alerta com base no nível de risco!
        val backgroundColor = when (NivelRisco.valueOf(riskLevel)) {
            NivelRisco.SEVERO -> Color.parseColor("#B71C1C") // Vermelho mais escuro
            NivelRisco.MODERADO -> Color.parseColor("#F57F17") // Amarelo/Laranja escuro
            NivelRisco.LEVE -> Color.parseColor("#1B5E20") // Verde escuro (caso use no futuro)
        }
        mainLayout.setBackgroundColor(backgroundColor)

        btnClose.setOnClickListener {
            closeAlert()
        }
    }

    private fun closeAlert() {
        Log.d(TAG, "Alerta fechado pelo usuário. Liberando o serviço.")
        MyAccessibilityService.isAlertShowing = false
        finish()
    }

    override fun onBackPressed() {
        super.onBackPressed()
        closeAlert()
    }
}
