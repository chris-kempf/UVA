package com.kempf.uva10152;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<String> original = new ArrayList<String>();
		List<String> desired = new ArrayList<String>();

		for ( int i = 0; i < cases; ++i ) {
			int tc = reader.nextInt();
			original.clear();

			for ( int j = 0; j < tc; ++j ) {
				original.add( reader.readln() );
			}

			for ( int j = 0; j < tc; ++j ) {
				desired.add( reader.readln() );
			}

			order( original, desired );
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void order( List<String> original, List<String> desired ) {
		int endIdx = original.size() - 1;

		for ( int i = endIdx; i >= 0; --i ) {
			String shell = desired.get( i );

			if ( !shell.equals( original.get( i ) ) ) {
				for ( int j = endIdx; j > 0; --j ) {
					if ( shell.equals( original.get( j ) ) ) {
						original.remove( j );
						original.add( 0, shell );
						buffer.append( shell ).append( '\n' );
						break;
					}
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
