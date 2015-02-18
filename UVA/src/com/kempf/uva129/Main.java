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

			if ( ( i + 4 ) % 64 == 0 ) {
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
			if ( n == 1 ) {
				last = "A";
			} else if ( n == 2 ) {
				last = "AB";
			}

			last = "AB";
			int computed = 2;
			while ( computed < n ) {
				last = next( last );
				System.out.println( last );
				++computed;
			}
		}

		private String next( String last ) {
			String nextPossible = getNextPossible( last );

			while ( !isHard( nextPossible ) ) {
				nextPossible = getNextPossible( last );
			}

			return nextPossible;
		}

		private boolean isHard( String possible ) {
			int len = possible.length();

			if ( possible.charAt( len - 1 ) == possible.charAt( len - 2 ) ) {
				return false;
			}

			for ( int i = 2; i <= len / 2; ++i ) {
				String end = possible.substring( len - i, len );
				String makesEasy = end + end;

				if ( possible.endsWith( makesEasy ) ) {
					return false;
				}
			}

			return true;
		}

		private String getNextPossible( String lastOne ) {
			int len = lastOne.length();
			char lastLetter = lastOne.charAt( len - 1 );
			String base = lastOne;
			int idxOfNextChar = 0;

			if ( lastLetter != getLastLetterOfAlphabet() ) {
				base = lastOne.substring( 0, len - 1 );
				idxOfNextChar = lastLetter - 'A' + 1;
			}

			return base + letters[idxOfNextChar];
		}

		private char getLastLetterOfAlphabet() {
			return letters[letters.length - 1];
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
