package com.kempf.uva178;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		Deck deck = new Deck();
		int deckNum = 1;

		while ( ( input = Main.readln() ) != null ) {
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
				playPatience( deck, deckNum );
				deck.clear();
				++deckNum;
			}
		}
	}

	private void playPatience( Deck deck, int deckNum ) {
		int stackIdx = 0;
		Card[] stacks = new Card[ 16 ];
		int[] cardPiles = new int[ 16 ];
		CoverIndices indices = CoverIndices.NO_COVER;
		boolean haveStacksToUse = true;

		while ( deck.canDeal() && haveStacksToUse ) {
			while ( indices != CoverIndices.NO_COVER && deck.canDeal() ) {
				cover( deck, stacks, indices, cardPiles );
				indices = getCoverIndices( stacks, stackIdx );
			}

			if ( deck.canDeal() ) {
				if ( stackIdx == stacks.length ) {
					System.out.println( String.format( "%3d: Overflowed on card no%3d", deckNum, deck.getNumberOfCardsPlayed() + 1 ) );
					haveStacksToUse = false;
				} else {
					stacks[stackIdx] = deck.deal();
					++cardPiles[stackIdx];
					++stackIdx;
					indices = getCoverIndices( stacks, stackIdx );
				}
			}
		}

		if ( haveStacksToUse ) {
			printResults( cardPiles, deckNum );
		}
	}

	private void printResults( int[] cardPiles, int deckNum ) {
		System.out.print( String.format( "%3d:", deckNum ) );

		for ( int i = 0; i < cardPiles.length; ++i ) {
			if ( cardPiles[i] == 0 ) {
				break;
			}

			System.out.print( String.format( "%3d", cardPiles[i] ) );
		}

		System.out.println();
	}

	private CoverIndices getCoverIndices( Card[] stacks, int stackIdx ) {
		CoverIndices tripleCover = checkTriple( stacks, stackIdx );
		CoverIndices doubleCover = checkDouble( stacks, stackIdx );

		if ( tripleCover != CoverIndices.NO_COVER && doubleCover == CoverIndices.NO_COVER ) {
			return tripleCover;
		}

		if ( doubleCover != CoverIndices.NO_COVER && tripleCover == CoverIndices.NO_COVER ) {
			return doubleCover;
		}

		int doubleCoverFirst = doubleCover.getCoverIndices().get( 0 );
		int tripleCoverFirst = tripleCover.getCoverIndices().get( 0 );

		return doubleCoverFirst < tripleCoverFirst ? doubleCover : tripleCover;
	}

	private CoverIndices checkDouble( Card[] stacks, int stackIdx ) {
		for ( int i = 0; i < stackIdx; ++i ) {
			for ( int j = i + 1; j < stackIdx; ++j ) {
				if ( stacks[i].rank.getValue() + stacks[j].rank.getValue() == 11 ) {
					return new CoverIndices( i, j );
				}
			}
		}

		return CoverIndices.NO_COVER;
	}

	private CoverIndices checkTriple( Card[] stacks, int stackIdx ) {
		int jackIdx = -1;
		int queenIdx = -1;
		int kingIdx = -1;

		for ( int i = 0; i < stackIdx; ++i ) {
			switch ( stacks[i].rank ) {
				case Jack :
					if ( jackIdx == -1 ) {
						jackIdx = i;
					}
					break;
				case Queen :
					if ( queenIdx == -1 ) {
						queenIdx = i;
					}
					break;
				case King :
					if ( kingIdx == -1 ) {
						kingIdx = i;
					}
					break;
				default:
			}
		}

		return buildTriple( jackIdx, queenIdx, kingIdx );
	}

	private CoverIndices buildTriple( int jackIdx, int queenIdx, int kingIdx ) {
		if ( jackIdx != -1 && queenIdx != -1 && kingIdx != -1 ) {
			Set<Integer> triple = new HashSet<Integer>();

			triple.add( jackIdx );
			triple.add( queenIdx );
			triple.add( kingIdx );

			return new CoverIndices( triple );
		}

		return CoverIndices.NO_COVER;
	}

	private void cover( Deck deck, Card[] stacks, CoverIndices indices, int[] cardPiles ) {
		List<Integer> coverIndices = indices.getCoverIndices();

		for ( int coverIdx = 0; coverIdx < coverIndices.size() && deck.canDeal(); ++coverIdx ) {
			stacks[coverIndices.get( coverIdx )] = deck.deal();
			++cardPiles[coverIndices.get( coverIdx )];
		}
	}

	private static class CoverIndices {
		public static final CoverIndices NO_COVER = new CoverIndices( -1, -1 );

		private List<Integer> coverIndices = new ArrayList<Integer>();

		public CoverIndices( int left, int right ) {
			coverIndices.add( left );
			coverIndices.add( right );
		}

		public CoverIndices( Set<Integer> triple ) {
			coverIndices.addAll( triple );
			Collections.sort( coverIndices );
		}

		public List<Integer> getCoverIndices() {
			return coverIndices;
		}
	}

	private static class Deck {
		private static final int DEFAULT_DECK_SIZE = 52;

		private List<Card> cards = new ArrayList<Card>();
		private int deckSize;
		private int idx;

		public Deck() {
			this( DEFAULT_DECK_SIZE );
		}

		public Deck( int deckSize ) {
			this.deckSize = deckSize;
		}

		public void clear() {
			cards.clear();
			idx = 0;
		}

		public int getNumberOfCardsPlayed() {
			return idx;
		}

		public boolean canDeal() {
			return idx < cards.size();
		}

		public Card deal() {
			return cards.get( idx++ );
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
				1 );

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
