package com.example.dogdex.data.repository

import com.example.dogdex.data.RetrofitClient
import com.example.dogdex.domain.model.DogDetail
import com.example.dogdex.domain.model.DogItem
import com.example.dogdex.domain.model.DogStat
import kotlin.random.Random

class DogRepository {
    private val api = RetrofitClient.api

    private val groupTranslations = mapOf(
        "Toy" to "Miniatura",
        "Hound" to "Sabueso",
        "Terrier" to "Terrier",
        "Sporting" to "Deportivo",
        "Non-Sporting" to "No deportivo",
        "Working" to "Trabajo",
        "Herding" to "Pastoreo",
        "Guardian" to "Guardián"
    )

    private val temperamentTranslations = mapOf(
        "Stubborn" to "Terco",
        "Curious" to "Curioso",
        "Playful" to "Juguetón",
        "Adventurous" to "Aventurero",
        "Active" to "Activo",
        "Loving" to "Cariñoso",
        "Intelligent" to "Inteligente",
        "Affectionate" to "Afectuoso",
        "Devoted" to "Devoto",
        "Loyal" to "Leal",
        "Dignified" to "Digno",
        "Independent" to "Independiente",
        "Happy" to "Feliz",
        "Confident" to "Seguro",
        "Brave" to "Valiente",
        "Friendly" to "Amistoso",
        "Gentle" to "Amable",
        "Alert" to "Alerta",
        "Patient" to "Paciente",
        "Protective" to "Protector",
        "Courageous" to "Valiente",
        "Bold" to "Audaz",
        "Calm" to "Calmado",
        "Strong" to "Fuerte",
        "Reliable" to "Confiable",
        "Fearless" to "Sin miedo",
        "Lively" to "Vivaz",
        "Self-assured" to "Seguro de sí mismo",
        "Watchful" to "Vigilante",
        "Quick" to "Rápido",
        "Eager" to "Ansioso",
        "Tenacious" to "Tenaz",
        "Attentive" to "Atento",
        "Steady" to "Estable",
        "Docile" to "Dócil",
        "Responsive" to "Receptivo",
        "Trusting" to "Confiado",
        "Cheerful" to "Alegre",
        "Spirited" to "Enérgico",
        "Mischievous" to "Travieso",
        "Vigilant" to "Vigilante",
        "Composed" to "Sereno",
        "Feisty" to "Luchador",
        "Sensitive" to "Sensible"
    )

    private fun translateTemperament(temperament: String?): String {
        if (temperament == null) return "Desconocido"
        return temperament.split(", ")
            .map { it.trim() }
            .map { it.replaceFirstChar { char -> char.uppercase() } }
            .map { temperamentTranslations[it] ?: it }
            .joinToString(", ")
    }

    private fun translateMetric(metric: String?): String {
        if (metric == null) return "N/A"
        return metric
            .replace("Male", "Macho")
            .replace("Female", "Hembra")
    }

    suspend fun getDogList(page: Int, limit: Int = 20): List<DogItem> {
        return api.getDogs(limit = limit, page = page).map { dto ->
            DogItem(
                id = dto.id,
                name = dto.name,
                imageUrl = dto.image?.url,
                breedGroup = groupTranslations[dto.breedGroup] ?: dto.breedGroup,
                temperament = translateTemperament(dto.temperament)
            )
        }
    }

    suspend fun getDogDetail(id: Int): DogDetail {
        val dogs = api.getDogs(limit = 200)
        val dto = dogs.find { it.id == id } ?: throw Exception("Perro no encontrado")

        val stats = listOf(
            DogStat("Energía", Random.nextInt(40, 100)),
            DogStat("Salud", Random.nextInt(50, 100)),
            DogStat("Agilidad", Random.nextInt(30, 100)),
            DogStat("Fuerza", Random.nextInt(40, 100)),
            DogStat("Social", Random.nextInt(60, 100))
        )

        return DogDetail(
            id = dto.id,
            name = dto.name,
            temperament = translateTemperament(dto.temperament),
            origin = dto.origin ?: "Desconocido",
            lifeSpan = dto.lifeSpan?.replace("years", "años") ?: "N/A",
            weight = translateMetric(dto.weight.metric),
            height = translateMetric(dto.height.metric),
            imageUrl = dto.image?.url,
            breedGroup = groupTranslations[dto.breedGroup] ?: dto.breedGroup,
            stats = stats
        )
    }
}
