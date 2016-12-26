package com.kempf.algo.worldcode.sprint8.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Set<Integer> scoreSet = new HashSet<Integer>();
		int P = reader.nextInt();

		for ( int p = 0; p < P; ++p ) {
			scoreSet.add( reader.nextInt() );
		}

		List<Integer> sl = new ArrayList<Integer>( scoreSet );
		Collections.sort( sl );
		int[] scs = new int[ sl.size() ];
		for ( int i = 0; i < sl.size(); ++i ) {
			scs[i] = sl.get( i );
		}

		int places = sl.size();
		int S = reader.nextInt();
		for ( int s = 0; s < S; ++s ) {
			int a = reader.nextInt();
			int targ = Arrays.binarySearch( scs, a );

			if ( targ >= 0 ) {
				buffer.append( places - targ );
			} else {
				int appendLoc = -( targ + 1 );
				if ( appendLoc == 0 ) {
					buffer.append( places + 1 );
				} else if ( appendLoc == sl.size() ) {
					buffer.append( 1 );
				} else {
					buffer.append( places - appendLoc + 1 );
				}
			}

			buffer.append( '\n' );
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
