package com.kempf.algo.cards;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		Deck deck = new Deck();

		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );
			while ( data.hasMoreTokens() ) {
				deck.addCard( new Card( data.nextToken() ) );
			}

			if ( deck.fullDeck() ) {
				playBridge( deck );
			}

			deck = new Deck();
		}
	}

	private void playBridge( Deck deck ) {

	}

	private static class BridgeGame {
		private Suit trump;
		private Player[] players = new Player[ 5 ];

		public BridgeGame( Deck deck ) {
			init( deck );
		}

		public void play() {
			for ( int trick = 1; trick <= 10; ++trick ) {

			}
		}

		private void init( Deck deck ) {
			for ( int playerIdx = 0; playerIdx < players.length; ++playerIdx ) {
				players[playerIdx] = new Player( playerIdx );
			}

			for ( int cardIdx = 0; cardIdx < deck.numCards(); ++cardIdx ) {
				players[( cardIdx + 1 ) % 5].dealTo( deck.cards.get( cardIdx ) );
			}

			trump = getTrump( deck.cards.get( 50 ), deck.cards.get( 51 ) );
		}

		private Suit getTrump( Card one, Card two ) {
			if ( one.rank == two.rank ) {
				return higherSuit( one, two );
			}

			if ( one.rank.ordinal() > two.rank.ordinal() ) {
				return one.suit;
			}

			return two.suit;
		}

		private Suit higherSuit( Card one, Card two ) {
			if ( two.suit.ordinal() > one.suit.ordinal() ) {
				return two.suit;
			} else {
				return one.suit;
			}
		}
	}

	private static class Player {
		private Hand hand = new Hand();
		private int idx;
		private int score;

		public Player( int idx ) {
			this.idx = idx;
		}

		public void dealTo( Card card ) {
			hand.addCard( card );
		}

		public void addPoints( int points ) {
			score += points;
		}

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

		public void addCard( Card card ) {
			cards.add( card );
		}

		public boolean fullDeck() {
			return cards.size() == deckSize;
		}

		public int numCards() {
			return cards.size();
		}
	}

	private static class Hand {
		private List<Card> cards = new LinkedList<Card>();

		public Hand() {

		}

		public Hand( Hand other ) {
			for ( int i = 0; i < other.cards.size(); ++i ) {
				cards.add( other.cards.get( i ) );
			}
		}

		public List<Card> getCards() {
			return cards;
		}

		public Card getCard( int idx ) {
			return cards.get( idx );
		}

		public void addCard( Card card ) {
			cards.add( card );
		}

		public String toString() {
			StringBuilder buffer = new StringBuilder( 32 );

			for ( int i = 0; i < cards.size(); ++i ) {
				buffer.append( cards.get( i ).getCard() ).append( " " );
			}

			return buffer.toString();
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

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
