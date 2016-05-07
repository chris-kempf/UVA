package com.kempf.uva1595;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Point> ps = new ArrayList<Point>();

		for ( int i = 0; i < cases; ++i ) {
			ps.clear();
			int P = reader.nextInt();
			long totalX = 0;

			for ( int p = 0; p < P; ++p ) {
				Point next = new Point( reader.nextInt(), reader.nextInt() );
				ps.add( next );
				totalX += next.x;
			}

			double xCenter = (double) totalX / P;
			boolean[] used = new boolean[ P ];
			boolean matched = true;

			for ( int p1 = 0; p1 < P; ++p1 ) {
				if ( !used[p1] ) {
					matched = false;
					Point needMatch = ps.get( p1 );

					if ( Math.abs( needMatch.x - xCenter ) < EPS ) {
						matched = true;
					} else {
						double offCenter = needMatch.x - xCenter;
						for ( int p2 = p1 + 1; p2 < P && !matched; ++p2 ) {
							if ( !used[p2] ) {
								Point match = ps.get( p2 );

								if ( needMatch.y == match.y ) {
									if ( Math.abs( ( match.x + offCenter ) - xCenter ) < EPS ) {
										matched = true;
										used[p2] = true;
									}
								}
							}
						}
					}

					if ( !matched ) {
						break;
					}
				}
			}

			if ( matched ) {
				buffer.append( "YES\n" );
			} else {
				buffer.append( "NO\n" );
			}

		}
		System.out.print( buffer );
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
