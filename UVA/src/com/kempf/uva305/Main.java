package com.kempf.uva305;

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
		int[] ms = precalc();
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			buffer.append( ms[N] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[] precalc() {
		int[] ms = new int[ 14 ];
		ms[1] = 2;

		for ( int k = 2; k < ms.length; ++k ) {
			List<J> ring = ring( k );
			List<J> cur = new ArrayList<J>( k * 2 );

			boolean killedBadGuys = false;
			for ( int m = 2; !killedBadGuys; ++m ) {
				cur.clear();
				cur.addAll( ring );
				int killed = 0;

				int idx = 0;
				while ( true ) {
					idx += m - 1;
					idx %= cur.size();
					J next = cur.get( idx );

					if ( next == J.G ) {
						if ( killed == k ) {
							ms[k] = m;
							killedBadGuys = true;
						}
						break;
					} else {
						cur.remove( idx );
						++killed;
					}
				}
			}
		}

		return ms;
	}

	private List<J> ring( int k ) {
		List<J> ring = new ArrayList<J>();

		for ( J j : J.values() ) {
			for ( int i = 0; i < k; ++i ) {
				ring.add( j );
			}
		}

		return ring;
	}

	private static enum J {
		G, B;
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
