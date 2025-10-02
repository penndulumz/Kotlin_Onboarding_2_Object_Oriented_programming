package jetbrains.kotlin.course.codenames.card

import org.springframework.stereotype.Service
import jetbrains.kotlin.course.codenames.utils.words
import jetbrains.kotlin.course.codenames.utils.Utils.TOTAL_NUMBER

@Service
class CardService {
    fun generateWordsCards(): List<Card> {
        if(words.size < TOTAL_NUMBER) error("words list is not long enough")
        val shuffledWords = words.shuffled()
        words = shuffledWords.drop(TOTAL_NUMBER)
        return shuffledWords.take(TOTAL_NUMBER).map {Card(WordCardData(it), CardState.Front)}
    }
}
