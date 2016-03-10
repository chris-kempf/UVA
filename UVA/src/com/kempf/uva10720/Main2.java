package com.kempf.uva10720;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Integer> degs = new ArrayList<Integer>();

		int V;
		while ( ( V = reader.nextInt() ) > 0 ) {
			degs.clear();
			boolean graph = true;
			int dis = 0;
			int edges = 0;
			int maxDegree = V - 1;

			for ( int i = 0; i < V; ++i ) {
				int deg = reader.nextInt();
				degs.add( deg );

				if ( deg < 0 || deg > maxDegree ) {
					graph = false;
				} else if ( deg == 0 ) {
					++dis;
				} else {
					edges += deg;
				}
			}

			if ( graph ) {
				if ( edges % 2 != 0 ) {
					graph = false;
				} else {
					int vertWithEdges = V - dis;

					if ( vertWithEdges > 0 ) {
						int max = vertWithEdges * ( vertWithEdges - 1 );

						if ( edges > max ) {
							graph = false;
						}

						for ( int e : degs ) {
							if ( e > vertWithEdges - 1 ) {
								graph = false;
							}
						}
					}
				}
			}

			if ( graph ) {
				buffer.append( "Possible\n" );
			} else {
				buffer.append( "Not possible\n" );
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return 0;
			}

			return Long.parseLong( next );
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
		new Main2().solve();
	}

}
