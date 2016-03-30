package com.kempf.uva1500;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main3 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		PriorityQueue<Integer> q = new PriorityQueue<Integer>();

		for ( int i = 1; i <= N; ++i ) {
			q.clear();

			int total = 0;
			int nums = reader.nextInt();
			for ( int j = 0; j < nums; ++j ) {
				int n = reader.nextInt();
				q.add( n );
			}

			P p = P.A;

			while ( !q.isEmpty() ) {
				if ( q.size() == 1 ) {
					int left = q.remove();

					if ( left % 2 != 1 ) {
						p = p.other();
					}
				} else {
					int a = q.remove();
					int b = q.remove();

					if ( a == 1 && b == 1 ) {
						q.add( b );
					} else if ( ( a + b ) % 2 == 0 ) {
						q.add( a + b );
					} else {
						--a;

						if ( a > 0 ) {
							q.add( a );
						}

						q.add( b );
					}

					p = p.other();
				}
			}

			buffer.append( "Case #" ).append( i ).append( ": " ).append( p == P.A ? "Alice" : "Bob" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static enum P {
		A {
			@Override
			public P other() {
				return B;
			}
		},
		B {
			@Override
			public P other() {
				return A;
			}
		};

		public abstract P other();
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

	public static void main( String args[] ) throws IOException {
		new Main3().solve();
	}

}
