package com.kempf.uva127;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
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
				play( deck );
				deck = new Deck();
			}
		}
	}

	private void play( Deck deck ) {
		Accordian accordian = new Accordian();

		for ( int i = 0; i < deck.numCards(); ++i ) {
			Card next = deck.cards.get( i );
			accordian.play( next );
//			System.out.println( accordian );
		}

		System.out.println( "piles = " + accordian.stacks.size() );
		for ( int i = 0; i < accordian.stacks.size(); ++i ) {
			System.out.print( accordian.stacks.get( i ).size() + " " );
		}

		System.out.println();
	}

	private static class Accordian {
		private List<Stack<Card>> stacks = new LinkedList<Stack<Card>>();

		public void play( Card card ) {
			addStackForCard( card );
//			System.out.println( "before play" );
//			System.out.println( this );

			boolean tryPlay = true;
			while ( tryPlay ) {
				tryPlay = attemptPlay();
			}
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 256 );

			for ( int i = 0; i < stacks.size(); ++i ) {
				buffer.append( String.format( "%3s", stacks.get( i ).peek().card ) );
			}

			buffer.append( "\n" );
			for ( int i = 0; i < stacks.size(); ++i ) {
				buffer.append( String.format( "%4d", stacks.get( i ).size() ) );
			}

			buffer.append( "\n" );
			return buffer.toString();
		}

		private boolean attemptPlay() {
			for ( int rightIdx = stacks.size() - 1; rightIdx > 0; --rightIdx ) {
				if ( playFromIndex( rightIdx ) ) {
					return true;
				}
			}

			return false;
		}

		private boolean playFromIndex( int index ) {
			if ( checkForPlay( index, 3 ) ) {
				return true;
			}

			return checkForPlay( index, 1 );
		}

		private boolean checkForPlay( int rightIdx, int placesLeft ) {
			Card right = stacks.get( rightIdx ).peek();
			Card left = getTopCardFromRight( placesLeft, rightIdx );

			if ( left != null ) {
				if ( cardsMatch( left, right ) ) {
					int leftIdx = rightIdx - placesLeft;
					Stack<Card> stack = stacks.get( rightIdx );
					stack.pop();

					if ( stack.isEmpty() ) {
						stacks.remove( stack );
					}

					stacks.get( leftIdx ).push( right );
					return true;
				}
			}

			return false;
		}

		public boolean cardsMatch( Card one, Card two ) {
			return one.rank == two.rank || one.suit == two.suit;
		}

		private void addStackForCard( Card card ) {
			Stack<Card> stack = new Stack<Card>();
			stack.add( card );
			stacks.add( stack );
		}

		private Card getTopCardFromRight( int placesLeft, int startIdx ) {
			int leftIdx = startIdx - placesLeft;

			if ( leftIdx >= 0 ) {
				return stacks.get( leftIdx ).peek();
			}

			return null;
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
