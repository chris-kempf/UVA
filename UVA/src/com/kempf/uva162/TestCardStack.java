package com.kempf.uva162;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

/**
 * @author anacharsis 
 * born on - Feb 27, 2015
 */

public class TestCardStack {

	private void testStack() {
		Stack<Card> hand = new Stack<Card>();

		hand.add( CardFactory.getCard( "QC" ) );
		hand.add( CardFactory.getCard( "AH" ) );
		hand.add( CardFactory.getCard( "KD" ) );
		printStack( hand );

		Stack<Card> round = new Stack<Card>();
		round.add( CardFactory.getCard( "2C" ) );
		round.add( CardFactory.getCard( "3C" ) );
		round.add( CardFactory.getCard( "4C" ) );
		printStack( round );

		System.out.println();
		flipAndPutOnBottom( hand, round );
		printStack( hand );
	}

	private void flipAndPutOnBottom( Stack<Card> hand, Stack<Card> round ) {
		for ( Card rc : round ) {
			hand.add( 0, rc );
		}
	}

	private void printStack( Stack<Card> cards ) {
		for ( Card card : cards ) {
			System.out.println( card );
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

		@Override
		public String toString() {
			return "Card [suit=" + suit + ", rank=" + rank + ", card=" + card + "]";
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

	public static void main( String[] args ) {
		new TestCardStack().testStack();
	}

}
