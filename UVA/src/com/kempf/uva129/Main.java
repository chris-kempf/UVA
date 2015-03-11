package com.kempf.uva129;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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
		String result = new KryptonGenerator( n, L ).getNth( n );
		int len = result.length();

		while ( result.length() > 0 ) {
			String currentBlock = null;

			if ( result.length() >= 64 ) {
				currentBlock = result.substring( 0, 64 );
				result = result.substring( 64 );
			} else {
				currentBlock = result;
				result = "";
			}

			printBlock( currentBlock );
		}

		System.out.println( len );
	}

	private void printBlock( String block ) {
		int len = block.length();

		for ( int i = 0; i < block.length(); i += 4 ) {
			System.out.print( block.substring( i, Math.min( i + 4, len ) ) );

			if ( ( i + 4 ) % 64 != 0 && i + 4 < block.length()) {
				System.out.print( " " );
			}
		}

		System.out.println();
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
		char[] letters;
		private Set<String> krypton = new HashSet<String>();

		public KryptonGenerator( int n, int L ) {
			this.n = n;
			this.L = L;

			letters = getLetters();
			generate();
		}

		public String getNth( int n ) {
			List<String> ks = new ArrayList<String>( krypton );
			Collections.sort( ks );
			return ks.get( n - 1 );
		}

		private void generate() {
			for ( char c : letters ) {
				krypton.add( c + "" );
			}

			generateFromNth( 0 );
		}

		private void generateFromNth( int indexInSeries ) {
			int currentMaxLen = 0;
			int round = 0;

			while ( true ) {
				Set<String> current = new HashSet<String>( krypton );

				for ( String seen : current ) {
					if ( seen.length() < currentMaxLen - 2 ) {
						continue;
					}

					String hardByAdding = getHardByAddingFromAlphabet( seen );

					if ( hardByAdding != null && !krypton.contains( hardByAdding ) ) {
						currentMaxLen = hardByAdding.length() > currentMaxLen ? hardByAdding.length() : currentMaxLen;
						krypton.add( hardByAdding );
					}

					String hardByPeelingOffLast = getHardByPeelingOffLast( seen );
					if ( hardByPeelingOffLast != null && !krypton.contains( hardByPeelingOffLast ) ) {
						currentMaxLen = hardByPeelingOffLast.length() > currentMaxLen ? hardByPeelingOffLast.length() : currentMaxLen;
						krypton.add( hardByPeelingOffLast );
					}
				}

				List<String> cur = new ArrayList<String>( krypton );
				krypton.clear();
				Collections.sort( cur );
				for ( int i = 0; i <= n && i < cur.size(); ++i ) {
					krypton.add( cur.get( i ) );
				}

				++round;

				if ( round > n ) {
					break;
				}
			}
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
