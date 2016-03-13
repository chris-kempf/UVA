package com.kempf.uva440;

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
		int N;
		int[] ms = ms();

		while ( ( N = reader.nextInt() ) != 0 ) {
			buffer.append( ms[N] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[] ms() {
		int[] ms = new int[ 151 ];
		ArrayList<Integer> ns = new ArrayList<Integer>();

		for ( int n = 3; n < 151; ++n ) {
			for ( int m = 2;; ++m ) {
				ns( n, ns );

				int i = 0;
				while ( ns.size() > 1 ) {
					i += ( m - 1 );
					i %= ns.size();

					int rem = ns.remove( i );
					if ( rem == 2 ) {
						break;
					}
				}

				if ( ns.size() == 1 && ns.get( 0 ) == 2 ) {
					ms[n] = m;
					break;
				}
			}
		}

		return ms;
	}

	private void ns( int n, List<Integer> ns ) {
		ns.clear();

		for ( int i = 2; i <= n; ++i ) {
			ns.add( i );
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
