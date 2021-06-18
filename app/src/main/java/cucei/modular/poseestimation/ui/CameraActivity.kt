package cucei.modular.poseestimation.ui

import android.content.DialogInterface
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.WindowManager
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import cucei.modular.poseestimation.R
import cucei.modular.poseestimation.filters.MilitaryPress

class CameraActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.camera_wrapper)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        savedInstanceState ?: supportFragmentManager.beginTransaction()
            .replace(R.id.container, PosenetFragment(MilitaryPress()))
            .commit()
        setupToolbar()
    }

    private fun setupToolbar() {
        supportActionBar.apply {
            title = ""
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.instructions, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem) = when (item.itemId) {
        R.id.instructions_menu -> {
            launchInstructions()
            true
        }
        else -> {
            super.onOptionsItemSelected(item)
        }
    }

    private fun launchInstructions() {
        AlertDialog.Builder(this).apply {
            setTitle(R.string.instructions_title)
            setMessage(R.string.instructions)
            setNeutralButton(R.string.ok, DialogInterface.OnClickListener { _, _ ->
            })
        }.create().show()
        
    }
}