package com.kempf.algo.codeforces.c300;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class D {

	public void solve() throws IOException {
		String input;
		while ( ( input = D.readln() ) != null ) {
			int N = Integer.parseInt( input.trim() );
			char[][] board = new char[ N ][];

			for ( int i = 0; i < N; ++i ) {
				board[i] = D.readln().toCharArray();
			}
		}
	}

	private void process( char[][] bo, int N ) {
		for ( int dx = -N; dx <= N; ++dx ) {
			for ( int dy = -N; dy <= N; ++dy ) {

			}
		}
	}

	private boolean[][] attacked( char[][] bo ) {
		boolean[][] attacked = new boolean[ bo.length ][];

		for ( int r = 0; r < bo.length; ++r ) {
			attacked[r] = new boolean[ bo.length ];

			for ( int c = 0; c < bo.length; ++c ) {
				if ( bo[r][c] == 'x' ) {
					attacked[r][c] = true;
				}
			}
		}

		return attacked;
	}

	private boolean valid( char[][] bo, int dx, int dy ) {
		boolean[][] at = attacked( bo );

		for ( int r = 0; r < bo.length; ++r ) {
			for ( int c = 0; c < bo.length; ++c ) {
				if ( bo[r][c] == 'o' ) {
                      
				}
			}
		}

		return false;
	}

	private boolean cleared( boolean[][] at ) {
		for ( int r = 0; r < at.length; ++r ) {
			for ( int c = 0; c < at.length; ++c ) {
                  if ( at[r][c] ) {
                	  return true;
                  }
			}
		}
		
		return false;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		D solver = new D();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
