package com.kempf.algo.worldcode.woc32.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int C = reader.nextInt();
		int B = reader.nextInt();

		int[] cs = new int[ C ];
		for ( int c = 0; c < C; ++c ) {
			cs[c] = reader.nextInt();
		}

		int[] bs = new int[ B ];
		for ( int b = 0; b < B; ++b ) {
			bs[b] = reader.nextInt();
		}

		List<Award> as = awards( reader, C, B );
		int candies = 0;
		Set<Integer>[] used = placed( B );

		for ( Award a : as ) {
			if ( cs[a.color] > 0 && !used[a.box].contains( a.color ) ) {
				int utility = a.award - penalty( used[a.box].size() + 1, bs[a.box] );

				if ( utility > 0 ) {
					candies += utility;
					used[a.box].add( a.color );
					--cs[a.color];
				}
			}
		}

		System.out.println( candies );
	}

	private int penalty( int used, int cap ) {
		if ( used > cap ) {
			return ( used - cap ) * ( used - cap );
		}

		return 0;
	}

	@SuppressWarnings( "unchecked" )
	private Set<Integer>[] placed( int B ) {
		Set<Integer>[] ps = new Set[ B ];

		for ( int b = 0; b < B; ++b ) {
			ps[b] = new HashSet<Integer>();
		}

		return ps;
	}

	private List<Award> awards( InputReader reader, int C, int B ) {
		List<Award> awards = new ArrayList<Award>();

		for ( int c = 0; c < C; ++c ) {
			for ( int b = 0; b < B; ++b ) {
				awards.add( new Award( c, b, reader.nextInt() ) );
			}
		}

		Collections.sort( awards );
		return awards;
	}

	private static class Award implements Comparable<Award> {
		private int color;
		private int box;
		private int award;

		public Award( int color, int box, int award ) {
			this.color = color;
			this.box = box;
			this.award = award;
		}

		@Override
		public int compareTo( Award o ) {
			return o.award - award;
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
