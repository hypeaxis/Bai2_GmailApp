package com.example.gmailapp

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(
    private val emails: List<Email>
) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    class EmailViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivAvatar: ImageView = view.findViewById(R.id.ivAvatar)
        val tvSenderName: TextView = view.findViewById(R.id.tvSenderName)
        val tvSubject: TextView = view.findViewById(R.id.tvSubject)
        val tvPreview: TextView = view.findViewById(R.id.tvPreview)
        val tvTime: TextView = view.findViewById(R.id.tvTime)
        val ivStar: ImageView = view.findViewById(R.id.ivStar)
        val tvAvatarLetter: TextView = view.findViewById(R.id.tvAvatarLetter)
        val ivBookmark: ImageView = view.findViewById(R.id.ivBookmark)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]
        
        // Set avatar letter and color
        holder.tvAvatarLetter.text = email.senderName.first().toString().uppercase()
        holder.ivAvatar.setBackgroundColor(email.avatarColor)
        
        holder.tvSenderName.text = email.senderName
        holder.tvSubject.text = email.subject
        holder.tvPreview.text = email.preview
        holder.tvTime.text = email.time
        
        // Set bookmark visibility
        holder.ivBookmark.visibility = if (email.hasBookmark) View.VISIBLE else View.GONE
        
        // Set star icon
        if (email.isStarred) {
            holder.ivStar.setImageResource(R.drawable.ic_star_filled)
        } else {
            holder.ivStar.setImageResource(R.drawable.ic_star_outline)
        }
        
        // Toggle star on click
        holder.ivStar.setOnClickListener {
            email.isStarred = !email.isStarred
            notifyItemChanged(position)
        }
    }

    override fun getItemCount() = emails.size
}
