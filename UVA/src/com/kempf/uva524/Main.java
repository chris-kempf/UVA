package com.kempf.uva524;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		StringBuilder buffer = new StringBuilder( 8096 );
		int caseId = 1;

		while ( ( N = reader.nextInt() ) != -1 ) {
			if ( caseId > 1 ) {
				buffer.append( '\n' );
			}
			
			int[] ring = new int[ N ];
			ring[0] = 1;
			Set<Integer> used = new HashSet<Integer>();
			used.add( 1 );
			buffer.append( "Case " ).append( caseId++ ).append( ":\n" );
			rings( 1, used, ring, N, buffer );
		}

		System.out.print( buffer );
	}

	private void rings( int idx, Set<Integer> used, int[] ring, int N, StringBuilder buffer ) {
		if ( idx == N ) {
			if ( prime( ring[0] + ring[N - 1] ) ) {
				append( ring, buffer );
			}
		} else {
			int prev = ring[idx - 1];

			for ( int i = 0; i < N; ++i ) {
				if ( !used.contains( i + 1 ) ) {
					int sum = prev + i + 1;

					if ( prime( sum ) ) {
						ring[idx] = i + 1;
						used.add( i + 1 );
						rings( idx + 1, used, ring, N, buffer );
						used.remove( i + 1 );
					}
				}
			}
		}
	}

	private void append( int[] ring, StringBuilder buffer ) {
		for ( int i = 0; i < ring.length; ++i ) {
			if ( i > 0 ) {
				buffer.append( ' ' );
			}

			buffer.append( ring[i] );
		}

		buffer.append( '\n' );
	}

	private boolean prime( int n ) {
		return n == 2 || n == 3 || n == 5 || n == 7 || n == 11 || n == 13 || n == 17 || n == 19 || n == 23 || n == 29 || n == 31;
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
