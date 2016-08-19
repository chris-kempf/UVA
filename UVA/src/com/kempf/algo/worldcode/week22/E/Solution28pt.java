package com.kempf.algo.worldcode.week22.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution28pt {
	private static int[] masks;

	static {
		masks = new int[ 17 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] S;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int Q = reader.nextInt();

		S = new int[ masks[N] ];

		for ( int q = 0; q < Q; ++q ) {
			switch ( reader.nextInt() ) {
				case 1 : {
					int v = reader.nextInt();
					S[0] = v;
					bitMunge( 0, toInt( reader.next() ), v, false, true );
					break;
				}
				case 2 : {
					int v = reader.nextInt();
					S[0] ^= v;
					bitMunge( 0, toInt( reader.next() ), v, true, true );
					break;
				}
				case 3 :
					buffer.append( S[toInt( reader.next() )] ).append( '\n' );
					break;
			}
		}

		System.out.print( buffer );
	}

	private void bitMunge( int maskIdx, int set, int val, boolean xor, boolean op ) {
		if ( op && set > 0 ) {
			if ( xor ) {
				S[set] ^= val;
			} else {
				S[set] = val;
			}
		}

		if ( maskIdx < 17 && set > 0 ) {
			if ( ( masks[maskIdx] & set ) == masks[maskIdx] ) {
				bitMunge( maskIdx + 1, set - masks[maskIdx], val, xor, true );
			}

			bitMunge( maskIdx + 1, set, val, xor, false );
		}
	}

	private int toInt( String binary ) {
		int pow = 1;
		int inty = 0;

		for ( int idx = binary.length() - 1; idx >= 0; --idx ) {
			char b = binary.charAt( idx );

			if ( b == '1' ) {
				inty += pow;
			}

			pow <<= 1;
		}

		return inty;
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
		new Solution28pt().solve();
	}

}
