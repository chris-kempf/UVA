package com.kempf.uva1241;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 8096 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();
			int M = reader.nextInt();
			int players = (int) Math.pow( 2, N );

			MatchType[][] bracket = getBracket( players, N );
			for ( int m = 0; m < M; ++m ) {
				bracket[0][reader.nextInt() - 1] = MatchType.WO;
			}

			buffer.append( countWOMatches( bracket, N, players ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int countWOMatches( MatchType[][] bracket, int N, int p ) {
		int wos = 0;

		for ( int r = 0; r < N; ++r ) {
			int skip = (int) Math.pow( 2, r );

			for ( int g = 0; g < p; g += skip ) {
				MatchType p1 = bracket[r][g];
				MatchType p2 = bracket[r][g + skip];

				if ( p1 == MatchType.Play && p2 == MatchType.Play ) {
					bracket[r + 1][g] = MatchType.Play;
				} else if ( p1 == MatchType.Play && p2 == MatchType.WO || p1 == MatchType.WO && p2 == MatchType.Play ) {
					bracket[r + 1][g] = MatchType.Play;
					++wos;
				} else {
					bracket[r + 1][g] = MatchType.WO;
				}

				g += skip;
			}
		}

		return wos;
	}

	private MatchType[][] getBracket( int players, int N ) {
		MatchType[][] bracket = new MatchType[ N + 1 ][ players ];
		Arrays.fill( bracket[0], MatchType.Play );
		return bracket;
	}

	private static enum MatchType {
		WO,
		Play;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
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
