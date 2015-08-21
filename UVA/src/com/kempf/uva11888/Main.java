package com.kempf.uva11888;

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
			char[] pal = reader.next().toCharArray();
			Drome type = Drome.simple;

			for ( int mid = 0; mid < pal.length - 1; ++mid ) {
				if ( isPartialPal( pal, 0, mid ) && isPartialPal( pal, mid + 1, pal.length - 1 ) ) {
					type = Drome.alindrome;
					break;
				}
			}

			if ( type == Drome.simple ) {
				if ( isPal( pal ) ) {
					type = Drome.palindrome;
				}
			}

			System.out.println( type );
		}
	}

	private boolean isPal( char[] cs ) {
		int len = cs.length;
		int lim = len / 2;

		for ( int i = 0; i <= lim; ++i ) {
			if ( cs[i] != cs[len - i - 1] ) {
				return false;
			}
		}

		return true;
	}

	private boolean isPartialPal( char[] cs, int start, int end ) {
		int len = end - start + 1;
		int endIdx = end;

		if ( endIdx < 0 ) {
			return true;
		}

		for ( int i = start, lim = start + len / 2; i <= lim; ++i ) {
			if ( cs[i] != cs[endIdx] ) {
				return false;
			}
			--endIdx;
		}

		return true;
	}

	private static enum Drome {
		simple,
		alindrome,
		palindrome;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ), 65556 );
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
