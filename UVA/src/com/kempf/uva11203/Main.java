package com.kempf.uva11203;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			String me = reader.readln().trim();

			if ( malformed( me ) ) {
				System.out.println( "no-theorem" );
			} else {
				QCount count = new QCount( me );
				boolean isTheorem = false;

				for ( int px = 0; px < 50 && !isTheorem; ++px ) {
					for ( int ax = 0; ax < 50 && !isTheorem; ++ax ) {
						int left = ax;
						int mid = 1 + px;
						int right = ax + px + 1;

						if ( count.left == left && count.mid == mid && count.right == right ) {
							isTheorem = true;
						}
					}
				}

				if ( isTheorem ) {
					System.out.println( "theorem" );
				} else {
					System.out.println( "no-theorem" );
				}
			}
		}
	}

	private boolean malformed( String me ) {
		return !me.matches( "^[?]++M[?]++E[?]++$" );
	}

	private static class QCount {
		private int left;
		private int mid;
		private int right;

		public QCount( String me ) {
			boolean haveM = false;
			boolean haveE = false;

			for ( char ch : me.toCharArray() ) {
				if ( ch == '?' ) {
					if ( !haveM ) {
						++left;
					} else if ( haveM && !haveE ) {
						++mid;
					} else {
						++right;
					}
				} else if ( ch == 'M' ) {
					haveM = true;
				} else if ( ch == 'E' ) {
					haveE = true;
				}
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
