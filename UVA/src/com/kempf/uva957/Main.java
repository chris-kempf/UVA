package com.kempf.uva957;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] ps = new int[ 1000001 ];

		while ( true ) {
			int Y = reader.nextInt();

			if ( Y == -1 ) {
				break;
			}

			int popes = reader.nextInt();
			int y1 = 0;
			int y2 = 0;
			int last = 0;
			for ( int i = 1; i <= popes; ++i ) {
				int cur = reader.nextInt();

				if ( i == 1 ) {
					ps[cur] = 1;
				} else if ( cur != last ) {
					int count = ps[last];

					for ( int j = last + 1; j < cur; ++j ) {
						ps[j] = count;
					}

					ps[cur] = count + 1;
				} else {
					++ps[cur];
				}

				if ( i == 1 ) {
					y1 = cur;
					y2 = cur;
				} else {
					y2 = cur;
				}

				last = cur;
			}

			int fill = ps[y2];
			if ( y2 < y1 + Y ) {
				for ( int i = y2 + 1; i <= y1 + Y; ++i ) {
					ps[i] = fill;
				}
			}

			int end = 0;
			int best = 0;
			int start = 0;
			if ( y2 < y1 + Y ) {
				best = fill;
				start = y1;
				end = y2;
			} else {
				for ( int i = y1; i <= y2 - Y; ++i ) {
					int popesInSpan = ps[i + Y - 1] - ps[i - 1];

					if ( popesInSpan > best ) {
						best = popesInSpan;
						start = i;
					}
				}

				end = start + Y - 1;
				if ( start > 0 && ps[start] == ps[start - 1] ) {
					int targ = ps[start];

					while ( ps[start] == targ ) {
						++start;
					}
				}

				while ( ps[end] == ps[end - 1] ) {
					--end;
				}
			}

			buffer.append( best ).append( ' ' ).append( start ).append( ' ' ).append( end ).append( '\n' );

			String empty;
			while ( ( empty = reader.readln() ) != null ) {
				if ( empty.isEmpty() ) {
					break;
				}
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
