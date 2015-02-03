package com.kempf.uva131;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

			Hand hand = loadHand( data );
			Hand deck = loadHand( data );
			HandType bestHand = getBestHand( hand, deck );

			System.out.println( "Hand: " + hand.toString() + "Deck: " + deck.toString() + "Best hand: " + bestHand.getHandDesc() );
		}
	}

	private HandType getBestHand( Hand hand, Hand deck ) {
		HandBuilder handBuilder = new HandBuilder();
		HandType bestHandType = HandType.HighestCard;

		for ( int mask = 0; mask < 32; ++mask ) {
			Hand tester = handBuilder.getHandForMask( hand, deck, mask );
			HandType testerHandType = HandType.classify( tester );

			if ( testerHandType.ordinal() < bestHandType.ordinal() ) {
				bestHandType = testerHandType;
			}
		}

		return bestHandType;
	}

	private Hand loadHand( StringTokenizer data ) {
		Hand hand = new Hand();

		for ( int idx = 0; idx < 5; ++idx ) {
			hand.setCard( idx, new Card( data.nextToken() ) );
		}

		return hand;
	}

	private static class HandBuilder {
		private static final int MUCK_ONE = 1;
		private static final int MUCK_TWO = 2;
		private static final int MUCK_THREE = 4;
		private static final int MUCK_FOUR = 8;
		private static final int MUCK_FIVE = 16;

		private static final int[] MUCKS = new int[] { MUCK_ONE, MUCK_TWO, MUCK_THREE, MUCK_FOUR, MUCK_FIVE };

		public Hand getHandForMask( Hand hand, Hand deck, int mask ) {
			Hand tester = new Hand( hand );
			int deckIdx = 0;

			for ( int i = 0; i < MUCKS.length; ++i ) {
				int muck = MUCKS[i];

				if ( ( mask & muck ) == muck ) {
					tester.setCard( i, deck.getCard( deckIdx ) );
					++deckIdx;
				}
			}

			return tester;
		}
	}

	private static class Hand {
		private Card[] cards = new Card[ 5 ];

		public Hand() {

		}

		public Hand( Hand other ) {
			for ( int i = 0; i < other.cards.length; ++i ) {
				cards[i] = other.cards[i];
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
		StraightFlush( "straight-flush", new StraightFlushClassifier() ),
		FourOfAKind( "four-of-a-kind", new FourOfAKindClassifier() ),
		FullHouse( "full-house", new FullHouseClassifier() ),
		Flush( "flush", new FlushClassifier() ),
		Straight( "straight", new StraightClassifier() ),
		ThreeOfAKind( "three-of-a-kind", new ThreeOfAKindClassifier() ),
		TwoPairs( "two-pairs", new TwoPairClassifier() ),
		OnePair( "one-pair", new OnePairClassifier() ),
		HighestCard( "highest-card", new HighestCardClassifier() );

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
				return inOrderNormalRules( hand ) || inOrderWrapAround( hand );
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
		Clubs, Diamonds, Hearts, Spades;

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
