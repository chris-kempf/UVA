package com.kempf.uva1509;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private String english;
	private String leet;
	private int K;
	private boolean gotTrans;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			K = reader.nextInt();
			english = reader.next();
			leet = reader.next();

			gotTrans = false;
			translate( new Translation(), 0, 0 );
			buffer.append( gotTrans ? 1 : 0 ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void translate( Translation trans, int eidx, int lidx ) {
		if ( !gotTrans ) {
			if ( eidx == english.length() && lidx == leet.length() ) {
				gotTrans = true;
			} else if ( eidx < english.length() ) {
				char e = english.charAt( eidx );

				for ( int k = 1; k <= K; ++k ) {
					if ( lidx + k <= leet.length() ) {
						String next = leet.substring( lidx, lidx + k );

						if ( trans.canTranslate( e, next ) ) {
							Translation nextTrans = new Translation( trans );
							nextTrans.addTrans( e, next );
							translate( nextTrans, eidx + 1, lidx + k );
						}
					}
				}
			}
		}
	}

	private static class Translation {
		private String[] trans = new String[ 26 ];

		public Translation() {

		}

		public Translation( Translation t ) {
			System.arraycopy( t.trans, 0, trans, 0, 26 );
		}

		public void addTrans( char c, String leet ) {
			trans[c - 'a'] = leet;
		}

		public boolean canTranslate( char c, String leet ) {
			int idx = c - 'a';
			return trans[idx] == null || trans[idx].equals( leet );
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
