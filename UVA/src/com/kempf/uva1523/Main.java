package com.kempf.uva1523;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int[] masks;

	static {
		masks = new int[ 8 ];
		masks[0] = 1;

		for ( int i = 1; i < 8; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int pidx;
	private byte[][] perms = new byte[ 40320 ][ 8 ];
	private int[] weights = new int[ 8 ];

	void solve() throws IOException {
		backtrackPerms( 0, 0, new byte[ 8 ] );
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			boolean allZero = true;

			for ( int i = 0; i < 8; ++i ) {
				weights[i] = reader.nextInt();

				if ( weights[i] != 0 ) {
					allZero = false;
				}
			}

			if ( allZero ) {
				break;
			}

			chopper();
		}

		System.out.print( buffer );
	}

	private static final double trans[] = new double[] { 1.0, 0.0, -1.0, -1.0, -1.0, 0.0, 1.0, 1.0 };
	private static final double longs[] = new double[] { 1.0, 1.0, 1.0, 0.0, -1.0, -1.0, -1.0, 0.0 };

	private void chopper() {
		double minMoment = Double.MAX_VALUE;

		for ( int i = 0; i < perms.length; ++i ) {
			double v = 0.0;
			double h = 0.0;

			for ( int j = 0; j < 8; ++j ) {
				v += trans[j] * weights[perms[i][j]];
				h += longs[j] * weights[perms[i][j]];
			}

			double moment = Math.sqrt( v * v + h * h );
			if ( moment < minMoment ) {
				minMoment = moment;
			}
		}

		buffer.append( String.format( "%.3f%n", minMoment ) );
	}

	private void backtrackPerms( int idx, int used, byte[] perm ) {
		if ( idx == 8 ) {
			System.arraycopy( perm, 0, perms[pidx++], 0, 8 );
		} else {
			for ( int i = 0; i < 8; ++i ) {
				if ( ( used & masks[i] ) == 0 ) {
					perm[idx] = (byte) i;
					used |= masks[i];
					backtrackPerms( idx + 1, used, perm );
					used ^= masks[i];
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
