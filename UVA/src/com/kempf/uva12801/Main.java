package com.kempf.uva12801;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int MAX_STEP = 100;
	private static final double EPS = 1e-8;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int circ;
		int olives;

		while ( ( circ = reader.nextInt() ) != -1 ) {
			olives = reader.nextInt();
			int[] O = new int[ olives ];
			int smallestGap = Integer.MAX_VALUE;
			int gapIdx = 0;

			for ( int i = 0; i < olives; ++i ) {
				O[i] = reader.nextInt();

				if ( i > 0 ) {
					int gap = O[i] - O[i - 1];
					if ( gap < smallestGap ) {
						smallestGap = gap;
						gapIdx = i - 1;
					}
				}
			}

			buffer.append( slice( O, gapIdx, circ ) ? 'S' : 'N' ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private boolean slice( int[] O, int gapIdx, double circ ) {
		double sliceArcLen = circ / O.length;
		int[] adj = new int[ O.length ];
		System.arraycopy( O, 0, adj, 0, O.length );

		shift( adj, gapIdx, (int) circ );
		if ( valid( adj, gapIdx, circ, O[gapIdx], sliceArcLen, 0 ) ) {
			return true;
		}

		System.arraycopy( O, 0, adj, 0, O.length );
		shift( adj, gapIdx + 1, (int) circ );
		if ( valid( adj, gapIdx + 1, circ, O[gapIdx + 1], sliceArcLen, 0 ) ) {
			return true;
		}

		System.arraycopy( O, 0, adj, 0, O.length );
		shift( adj, gapIdx, (int) circ );
		double left = O[gapIdx];
		double minArc = O[gapIdx + 1] - O[gapIdx];
		double step = minArc / MAX_STEP;

		for ( int i = 1; i < MAX_STEP; ++i ) {
			if ( valid( adj, gapIdx + 1, circ, left + step * i, sliceArcLen, 0 ) ) {
				return true;
			}
		}

		return false;
	}

	private void shift( int[] O, int idx, int circ ) {
		for ( int i = 0; i < idx; ++i ) {
			O[i] += circ;
		}
	}

	private boolean valid( int[] O, int circIdx, double circ, double loc, double sliceArcLen, int checks ) {
		int originalCircIdx = circIdx;

		while ( checks < O.length ) {
			int sIdx = circIdx;

			++circIdx;
			circIdx %= O.length;

			double start = loc;
			loc += sliceArcLen;
			double end = loc;

			double cut = checks > 0 && originalCircIdx == circIdx ? O[sIdx] + circ : O[sIdx];
			if ( !isValidArc( start, end, cut ) ) {
				return false;
			}

			++checks;
		}

		return true;
	}

	private boolean isValidArc( double arcStart, double arcEnd, double cut ) {
		boolean onEndPoint = eq( cut, arcStart, EPS ) || eq( cut, arcEnd, EPS );
		boolean inMiddle = cut > arcStart && cut < arcEnd;

		if ( onEndPoint ) {
			return !inMiddle;
		}

		return inMiddle;
	}

	private boolean eq( double a, double b, double eps ) {
		return Math.abs( a - b ) < eps;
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
		new Main().solve();
	}

}
