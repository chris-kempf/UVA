package com.kempf.uva462;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String hand;

		while ( ( hand = reader.readln() ) != null ) {
			if ( "xyz".equals( hand ) ) {
				break;
			}

			BridgeHand bh = new BridgeHand( new StringTokenizer( hand ) );

			if ( bh.score < 14 ) {
				buffer.append( "PASS\n" );
			} else if ( bh.scoreNo567 >= 16 && bh.allStopped() ) {
				buffer.append( "BID NO-TRUMP\n" );
			} else {
				buffer.append( "BID " ).append( bh.trumpSuit() ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class BridgeHand {
		private Card[] cards = new Card[ 13 ];
		private int[] suitCount = new int[ 4 ];
		private boolean[] stopped = new boolean[ 4 ];
		private int score;
		private int scoreNo567;

		public BridgeHand( StringTokenizer tokes ) {
			for ( int i = 0; i < 13; ++i ) {
				cards[i] = CardFactory.getCard( tokes.nextToken() );
				++suitCount[cards[i].suit.ordinal()];
			}

			score();
		}

		public char trumpSuit() {
			int count = 0;
			for ( int i = 0; i < suitCount.length; ++i ) {
				if ( suitCount[i] > count ) {
					count = suitCount[i];
				}
			}

			for ( int i = 3; i >= 0; --i ) {
				if ( suitCount[i] == count ) {
					switch ( i ) {
						case 3 :
							return 'S';
						case 2 :
							return 'H';
						case 1 :
							return 'D';
						default:
							return 'C';
					}
				}
			}

			return 0;
		}

		public boolean allStopped() {
			for ( int i = 0; i < 4; ++i ) {
				if ( !stopped[i] ) {
					return false;
				}
			}

			return true;
		}

		private void score() {
			for ( Card card : cards ) {
				int currentSuitCount = suitCount[card.suit.ordinal()] - 1;

				switch ( card.rank ) {
					case Ace :
						score += 4;
						stopped[card.suit.ordinal()] = true;
						break;
					case King :
						score += 3;

						if ( currentSuitCount == 0 ) {
							--score;
						}

						if ( currentSuitCount >= 1 ) {
							stopped[card.suit.ordinal()] = true;
						}
						break;
					case Queen :
						score += 2;

						if ( currentSuitCount == 0 || currentSuitCount == 1 ) {
							--score;
						}

						if ( currentSuitCount >= 2 ) {
							stopped[card.suit.ordinal()] = true;
						}
						break;
					case Jack :
						++score;
						if ( currentSuitCount == 0 || currentSuitCount == 1 || currentSuitCount == 2 ) {
							--score;
						}
						break;
				}
			}

			scoreNo567 = score;
			for ( int i = 0; i < suitCount.length; ++i ) {
				if ( suitCount[i] == 0 || suitCount[i] == 1 ) {
					score += 2;
				}

				if ( suitCount[i] == 2 ) {
					++score;
				}
			}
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
