package com.example.gmailapp

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvEmails: RecyclerView
    private lateinit var adapter: EmailAdapter
    private val emails = mutableListOf<Email>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Inbox"
        
        initViews()
        loadSampleData()
        setupRecyclerView()
    }

    private fun initViews() {
        rvEmails = findViewById(R.id.rvEmails)
    }

    private fun setupRecyclerView() {
        adapter = EmailAdapter(emails)
        rvEmails.layoutManager = LinearLayoutManager(this)
        rvEmails.adapter = adapter
    }

    private fun loadSampleData() {
        val colors = listOf(
            Color.parseColor("#FF6B6B"),
            Color.parseColor("#4ECDC4"),
            Color.parseColor("#45B7D1"),
            Color.parseColor("#FFA07A"),
            Color.parseColor("#98D8C8"),
            Color.parseColor("#F7DC6F"),
            Color.parseColor("#BB8FCE"),
            Color.parseColor("#85C1E2"),
            Color.parseColor("#F8B88B"),
            Color.parseColor("#52B788")
        )

        emails.add(
            Email(
                "1",
                "Edurila.com",
                "\$19 Only (First 10 spots) - Bestselling...",
                "Are you looking to Learn Web Designin...",
                "12:34 PM",
                colors[0],
                false,
                true
            )
        )
        
        emails.add(
            Email(
                "2",
                "Chris Abad",
                "Help make Campaign Monitor better",
                "Let us know your thoughts! No Images...",
                "11:22 AM",
                colors[1],
                false,
                true
            )
        )
        
        emails.add(
            Email(
                "3",
                "Tuto.com",
                "8h de formation gratuite et les nouvea...",
                "Photoshop, SEO, Blender, CSS, WordPre...",
                "11:04 AM",
                colors[2],
                false,
                true
            )
        )
        
        emails.add(
            Email(
                "4",
                "support",
                "Société Ovh : suivi de vos services - hp...",
                "SAS OVH - http://www.ovh.com 2 rue K...",
                "10:26 AM",
                colors[3],
                false,
                true
            )
        )
        
        emails.add(
            Email(
                "5",
                "Matt from Ionic",
                "The New Ionic Creator Is Here!",
                "Announcing the all-new Creator, built...",
                "9:45 AM",
                colors[4],
                false,
                true
            )
        )

        emails.add(
            Email(
                "6",
                "Vũ Thị F",
                "Weekly newsletter: Top questions",
                "Here are this week's top questions and...",
                "Yesterday",
                colors[5],
                false,
                true
            )
        )

        emails.add(
            Email(
                "7",
                "Đặng Văn G",
                "Your monthly invoice is ready",
                "Your Google Cloud Platform invoice for...",
                "Yesterday",
                colors[6],
                false,
                true
            )
        )

        emails.add(
            Email(
                "8",
                "Bùi Thị H",
                "You have 5 new connection requests",
                "People are trying to connect with you...",
                "2 days ago",
                colors[7],
                false,
                true
            )
        )

        emails.add(
            Email(
                "9",
                "Hồ Văn I",
                "Top stories for you",
                "Here are today's most recommended stories...",
                "2 days ago",
                colors[8],
                false,
                true
            )
        )
    }
}
