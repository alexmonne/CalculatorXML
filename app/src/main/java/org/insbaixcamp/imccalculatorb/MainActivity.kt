package org.insbaixcamp.imccalculatorb

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.slider.Slider
import com.google.android.material.textfield.TextInputEditText
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etNom: TextInputEditText
    private lateinit var alçada: TextView
    private lateinit var pes: TextView
    private lateinit var slider: Slider
    private lateinit var botoMenys: MaterialButton
    private lateinit var botoCalcular: MaterialButton
    private lateinit var botoMes: MaterialButton
    private lateinit var resultat: MaterialCardView
    private lateinit var resultatTitol: TextView
    private lateinit var resbmi: TextView
    private lateinit var fraseFinal: TextView

    private var pesActual: Int = 60
    private var alcadaActual: Int = 178

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        initListeners()
    }

    private fun initViews() {
        etNom = findViewById(R.id.etNom)
        alçada = findViewById(R.id.alçada)
        pes = findViewById(R.id.pes)
        slider = findViewById(R.id.slider)
        botoMes = findViewById(R.id.botoMes)
        botoMenys = findViewById(R.id.botoMenys)
        botoCalcular = findViewById(R.id.botoCalcular)
        resultat = findViewById(R.id.resultat)
        resultatTitol = findViewById(R.id.resultatTitol)
        resbmi = findViewById(R.id.resbmi)
        fraseFinal = findViewById(R.id.fraseFinal)
    }

    private fun initListeners() {
        slider.addOnChangeListener { _, value, _ ->
            alcadaActual = value.toInt()
            alçada.text = alcadaActual.toString()
        }

        botoMenys.setOnClickListener {
            if (pesActual > 20) {
                pesActual--
                pes.text = pesActual.toString()
            }
        }
        botoMes.setOnClickListener {
            if (pesActual < 300) {
                pesActual++
                pes.text = pesActual.toString()
            }
        }
        botoCalcular.setOnClickListener {
            calculateAndShowBMI()
        }
    }

    private fun calculateAndShowBMI() {
        val heightInMeters = alcadaActual / 100.0
        val bmi = pesActual / (heightInMeters * heightInMeters)

        resbmi.text = String.format(Locale.US, "%.1f", bmi)

        val nameInput = etNom.text.toString().trim()
        val nameToDisplay = if (nameInput.isNotEmpty()) nameInput else "Usuari"
        resultatTitol.text = "IMC de $nameToDisplay"

        when {
            bmi < 18.5 -> fraseFinal.text = "Baix pes"
            bmi < 25.0 -> fraseFinal.text = "Pes saludable"
            bmi < 30.0 -> fraseFinal.text = "Sobrepès"
            else -> fraseFinal.text = "Obesitat"

        }
    }

}