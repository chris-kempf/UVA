package com.kempf.algo.worldcode.sprint4.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private StringBuilder aux = new StringBuilder( 1000 );
	private Set<String> paths = new HashSet<String>();

	private int N;
	private char[][] grid;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int P = reader.nextInt();

		for ( int p = 0; p < P; ++p ) {
			N = reader.nextInt();
			grid = new char[ 2 ][];
			paths.clear();

			grid[0] = reader.readln().trim().toCharArray();
			grid[1] = reader.readln().trim().toCharArray();
			find();

			grid[0] = rev( grid[0] );
			grid[1] = rev( grid[1] );
			find();

			for ( String s : paths ) {
				System.out.println( s );
			}
			buffer.append( paths.size() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private char[] rev( char[] src ) {
		char[] rev = new char[ src.length ];
		int idx = src.length - 1;

		for ( int i = 0; i < src.length; ++i ) {
			rev[i] = src[idx--];
		}

		return rev;
	}

	private void find() {
		StringBuilder local = new StringBuilder( N * 2 );
		StringBuilder combiner = new StringBuilder( N * 2 );

		int r;
		for ( int c = 0; c < N; ++c ) {
			if ( c % 2 == 0 ) {
				r = 0;
			} else {
				r = 1;
			}

			local.append( grid[r][c] );
			combiner.setLength( 0 );
			combiner.append( local );
			combiner.append( pathBack( r, c, true ) );
			paths.add( combiner.toString() );

			++r;
			local.append( grid[r % 2][c] );
			combiner.setLength( 0 );
			combiner.append( local );
			combiner.append( pathBack( r % 2, c, false ) );
			paths.add( combiner.toString() );
		}
	}

	private String pathBack( int r, int c, boolean includeC ) {
		aux.setLength( 0 );

		for ( int col = c + 1; col < N; ++col ) {
			aux.append( grid[r][col] );
		}

		if ( r == 0 ) {
			r = 1;
		} else {
			r = 0;
		}

		if ( includeC ) {
			--c;
		}

		for ( int col = N - 1; col > c; --col ) {
			aux.append( grid[r][col] );
		}

		return aux.toString();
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
		new Solution().solve();
	}

}
