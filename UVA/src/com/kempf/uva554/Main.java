package com.kempf.uva554;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final char[] CAESAR = " ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String line;
		Set<String> dict = new HashSet<String>();

		while ( ( line = reader.readln() ) != null ) {
			line = line.trim();

			if ( "#".equals( line ) ) {
				caesar( reader.readln(), dict );
				break;
			} else {
				dict.add( line );
			}
		}
	}

	private void caesar( String cipher, Set<String> dict ) {
		int shift = 0;
		int maxMatches = matches( cipher, dict );
		char[] cs = cipher.toCharArray();

		for ( int s = 1; s < 27; ++s ) {
			int curMatches = matches( decrypt( cs, s ), dict );

			if ( curMatches > maxMatches ) {
				shift = s;
				maxMatches = curMatches;
			}
		}

		printMessage( cs, shift );
	}

	private void printMessage( char[] cipher, int shift ) {
		String plain = decrypt( cipher, shift );
		StringTokenizer tokes = new StringTokenizer( plain );
		int col = 0;

		while ( tokes.hasMoreTokens() ) {
			String next = tokes.nextToken();

			if ( col + next.length() <= 60 ) {
				if ( col != 0 ) {
					System.out.print( " " + next );
				} else {
					System.out.print( next );
				}
			} else {
				System.out.println();
				col = 0;
				System.out.print( next );
			}

			col += next.length() + 1;
		}

		if ( col != 60 ) {
			System.out.println();
		}
	}

	private String decrypt( char[] cipher, int shift ) {
		char[] dec = new char[ cipher.length ];

		for ( int i = 0; i < cipher.length; ++i ) {
			int cur = cipher[i] - 'A' + 1;
			if ( cipher[i] == ' ' ) {
				cur = 0;
			}

			cur -= shift;

			if ( cur < 0 ) {
				cur += 27;
			}

			dec[i] = CAESAR[cur];
		}

		return new String( dec );
	}

	private int matches( String plain, Set<String> dict ) {
		int matches = 0;
		StringTokenizer tokes = new StringTokenizer( plain );

		while ( tokes.hasMoreTokens() ) {
			if ( dict.contains( tokes.nextToken() ) ) {
				++matches;
			}
		}

		return matches;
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
