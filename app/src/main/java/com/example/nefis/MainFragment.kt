package com.example.nefis

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener

class MainFragment : BrowseSupportFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        title = "Netflix pirata"

        val categories = ArrayObjectAdapter(ListRowPresenter())

        // Categoría Nutella
        val titleNutella = "Nutella"
        val videosNutella = ArrayObjectAdapter(Card())
        videosNutella.addAll(0, listOf(
            Video("icono", "dibujo", R.mipmap.mishito, "Un divertido video animado protagonizado por Mishito", R.raw.nutella),
            Video("sin luz", "foto", R.mipmap.tele, "Una escena oscura con una historia misteriosa", R.raw.utzmg),
            Video("sin luz", "foto", R.mipmap.tele1, "Un día sin electricidad cambia todo", R.raw.mimpsons),
            Video("sin luz", "foto", R.mipmap.tele2, "Caos total durante un apagón inesperado", R.raw.enore_m),
            Video("sin luz", "foto", R.mipmap.tele3, "Un gato encuentra aventuras en la oscuridad", R.raw.ratonciooo)
        ))
        val headerNutella = HeaderItem(1, titleNutella)
        categories.add(ListRow(headerNutella, videosNutella))

        // Nueva categoría Cortos
        val titleCortos = "Cortos"
        val videosCortos = ArrayObjectAdapter(Card())
        videosCortos.addAll(0, listOf(
            Video("corto1", "descripcion corto 1", R.mipmap.corto, "Corto animado sobre un robot solitario", R.raw.video1),
            Video("corto2", "descripcion corto 2", R.mipmap.tele4, "Una historia conmovedora en menos de un minuto", R.raw.video2),
            Video("corto3", "descripcion corto 3", R.mipmap.tele5, "Viaje emocional en un corto experimental", R.raw.video3),
            Video("corto4", "descripcion corto 4", R.mipmap.tele6, "Pequeños gestos que cambian todo", R.raw.video4),
            Video("corto5", "descripcion corto 5", R.mipmap.tele7, "Un retrato visual de la rutina diaria", R.raw.video5)
        ))
        val headerCortos = HeaderItem(2, titleCortos)
        categories.add(ListRow(headerCortos, videosCortos))

        // Categoría Fútbol
        val titleFutbol = "Fútbol"
        val videosFutbol = ArrayObjectAdapter(Card())
        videosFutbol.addAll(0, listOf(
            Video("futbol1", "golazo", R.mipmap.futbol, "Golazo desde media cancha que hizo historia", R.raw.video6),
            Video("futbol2", "ataque", R.mipmap.tele8, "Ataque sorpresa que rompe la defensa rival", R.raw.video7),
            Video("futbol3", "defensa", R.mipmap.tele9, "Defensa impecable salva el partido", R.raw.video8),
            Video("futbol4", "penal", R.mipmap.futbol, "Penal decisivo al último minuto", R.raw.video9),
            Video("futbol5", "celebracion", R.mipmap.futbol, "Celebración eufórica tras una gran victoria", R.raw.futbol)
        ))
        val headerFutbol = HeaderItem(3, titleFutbol)
        categories.add(ListRow(headerFutbol, videosFutbol))

        // Categoría Miguel
        val titleMiguel = "Miguel"
        val videosMiguel = ArrayObjectAdapter(Card())
        videosMiguel.addAll(0, listOf(
            Video("miguel1", "Miguel momento 1", R.mipmap.miguel, "Miguel recuerda su infancia en el pueblo", R.raw.hidalgo2),
            Video("miguel2", "Miguel momento 2", R.mipmap.pantalla, "Una charla íntima con Miguel", R.raw.hidalgo3),
            Video("miguel3", "Miguel momento 3", R.mipmap.pantalla2, "Miguel enfrenta un dilema importante", R.raw.hidalgo4),
            Video("miguel4", "Miguel momento 4", R.mipmap.pantalla1, "Un momento emocional de Miguel con su familia", R.raw.hidalgo5),
            Video("miguel5", "Miguel momento 5", R.mipmap.pantalla3, "Reflexiones de Miguel bajo la lluvia", R.raw.hidalgo6)
        ))
        categories.add(ListRow(HeaderItem(4, titleMiguel), videosMiguel))

        // Categoría Hidalgo
        val titleHidalgo = "Hidalgo"
        val videosHidalgo = ArrayObjectAdapter(Card())
        videosHidalgo.addAll(0, listOf(
            Video("hidalgo1", "Hidalgo historia 1", R.mipmap.pantalla4, "Hidalgo lidera el inicio de la independencia", R.raw.miguel7),
            Video("hidalgo2", "Hidalgo historia 2", R.mipmap.pantalla5, "Un discurso encendido que inspira a miles", R.raw.miguel8),
            Video("hidalgo3", "Hidalgo historia 3", R.mipmap.pantalla6, "La estrategia secreta de Hidalgo", R.raw.miguel9),
            Video("hidalgo4", "Hidalgo historia 4", R.mipmap.pantalla7, "Traición y lucha en tiempos difíciles", R.raw.rar),
            Video("hidalgo5", "Hidalgo historia 5", R.mipmap.pantalla8, "El legado eterno de un héroe", R.raw.lol)
        ))
        categories.add(ListRow(HeaderItem(5, titleHidalgo), videosHidalgo))

        adapter = categories

        onItemViewClickedListener = OnItemViewClickedListener { _, video, _, _ ->
            val intent = Intent(requireContext(), PlayActivity::class.java).apply {
                putExtra(PlayActivity.MOVIE_EXTRA, video as Video)
            }
            startActivity(intent)
        }
    }
}
