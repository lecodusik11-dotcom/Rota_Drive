package com.example.rota_drive

import android.accessibilityservice.AccessibilityServiceInfo
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.accessibility.AccessibilityManager
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.rota_drive.data.service.MyAccessibilityService

class MainActivity : AppCompatActivity() {

    private val REQUEST_CODE_OVERLAY = 101
    private val TAG = "MainActivity"

    private lateinit var tvOverlayStatus: TextView
    private lateinit var btnGrantOverlay: Button
    private lateinit var tvAccessibilityStatus: TextView
    private lateinit var btnGrantAccessibility: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvOverlayStatus = findViewById(R.id.tv_overlay_status)
        btnGrantOverlay = findViewById(R.id.btn_grant_overlay)
        tvAccessibilityStatus = findViewById(R.id.tv_accessibility_status)
        btnGrantAccessibility = findViewById(R.id.btn_grant_accessibility)

        btnGrantOverlay.setOnClickListener {
            requestOverlayPermission()
        }

        btnGrantAccessibility.setOnClickListener {
            requestAccessibilityPermission()
        }
    }

    override fun onResume() {
        super.onResume()
        checkAndSetPermissionsStatus()
    }

    private fun checkAndSetPermissionsStatus() {
        val hasOverlay = checkOverlayPermission()
        val hasAccessibility = checkAccessibilityPermission()

        if (hasOverlay) {
            tvOverlayStatus.text = getString(R.string.status_granted)
            tvOverlayStatus.setTextColor(getColor(R.color.color_green))
            btnGrantOverlay.isEnabled = false
        } else {
            tvOverlayStatus.text = getString(R.string.status_denied)
            tvOverlayStatus.setTextColor(getColor(R.color.color_red))
            btnGrantOverlay.isEnabled = true
        }

        if (hasAccessibility) {
            tvAccessibilityStatus.text = getString(R.string.status_granted)
            tvAccessibilityStatus.setTextColor(getColor(R.color.color_green))
            btnGrantAccessibility.isEnabled = false
        } else {
            tvAccessibilityStatus.text = getString(R.string.status_denied)
            tvAccessibilityStatus.setTextColor(getColor(R.color.color_red))
            btnGrantAccessibility.isEnabled = true
        }
    }

    private fun requestOverlayPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(this)) {
            Log.d(TAG, "Solicitando permissão de Sobreposição.")
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivityForResult(intent, REQUEST_CODE_OVERLAY)
        }
    }

    private fun checkOverlayPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Settings.canDrawOverlays(this)
        } else {
            true
        }
    }

    private fun requestAccessibilityPermission() {
        Log.d(TAG, "Direcionando para as Configurações de Acessibilidade.")
        val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        startActivity(intent)

        Toast.makeText(
            this,
            getString(R.string.accessibility_toast_guide),
            Toast.LENGTH_LONG
        ).show()
    }

    /**
     * Verifica se o nosso Serviço de Acessibilidade está ativo.
     * Esta é a maneira robusta, comparando o nome do pacote e da classe diretamente.
     */
    private fun checkAccessibilityPermission(): Boolean {
        val am = getSystemService(Context.ACCESSIBILITY_SERVICE) as AccessibilityManager
        val enabledServices = am.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)

        for (service in enabledServices) {
            val serviceInfo = service.resolveInfo.serviceInfo
            if (serviceInfo.packageName == packageName && serviceInfo.name == MyAccessibilityService::class.java.name) {
                Log.i(TAG, "Serviço de Acessibilidade ENCONTRADO e ATIVO.")
                return true
            }
        }

        Log.w(TAG, "Serviço de Acessibilidade NÃO encontrado ou INATIVO.")
        return false
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        @Suppress("DEPRECATION")
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CODE_OVERLAY) {
            checkAndSetPermissionsStatus()
        }
    }
}
