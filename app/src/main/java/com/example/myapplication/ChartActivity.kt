package com.example.myapplication

import android.graphics.Typeface
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class ChartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chart)

        // 1) Referencia al chart
        val chart = findViewById<BarChart>(R.id.barChart)

        // 2) Datos de ejemplo (Nombre -> Ventas)
        // Cambia estos valores por los de tu lista real si quieres
        val vendors = listOf("Ana", "Luis", "Maria", "Pedro", "Sofía")
        val sales   = listOf(15, 8, 22, 12, 18)

        // 3) Convertir a entradas BarEntry (x=index, y=ventas)
        val entries = sales.mapIndexed { index, value ->
            BarEntry(index.toFloat(), value.toFloat())
        }

        // 4) DataSet y Data
        val dataSet = BarDataSet(entries, "Ventas por Vendedor").apply {
            // Deja que el chart asigne colores por defecto (está bien para la tarea)
            valueTextSize = 12f
            valueTypeface = Typeface.DEFAULT_BOLD
        }
        val data = BarData(dataSet).apply {
            barWidth = 0.5f
        }

        // 5) Ejes y estilo
        chart.apply {
            description.isEnabled = false               // sin texto “Description”
            setDrawGridBackground(false)
            setFitBars(true)
            axisRight.isEnabled = false                 // solo eje izquierdo

            axisLeft.apply {
                axisMinimum = 0f                        // no valores negativos
                granularity = 1f                        // saltos de 1 en 1
            }

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                granularity = 1f
                setDrawGridLines(false)
                valueFormatter = IndexAxisValueFormatter(vendors) // etiquetas con nombres
                labelRotationAngle = -20f              // rotar un poco para que no choquen
                textSize = 12f
            }

            legend.isEnabled = true
            animateY(900)                               // animación vertical
            this.data = data
            invalidate()                                // refrescar
        }
    }
}
