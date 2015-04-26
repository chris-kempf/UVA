package com.kempf.uva11683;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int height = reader.nextInt();

			if ( height == 0 ) {
				break;
			}

			int width = reader.nextInt();
			int[] hs = new int[ width ];
			for ( int i = 0; i < width; ++i ) {
				hs[i] = reader.nextInt();
			}

			boolean laserOn = false;
			int lasers = 0;
			for ( int h = height ; h >= 0; --h ) {
				laserOn = false;
				
				for ( int w = 0; w < hs.length; ++w ) {
					if ( hs[w] < h ) {
                        if ( !laserOn ) {
                        	++lasers;
                        	laserOn = true;
                        }
					} else if ( laserOn ) {
						laserOn = false;
					}
				}
			}

			System.out.println( lasers );
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
