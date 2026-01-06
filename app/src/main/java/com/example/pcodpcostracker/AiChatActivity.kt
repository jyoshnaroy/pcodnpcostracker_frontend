package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class AiChatActivity : AppCompatActivity() {

    private lateinit var chatAdapter: AiChatAdapter
    private lateinit var chatRecyclerView: RecyclerView
    private val messages = mutableListOf<ChatMessage>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_chat)

        setupBackButton()
        setupChat()
        setupBottomNavigation()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupChat() {
        chatRecyclerView = findViewById(R.id.chat_recycler_view)
        val messageInput = findViewById<EditText>(R.id.message_input)
        val sendButton = findViewById<ImageButton>(R.id.send_button)

        chatAdapter = AiChatAdapter(messages)
        chatRecyclerView.adapter = chatAdapter
        chatRecyclerView.layoutManager = LinearLayoutManager(this)

        // Add initial AI greeting
        messages.add(ChatMessage(
            "Hello! I'm your AI health assistant specialized in PCOD & PCOS management. I'm here to help you understand your condition, track symptoms, provide personalized advice, and answer any questions you have. How can I support you today?\n❤️",
            isUser = false
        ))
        chatAdapter.notifyItemInserted(0)

        sendButton.setOnClickListener {
            val userMessage = messageInput.text.toString().trim()
            if (userMessage.isNotEmpty()) {
                // Add user message
                chatAdapter.addMessage(ChatMessage(userMessage, isUser = true))
                chatRecyclerView.scrollToPosition(messages.size - 1)
                messageInput.text.clear()

                // Get AI response instantly
                val aiResponse = getAiResponse(userMessage)
                chatAdapter.addMessage(ChatMessage(aiResponse, isUser = false))
                chatRecyclerView.scrollToPosition(messages.size - 1)
            }
        }
    }

    private fun getAiResponse(message: String): String {
        val lowerMessage = message.lowercase().trim()

        return when {
            // Irregular periods
            lowerMessage.contains("irregular") && lowerMessage.contains("period") ->
                "Irregular periods are one of the most common symptoms of PCOS/PCOD. This happens because of hormonal imbalances that affect ovulation. Causes include:\n\n• Excess androgens (male hormones)\n• Insulin resistance\n• Stress and lifestyle factors\n• Weight fluctuations\n\nI recommend tracking your cycle in this app and consulting a gynecologist for proper diagnosis. Would you like tips on managing irregular periods?"

            // PCOS/PCOD general
            lowerMessage.contains("pcos") || lowerMessage.contains("pcod") ->
                "PCOS (Polycystic Ovary Syndrome) and PCOD (Polycystic Ovary Disorder) are hormonal conditions affecting women of reproductive age. Key facts:\n\n• Affects 1 in 10 women\n• Causes irregular periods, acne, weight gain\n• Can affect fertility but is manageable\n• Lifestyle changes help significantly\n\nWould you like to know about symptoms, treatment, or management strategies?"

            // Symptoms
            lowerMessage.contains("symptom") ->
                "Common PCOS/PCOD symptoms include:\n\n• Irregular or missed periods\n• Excess hair growth (hirsutism)\n• Acne and oily skin\n• Weight gain, especially around the belly\n• Hair thinning or hair loss\n• Darkening of skin\n• Mood swings and fatigue\n\nTracking your symptoms daily in this app helps identify patterns. Would you like to start tracking now?"

            // Diet and food
            lowerMessage.contains("diet") || lowerMessage.contains("food") || lowerMessage.contains("eat") ->
                "A PCOS-friendly diet can help manage symptoms:\n\n✅ DO eat:\n• Leafy greens and vegetables\n• Lean proteins (fish, chicken)\n• Whole grains and fiber\n• Healthy fats (avocado, nuts)\n\n❌ AVOID:\n• Processed foods and sugar\n• Refined carbs (white bread)\n• Sugary drinks\n• Excessive dairy\n\nWould you like a sample meal plan?"

            // Exercise and workout
            lowerMessage.contains("exercise") || lowerMessage.contains("workout") ->
                "Exercise is crucial for PCOS management:\n\n🏃‍♀️ Recommended activities:\n• 30 mins moderate cardio daily\n• Strength training 2-3x/week\n• Yoga for stress reduction\n• Walking 10,000 steps/day\n\nRegular exercise helps with insulin resistance and weight management. Start slow and be consistent!"

            // Weight
            lowerMessage.contains("weight") ->
                "Weight management is important for PCOS:\n\n• Even 5-10% weight loss can improve symptoms\n• Focus on slow, sustainable changes\n• Combine diet and exercise\n• Avoid crash diets\n\nWould you like personalized tips for healthy weight management?"

            // Treatment
            lowerMessage.contains("treatment") || lowerMessage.contains("medicine") || lowerMessage.contains("cure") ->
                "PCOS treatment options:\n\n💊 Medical:\n• Birth control pills for hormonal balance\n• Metformin for insulin resistance\n• Anti-androgens for excess hair\n\n🌿 Lifestyle:\n• Healthy diet\n• Regular exercise\n• Stress management\n• Good sleep\n\nAlways consult a doctor for personalized treatment. Would you like to book an appointment?"

            // Fertility and pregnancy
            lowerMessage.contains("pregnant") || lowerMessage.contains("fertility") || lowerMessage.contains("baby") ->
                "PCOS and fertility:\n\n• PCOS is a leading cause of infertility\n• But many women with PCOS conceive successfully!\n• Treatments include ovulation medications\n• Lifestyle changes improve fertility\n\nDon't lose hope - with proper management, pregnancy is possible. Would you like fertility tips?"

            // Stress and mental health
            lowerMessage.contains("stress") || lowerMessage.contains("anxiety") || lowerMessage.contains("depress") ->
                "Mental health and PCOS are connected:\n\n• Hormonal imbalances affect mood\n• Symptoms can cause stress and anxiety\n• Self-care is essential\n\n💆‍♀️ Tips:\n• Practice meditation\n• Get 7-8 hours sleep\n• Talk to loved ones\n• Consider counseling\n\nYou're not alone in this journey. Would you like relaxation techniques?"

            // Hair problems
            lowerMessage.contains("hair") ->
                "Hair concerns with PCOS:\n\n• Excess facial/body hair (hirsutism)\n• Hair thinning on scalp\n• Caused by high androgen levels\n\n💇‍♀️ Management:\n• Anti-androgen medications\n• Laser hair removal\n• Spearmint tea (natural remedy)\n• Proper nutrition\n\nWould you like specific tips?"

            // Acne
            lowerMessage.contains("acne") || lowerMessage.contains("pimple") || lowerMessage.contains("skin") ->
                "PCOS-related acne tips:\n\n🧴 Skincare:\n• Use gentle, non-comedogenic products\n• Salicylic acid or benzoyl peroxide\n• Don't pick at pimples\n\n💊 Treatments:\n• Topical retinoids\n• Birth control pills\n• Spironolactone\n\nA dermatologist can help with persistent acne. Would you like product recommendations?"

            // Hello and greetings
            lowerMessage.contains("hello") || lowerMessage.contains("hi") || lowerMessage.contains("hey") ->
                "Hello! 👋 I'm here to help you with any questions about PCOS/PCOD. You can ask me about:\n\n• Symptoms and diagnosis\n• Diet and nutrition\n• Exercise recommendations\n• Treatment options\n• Fertility concerns\n• Lifestyle tips\n\nWhat would you like to know?"

            // Thank you
            lowerMessage.contains("thank") ->
                "You're welcome! 💕 Remember, managing PCOS is a journey, and I'm here to support you every step of the way. Feel free to ask more questions anytime!"

            // Help
            lowerMessage.contains("help") ->
                "I'm here to help! You can ask me about:\n\n📋 Symptoms tracking\n🥗 Diet recommendations\n🏃‍♀️ Exercise tips\n💊 Treatment options\n👶 Fertility questions\n😌 Stress management\n\nJust type your question and I'll provide helpful information!"

            // Default response
            else ->
                "Thank you for your question. While I specialize in PCOS/PCOD-related topics, I'm happy to help where I can.\n\nFor specific medical advice, please consult with a healthcare professional. You can use this app to:\n\n• Track your symptoms\n• Monitor your cycle\n• View your health reports\n\nIs there anything specific about PCOS I can help with?"
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_view)
        bottomNav.selectedItemId = R.id.navigation_ai_chat

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_cycle -> {
                    startActivity(Intent(this, CycleTrackerActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_ai_chat -> true
                R.id.navigation_reports -> {
                    startActivity(Intent(this, MedicalReportsActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileSettingsActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}