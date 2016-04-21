package com.kempf.uva12190;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private static long[] maxes;

	static {
		maxes = new long[ 3 ];
		maxes[0] = 200;
		maxes[1] = 9990 * 3 + maxes[0];
		maxes[2] = 990000 * 5 + maxes[1];
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			int A = reader.nextInt();
			int B = reader.nextInt();

			if ( A == 0 && B == 0 ) {
				break;
			}

			calc( A, B );
		}
	}

	private void calc( long A, long B ) {
		long right = A;
		long left = 0;

		while ( left < right ) {
			long mid = ( right + left ) / 2;
			long me = price( mid );
			long neigh = A - me;

			if ( neigh < 0 || me >= neigh ) {
				right = mid - 1;
			} else {
				long diff = neigh - me;

				if ( diff > B ) {
					left = mid + 1;
				} else {
					right = mid - 1;
				}
			}
		}

		System.out.println( left );
	}

	private long price( long units ) {
		if ( units > 0 && units <= 100 ) {
			return units * 2;
		} else if ( units > 100 && units <= 10000 ) {
			return maxes[0] + ( units - 100 ) * 3;
		} else if ( units > 10000 && units <= 1000000 ) {
			return maxes[1] + ( units - 10000 ) * 5;
		} else {
			return maxes[2] + ( units - 1000000 ) * 7;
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
		Main2 solver = new Main2();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
