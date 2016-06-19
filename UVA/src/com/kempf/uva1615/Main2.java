package com.kempf.uva1615;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			int L = reader.nextInt();

			if ( L == -1 ) {
				break;
			}

			int D = reader.nextInt();
			int P = reader.nextInt();

			List<Point> ps = new ArrayList<Point>( P );
			for ( int p = 0; p < P; ++p ) {
				ps.add( new Point( reader.nextInt(), reader.nextInt() ) );
			}

			Collections.sort( ps );

			int exits = 0;
			for ( int p = 0; p < P; ++p ) {
				Point start = ps.get( p );
				int covered = 1;

				for ( int off = 1; p + off < P; ++off ) {
					Point end = ps.get( p + off );
					Point exit = new Point( ( end.x + start.x ) / 2.0, 0.0 );
					boolean coverAll = true;

					for ( int pidx = p; pidx <= p + off; ++pidx ) {
						double d = exit.dist( ps.get( pidx ) );
						if ( d > D ) {
							coverAll = false;
							break;
						}
					}

					if ( coverAll ) {
						++covered;
					} else {
						break;
					}
				}
				++exits;
				p += ( covered - 1 );
			}

			buffer.append( exits ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Point implements Comparable<Point> {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
		}

		@Override
		public int compareTo( Point o ) {
			return (int) ( x - o.x );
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
		new Main2().solve();
	}

}
