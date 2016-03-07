package com.kempf.uva583;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		List<Integer> facts = new ArrayList<Integer>();

		while ( ( N = reader.nextInt() ) != 0 ) {
			boolean neg = N < 0;
			buffer.append( N ).append( " =" );

			if ( neg ) {
				N = -N;
			}

			facts.clear();
			facts.add( N );

			boolean factored = true;
			while ( factored ) {
				factored = false;

				for ( int i = 0; i < facts.size(); ++i ) {
					int n = facts.remove( i );
					boolean addBack = true;

					int max = (int) Math.ceil( Math.sqrt( n ) );
					for ( int f = 2; f <= max; ++f ) {
						if ( n % f == 0 ) {
							if ( n == 2 ) {
								continue;
							}

							facts.add( n / f );
							facts.add( f );
							--i;
							factored = true;
							addBack = false;
							break;
						}
					}

					if ( addBack ) {
						facts.add( n );
					}
				}
			}

			if ( neg ) {
				facts.add( -1 );
			}
			Collections.sort( facts );
			for ( int i = 0, lim = facts.size(); i < lim; ++i ) {
				buffer.append( ' ' ).append( facts.get( i ) );

				if ( i < lim - 1 ) {
					buffer.append( " x" );
				}
			}

			buffer.append( '\n' );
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
