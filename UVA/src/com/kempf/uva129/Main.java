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

		System.out.println( result );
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
			int computed = 0;

			while ( computed < n ) {
				if ( computed < letters.length ) {
					last = letters[computed] + "";
				} else if ( computed == letters.length ) {
					last = "" + letters[0] + letters[1];
				} else {
					last = next( last );
				}

				++computed;
			}
		}

		private String next( String last ) {
			String nextPossible = getNextPossible( last );

			while ( !isHard( nextPossible ) ) {
				nextPossible = getNextPossible( nextPossible );
			}

			return nextPossible;
		}

		private boolean isHard( String possible ) {
			if ( possible.length() < 2 ) {
				return true;
			}

			int len = possible.length();
			if ( possible.charAt( len - 1 ) == possible.charAt( len - 2 ) ) {
				return false;
			}

			return true;
		}

		private String getNextPossible( String start ) {
			String candidate = start.substring( 0, start.length() - 1 );
			char lastChar = start.charAt( start.length() - 1 );
			int idxOfNext = lastChar - 'A';
			++idxOfNext;

			if ( idxOfNext == letters.length ) {
				candidate = start;
				idxOfNext = 0;
			}

			candidate += letters[idxOfNext];
			return candidate;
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
