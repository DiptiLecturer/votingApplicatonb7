package org.freedu.kolinelectionb7

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.freedu.kolinelectionb7.databinding.ActivityLogInBinding
import androidx.core.content.edit

class LogInActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLogInBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLogInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences("VotingApp", MODE_PRIVATE)

        // ENTER VOTING
        binding.btnEnterVote.setOnClickListener {

            val finished = prefs.getBoolean("voting_finished", false)
            if (finished) {
                toast("Voting has finished!")
                return@setOnClickListener
            }

            val idText = binding.etStudentId.text.toString()
            if (idText.isEmpty()) {
                toast("Enter student ID")
                return@setOnClickListener
            }

            val id = idText.toInt()

            if (id !in 1..24) {
                toast("Invalid ID (1–24 only)")
                return@setOnClickListener
            }

            if (prefs.getBoolean("voted_$id", false)) {
                toast("This student already voted")
            } else {
                val intent = Intent(this, VotingActivity::class.java)
                intent.putExtra("student_id", id)
                startActivity(intent)
            }
        }

        // FINISH VOTING (Teacher presses)
        binding.btnFinish.setOnClickListener {
            prefs.edit { putBoolean("voting_finished", true) }
            toast("Voting Finished")
        }

        // VIEW RESULT
        binding.btnResult.setOnClickListener {
            val finished = prefs.getBoolean("voting_finished", false)
            if (!finished) {
                toast("Finish voting first!")
            } else {
                startActivity(Intent(this, ResultActivity::class.java))
            }
        }
    }

    private fun toast(msg: String) =
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}