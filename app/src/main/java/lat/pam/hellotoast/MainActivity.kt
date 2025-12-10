package lat.pam.hellotoast // Sesuaikan package name Anda

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var mCount = 0;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Menggunakan layout XML (Views) yang sudah Anda buat [cite: 152]
        setContentView(R.layout.activity_main)

        // 2. Inisialisasi Komponen UI (TextView dan Button) [cite: 121-123, 153-155]
        val mShowCount = findViewById<TextView>(R.id.show_count)
        val buttonCountUp = findViewById<Button>(R.id.button_count)
        val buttonToast = findViewById<Button>(R.id.button_toast)

        // 3. Logika Tombol COUNT UP [cite: 125-129, 156-160]
        buttonCountUp.setOnClickListener(View.OnClickListener {
            mCount++;
            if (mShowCount != null)
                mShowCount.text = mCount.toString()
        })

        // 4. Logika Tombol TOAST [cite: 131-135, 161-165]
        buttonToast.setOnClickListener(View.OnClickListener {
            val tulisan: String = mShowCount?.text.toString()
            val toast: Toast = Toast.makeText(this, "Angka yang dimunculkan "+tulisan, Toast.LENGTH_LONG)
            toast.show()
        })

        // Kode untuk menangani insets/system bars (dari template lama, pertahankan) [cite: 166-170]
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}