package com.example.tp13

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View

// Vue personnalisée : un cercle de progression
class ProgressView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    var progression: Int = 0
        set(value) {
            // La valeur reste toujours entre 0 et 100
            field = value.coerceIn(0, 100)
            contentDescription = "Progression : $field %"
            // Demande à Android de redessiner la vue
            invalidate()
        }

    // Créés une seule fois, hors de onDraw
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val zone = RectF()
    private val bleu = Color.rgb(6, 73, 140)
    private val epaisseur = 12 * resources.displayMetrics.density
    private val tailleTexte = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_SP, 24f, resources.displayMetrics
    )

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centreX = width / 2f
        val centreY = height / 2f
        val rayon = ((minOf(width, height) - epaisseur) / 2f).coerceAtLeast(0f)

        // 1. Cercle de fond gris
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = epaisseur
        paint.color = Color.LTGRAY
        canvas.drawCircle(centreX, centreY, rayon, paint)

        // 2. Arc bleu : -90° correspond au haut du cercle
        paint.color = bleu
        zone.set(centreX - rayon, centreY - rayon, centreX + rayon, centreY + rayon)
        canvas.drawArc(zone, -90f, 360f * progression / 100f, false, paint)

        // 3. Pourcentage au centre
        paint.style = Paint.Style.FILL
        paint.textAlign = Paint.Align.CENTER
        paint.textSize = tailleTexte
        val ligneTexte = centreY - (paint.ascent() + paint.descent()) / 2f
        canvas.drawText("$progression %", centreX, ligneTexte, paint)
    }
}
