package com.siridhanyahub.data.repository

import com.siridhanyahub.domain.model.Millet
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MilletRepository @Inject constructor() {
    fun getAllMillets(): List<Millet> {
        return listOf(
            Millet("ragi", "Ragi", "Eleusine coracana", "High in calcium and fiber.", "", listOf("Bone Health", "Diabetes Control")),
            Millet("navane", "Navane", "Setaria italica", "Foxtail millet is a great source of iron.", "", listOf("Immunity", "Heart Health")),
            Millet("sajje", "Sajje", "Pennisetum glaucum", "Pearl millet is high in protein.", "", listOf("Digestion", "Energy")),
            Millet("baragu", "Baragu", "Panicum miliaceum", "Proso millet is easy to digest.", "", listOf("Nervous System", "Low GI")),
            Millet("korale", "Korale", "Brachiaria ramosa", "Browntop millet is excellent for detox.", "", listOf("Body Detox", "BP Regulation")),
            Millet("barnyard", "Barnyard Millet", "Echinochloa esculenta", "Rich in fiber and low in calories.", "", listOf("Weight Loss", "Anti-oxidant")),
            Millet("kodo", "Kodo Millet", "Paspalum scrobiculatum", "High antioxidant activity.", "", listOf("Anti-inflammatory", "Wound Healing")),
            Millet("little", "Little Millet", "Panicum sumatrense", "Packed with zinc and magnesium.", "", listOf("Reproductive Health", "Migraine relief"))
        )
    }
}
