package com.kempf.uva10382;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-7;
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int n = reader.nextInt();

			if ( n == -1 ) {
				break;
			}

			double length = reader.nextInt();
			double width = reader.nextInt();

			List<Sprinkler> sprinklers = new ArrayList<Sprinkler>();
			for ( int i = 0; i < n; ++i ) {
				sprinklers.add( new Sprinkler( reader.nextDouble(), reader.nextDouble(), width ) );
			}

			Collections.sort( sprinklers );

			if ( n == 0 ) {
				buffer.append( -1 ).append( '\n' );
			} else {
				Sprinkler cur = sprinklers.get( 0 );

				if ( cur.leftx > 0.0 || sprinklers.get( n - 1 ).rightx < length ) {
					buffer.append( -1 ).append( '\n' );
				} else {
					int needed = 1;
					double x = cur.rightx;
                    int idx = 1;
                    
					for ( int i = 1; i < n; ++i ) {
						Sprinkler next = sprinklers.get( i );
						
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private static class Sprinkler implements Comparable<Sprinkler> {
		private double x;
		private double r;
		private double leftx;
		private double rightx;

		public Sprinkler( double x, double r, double width ) {
			this.x = x;
			this.r = r;

			init( width );
		}

		private void init( double width ) {
			double delx = Math.sqrt( r * r - ( width / 2.0 ) * ( width / 2.0 ) );
			leftx = x - delx;
			rightx = x + delx;
		}

		@Override
		public int compareTo( Sprinkler o ) {
			double dif = leftx - o.leftx;

			if ( Math.abs( dif ) < EPS ) {
				return 0;
			}

			return dif < 0 ? -1 : 1;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
