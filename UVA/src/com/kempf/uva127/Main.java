package com.kempf.uva127;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		Deck deck = new Deck();
		Accordian accordian = new Accordian();

		while ( ( input = Main.readln() ) != null ) {
			if ( input.startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				deck.addCard( CardFactory.getCard( data.nextToken() ) );
			}

			if ( deck.fullDeck() ) {
				play( accordian, deck );
				accordian.reset();
				deck.reset();
			}
		}
	}

	private void play( Accordian accordian, Deck deck ) {
		for ( int i = 0; i < deck.numCards(); ++i ) {
			Card next = deck.cards.get( i );
			accordian.play( next );
		}

		if ( accordian.stacks.size() == 1 ) {
			System.out.print( "1 pile remaining: 52" );
		} else {
			System.out.print( accordian.stacks.size() + " piles remaining: " );

			for ( int i = 0; i < accordian.stacks.size(); ++i ) {
				System.out.print( accordian.stacks.get( i ).size() );

				if ( i < accordian.stacks.size() - 1 ) {
					System.out.print( " " );
				}
			}
		}

		System.out.println();
	}

	private static class TurboStack<T> {
		private T[] backingArray;
		private int nextInsert;

		public TurboStack( T[] backingArray ) {
			this.backingArray = backingArray;
		}

		public void push( T object ) {
			backingArray[nextInsert++] = object;
		}

		public T peek() {
			return backingArray[nextInsert - 1];
		}

		public T pop() {
			return backingArray[--nextInsert];
		}

		public boolean isEmpty() {
			return nextInsert == 0;
		}

		public int size() {
			return nextInsert;
		}

		public void clear() {
			nextInsert = 0;
		}

		public void addAll( Collection<T> all ) {
			for ( T object : all ) {
				push( object );
			}
		}
	}

	@SuppressWarnings("unchecked")
	private static class Accordian {
		private static final int NO_PLAY = -1;

		private TurboStack<TurboStack<Card>> stackPool = new TurboStack<TurboStack<Card>>( new TurboStack[ 52 ] );
		private List<TurboStack<Card>> stacks = new LinkedList<TurboStack<Card>>();

		public Accordian() {
			for ( int i = 0; i < 52; ++i ) {
				stackPool.push( new TurboStack<Card>( new Card[ 52 ] ) );
			}
		}

		public void reset() {
			for ( int i = 0; i < stacks.size(); ++i ) {
				TurboStack<Card> current = stacks.get( i );

				if ( !current.isEmpty() ) {
					current.clear();
				} else {
					break;
				}
			}

			stackPool.addAll( stacks );
			stacks.clear();
		}

		public void play( Card card ) {
			addCardToStack( card );
			//			debug( "before" );

			PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>();
			minHeap.addAll( playBack( stacks.size() - 1 ) );

			while ( !minHeap.isEmpty() ) {
				int nextPlayStart = minHeap.remove();

				if ( nextPlayStart > stacks.size() - 1 ) {
					nextPlayStart = 0;
				}

				int nextPlay = playForward( nextPlayStart );
				if ( nextPlay != NO_PLAY ) {
					minHeap.add( nextPlay );
				}

				if ( !minHeap.isEmpty() ) {
					int nextBackPlayStart = minHeap.remove();
					if ( nextBackPlayStart > stacks.size() - 1 ) {
						nextBackPlayStart = stacks.size() - 1;
					}

					minHeap.addAll( playBack( nextBackPlayStart ) );
				}
			}
			//			debug( "after" );
		}

		private void debug( String method ) {
			System.out.print( String.format( "%-10s", method ) );

			for ( int i = 0; i < stacks.size(); ++i ) {
				System.out.print( String.format( "%-3s", stacks.get( i ).peek().card ) );
			}

			System.out.println();
		}

		private int playForward( int startIdx ) {
			for ( int playIdx = startIdx; playIdx < stacks.size(); ++playIdx ) {
				int nextPlay = attemptPlay( playIdx );

				if ( nextPlay != NO_PLAY ) {
					return nextPlay;
				}
			}

			return NO_PLAY;
		}

		private Set<Integer> playBack( int startIdx ) {
			int nextPlay = startIdx;
			Set<Integer> plays = new HashSet<Integer>();

			while ( nextPlay != NO_PLAY ) {
				nextPlay = attemptPlay( nextPlay );

				if ( nextPlay != NO_PLAY ) {
					plays.add( nextPlay );
				}
			}

			return plays;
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

		private int attemptPlay( int startIdx ) {
			return playFromIndex( startIdx );
		}

		private int playFromIndex( int index ) {
			if ( checkForPlay( index, 3 ) ) {
				return index - 3;
			}

			if ( checkForPlay( index, 1 ) ) {
				return index - 1;
			}

			return -1;
		}

		private boolean checkForPlay( int rightIdx, int placesLeft ) {
			Card right = stacks.get( rightIdx ).peek();
			Card left = getTopCardFromRight( placesLeft, rightIdx );

			if ( left != null ) {
				if ( cardsMatch( left, right ) ) {
					int leftIdx = rightIdx - placesLeft;
					TurboStack<Card> stack = stacks.get( rightIdx );
					stack.pop();

					if ( stack.isEmpty() ) {
						stacks.remove( stack );
						stackPool.push( stack );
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

		private void addCardToStack( Card card ) {
			TurboStack<Card> stack = stackPool.pop();
			stack.push( card );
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

		public void reset() {
			cards.clear();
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
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
