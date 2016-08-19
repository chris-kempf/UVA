package com.kempf.algo.worldcode.week22.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Original {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int Q = reader.nextInt();

		long[] ns = new long[ N ];
		long empty = 0;
		for ( int q = 0; q < Q; ++q ) {
			switch ( reader.nextInt() ) {
				case 1 : {
					int v = reader.nextInt();
					empty = v;
					char[] S = reader.next().toCharArray();

					for ( int i = 0; i < S.length; ++i ) {
						if ( S[i] == '1' ) {
							ns[i] = v;
						}
					}

					break;
				}
				case 2 : {
					int v = reader.nextInt();
					empty ^= v;
					char[] S = reader.next().toCharArray();

					for ( int i = 0; i < S.length; ++i ) {
						if ( S[i] == '1' ) {
							ns[i] ^= v;
						}
					}
					break;
				}
				case 3 :
					char[] S = reader.next().toCharArray();
					boolean ap = false;
					for ( int i = 0; i < S.length; ++i ) {
						if ( S[i] == '1' ) {
							if ( ap ) {
								buffer.append( ' ' );
							}
							buffer.append( ns[i] );
							ap = true;
						}
					}

					if ( !ap ) {
						buffer.append( empty );
					}
					
					buffer.append( '\n' );
					break;
			}
		}
		
		System.out.print( buffer );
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
		new Original().solve();
	}

}
