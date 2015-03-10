package com.kempf.uva129;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		int n = -1;
		int L = -1;
		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			if ( data.hasMoreTokens() ) {
				n = Integer.parseInt( data.nextToken() );
			}

			if ( data.hasMoreElements() ) {
				L = Integer.parseInt( data.nextToken() );
			} else {
				input = readNextNonEmptyLine();
				data = new StringTokenizer( input );
				L = Integer.parseInt( data.nextToken() );
			}

			if ( n == 0 && L == 0 ) {
				break;
			} else {
				getKryptonSeries( n, L );
			}
		}
	}

	private void getKryptonSeries( int n, int L ) {
		String result = new KryptonGenerator( n, L ).getResult();
		int len = result.length();

		for ( int i = 0; i < result.length(); i += 4 ) {
			System.out.print( result.substring( i, Math.min( i + 4, len ) ) );

			if ( ( i + 4 ) % 64 == 0 || i + 4 > len ) {
				System.out.println();
			} else {
				System.out.print( " " );
			}
		}

		System.out.println( result.length() );
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static class KryptonGenerator {
		private int n;
		private int L;
		private String last;
		char[] letters;

		public KryptonGenerator( int n, int L ) {
			this.n = n;
			this.L = L;

			letters = getLetters();
			generate();
		}

		private void generate() {
			generateFromNth( "", 0 );
		}

		private void generateFromNth( String current, int indexInSeries ) {
			if ( indexInSeries == n ) {
				last = current;
			} else {
				String hardByAdding = getHardByAddingFromAlphabet( current );
				String hardByPeelingOffLast = getHardByPeelingOffLast( current );

				if ( hardByAdding == null ) {
					generateFromNth( hardByPeelingOffLast, indexInSeries + 1 );
				} else if ( hardByPeelingOffLast == null ) {
					generateFromNth( hardByAdding, indexInSeries + 1 );
				} else {
					if ( allStatesGenerableFromCurrent( hardByAdding, hardByPeelingOffLast ) ) {
						if ( hardByAdding.compareTo( hardByPeelingOffLast ) < 0 ) {
							generateFromNth( hardByAdding, indexInSeries + 1 );
						} else {
							generateFromNth( hardByPeelingOffLast, indexInSeries + 1 );
						}
					} else {
						String lookAheadAddingOneHard = getHardByAddingFromAlphabet( hardByAdding );
						String lookAheadAddingTwoHard = getHardByPeelingOffLast( hardByAdding );

						String lookAheadAddingOnePeel = getHardByAddingFromAlphabet( hardByPeelingOffLast );
						String lookAheadAddingTwoPeel = getHardByPeelingOffLast( hardByPeelingOffLast );
						
						if ( lookAheadAddingOneHard == null && lookAheadAddingTwoHard == null ) {
							generateFromNth( hardByPeelingOffLast, indexInSeries + 1 );
						} else {
							generateFromNth( hardByAdding, indexInSeries + 1 );
						}
					}
				}
			}
		}

		private boolean allStatesGenerableFromCurrent( String adding, String peeling ) {
			return getHardByAddingFromAlphabet( adding ) != null && getHardByPeelingOffLast( adding ) != null
					&& getHardByAddingFromAlphabet( peeling ) != null && getHardByPeelingOffLast( peeling ) != null;
		}

		private String getHardByAddingFromAlphabet( String current ) {
			String pos = "";

			for ( int i = 0; i < letters.length; ++i ) {
				pos = current + letters[i];

				if ( isHard( pos ) ) {
					return pos;
				}
			}

			return null;
		}

		private String getHardByPeelingOffLast( String current ) {
			if ( current.length() < 2 ) {
				return null;
			}

			char last = current.charAt( current.length() - 1 );
			int idxIntoLetters = last - 'A' + 1;
			String start = current.substring( 0, current.length() - 1 );

			while ( idxIntoLetters < letters.length ) {
				String pos = start + letters[idxIntoLetters++];

				if ( isHard( pos ) ) {
					return pos;
				}
			}

			return null;
		}

		private boolean isHard( String possible ) {
			int len = possible.length();

			if ( len == 0 || len == 1 ) {
				return true;
			}

			for ( int i = 1; i <= len / 2; ++i ) {
				String end = possible.substring( len - i, len );
				String makesEasy = end + end;

				if ( possible.endsWith( makesEasy ) ) {
					return false;
				}
			}

			return true;
		}

		private char[] getLetters() {
			char[] letters = new char[ L ];
			int start = 'A';

			for ( int i = 0; i < letters.length; ++i ) {
				letters[i] = (char) ( start + i );
			}

			return letters;
		}

		public String getResult() {
			return last;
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
