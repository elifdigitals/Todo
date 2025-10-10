package com.example.lesson_3.ui.home


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.lesson_3.data.models.Note
import com.example.lesson_3.databinding.FragmentHomeBinding
import com.example.lesson_3.ui.Pref
import com.google.firebase.auth.FirebaseAuth

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var notesAdapter: NotesAdapter
    private lateinit var pref: Pref

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()
        pref = Pref(requireContext())

        setupRecyclerView()
        setupUserInfo()
        loadNotes()
    }

    private fun saveNotes(notes: List<Note>) {
        val data = notes.joinToString(";") { "${it.id}|${it.title}|${it.content}|${it.date}" }
        pref.saveNotes(data)
    }

    private fun setupRecyclerView() {
        notesAdapter = NotesAdapter(
            onNoteClick = { note ->
            },
            onNoteLongClick = { note ->
                deleteNote(note)
            }
        )

        binding.rvNotes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = notesAdapter
            setHasFixedSize(true)
        }
    }

    private fun deleteNote(note: Note) {
        AlertDialog.Builder(requireContext())
            .setTitle("Удалить заметку?")
            .setMessage("Заметка \"${note.title}\" будет удалена")
            .setPositiveButton("Удалить") { _, _ ->
                val newList = notesAdapter.currentList.toMutableList()
                newList.removeAll { it.id == note.id }
                saveNotes(newList)
                notesAdapter.submitList(newList)
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun setupUserInfo() {
        val user = auth.currentUser

        user?.photoUrl?.let { photoUrl ->
            Glide.with(this)
                .load(photoUrl)
                .circleCrop()
                .into(binding.ivAvatar)
        }
    }



    private fun loadNotes() {
        val saved = pref.getNotes()
        val notesList = if (saved.isEmpty()) {
            val sampleNotes = listOf(
                Note(
                    id = "1",
                    title = "Планы на завтра",
                    content = "Отдолить, помыть посуду, сходить в магазин",
                    date = "01.12.2024"
                ),
                Note(
                    id = "2",
                    title = "Список продуктов",
                    content = "молоко яблоки",
                    date = "02.12.2024"
                ),
                Note(
                    id = "3",
                    title = "расходы",
                    content = "молоко 60 сом" +
                            " яблоки 90сом",
                    date = "03.12.2024"
                )
            )
            saveNotes(sampleNotes)
            sampleNotes
        } else {

            saved.split(";").map {
                val parts = it.split("|")
                Note(parts[0], parts[1], parts[2], parts[3])
            }
        }
        notesAdapter.submitList(notesList)
    }


    private fun showLogoutDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Выход")
            .setMessage("Вы уверены, что хотите выйти?")
            .setPositiveButton("Выйти") { _, _ ->
                logoutAndExit()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun logoutAndExit() {
        auth.signOut()
        requireActivity().finishAffinity()
    }
}