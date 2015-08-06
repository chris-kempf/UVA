package com.kempf.uva11835;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( true ) {
			int races = reader.nextInt();
			int pilots = reader.nextInt();

			if ( races == 0 && pilots == 0 ) {
				break;
			}

			int[][] results = new int[ races ][ pilots ];
			for ( int i = 0; i < races; ++i ) {
				for ( int j = 0; j < pilots; ++j ) {
					results[i][j] = reader.nextInt() - 1;
				}
			}

			int systems = reader.nextInt();
			int[][] scoring = new int[ systems ][];
			for ( int i = 0; i < systems; ++i ) {
				int K = reader.nextInt();
				scoring[i] = new int[ K ];

				for ( int j = 0; j < K; ++j ) {
					scoring[i][j] = reader.nextInt();
				}
			}

			grandPrix( results, scoring, buffer );
		}

		System.out.print( buffer );
	}

	private void grandPrix( int[][] results, int[][] scores, StringBuilder buffer ) {
		for ( int sysidx = 0; sysidx < scores.length; ++sysidx ) {
			int places = scores[sysidx].length;
			int[] totals = new int[ results[0].length ];
			int[] curScores = scores[sysidx];

			for ( int i = 0; i < results.length; ++i ) {
				for ( int j = 0; j < results[i].length; ++j ) {
					int place = results[i][j];

					if ( place < places ) {
						totals[j] += curScores[place];
					}
				}
			}

			int winningTotal = getWinningScore( totals );
			boolean appendedOne = false;

			for ( int i = 0; i < totals.length; ++i ) {
				if ( totals[i] == winningTotal ) {
					if ( appendedOne ) {
						buffer.append( ' ' );
					}

					buffer.append( i + 1 );
					appendedOne = true;
				}
			}

			buffer.append( '\n' );
		}
	}

	private int getWinningScore( int[] totals ) {
		int max = 0;

		for ( int i = 0; i < totals.length; ++i ) {
			if ( totals[i] > max ) {
				max = totals[i];
			}
		}

		return max;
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
