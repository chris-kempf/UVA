package com.kempf.algo.worldcode.dojo.pi;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			char[] pal = reader.readln().trim().toCharArray();
			int mid = pal.length / 2;
			int eidx = pal.length - 1;
			int ans = -1;

			for ( int i = 0; i <= mid; ++i ) {
				if ( pal[i] != pal[eidx] ) {
					if ( palWithIdxRemoved( pal, i ) ) {
						ans = i;
					} else {
						ans = eidx;
					}

					break;
				}

				--eidx;
			}

			buffer.append( ans ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private boolean palWithIdxRemoved( char[] pal, int idx ) {
		int compsNeeded = ( pal.length - 1 ) / 2;
		int comps = 0;
		int i = idx == 0 ? 1 : 0;
		int eidx = pal.length - 1;

		while ( comps < compsNeeded ) {
			if ( pal[i] != pal[eidx] ) {
				return false;
			}

			++comps;
			++i;

			if ( i == idx ) {
				++i;
			}

			--eidx;
			if ( eidx == idx ) {
				--eidx;
			}
		}

		return true;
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
