package com.kempf.uva11450;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 1024 );
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int N = reader.nextInt();
		boolean[][] feasible = new boolean[ 20 ][ 201 ];

		for ( int n = 0; n < N; ++n ) {
			for ( int i = 0; i < feasible.length; ++i ) {
				Arrays.fill( feasible[i], false );
			}

			int M = reader.nextInt();
			int G = reader.nextInt();
			Store store = build( G );

			for ( int p = 0; p < store.garments[0].models; ++p ) {
				if ( M - store.garments[0].prices[p] >= 0 ) {
					feasible[0][M - store.garments[0].prices[p]] = true;
				}
			}

			for ( int g = 1; g < store.garmentCount; ++g ) {
				for ( int m = 1; m <= M; ++m ) {
					if ( feasible[g - 1][m] ) {
						for ( int p = 0; p < store.garments[g].models; ++p ) {
							if ( m - store.garments[g].prices[p] >= 0 ) {
								feasible[g][m - store.garments[g].prices[p]] = true;
							}
						}
					}
				}
			}

			int best = -1;
			for ( int m = 0; m <= M; ++m ) {
				if ( feasible[G - 1][m] ) {
					best = m;
					break;
				}
			}

			buffer.append( best == -1 ? "no solution" : M - best ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private Store build( int G ) {
		Store s = new Store( G );

		for ( int g = 0; g < G; ++g ) {
			int ps = reader.nextInt();
			Stock stock = new Stock( ps );

			for ( int i = 0; i < ps; ++i ) {
				stock.prices[i] = reader.nextInt();
			}

			s.garments[g] = stock;
		}

		return s;
	}

	private static class Store {
		private int garmentCount;
		private Stock[] garments;

		public Store( int G ) {
			this.garmentCount = G;
			garments = new Stock[ G ];
		}
	}

	private static class Stock {
		private int models;
		private int[] prices;

		public Stock( int models ) {
			this.models = models;
			this.prices = new int[ models ];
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
