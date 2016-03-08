package com.kempf.uva10190;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<Integer> seq = new ArrayList<Integer>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int n = reader.nextInt();

			if ( n == -1 ) {
				break;
			}

			int m = reader.nextInt();
			seq.clear();

			if ( ( m == 1 && n == 1 ) || m == 0 || n == 0 || n % m != 0 || m == 1 ) {
				buffer.append( "Boring!\n" );
			} else {
				seq.add( n );

				while ( n > 1 ) {
					n /= m;

					if ( n != 1 && n % m != 0 ) {
						seq.clear();
						break;
					}

					seq.add( n );
				}

				if ( seq.size() == 0 ) {
					buffer.append( "Boring!\n" );
				} else {
					for ( int i = 0, lim = seq.size(); i < lim; ++i ) {
						buffer.append( seq.get( i ) );

						if ( i < lim - 1 ) {
							buffer.append( ' ' );
						}
					}

					buffer.append( '\n' );
				}
			}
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
