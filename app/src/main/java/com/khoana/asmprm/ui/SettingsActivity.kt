package com.khoana.asmprm.ui

import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.khoana.asmprm.R
import com.khoana.asmprm.asmprm.common.Messages
import com.khoana.asmprm.asmprm.data.storage.SharedPrefsHelper
import com.khoana.asmprm.asmprm.di.ServiceLocator
import com.khoana.asmprm.asmprm.presentation.viewmodel.SettingsViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class SettingsActivity : AppCompatActivity() {
    private lateinit var viewModel: SettingsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        viewModel = SettingsViewModel(SharedPrefsHelper(this))

        val swDark: Switch = findViewById(R.id.swDark)
        val tvFontLabel: TextView = findViewById(R.id.tvFontLabel)
        val seekFont: SeekBar = findViewById(R.id.seekFont)
        val btnSave: Button = findViewById(R.id.btnSavePrefs)
        val btnBackup: Button = findViewById(R.id.btnBackup)
        val btnRestore: Button = findViewById(R.id.btnRestore)

        viewModel.darkMode.onEach { swDark.isChecked = it }.launchIn(lifecycleScope)
        viewModel.fontSizeSp.onEach {
            tvFontLabel.text = "Font Size: ${'$'}it sp"
            seekFont.progress = it
        }.launchIn(lifecycleScope)

        swDark.setOnCheckedChangeListener { _, isChecked -> viewModel.setDarkMode(isChecked) }
        seekFont.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvFontLabel.text = "Font Size: ${'$'}progress sp"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) = Unit
            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                viewModel.setFontSize(seekBar?.progress ?: 16)
            }
        })

        btnSave.setOnClickListener {
            // Giá trị đã save bằng apply() khi người dùng thay đổi
            finish()
        }

        val dbHelper = ServiceLocator.provideDbBackupHelper(this)
        btnBackup.setOnClickListener {
            lifecycleScope.launchWhenStarted {
                val ok = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { dbHelper.backup() }
                android.widget.Toast.makeText(this@SettingsActivity, if (ok) Messages.BACKUP_SUCCESS else Messages.BACKUP_RESTORE_FAILED, android.widget.Toast.LENGTH_SHORT).show()
            }
        }
        btnRestore.setOnClickListener {
            lifecycleScope.launchWhenStarted {
                val ok = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { dbHelper.restore() }
                android.widget.Toast.makeText(this@SettingsActivity, if (ok) Messages.RESTORE_SUCCESS else Messages.BACKUP_RESTORE_FAILED, android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }
}


