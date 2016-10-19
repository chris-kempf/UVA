package com.kempf.algo.worldcode.week24.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<CameraLayout> layouts = CameraLayout.layouts();
		
		for ( int i = 0; i < cases; ++i ) {
			int rows = reader.nextInt();
			int cols = reader.nextInt();

		}
		
		System.out.print( buffer );
	}

	
	
	private static class CameraLayout {
		private static int[] masks = new int[ 10 ];

		static {
			masks[0] = 1;

			for ( int i = 1; i < masks.length; ++i ) {
				masks[i] = masks[i - 1] << 1;
			}
		}

		public static List<CameraLayout> layouts() {
			List<CameraLayout> layouts = new ArrayList<CameraLayout>();

			for ( int state = 1; state < masks[9]; ++state ) {
				int cameras = 0;

				for ( int i = 0; i < 9; ++i ) {
					if ( ( state & masks[i] ) == masks[i] ) {
						++cameras;
					}

					if ( cameras > 2 ) {
						break;
					}
				}

				if ( cameras == 2 ) {
					layouts.add( new CameraLayout( state ) );
				}
			}

			return layouts;
		}

		private int state;

		public CameraLayout( int state ) {
			this.state = state;
		}

		public boolean isSet( int r, int c ) {
			return ( state & masks[r * 3 + c] ) == state;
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
		new Solution().solve();
	}

}
