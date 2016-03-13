package com.kempf.uva10326;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int deg;

		while ( ( deg = reader.nextInt() ) != -1 ) {
			Poly p = new Poly( 1, -reader.nextInt() );

			for ( int i = 1; i < deg; ++i ) {
				p = p.mult( new Poly( 1, -reader.nextInt() ) );
			}

			p.append( buffer );
			buffer.append( " = 0\n" );
		}

		System.out.print( buffer );
	}

	private static class Poly {
		private long[] exps;

		public Poly( long... exps ) {
			this.exps = exps;
		}

		public void append( StringBuilder buffer ) {
			int deg = degree();
			buffer.append( "x" ).append( deg > 1 ? "^" + deg : "" );
			--deg;

			for ( int i = 1; i < exps.length; ++i ) {
				if ( exps[i] != 0 ) {
					buffer.append( ' ' ).append( exps[i] < 0 ? '-' : '+' ).append( ' ' );

					long x = Math.abs( exps[i] );
					if ( deg > 1 ) {
						buffer.append( x > 1 ? x : "" ).append( "x^" ).append( deg );
					} else if ( deg == 1 ) {
						buffer.append( x > 1 ? x : "" ).append( "x" );
					} else {
						buffer.append( Math.abs( exps[i] ) );
					}
				}

				--deg;
			}

			if ( exps[degree()] == 0 ) {
				buffer.append( " + 0" );
			}
		}

		public int degree() {
			return exps.length - 1;
		}

		public Poly mult( Poly other ) {
			long[] mult = new long[ degree() + 2 ];

			System.arraycopy( exps, 0, mult, 0, exps.length );
			for ( int i = 1; i < mult.length; ++i ) {
				mult[i] += exps[i - 1] * other.exps[1];
			}

			return new Poly( mult );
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
