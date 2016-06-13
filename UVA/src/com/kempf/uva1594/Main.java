package com.kempf.uva1594;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int len = reader.nextInt();
			int[] ducci = new int[ len ];

			for ( int j = 0; j < len; ++j ) {
				ducci[j] = reader.nextInt();
			}

			Ducci d = new Ducci( ducci );
			if ( d.zeros ) {
				buffer.append( "ZERO\n" );
			} else {
				Set<Ducci> duccis = new HashSet<Ducci>();
				duccis.add( d );
				boolean loop = false;
				int j = 0;

				for ( ; j < 1000; ++j ) {
					d = d.next();

					if ( d.zeros ) {
						break;
					} else if ( !duccis.add( d ) ) {
						loop = true;
					}
				}

				if ( loop || j == 1000 ) {
					buffer.append( "LOOP\n" );
				} else {
					buffer.append( "ZERO\n" );
				}
			}
		}

		System.out.print( buffer );
	}

	private static class Ducci {
		private int[] seq;
		private boolean zeros;

		public Ducci( int[] seq ) {
			this.seq = seq;

			zeros = true;
			for ( int d : seq ) {
				if ( d != 0 ) {
					zeros = false;
				}
			}
		}

		public Ducci( int[] seq, boolean zeros ) {
			this.seq = seq;
			this.zeros = zeros;
		}

		public Ducci next() {
			int[] next = new int[ seq.length ];
			int len = seq.length;
			boolean zeros = true;

			for ( int i = 0; i < next.length; ++i ) {
				next[i] = Math.abs( seq[i] - seq[( i + 1 ) % len] );

				if ( next[i] != 0 ) {
					zeros = false;
				}
			}

			return new Ducci( next, zeros );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( seq );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Ducci other = (Ducci) obj;
			if ( !Arrays.equals( seq, other.seq ) )
				return false;
			return true;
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
