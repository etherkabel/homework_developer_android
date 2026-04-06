package com.example.dz1_2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        task1()
        task2()
        task3()
        task4()
    }

    private fun task1() {
        val students = LinkedList<String>().apply {
            add("👨‍🎓 Иван Петров")
            add("👩‍🎓 Мария Сидорова")
            add("👨‍🎓 Алексей Иванов")
            add("👩‍🎓 Ольга Козлова")
            add("👨‍🎓 Дмитрий Смирнов")
            add("👩‍🎓 София Кузнецова")
            remove("Ольга Козлова")
        }

        findViewById<RecyclerView>(R.id.rvStudents).apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = ListAdapter(students)
        }
    }

    private fun task2() {
        val uniqueSet = HashSet<String>().apply {
            add("Kotlin"); add("Java"); add("Android")
            add("Kotlin"); add("Python"); add("Java")
            add("C++"); add("Swift"); add("Python"); add("Go")
        }

        findViewById<RecyclerView>(R.id.rvUnique).apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = ListAdapter(uniqueSet.toList())
        }
    }

    private fun task3() {
        val users = HashMap<String, String>().apply {
            put("admin", "🔒 1234")
            put("user1", "🔒 qwerty")
            put("student", "🔒 pass1")
            put("guest", "🔒 guest123")
        }

        val userList = users.map { "${it.key} → ${it.value}" }
        findViewById<RecyclerView>(R.id.rvUsers).apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = ListAdapter(userList)
        }
    }

    private fun task4() {
        val queue: Queue<String> = LinkedList<String>().apply {
            add("📱 Задача 1"); add("📱 Задача 2"); add("📱 Задача 3")
            add("📱 Задача 4"); add("📱 Задача 5")
            poll()
            poll()
        }

        findViewById<RecyclerView>(R.id.rvQueue).apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = ListAdapter(queue.toList())
        }
    }
}

class ListAdapter(private val items: List<String>) :
    RecyclerView.Adapter<ListAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textView: TextView = itemView.findViewById(R.id.text1)  // ✅ ИСПРАВЛЕНО!
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_list, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.textView.text = items[position]
    }

    override fun getItemCount() = items.size
}