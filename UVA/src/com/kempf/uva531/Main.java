package com.kempf.uva531;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 16384 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			List<String> toks1 = loadUntilHash( reader );
			if ( toks1 == null ) {
				break;
			}

			List<String> toks2 = loadUntilHash( reader );
			if ( toks2 == null ) {
				break;
			}

			process( toks1, toks2 );
		}

		System.out.print( buffer );
	}

	private List<String> loadUntilHash( InputReader reader ) throws IOException {
		List<String> words = new ArrayList<String>();
		String next;

		while ( true ) {
			next = reader.readln();

			if ( next == null || "doof".equals( next ) ) {
				return null;
			}

			next = next.trim();
			if ( "#".equals( next ) ) {
				break;
			} else {
				aux.setLength( 0 );

				for ( char c : next.toLowerCase().toCharArray() ) {
					if ( c != ' ' ) {
						aux.append( c );
					} else {
						if ( aux.length() > 0 ) {
							words.add( aux.toString() );
						}

						aux.setLength( 0 );
					}
				}

				if ( aux.length() > 0 ) {
					words.add( aux.toString() );
				}
			}
		}

		return words;
	}

	private void process( List<String> toks1, List<String> toks2 ) {
		Stack<String> commonWords = new Stack<String>();
		int M = toks1.size();
		int N = toks2.size();
		int[][] grid = lcs( toks1, toks2, M, N );

		int m = M;
		int n = N;
		int num = grid[m][n];

		while ( num > 0 ) {
			if ( grid[m - 1][n] == grid[m][n] ) {
				--m;
			} else if ( grid[m][n - 1] == grid[m][n] ) {
				--n;
			} else if ( grid[m][n] == grid[m - 1][n - 1] ) {
				--m;
				--n;
			} else {
				--m;
				--n;
				commonWords.push( toks1.get( m ) );
				--num;
			}
		}

		output( commonWords );
	}

	private void output( Stack<String> commonWords ) {
		boolean appendedOne = false;

		while ( !commonWords.isEmpty() ) {
			if ( appendedOne ) {
				buffer.append( ' ' );
			}

			buffer.append( commonWords.pop() );
			appendedOne = true;
		}

		if ( appendedOne ) {
			buffer.append( '\n' );
		}
	}

	private int[][] lcs( List<String> toks1, List<String> toks2, int M, int N ) {
		int[][] grid = new int[ M + 1 ][ N + 1 ];

		for ( int m = 1; m <= M; ++m ) {
			String mstr = toks1.get( m - 1 );

			for ( int n = 1; n <= N; ++n ) {
				String nstr = toks2.get( n - 1 );

				if ( mstr.equals( nstr ) ) {
					grid[m][n] = grid[m - 1][n - 1] + 1;
				} else {
					grid[m][n] = Math.max( grid[m - 1][n], grid[m][n - 1] );
				}
			}
		}

		return grid;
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
