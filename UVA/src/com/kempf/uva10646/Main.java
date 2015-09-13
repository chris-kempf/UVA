package com.kempf.uva10646;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() {
		InputReader reader = new InputReader( System.in );
		Deck deck = new Deck();
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			loadDeck( deck, reader );

			deck.setTopCard( 26 );
			int y = 0;
			int burned = 0;
			for ( int j = 0; j < 3; ++j ) {
				Card top = deck.top();
				int x = top.value();

				++burned;
				if ( top.value() == 2 || top.value() == 9 ) {
					x = 10;
				}

				y += x;
				burned += 10 - x;
				deck.burn( 10 - x );
			}

			buffer.append( "Case " ).append( i ).append( ": " ).append( deck.cards[y + burned - 1].card ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void loadDeck( Deck deck, InputReader reader ) {
		deck.clear();

		for ( int i = 0; i < deck.deckSize; ++i ) {
			deck.addCard( CardFactory.getCard( reader.next() ) );
		}
	}

	private static class Deck {
		private static final int DEFAULT_DECK_SIZE = 52;

		private Card[] cards;
		private int deckSize;
		private int idx;

		public Deck() {
			this( DEFAULT_DECK_SIZE );
		}

		public Deck( int deckSize ) {
			this.deckSize = deckSize;
			cards = new Card[ deckSize ];
		}

		public Card top() {
			return cards[--idx];
		}

		public void burn( int cards ) {
			idx -= cards;
		}

		public void clear() {
			idx = 0;
		}

		public void setTopCard( int idx ) {
			this.idx = idx;
		}

		public void addCard( Card card ) {
			cards[idx++] = card;
		}

		public boolean empty() {
			return idx == 0;
		}

		public boolean fullDeck() {
			return idx == deckSize;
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

		public int value() {
			if ( isFaceCard() ) {
				return 10;
			}

			return rank.value;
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
		Clubs,
		Diamonds,
		Hearts,
		Spades;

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
		Two(
				2 ),
		Three(
				3 ),
		Four(
				4 ),
		Five(
				5 ),
		Six(
				6 ),
		Seven(
				7 ),
		Eight(
				8 ),
		Nine(
				9 ),
		Ten(
				10 ),
		Jack(
				11 ),
		Queen(
				12 ),
		King(
				13 ),
		Ace(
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

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
