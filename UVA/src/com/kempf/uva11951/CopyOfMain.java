package com.kempf.uva11951;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class CopyOfMain {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private long[][] grid;
	private long[] costPerPlot;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ": " );

			int M = reader.nextInt();
			int N = reader.nextInt();
			int budget = reader.nextInt();

			costPerPlot = new long[ M * N + 1 ];
			Arrays.fill( costPerPlot, Integer.MAX_VALUE );
			costPerPlot[0] = 0;
			grid = new long[ M ][ N ];
			for ( int m = 0; m < M; ++m ) {
				for ( int n = 0; n < N; ++n ) {
					grid[m][n] = reader.nextInt();
				}
			}

			findPlot( M, N, budget );
		}

		System.out.print( buffer );
	}

	private void findPlot( int M, int N, int budget ) {
		for ( int left = 0; left < N; ++left ) {
			long[] rowSums = new long[ M ];

			for ( int right = left; right < N; ++right ) {
				for ( int m = 0; m < M; ++m ) {
					rowSums[m] += grid[m][right];
				}

				convertedKandane( rowSums, right - left + 1 );
			}
		}

		findBestPlot( budget );
	}

	private void findBestPlot( int budget ) {
		for ( int i = costPerPlot.length - 1; i >= 0; --i ) {
			if ( costPerPlot[i] <= budget ) {
				buffer.append( i ).append( ' ' ).append( costPerPlot[i] ).append( '\n' );
				return;
			}
		}
	}

	private void convertedKandane( long[] costs, int colSpan ) {
		for ( int start = 0; start < costs.length; ++start ) {
			long totalCost = 0;
			int end = start + costs.length;

			for ( int i = start; i < end; i++ ) {
				int adjIdx = i % costs.length;

				totalCost += costs[adjIdx];
				int plotsz = ( i - start + 1 ) * colSpan;

				if ( totalCost < costPerPlot[plotsz] ) {
					costPerPlot[plotsz] = totalCost;
				}
			}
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
