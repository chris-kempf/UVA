package com.kempf.algo.worldcode.sprint7.G;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private char[] s;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int Q = reader.nextInt();
		s = reader.readln().trim().toCharArray();

		for ( int q = 0; q < Q; ++q ) {
			int start = reader.nextInt() - 1;
			int end = reader.nextInt() - 1;
			int len = end - start + 1;

			if ( len == 1 ) {
				buffer.append( N ).append( '\n' );
			} else {
				int[] mainIndex = new int[ len ];
				int[] similarIndex = new int[ len ];
				index( mainIndex, start, start + len );
				int similars = 0;

				for ( int i = 0; i <= N - len; ++i ) {
					index( similarIndex, i, i + len );

					if ( Arrays.equals( mainIndex, similarIndex ) ) {
						++similars;
					}
				}

				buffer.append( similars ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void index( int[] idx, int start, int end ) {
		int[] names = new int[ 10 ];
		Arrays.fill( names, -1 );
		int nextName = 0;
		int indexIdx = 0;

		for ( int i = start; i < end; ++i ) {
			char c = s[i];
			int id = c - 'a';
			int n = names[id];

			if ( n == -1 ) {
				names[id] = nextName++;
				n = names[id];
			}

			idx[indexIdx++] = n;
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
		new Solution().solve();
	}

}
