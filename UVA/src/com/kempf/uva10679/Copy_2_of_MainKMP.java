package com.kempf.uva10679;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Copy_2_of_MainKMP {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int k = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 16384 );
		int[] T = new int[ 100000 ];

		for ( int i = 0; i < k; ++i ) {
			char[] S = reader.readln().toCharArray();
			reverse( S );
			kmpTable( S, T );

			int q = reader.nextInt();
			for ( int j = 0; j < q; ++j ) {
				char[] W = reader.readln().toCharArray();
				reverse( W );
				
				if ( kmpContains( S, W, T ) ) {
					buffer.append( "y\n" );
				} else {
					buffer.append( "n\n" );
				}
			}
		}

		System.out.print( buffer );
	}

	private void reverse( char[] s ) {
		int len = s.length - 1;
		int lim = s.length / 2;

		for ( int i = 0; i < lim; ++i ) {
			char temp = s[i];
			s[i] = s[len - i];
			s[len - i] = temp;
		}
	}

	private boolean kmpContains( char[] S, char[] W, int[] T ) {
		int len = S.length;
		int m = 0;
		int i = 0;

		while ( m + i < len ) {
			if ( W[i] == S[m + i] ) {
				if ( i == W.length - 1 ) {
					return true;
				}

				++i;
			} else {
				if ( T[i] > -1 ) {
					m = m + i - T[i];
					i = T[i];
				} else {
					i = 0;
					++m;
				}
			}
		}

		return false;
	}

	private void kmpTable( char[] W, int[] T ) {
		int pos = 2;
		int cnd = 0;
		T[0] = -1;
		T[1] = 0;

		while ( pos < W.length ) {
			if ( W[pos - 1] == W[cnd] ) {
				++cnd;
				T[pos] = cnd;
				++pos;
			} else if ( cnd > 0 ) {
				cnd = T[cnd];
			} else {
				T[pos] = 0;
				++pos;
			}
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ), 100000 );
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

	public static void main( String args[] ) {
		Copy_2_of_MainKMP solver = new Copy_2_of_MainKMP();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
