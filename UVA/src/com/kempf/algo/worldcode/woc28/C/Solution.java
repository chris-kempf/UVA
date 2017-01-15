package com.kempf.algo.worldcode.woc28.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private static final int MOD = 1000000007;

	private int[] pows;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		String s = reader.readln().trim();

		char[] r = rev( s );
		pows = pows( 200001 );
		DigitManager digits = new DigitManager( r );
		RuleManager rules = new RuleManager();

		int ans = 0;
		for ( int i = 0; i < r.length; ++i ) {
			int bestMatch = -1;
			Rule matchedRule = null;

			for ( Rule rule : rules.getRules( r[i] ) ) {
				int matchIdx = digits.bestMatch( rule, i );

				if ( matchIdx != 0 ) {
					if ( bestMatch == -1 || matchIdx < bestMatch ) {
						matchedRule = rule;
						bestMatch = matchIdx;
					}
				}
			}

			if ( matchedRule != null ) {
                 int matches = pows[ N - bestMatch - 1 ];
			}
		}

		System.out.println( 0 );
	}

	private int[] pows( int N ) {
		int[] is = new int[ N ];
		int pow = 1;

		for ( int i = 0; i < is.length; ++i ) {
			is[i] = pow;
			pow *= 2;
			pow %= MOD;
		}

		return is;
	}

	private char[] rev( String s ) {
		char[] r = new char[ s.length() ];
		int N = s.length();
		int idx = N - 1;

		for ( int i = 0; i < N; ++i ) {
			r[idx++] = s.charAt( i );
		}

		return r;
	}

	protected static class RuleManager {
		private Rule[][] rules = new Rule[ 10 ][];

		public RuleManager() {
			init();
		}

		public Rule[] getRules( char d ) {
			return rules[d - '0'];
		}

		private void init() {
			rules[0] = new Rule[] { new Rule( 0, 0, OddEven.Even ), new Rule( 0, 4, OddEven.Even ), new Rule( 0, 8, OddEven.Even, 1 ),
					new Rule( 0, 2, OddEven.Odd ), new Rule( 0, 6, OddEven.Odd ) };
			rules[1] = new Rule[ 0 ];

			rules[2] = new Rule[] { new Rule( 2, 3, OddEven.Even ), new Rule( 2, 7, OddEven.Even ), new Rule( 2, 1, OddEven.Odd ),
					new Rule( 2, 5, OddEven.Odd ), new Rule( 2, 9, OddEven.Odd ) };
			rules[3] = new Rule[ 0 ];

			rules[4] = new Rule[] { new Rule( 4, 2, OddEven.Even ), new Rule( 4, 6, OddEven.Even ), new Rule( 4, 0, OddEven.Odd ),
					new Rule( 4, 4, OddEven.Odd ), new Rule( 4, 8, OddEven.Odd, 1 ) };
			rules[5] = new Rule[ 0 ];

			rules[6] = new Rule[] { new Rule( 6, 1, OddEven.Even ), new Rule( 6, 5, OddEven.Even ), new Rule( 6, 9, OddEven.Even ),
					new Rule( 6, 9, OddEven.Odd ), new Rule( 6, 3, OddEven.Odd ), new Rule( 6, 7, OddEven.Odd ) };
			rules[7] = new Rule[ 0 ];

			rules[8] = new Rule[] { new Rule( 8, 0, OddEven.Even, 1 ), new Rule( 8, 4, OddEven.Even, 1 ), new Rule( 8, 8, OddEven.Even, 2 ),
					new Rule( 8, 2, OddEven.Odd, 1 ), new Rule( 8, 6, OddEven.Odd, 1 ) };
			rules[9] = new Rule[ 0 ];
		}

	}

	protected static class Rule {
		private int d1;
		private int d2;
		private OddEven oe;
		private int extras;

		public Rule( int d1, int d2, OddEven oe ) {
			this( d1, d2, oe, 0 );
		}

		public Rule( int d1, int d2, OddEven oe, int extras ) {
			this.d1 = d1;
			this.d2 = d2;
			this.oe = oe;
			this.extras = extras;
		}

	}

	protected static enum OddEven {
		Odd( new int[] { 1, 3, 5, 7, 9 } ), Even( new int[] { 0, 2, 4, 6, 8 } );

		public int[] members() {
			return members;
		}

		private int[] members;

		private OddEven( int[] members ) {
			this.members = members;
		}
	}

	protected static class DigitManager {
		private int[][] idxs;

		public DigitManager( char[] ds ) {
			idxs = new int[ 10 ][];

			init( ds );
		}

		public int bestMatch( Rule rule, int start ) {
			int nextIdx = nextIdx( rule.d2, start );

			int best = -1;
			if ( nextIdx != -1 ) {
				for ( int digit : rule.oe.members ) {
					int bestForDigit = nextIdx( digit, nextIdx );

					if ( bestForDigit != -1 ) {
						if ( best == -1 || bestForDigit < best ) {
							best = bestForDigit;
						}
					}
				}
			}

			return best;
		}

		public int nextIdx( int digit, int from ) {
			int[] ar = idxs[digit];

			int idx = Arrays.binarySearch( ar, from + 1 );
			if ( idx < 0 ) {
				idx = -( idx + 1 );

				if ( idx >= ar.length ) {
					return -1;
				}
			}

			return ar[idx];
		}

		@SuppressWarnings( "unchecked" )
		private void init( char[] ds ) {
			List<Integer>[] lists = new List[ 10 ];
			for ( int i = 0; i < 10; ++i ) {
				lists[i] = new ArrayList<Integer>();
			}

			for ( int idx = 0; idx < ds.length; ++idx ) {
				lists[ds[idx] - '0'].add( idx );
			}

			for ( int i = 0; i < 10; ++i ) {
				idxs[i] = new int[ lists[i].size() ];

				for ( int j = 0; j < idxs[i].length; ++j ) {
					idxs[i][j] = lists[i].get( j );
				}
			}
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
