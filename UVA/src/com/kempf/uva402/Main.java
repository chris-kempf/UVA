package com.kempf.uva402;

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
		int[] deck = new int[ 20 ];
		int serial = 1;

		while ( ( N = reader.nextInt() ) != -1 ) {
			buffer.append( "Selection #" ).append( serial++ ).append( '\n' );
			int lucky = reader.nextInt();

			for ( int i = 0; i < deck.length; ++i ) {
				deck[i] = reader.nextInt();
			}

			List<Integer> line = line( N );
			int idx = 0;
			while ( idx < 20 && line.size() > lucky ) {
				int k = deck[idx++];
				int kill = 0;

				while ( kill < line.size() && line.size() > lucky ) {
					kill += k - 1;

					if ( kill < line.size() ) {
						line.remove( kill );
					}
				}
			}

			for ( int i = 0, lim = line.size(); i < lim; ++i ) {
				buffer.append( line.get( i ) );
				if ( i < lim - 1 ) {
					buffer.append( ' ' );
				}
			}

			buffer.append( "\n\n" );
		}

		System.out.print( buffer );
	}

	private List<Integer> line( int N ) {
		List<Integer> line = new ArrayList<Integer>( N );

		for ( int i = 1; i <= N; ++i ) {
			line.add( i );
		}

		return line;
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
