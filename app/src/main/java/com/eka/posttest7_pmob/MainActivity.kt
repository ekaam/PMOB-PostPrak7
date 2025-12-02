package com.eka.posttest7_pmob

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.eka.posttest7_pmob.Book
import com.eka.posttest7_pmob.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerBooks)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val books = listOf(
            Book(
                "Harry Potter and the Sorcerer's Stone",
                "Jun 26, 1997",
                "orphaned boy named Harry Potter discovers on his eleventh birthday that he is a wizard. He is whisked away from his neglectful aunt and uncle to attend Hogwarts School of Witchcraft and Wizardry, where he makes friends, learns about his past—including how he survived an attack by the dark wizard Voldemort—and uncovers a plot to steal the magical Sorcerer's Stone. The story introduces the magical world, the school, and key characters like Ron Weasley, Hermione Granger, and professors like Dumbledore and Snape, all while setting the stage for Harry's ongoing conflict with Voldemort. ",
                R.drawable.hp1
            ),
            Book(
                "Harry Potter and the Chamber of Secrets",
                "Jul 2, 1998",
                "Harry's second year at Hogwarts is disrupted by a mysterious Chamber of Secrets being opened, leading to students being petrified. While investigating, Harry, Ron, and Hermione uncover dark secrets from Hogwarts' past and a powerful force threatening the school, which may be linked to Harry himself as he is discovered to speak Parseltongue, the language of snakes. The plot builds suspense as the trio tries to find the source of the attacks and stop the heir of Slytherin before more students are harmed. ",
                R.drawable.hp2
            ),
            Book(
                "Harry Potter and the Prisoner of Azkaban",
                "Jul 8, 1999",
                "the third book in the series, following Harry's third year at Hogwarts where he learns about Sirius Black, an escaped prisoner believed to be a threat. However, the story reveals Sirius is Harry's godfather, wrongly accused, and was actually protecting Harry. The plot involves the introduction of Dementors, the introduction of the Marauder's Map, and the discovery that Sirius is innocent and a friend to Harry's parents, while his rat, Scabbers, is the traitor Peter Pettigrew in disguise. ",
                R.drawable.hp3
            ),
            Book(
                "Harry Potter and the order of the phoenix",
                "Juni 21, 2003",
                "Harry and the wizarding world face denial about Lord Voldemort's return. The Ministry of Magic appoints the authoritarian Dolores Umbridge to control Hogwarts, while Harry and his friends form a secret group called Dumbledore's Army to teach themselves proper defense. The story follows Harry's struggles with this oppressive environment, the stress of his O.W.L. exams, and his growing connection to Voldemort. ",
                R.drawable.hp4
            ),
            Book(
                "Harry Potter and the half-blood prince",
                "July 16, 2005",
                "the sixth book in the series, following Harry's sixth year at Hogwarts as the war against Voldemort intensifies. While the wizarding world faces increasing danger, Harry receives help in Potions from the mysterious Half-Blood Prince and learns about Lord Voldemort's past in order to find his vulnerability. ",
                R.drawable.hp5
            ),
            Book(
                "Harry Potter and the deathly hallows",
                "July 14, 2007",
                "the seventh and final book in the series, following Harry, Ron, and Hermione as they hunt and destroy Lord Voldemort's Horcruxes to make him mortal. The trio must also uncover the mystery of the legendary Deathly Hallows while on the run from Voldemort's forces. The story culminates in the Battle of Hogwarts, where they confront Voldemort and the forces of good and evil face off for the fate of the wizarding world. ",
                R.drawable.hp6
            )
        )

        recyclerView.adapter = BookAdapter(books)
    }
}
