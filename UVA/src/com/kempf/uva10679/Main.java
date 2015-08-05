package com.kempf.uva10679;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int k = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 16384 );

		for ( int i = 0; i < k; ++i ) {
			char[] text = reader.readln().toCharArray();

			int q = reader.nextInt();
			for ( int j = 0; j < q; ++j ) {
				char[] target = reader.readln().toCharArray();

				if ( contains( text, target ) ) {
					buffer.append( "y\n" );
				} else {
					buffer.append( "n\n" );
				}
			}
		}

		System.out.print( buffer );
	}

	private boolean contains( char[] text, char[] target ) {
		int textLen = text.length;
		int targLen = target.length;

		int textHash = hash( text, 0, targLen );
		int targHash = hash( target, 0, targLen );

		if ( textHash == targHash && matched( text, target, targLen - 1 ) ) {
			return true;
		}

		for ( int i = targLen - 1; i < textLen; ++i ) {
			if ( textHash == targHash ) {
				if ( matched( text, target, i ) ) {
					return true;
				}
			}

			textHash -= text[i - targLen + 1];

			if ( i + 1 < textLen ) {
				textHash += text[i + 1];
			}
		}

		return false;
	}

	private boolean matched( char[] text, char[] targ, int eidx ) {
		for ( int i = targ.length - 1; i >= 0; --i ) {
			if ( targ[i] != text[eidx] ) {
				return false;
			}
			--eidx;
		}

		return true;
	}

	private int hash( char[] str, int sidx, int eidx ) {
		int hash = 0;

		for ( int i = sidx; i < eidx; ++i ) {
			hash += str[i];
		}

		return hash;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
