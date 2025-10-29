package com.khoana.asmprm.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.khoana.asmprm.R
import com.khoana.asmprm.asmprm.common.Messages
import com.khoana.asmprm.asmprm.common.Constants
import com.khoana.asmprm.asmprm.di.ServiceLocator
import com.khoana.asmprm.ui.adapter.NotesAdapter
import com.khoana.asmprm.asmprm.presentation.ui.util.textChanges
import com.khoana.asmprm.asmprm.presentation.viewmodel.NoteViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: NoteViewModel
    private var latestNotes: List<com.khoana.asmprm.asmprm.domain.model.Note> = emptyList()

    @OptIn(FlowPreview::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val useCases = ServiceLocator.provideUseCases(this)
        viewModel = NoteViewModel(useCases)

        val recyclerView: RecyclerView = findViewById(R.id.rvNotes)
        val adapter = NotesAdapter { note ->
            val intent = Intent(this, AddEditActivity::class.java)
            intent.putExtra(Constants.INTENT_NOTE_ID, note.id)
            startActivity(intent)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        lifecycleScope.launchWhenStarted {
            viewModel.notes.collect { list ->
                latestNotes = list
                adapter.submitList(list)
            }
        }

        val etSearch: EditText = findViewById(R.id.etSearch)
        etSearch.textChanges()
            .filterNotNull()
            .debounce(Constants.SEARCH_DEBOUNCE_MS)
            .distinctUntilChanged()
            .onEach { viewModel.setQuery(it.toString()) }
            .launchIn(lifecycleScope)

        val fab: FloatingActionButton = findViewById(R.id.fabAdd)
        fab.setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }

        val btnExportAll: Button = findViewById(R.id.btnExportAll)
        btnExportAll.setOnClickListener {
            val notes = latestNotes
            if (notes.isEmpty()) return@setOnClickListener
            lifecycleScope.launch(Dispatchers.IO) {
                val ok = useCases.export.exportAll(notes)
                launch(Dispatchers.Main) {
                    android.widget.Toast.makeText(this@MainActivity, if (ok) Messages.EXPORT_ALL_SUCCESS else Messages.EXPORT_FAILED, android.widget.Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // No-op: Flow from Room will emit on return; ensure adapter updates by re-submitting latest list
        // adapter.submitList(latestNotes)
    }
}


