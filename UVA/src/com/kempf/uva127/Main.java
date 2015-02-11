package com.kempf.uva127;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		Deck deck = new Deck();
		Accordian accordian = new Accordian();
		ByteReader reader = new ByteReader();

		while ( ( input = Main.readln( 512 ) ) != null ) {
			if ( input.startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				deck.addCard( CardFactory.getCard( data.nextToken() ) );
			}

			if ( deck.fullDeck() ) {
//				play( accordian, deck );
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

	private static class Accordian {
		private Stack<Stack<Card>> stackPool = new Stack<Stack<Card>>();
		private List<Stack<Card>> stacks = new LinkedList<Stack<Card>>();

		public Accordian() {
			for ( int i = 0; i < 52; ++i ) {
				stackPool.push( new Stack<Card>() );
			}
		}

		public void reset() {
			for ( int i = 0; i < stacks.size(); ++i ) {
				Stack<Card> current = stacks.get( i );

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

			boolean tryPlay = true;
			while ( tryPlay ) {
				tryPlay = attemptPlay( stacks.size() - 1 );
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

		private boolean attemptPlay( int startIdx ) {
			for ( int rightIdx = 1; rightIdx < stacks.size(); ++rightIdx ) {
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
			if ( right == null ) {
				System.out.print( "debug" );
			}
			Card left = getTopCardFromRight( placesLeft, rightIdx );

			if ( left != null ) {
				if ( cardsMatch( left, right ) ) {
					int leftIdx = rightIdx - placesLeft;
					Stack<Card> stack = stacks.get( rightIdx );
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
			Stack<Card> stack = stackPool.pop();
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

	static String readln( int max ) throws IOException {
		return br.readLine();
	}

//		static String readln( int maxLg ) {
//			byte lin[] = new byte[ maxLg ];
//			int lg = 0, car = -1;
//	
//			try {
//				while ( lg < maxLg ) {
//					car = System.in.read();
//					if ( ( car < 0 ) || ( car == '\n' ) )
//						break;
//					lin[lg++] += car;
//				}
//			} catch ( IOException e ) {
//				return ( null );
//			}
//	
//			if ( ( car < 0 ) && ( lg == 0 ) )
//				return ( null );
//			return ( new String( lin, 0, lg ) );
//		}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

	private static class ByteReader {
		private static final int DEFAULT_SIZE = 65536;

		private ReadableByteChannel in;
		private ByteBuffer buffer;
		private byte[] bytes;

		public ByteReader() {
			this( DEFAULT_SIZE );
		}

		public ByteReader( int size ) {
			in = Channels.newChannel( System.in );
			buffer = ByteBuffer.allocateDirect( DEFAULT_SIZE );
			buffer.flip();
			bytes = new byte[ DEFAULT_SIZE ];
		}

		private int fillBuffer() throws IOException {
			buffer.clear();
			int bytesRead = in.read( buffer );
			buffer.flip();
			return bytesRead;
		}

		public String readLine() throws IOException {
			int idx = 0;

			if ( !buffer.hasRemaining() ) {
				int read = fillBuffer();

				if ( read == -1 ) {
					return null;
				}
			}

			while ( buffer.hasRemaining() ) {
				byte next = buffer.get();

				if ( next != 10 && next != 13 ) {
					bytes[idx++] = next;
				}

				if ( next == 13 ) {
					return new String( bytes, 0, idx );
				}

				if ( !buffer.hasRemaining() ) {
					int read = fillBuffer();

					if ( read == -1 ) {
						return null;
					}
				}
			}

			return "";
		}

	}

}
