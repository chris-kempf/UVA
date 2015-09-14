package com.kempf.uva11678;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		Set<Integer> As = new HashSet<Integer>();
		Set<Integer> Bs = new HashSet<Integer>();

		while ( true ) {
			int A = reader.nextInt();
			int B = reader.nextInt();

			if ( A == 0 && B == 0 ) {
				break;
			}

			As.clear();
			Bs.clear();

			for ( int i = 0; i < A; ++i ) {
				As.add( reader.nextInt() );
			}

			for ( int i = 0; i < B; ++i ) {
				Bs.add( reader.nextInt() );
			}

			int possibleATrades = 0;
			for ( int Ac : As ) {
				if ( !Bs.contains( Ac ) ) {
					++possibleATrades;
				}
			}

			int possibleBTrades = 0;
			for ( int Bc : Bs ) {
				if ( !As.contains( Bc ) ) {
					++possibleBTrades;
				}
			}

			buffer.append( Math.min( possibleATrades, possibleBTrades ) ).append( '\n' );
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
