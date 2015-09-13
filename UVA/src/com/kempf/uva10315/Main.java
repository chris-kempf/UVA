package com.kempf.uva10315;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		InputReader reader = new InputReader( System.in );
		while ( ( input = reader.readln() ) != null ) {
			if ( "xyz".equals( input ) ) {
				break;
			}

			data = new StringTokenizer( input );

			Hand black = loadHand( data );
			Hand white = loadHand( data );

			checkWinner( black, white );
		}

		System.out.print( buffer );
	}

	private void checkWinner( Hand black, Hand white ) {
		HandType blackVal = HandType.classify( black );
		HandType whiteVal = HandType.classify( white );

		if ( blackVal.ordinal() == whiteVal.ordinal() ) {
			Winner winner = Winner.Tie;

			switch ( blackVal ) {
				case StraightFlush :
					if ( white.highCard().value > black.highCard().value ) {
						winner = Winner.White;
					} else if ( white.highCard().value < black.highCard().value ) {
						winner = Winner.Black;
					}
					break;
				case FourOfAKind :
					if ( white.getNTopRank( 4 ).value > black.getNTopRank( 4 ).value ) {
						winner = Winner.White;
					} else if ( white.getNTopRank( 4 ).value < black.getNTopRank( 4 ).value ) {
						winner = Winner.Black;
					}
					break;
				case ThreeOfAKind :
				case FullHouse :
					if ( white.getNTopRank( 3 ).value > black.getNTopRank( 3 ).value ) {
						winner = Winner.White;
					} else if ( white.getNTopRank( 3 ).value < black.getNTopRank( 3 ).value ) {
						winner = Winner.Black;
					}
					break;
				case Flush :
					winner = highCard( black, white );
					break;
				case Straight :
					winner = highCard( black, white );
					break;
				case TwoPairs :
					winner = twoPairs( black, white );
					break;
				case OnePair :
					winner = onePair( black, white );
					break;
				case HighestCard :
					winner = highCard( black, white );
			}

			buffer.append( winner.desc ).append( '\n' );
		} else if ( blackVal.ordinal() < whiteVal.ordinal() ) {
			buffer.append( "Black wins.\n" );
		} else {
			buffer.append( "White wins.\n" );
		}
	}

	private Winner onePair( Hand black, Hand white ) {
		if ( black.highPair().value != white.highPair().value ) {
			if ( black.highPair().value > white.highPair().value ) {
				return Winner.Black;
			} else {
				return Winner.White;
			}
		}

		for ( int i = black.countsByRank.length - 1; i >= 0; --i ) {
			if ( i != black.lowPair().ordinal() ) {
				if ( black.countsByRank[i] > white.countsByRank[i] ) {
					return Winner.Black;
				}

				if ( white.countsByRank[i] > black.countsByRank[i] ) {
					return Winner.White;
				}
			}
		}

		return Winner.Tie;
	}

	private Winner twoPairs( Hand black, Hand white ) {
		if ( black.highPair().value != white.highPair().value ) {
			if ( black.highPair().value > white.highPair().value ) {
				return Winner.Black;
			} else {
				return Winner.White;
			}
		}

		if ( black.lowPair().value != white.lowPair().value ) {
			if ( black.lowPair().value > white.lowPair().value ) {
				return Winner.Black;
			} else {
				return Winner.White;
			}
		}

		for ( int i = black.countsByRank.length - 1; i >= 0; --i ) {
			if ( i != black.lowPair().ordinal() && i != black.highPair().ordinal() ) {
				if ( black.countsByRank[i] > white.countsByRank[i] ) {
					return Winner.Black;
				}

				if ( white.countsByRank[i] > black.countsByRank[i] ) {
					return Winner.White;
				}
			}
		}

		return Winner.Tie;
	}

	private Hand loadHand( StringTokenizer data ) {
		Hand hand = new Hand();

		for ( int idx = 0; idx < 5; ++idx ) {
			hand.setCard( idx, new Card( data.nextToken() ) );
		}

		hand.count();
		return hand;
	}

	private Winner highCard( Hand black, Hand white ) {
		Rank[] w = white.getRanks();
		Rank[] b = black.getRanks();
		Arrays.sort( w );
		Arrays.sort( b );

		return highCard( b, w );
	}

	private Winner highCard( Rank[] b, Rank[] w ) {
		for ( int i = 4; i >= 0; --i ) {
			if ( w[i].value != b[i].value ) {
				if ( w[i].value > b[i].value ) {
					return Winner.White;
				} else {
					return Winner.Black;
				}
			}
		}

		return Winner.Tie;
	}

	private static enum Winner {
		White(
				"White wins." ),
		Black(
				"Black wins." ),
		Tie(
				"Tie." );
		private String desc;

		private Winner( String desc ) {
			this.desc = desc;
		}
	}

	private static class Hand {
		private Card[] cards = new Card[ 5 ];
		private int[] countsByRank = new int[ 13 ];

		public Rank[] getRanks() {
			Rank[] ranks = new Rank[ 5 ];

			for ( int i = 0; i < 5; ++i ) {
				ranks[i] = cards[i].rank;
			}

			return ranks;
		}

		public Rank highCard() {
			Rank high = cards[0].rank;

			for ( int i = 1; i < cards.length; ++i ) {
				if ( cards[i].rank.value > high.value ) {
					high = cards[i].rank;
				}
			}

			return high;
		}

		public Rank highPair() {
			for ( int i = countsByRank.length - 1; i >= 0; --i ) {
				if ( countsByRank[i] == 2 ) {
					return Rank.values()[i];
				}
			}

			return null;
		}

		public Rank lowPair() {
			for ( int i = 0; i < countsByRank.length; ++i ) {
				if ( countsByRank[i] == 2 ) {
					return Rank.values()[i];
				}
			}

			return null;
		}

		public Rank getNTopRank( int n ) {
			for ( int i = countsByRank.length - 1; i >= 0; --i ) {
				if ( countsByRank[i] == n ) {
					return Rank.values()[i];
				}
			}

			return null;
		}

		private void count() {
			for ( Card card : cards ) {
				++countsByRank[card.rank.ordinal()];
			}
		}

		public Card getCard( int idx ) {
			return cards[idx];
		}

		public void setCard( int idx, Card card ) {
			cards[idx] = card;
		}

		public String toString() {
			StringBuilder buffer = new StringBuilder( 32 );

			for ( int i = 0; i < cards.length; ++i ) {
				buffer.append( cards[i].getCard() ).append( " " );
			}

			return buffer.toString();
		}

		public void sort() {
			Arrays.sort( cards );
		}

	}

	private enum HandType {
		StraightFlush(
				"straight-flush",
				new StraightFlushClassifier() ),
		FourOfAKind(
				"four-of-a-kind",
				new FourOfAKindClassifier() ),
		FullHouse(
				"full-house",
				new FullHouseClassifier() ),
		Flush(
				"flush",
				new FlushClassifier() ),
		Straight(
				"straight",
				new StraightClassifier() ),
		ThreeOfAKind(
				"three-of-a-kind",
				new ThreeOfAKindClassifier() ),
		TwoPairs(
				"two-pairs",
				new TwoPairClassifier() ),
		OnePair(
				"one-pair",
				new OnePairClassifier() ),
		HighestCard(
				"highest-card",
				new HighestCardClassifier() );

		public static HandType classify( Hand hand ) {
			hand.sort();

			for ( HandType type : HandType.values() ) {
				if ( type.matchesHand( hand ) ) {
					return type;
				}
			}

			return HighestCard;
		}

		private String handDesc;
		private HandTypeClassifier classifier;

		public String getHandDesc() {
			return handDesc;
		}

		private boolean matchesHand( Hand hand ) {
			return classifier.isHandType( hand );
		}

		private static abstract class AbstractHandTypeClassifer implements HandTypeClassifier {

			protected boolean sameSuite( Hand hand ) {
				Suite suite = hand.cards[0].suite;

				for ( int i = 1; i < hand.cards.length; ++i ) {
					if ( hand.cards[i].suite != suite ) {
						return false;
					}
				}

				return true;
			}

			protected Map<Rank, Integer> getRankCounts( Hand hand ) {
				Map<Rank, Integer> rankCount = new HashMap<Rank, Integer>();

				for ( Card card : hand.cards ) {
					Integer count = rankCount.get( card.rank );

					if ( count == null ) {
						count = 0;
					}

					++count;
					rankCount.put( card.rank, count );
				}

				return rankCount;
			}

			protected boolean inOrderWrapAround( Hand hand ) {
				int[] values = new int[ hand.cards.length ];

				for ( int i = 0; i < hand.cards.length; ++i ) {
					if ( hand.cards[i].rank == Rank.Ace ) {
						values[i] = 1;
					} else {
						values[i] = hand.cards[i].rank.getValue();
					}
				}

				Arrays.sort( values );
				int adjustedInitialRank = values[0];
				for ( int i = 1; i < hand.cards.length; ++i ) {
					if ( values[i] - adjustedInitialRank != i ) {
						return false;
					}
				}

				return true;
			}

			protected boolean inOrderNormalRules( Hand hand ) {
				int initialRankValue = hand.cards[0].rank.getValue();

				for ( int i = 1; i < hand.cards.length; ++i ) {
					if ( hand.cards[i].rank.getValue() - initialRankValue != i ) {
						return false;
					}
				}

				return true;
			}

			protected boolean inOrder( Hand hand ) {
				return inOrderNormalRules( hand );
				//						|| inOrderWrapAround( hand );
			}
		}

		private static class HighestCardClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				return true;
			}

		}

		private static class ThreeOfAKindClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				for ( int rankCount : getRankCounts( hand ).values() ) {
					if ( rankCount == 3 ) {
						return true;
					}
				}

				return false;
			}

		}

		private static class OnePairClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				for ( int rankCount : getRankCounts( hand ).values() ) {
					if ( rankCount == 2 ) {
						return true;
					}
				}

				return false;
			}

		}

		private static class TwoPairClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				int pairs = 0;

				for ( int rankCount : getRankCounts( hand ).values() ) {
					if ( rankCount == 2 ) {
						++pairs;
					}
				}

				return pairs == 2;
			}

		}

		private static class StraightClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				return inOrder( hand );
			}

		}

		private static class FlushClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				return sameSuite( hand );
			}

		}

		private static class FullHouseClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				boolean haveThree = false;
				boolean haveTwo = false;

				for ( int rankCount : getRankCounts( hand ).values() ) {
					if ( rankCount == 3 ) {
						haveThree = true;
					}

					if ( rankCount == 2 ) {
						haveTwo = true;
					}
				}

				return haveThree && haveTwo;
			}

		}

		private static class FourOfAKindClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				for ( int rankCount : getRankCounts( hand ).values() ) {
					if ( rankCount == 4 ) {
						return true;
					}
				}

				return false;
			}

		}

		private static class StraightFlushClassifier extends AbstractHandTypeClassifer {

			@Override
			public boolean isHandType( Hand hand ) {
				return sameSuite( hand ) && inOrder( hand );
			}
		}

		private static interface HandTypeClassifier {

			public boolean isHandType( Hand hand );

		}

		private HandType( String handDesc, HandTypeClassifier classifier ) {
			this.handDesc = handDesc;
			this.classifier = classifier;
		}
	}

	private static class Card implements Comparable<Card> {
		private Suite suite;
		private Rank rank;
		private String card;

		public Card( String card ) {
			this.card = card;
			rank = Rank.fromChar( card.charAt( 0 ) );
			suite = Suite.fromChar( card.charAt( 1 ) );
		}

		public String getCard() {
			return card;
		}

		@Override
		public int compareTo( Card o ) {
			return rank.getValue() - o.rank.getValue();
		}

	}

	private static enum Suite {
		Clubs,
		Diamonds,
		Hearts,
		Spades;

		public static Suite fromChar( char suite ) {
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
