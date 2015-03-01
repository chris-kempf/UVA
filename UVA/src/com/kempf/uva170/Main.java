package com.kempf.uva170;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		Deck deck = new Deck();

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			input = input.trim();

			if ( input.startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );
			while ( data.hasMoreTokens() ) {
				String cardToken = data.nextToken();
				deck.addCard( CardFactory.getCard( cardToken ) );
			}

			if ( deck.fullDeck() ) {
				playPatience( deck );
				deck.clear();
			}
		}
	}

	private void playPatience( Deck deck ) {
		System.out.println( new Patience( deck ).play() );
	}

	private static class Patience {
		private Stack<Card> kingStack;
		private Stack<Card>[] piles;
		private Stack<Card> currentStack;

		public Patience( Deck deck ) {
			Collections.reverse( deck.cards );
			init( deck );
		}

		public String play() {
			boolean playing = true;
			int rounds = 0;
			Card play = null;

			while ( playing ) {
				if ( currentStack.isEmpty() ) {
					playing = false;
				} else {
					play = currentStack.pop();
					currentStack = getPlaceStack( play );
					++rounds;
				}
			}

			String roundString = rounds < 10 ? "0" + rounds : String.valueOf( rounds );
			return roundString + "," + play.card;
		}

		private Stack<Card> getPlaceStack( Card card ) {
			switch ( card.rank ) {
				case Two :
					return piles[2];
				case Three :
					return piles[3];
				case Four :
					return piles[4];
				case Five :
					return piles[5];
				case Six :
					return piles[6];
				case Seven :
					return piles[7];
				case Eight :
					return piles[8];
				case Nine :
					return piles[9];
				case Ten :
					return piles[10];
				case Jack :
					return piles[11];
				case Queen :
					return piles[0];
				case King :
					return kingStack;
				default:
					return piles[1];
			}
		}

		@SuppressWarnings("unchecked")
		private void init( Deck deck ) {
			kingStack = new Stack<Card>();
			piles = (Stack<Card>[]) new Stack[ 12 ];

			for ( int i = 0; i < 12; ++i ) {
				piles[i] = new Stack<Card>();
			}

			int idx = 1;
			for ( Card card : deck.cards ) {
				int clockSpot = idx % 13;

				if ( clockSpot == 0 ) {
					kingStack.push( card );
				} else if ( clockSpot == 12 ) {
					piles[0].push( card );
				} else {
					piles[clockSpot].push( card );
				}

				++idx;
			}

			currentStack = kingStack;
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static class Deck {
		private static final int DEFAULT_DECK_SIZE = 52;

		private List<Card> cards = new ArrayList<Card>();
		private int deckSize;

		public Deck() {
			this( DEFAULT_DECK_SIZE );
		}

		public Deck( int deckSize ) {
			this.deckSize = deckSize;
		}

		public void clear() {
			cards.clear();
		}

		public void addCard( Card card ) {
			cards.add( card );
		}

		public boolean fullDeck() {
			return cards.size() == deckSize;
		}

	}

	private static class CardFactory {
		private static Map<String, Card> cardMap = new HashMap<String, Card>();

		static {
			String deckIds = "AC 2C 3C 4C 5C 6C 7C 8C 9C TC JC QC KC AD 2D 3D 4D 5D 6D 7D 8D TD 9D JD QD KD"
					+ " AH 2H 3H 4H 5H 6H 7H 8H 9H KH 6S QH TH AS 2S 3S 4S 5S JH 7S 8S 9S TS JS QS KS";
			StringTokenizer tokenizer = new StringTokenizer( deckIds );

			while ( tokenizer.hasMoreTokens() ) {
				String cardIdentifier = tokenizer.nextToken();
				cardMap.put( cardIdentifier, new Card( cardIdentifier ) );
			}
		}

		public static Card getCard( String cardIdentifier ) {
			return cardMap.get( cardIdentifier );
		}
	}

	private static class Card {
		private Suit suit;
		private Rank rank;
		private String card;

		public Card( String card ) {
			this.card = card;
			rank = Rank.fromChar( card.charAt( 0 ) );
			suit = Suit.fromChar( card.charAt( 1 ) );
		}

		public boolean isFaceCard() {
			return rank == Rank.Jack || rank == Rank.Queen || rank == Rank.King || rank == Rank.Ace;
		}

		public static int getNumberCoverCards( Card top ) {
			switch ( top.rank ) {
				case Jack :
					return 1;
				case Queen :
					return 2;
				case King :
					return 3;
				default:
					return 4;
			}
		}

		public String getCard() {
			return card;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( rank == null ) ? 0 : rank.hashCode() );
			result = prime * result + ( ( suit == null ) ? 0 : suit.hashCode() );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Card other = (Card) obj;
			if ( rank != other.rank )
				return false;
			if ( suit != other.suit )
				return false;
			return true;
		}

	}

	private static enum Suit {
		Clubs, Diamonds, Hearts, Spades;

		public static Suit fromChar( char suite ) {
			switch ( suite ) {
				case 'C' :
					return Clubs;
				case 'D' :
					return Diamonds;
				case 'H' :
					return Hearts;
				default:
					return Spades;
			}
		}

	}

	private static enum Rank {
		Two( 2 ), Three( 3 ), Four( 4 ), Five( 5 ), Six( 6 ), Seven( 7 ), Eight( 8 ), Nine( 9 ), Ten( 10 ), Jack( 11 ), Queen( 12 ), King( 13 ), Ace(
				14 );

		private int value;

		public static Rank fromChar( char rank ) {
			switch ( rank ) {
				case '2' :
					return Two;
				case '3' :
					return Three;
				case '4' :
					return Four;
				case '5' :
					return Five;
				case '6' :
					return Six;
				case '7' :
					return Seven;
				case '8' :
					return Eight;
				case '9' :
					return Nine;
				case 'T' :
					return Ten;
				case 'J' :
					return Jack;
				case 'Q' :
					return Queen;
				case 'K' :
					return King;
				default:
					return Ace;
			}
		}

		public int getValue() {
			return value;
		}

		private Rank( int value ) {
			this.value = value;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
