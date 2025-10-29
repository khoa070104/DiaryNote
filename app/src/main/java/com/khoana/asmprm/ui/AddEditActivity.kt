package com.khoana.asmprm.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.khoana.asmprm.R
import com.khoana.asmprm.asmprm.common.Constants
import com.khoana.asmprm.asmprm.common.DateTimeUtils
import com.khoana.asmprm.asmprm.common.Messages
import com.khoana.asmprm.asmprm.di.ServiceLocator
import com.khoana.asmprm.asmprm.domain.model.Note
import com.khoana.asmprm.asmprm.presentation.viewmodel.NoteViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddEditActivity : AppCompatActivity() {
    private lateinit var viewModel: NoteViewModel
    private var editingId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        val useCases = ServiceLocator.provideUseCases(this)
        viewModel = NoteViewModel(useCases)

        val etTitle: EditText = findViewById(R.id.etTitle)
        val etContent: EditText = findViewById(R.id.etContent)
        val tvDate: TextView = findViewById(R.id.tvDate)
        val btnSave: Button = findViewById(R.id.btnSave)
        val btnExport: Button = findViewById(R.id.btnExport)
        val btnDelete: Button = findViewById(R.id.btnDelete)

        tvDate.text = DateTimeUtils.nowFormatted()
        editingId = intent.getIntExtra(Constants.INTENT_NOTE_ID, 0).takeIf { it > 0 }
        editingId?.let { id ->
            // Load note cũ và bind ra UI
            lifecycleScope.launch(Dispatchers.IO) {
                val old = useCases.getById(id)
                if (old != null) {
                    launch(Dispatchers.Main) {
                        etTitle.setText(old.title)
                        etContent.setText(old.content)
                        tvDate.text = old.date
                    }
                }
            }
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()
            val note = Note(id = editingId ?: 0, title = title, content = content, date = tvDate.text.toString())
            if (editingId == null) viewModel.add(note) else viewModel.update(note)
            Toast.makeText(this, if (editingId == null) Messages.NOTE_SAVED else Messages.NOTE_UPDATED, Toast.LENGTH_SHORT).show()
            setResult(RESULT_OK)
            finish()
        }

        btnExport.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()
            val note = Note(id = editingId ?: 0, title = title, content = content, date = tvDate.text.toString())
            Toast.makeText(this, "Exporting...", Toast.LENGTH_SHORT).show()
            lifecycleScope.launch(Dispatchers.IO) {
                val ok = useCases.export.exportOne(note)
                launch(Dispatchers.Main) {
                    Toast.makeText(this@AddEditActivity, if (ok) Messages.EXPORT_ONE_SUCCESS else Messages.EXPORT_FAILED, Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnDelete.setOnClickListener {
            editingId?.let {
                val note = Note(id = it, title = etTitle.text.toString(), content = etContent.text.toString(), date = tvDate.text.toString())
                viewModel.delete(note)
                Toast.makeText(this, Messages.NOTE_DELETED, Toast.LENGTH_SHORT).show()
            }
            finish()
        }
    }
}


