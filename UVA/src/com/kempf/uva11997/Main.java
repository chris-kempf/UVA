package com.kempf.uva11997;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int K;

		while ( ( K = reader.nextInt() ) != -1 ) {
			int[][] ks = new int[ K ][ K ];

			for ( int k1 = 0; k1 < K; ++k1 ) {
				for ( int k2 = 0; k2 < K; ++k2 ) {
					ks[k1][k2] = reader.nextInt();
				}

				Arrays.sort( ks[k1] );
			}

			int[] sums = new Kman( ks ).ksums();
			for ( int k = 0; k < K; ++k ) {
				if ( k > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( sums[k] );
			}
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Kman {
		private int[][] ks;

		public Kman( int[][] ks ) {
			this.ks = ks;
		}

		public int[] ksums() {
			int K = ks.length;
			int[] sums = new int[ ks.length ];
			Kel[] kels = new Kel[ K ];

			for ( int k = 0; k < K; ++k ) {
				sums[0] += ks[k][0];
				kels[k] = new Kel( ks[k], 1 );
			}

			for ( int k = 1; k < K; ++k ) {
				int selected = -1;
				int min = Integer.MAX_VALUE;

				for ( int sel = 0; sel < K; ++sel ) {
					int next = kels[sel].smallest();

					if ( next < min ) {
						selected = sel;
						min = next;
					}
				}

				sums[k] = sums[k - 1] + min;
				sums[k] -= kels[selected].advance();
			}

			return sums;
		}

	}

	private static class Kel {
		private int[] ks;
		private int idx;

		public Kel( int[] ks, int idx ) {
			this.ks = ks;
			this.idx = idx;
		}

		public int smallest() {
			if ( idx < ks.length ) {
				return ks[idx];
			}

			return -1;
		}

		public int advance() {
			++idx;
			return ks[idx - 1];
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
