package com.kempf.uva736;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder ansBuffer = new StringBuilder( 16384 );
		StringBuilder wordBuffer = new StringBuilder( 128 );
		int cases = reader.nextInt();
		reader.readln();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				ansBuffer.append( '\n' );
			}

			int N = reader.nextInt();
			char[][] grid = new char[ N ][];

			for ( int j = 0; j < N; ++j ) {
				grid[j] = reader.readln().toCharArray();
			}

			while ( true ) {
				String search = reader.readln();

				if ( search == null || search.isEmpty() ) {
					break;
				}

				ansBuffer.append( '\n' );
				find( grid, search, N, ansBuffer, wordBuffer );
			}
		}

		System.out.print( ansBuffer );
	}

	private void find( char[][] grid, String word, int N, StringBuilder ansBuffer, StringBuilder wordBuffer ) {
		ansBuffer.append( word ).append( '\n' );
		boolean foundOne = false;

		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				if ( find( grid, word, N, r, c, ansBuffer, wordBuffer ) ) {
					foundOne = true;
				}
			}
		}

		if ( !foundOne ) {
			ansBuffer.append( "not found\n" );
		}
	}

	private boolean find( char[][] grid, String word, int N, int r, int c, StringBuilder buffer, StringBuilder wordBuffer ) {
		boolean found = false;

		for ( Dir dir : Dir.values() ) {
			wordBuffer.setLength( 0 );

			for ( int del = 0;; ++del ) {
				int nr = r + dir.dr * del;
				int nc = c + dir.dc * del;

				if ( nr >= 0 && nr < N && nc >= 0 && nc < N ) {
					if ( del == 0 && grid[nr][nc] == ' ' ) {
						break;
					}

					if ( grid[nr][nc] != ' ' ) {
						wordBuffer.append( grid[nr][nc] );
						String cur = wordBuffer.toString();

						if ( cur.equals( word ) ) {
							found = true;
							buffer.append( '(' ).append( r + 1 ).append( ',' ).append( c + 1 ).append( ')' ).append( " - " ).append( dir )
									.append( '\n' );
							break;
						}

						if ( !word.startsWith( cur ) ) {
							break;
						}
					}
				} else {
					break;
				}
			}
		}

		return found;
	}

	private static enum Dir {
		N(
				-1,
				0 ),
		NE(
				-1,
				1 ),
		E(
				0,
				1 ),
		SE(
				1,
				1 ),
		S(
				1,
				0 ),
		SW(
				1,
				-1 ),
		W(
				0,
				-1 ),
		NW(
				-1,
				-1 );

		private int dr;
		private int dc;

		private Dir( int dr, int dc ) {
			this.dr = dr;
			this.dc = dc;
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
