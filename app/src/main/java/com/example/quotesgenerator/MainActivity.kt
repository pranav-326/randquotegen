package com.example.quotesgenerator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private val quotes = listOf(
        "The best way to get started is to quit talking and begin doing. - Walt Disney",
        "In the middle of every difficulty lies opportunity. - Albert Einstein",
        "Stay hungry, stay foolish. - Steve Jobs",
        "Success is not final; failure is not fatal: It is the courage to continue that counts. - Winston Churchill",
        "It always seems impossible until it’s done. - Nelson Mandela",
        "Don’t watch the clock; do what it does. Keep going. - Sam Levenson",
        "Everything you can imagine is real. - Pablo Picasso",
        "What you get by achieving your goals is not as important as what you become by achieving your goals. - Zig Ziglar",
        "Whatever you are, be a good one. - Abraham Lincoln",
        "Dream big and dare to fail. - Norman Vaughan",
        "Life is what happens when you're busy making other plans. - John Lennon",
        "The only limit to our realization of tomorrow is our doubts of today. - Franklin D. Roosevelt",
        "Do something today that your future self will thank you for. - Unknown",
        "Happiness depends upon ourselves. - Aristotle",
        "Turn your wounds into wisdom. - Oprah Winfrey",
        "It does not matter how slowly you go as long as you do not stop. - Confucius",
        "The future belongs to those who believe in the beauty of their dreams. - Eleanor Roosevelt",
        "Everything has beauty, but not everyone sees it. - Confucius",
        "What we think, we become. - Buddha",
        "If you want to lift yourself up, lift up someone else. - Booker T. Washington",
        "Success is walking from failure to failure with no loss of enthusiasm. - Winston Churchill",
        "The secret of getting ahead is getting started. - Mark Twain",
        "Try not to become a man of success, but rather try to become a man of value. - Albert Einstein",
        "You miss 100% of the shots you don’t take. - Wayne Gretzky",
        "Believe you can and you're halfway there. - Theodore Roosevelt",
        "Strive not to be a success, but rather to be of value. - Albert Einstein",
        "Don’t let yesterday take up too much of today. - Will Rogers",
        "If you want to go fast, go alone. If you want to go far, go together. - African Proverb",
        "Act as if what you do makes a difference. It does. - William James",
        "Quality is not an act, it is a habit. - Aristotle",
        "Limit your 'always' and your 'nevers'. - Amy Poehler",
        "In the end, we only regret the chances we didn’t take. - Unknown",
        "The purpose of our lives is to be happy. - Dalai Lama",
        "Life isn’t about finding yourself. Life is about creating yourself. - George Bernard Shaw",
        "Opportunities don't happen, you create them. - Chris Grosser",
        "The way to get started is to quit talking and begin doing. - Walt Disney",
        "If you can dream it, you can do it. - Walt Disney",
        "What lies behind us and what lies before us are tiny matters compared to what lies within us. - Ralph Waldo Emerson",
        "Everything you’ve ever wanted is on the other side of fear. - George Addair",
        "Hardships often prepare ordinary people for an extraordinary destiny. - C.S. Lewis",
        "Your time is limited, don’t waste it living someone else’s life. - Steve Jobs",
        "Do what you can, with what you have, where you are. - Theodore Roosevelt",
        "The harder the conflict, the greater the triumph. - George Washington",
        "The expert in anything was once a beginner. - Helen Hayes",
        "Don’t be afraid to give up the good to go for the great. - John D. Rockefeller",
        "A person who never made a mistake never tried anything new. - Albert Einstein",
        "What we achieve inwardly will change outer reality. - Plutarch",
        "Failure is simply the opportunity to begin again, this time more intelligently. - Henry Ford",
        "We become what we think about. - Earl Nightingale",
        "The best revenge is massive success. - Frank Sinatra",
        "Be yourself; everyone else is already taken. - Oscar Wilde",
        "Everything has a beginning and an end. Make peace with that. - Unknown",
        "Don’t count the days; make the days count. - Muhammad Ali",
        "If you’re going through hell, keep going. - Winston Churchill",
        "Life is really simple, but we insist on making it complicated. - Confucius",
        "It’s not whether you get knocked down, it's whether you get up. - Vince Lombardi",
        "You are stronger than you think. - Unknown",
        "Your only limit is your mind. - Unknown",
        "Small steps every day. - Unknown",
        "Be the change you wish to see in the world. - Mahatma Gandhi",
        "When you know better, you do better. - Maya Angelou",
        "Perseverance is failing 19 times and succeeding the 20th. - Julie Andrews",
        "The best dreams happen when you're awake. - Cherie Gilderbloom",
        "Focus on the step in front of you, not the whole staircase. - Unknown",
        "Stars can’t shine without darkness. - Unknown",
        "The best way out is always through. - Robert Frost",
        "The miracle is not that we do this work, but that we are happy to do it. - Mother Teresa",
        "To live is the rarest thing in the world. Most people exist, that is all. - Oscar Wilde",
        "We must be the change we wish to see in the world. - Mahatma Gandhi",
        "Don’t wait. The time will never be just right. - Napoleon Hill",
        "You cannot change what you are, only what you do. - Philip Pullman",
        "You are what you do, not what you say you'll do. - Carl Jung",
        "The mind is everything. What you think you become. - Buddha",
        "Courage is grace under pressure. - Ernest Hemingway",
        "Nothing will work unless you do. - Maya Angelou",
        "The only journey is the one within. - Rainer Maria Rilke",
        "Life is 10% what happens to us and 90% how we react to it. - Charles R. Swindoll",
        "The greatest weapon against stress is our ability to choose one thought over another. - William James",
        "You always pass failure on the way to success. - Mickey Rooney",
        "With the new day comes new strength and new thoughts. - Eleanor Roosevelt",
        "Believe in yourself and all that you are. - Christian D. Larson",
        "Growth is growth, no matter how small. - Unknown",
        "The man who moves a mountain begins by carrying small stones. - Confucius",
        "Lose yourself in the things you love. - Unknown",
        "Patience is bitter, but its fruit is sweet. - Aristotle",
        "Be so good they can’t ignore you. - Steve Martin",
        "Where there is love, there is life. - Mahatma Gandhi",
        "The only way out is through. - Robert Frost",
        "Don’t adapt to the energy in the room. Influence it. - Unknown",
        "The sun will rise and we will try again. - Unknown",
        "Make today so awesome that yesterday gets jealous. - Unknown",
        "Smile in the mirror. Do that every morning and you’ll start to see a big difference. - Yoko Ono",
        "Sometimes the smallest step in the right direction ends up being the biggest step of your life. - Unknown",
        "Doubt kills more dreams than failure ever will. - Suzy Kassem",
        "Feel the fear and do it anyway. - Susan Jeffers",
        "You deserve the love you keep trying to give everyone else. - Unknown",
        "Your vibe attracts your tribe. - Unknown"

    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val quoteText = findViewById<TextView>(R.id.quoteText)
        val nextBtn = findViewById<Button>(R.id.nextBtn)

        quoteText.text = getRandomQuote()

        nextBtn.setOnClickListener {
            quoteText.text = getRandomQuote()
        }
    }

    private fun getRandomQuote(): String {
        return quotes[Random.nextInt(quotes.size)]
    }
}
