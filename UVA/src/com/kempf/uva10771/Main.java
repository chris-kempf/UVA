package com.kempf.uva10771;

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

		while ( true ) {
			int n = reader.nextInt();
			int m = reader.nextInt();
			int k = reader.nextInt();

			if ( m == 0 && n == 0 && k == 0 ) {
				break;
			}

			sacrifice( n, m, k );
		}

		System.out.print( buffer );
	}

	private void sacrifice( int m, int n, int k ) {
		List<Tribe> ring = seed( m, n );
		int idx = 0;

		while ( ring.size() > 1 ) {
			idx += ( k - 1 );
			idx %= ring.size();

			Tribe t1 = ring.remove( idx );

			idx += ( k - 1 );
			idx %= ring.size();
			Tribe t2 = ring.remove( idx );

			if ( t1 == t2 ) {
				ring.add( idx, Tribe.G );
			} else {
				ring.add( idx, Tribe.K );
			}
		}

		buffer.append( ring.get( 0 ) == Tribe.K ? "Keka" : "Gared" ).append( '\n' );
	}

	private List<Tribe> seed( int m, int n ) {
		List<Tribe> t = new ArrayList<Tribe>( m + n );

		for ( int i = 0; i < m; ++i ) {
			t.add( Tribe.G );
		}

		for ( int i = 0; i < n; ++i ) {
			t.add( Tribe.K );
		}

		return t;
	}

	private static enum Tribe {
		G, K;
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
		new Main().solve();
	}

}
