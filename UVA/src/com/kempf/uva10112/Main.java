package com.kempf.uva10112;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String[] n = new String[ 20 ];
		Point[] p = new Point[ 20 ];
		String[] power = new String[ 3 ];

		int T;
		while ( ( T = reader.nextInt() ) != 0 ) {
			for ( int i = 0; i < T; ++i ) {
				n[i] = reader.next();
				p[i] = new Point( reader.nextInt(), reader.nextInt() );
			}

			double area = 0.0;

			for ( int i = 0; i < T; ++i ) {
				for ( int j = i + 1; j < T; ++j ) {
					for ( int k = j + 1; k < T; ++k ) {
						double cur = area( p[i], p[j], p[k] );

						if ( cur > area ) {
							boolean empty = true;

							for ( int z = 0; z < T; ++z ) {
								if ( z != i && z != j && z != k ) {
									double withZ = area( p[i], p[z], p[j] ) + area( p[j], p[z], p[k] ) + area( p[k], p[z], p[i] );
									if ( Math.abs( withZ - cur ) < EPS ) {
										empty = false;
										break;
									}
								}
							}

							if ( empty ) {
								area = cur;
								power[0] = n[i];
								power[1] = n[j];
								power[2] = n[k];
							}
						}
					}
				}
			}
			Arrays.sort( power );
			buffer.append( power[0] ).append( power[1] ).append( power[2] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private double area( Point p1, Point p2, Point p3 ) {
		return Math.abs( 0.5 * ( ( p3.y - p1.y ) * ( p2.x - p1.x ) - ( p2.y - p1.y ) * ( p3.x - p1.x ) ) );
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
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
