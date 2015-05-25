package com.kempf.uva11292;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int heads;
		int numKnights;

		while ( true ) {
			heads = reader.nextInt();
			numKnights = reader.nextInt();

			if ( heads == 0 && numKnights == 0 ) {
				break;
			}

			int[] dragon = new int[ heads ];
			int[] knights = new int[ numKnights ];
			for ( int i = 0; i < heads; ++i ) {
				dragon[i] = reader.nextInt();
			}
			for ( int i = 0; i < numKnights; ++i ) {
				knights[i] = reader.nextInt();
			}

			Arrays.sort( dragon );
			Arrays.sort( knights );
			long cost = 0;

			int didx = heads - 1;
			int kidx = numKnights - 1;

			boolean dragonLives = false;
			while ( didx >= 0 && kidx >= 0 ) {
				while ( kidx >= 0 && knights[kidx] >= dragon[didx] ) {
					--kidx;
				}

				++kidx;
				if ( kidx == numKnights ) {
					--kidx;
				}
				
				if ( knights[kidx] >= dragon[didx] ) {
					cost += (long) knights[kidx];
				} else {
					dragonLives = true;
				}

				--didx;
				--kidx;
			}

			if ( dragonLives || didx >= 0 ) {
				System.out.println( "Loowater is doomed!" );
			} else {
				System.out.println( cost );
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
