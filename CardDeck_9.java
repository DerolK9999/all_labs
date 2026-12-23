import java.util.*;

record Card(String suit, String rank) {
    @Override
    public String toString() {
        return rank + " " + suit;
    }
}

class Deck {
    private final List<Card> cards = new ArrayList<>();
    private final Set<Card> cardsInDeck = new HashSet<>(); // Для быстрого контроля дублирования

    public Deck() {
        String[] suits = {"Пики", "Черви", "Бубны", "Трефы"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Валет", "Дама", "Король", "Туз"};

        for (String suit : suits) {
            for (String rank : ranks) {
                Card card = new Card(suit, rank);
                cards.add(card);
                cardsInDeck.add(card);
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    // Сдача одной карты в любую стороннюю коллекцию
    public boolean dealTo(Collection<Card> targetHand) {
        if (cards.isEmpty()) {
            return false;
        }
        Card topCard = cards.remove(cards.size() - 1);
        cardsInDeck.remove(topCard);
        targetHand.add(topCard);
        return true;
    }

    // Возврат карты в колоду с контролем дублирования
    public boolean returnCard(Card card) {
        if (card == null || cardsInDeck.contains(card)) {
            System.out.println("Отказ: карта [" + card + "] уже находится в колоде!");
            return false;
        }
        cards.add(card);
        cardsInDeck.add(card);
        System.out.println("Карта [" + card + "] успешно возвращена в колоду.");
        return true;
    }

    public int size() {
        return cards.size();
    }
}     

public class CardDeck_9 {
   public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();

        List<Card> playerHand = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            deck.dealTo(playerHand);
        }

        System.out.println("Карты на руках у игрока: " + playerHand);
        System.out.println("Осталось карт в колоде: " + deck.size());

        // Возвращаем первую карту обратно
        Card returned = playerHand.remove(0);
        deck.returnCard(returned);

        // Пробуем вернуть ту же карту повторно (проверка контроля дублей)
        deck.returnCard(returned);
        System.out.println("Карт в колоде после возврата: " + deck.size());
    }
}
