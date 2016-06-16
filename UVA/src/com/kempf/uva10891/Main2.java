package com.kempf.uva10891;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] pips;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		while ( ( N = reader.nextInt() ) != 0 ) {
			pips = new int[ N ];

			for ( int i = 0; i < N; ++i ) {
				pips[i] = reader.nextInt();
			}
		}

		System.out.print( buffer );
	}

	private void play() {
		int right = 0;
		int left = pips.length - 1;

		int a = 0;
		int b = 0;
		P cur = P.A;

		while ( right <= left ) {
			int fromR = Integer.MIN_VALUE;
			int ridx = -1;
			int rsum = 0;
			for ( int r = right; r <= left; ++r ) {
				rsum += pips[r];

				if ( rsum > fromR ) {
					fromR = rsum;
					ridx = r;
				}
			}

			int fromL = Integer.MIN_VALUE;
			int lidx = -1;
			int lsum = 0;
			for ( int l = left; l >= right; --l ) {
				lsum += pips[l];

				if ( lsum > fromL ) {
					fromL = lsum;
					lidx = l;
				}
			}

			int score = 0;
			if ( rsum > lsum ) {
				score += rsum;
				right = ridx + 1;
			} else {
				score += lsum;
				left = lidx - 1;
			}
			
			if ( cur == P.A ) {
				a += score;
			} else {
				b += score;
			}
			
			cur = cur.next();
		}
		
		
	}

	private static enum P {
		A {
			@Override
			public P next() {
				return B;
			}
		},
		B {
			@Override
			public P next() {
				return A;
			}
		};

		public abstract P next();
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

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

}
