package com.kempf.uva574;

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

class Main {

	private static int[] masks;
	private static int[] states;

	static {
		masks = new int[ 12 ];
		masks[0] = 1;
		states = new int[ 12 ];
		states[0] = 2;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
			states[i] = states[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			int t = reader.nextInt();
			int n = reader.nextInt();

			if ( t == 0 && n == 0 ) {
				break;
			}

			int[] ns = new int[ n ];
			for ( int i = 0; i < n; ++i ) {
				ns[i] = reader.nextInt();
			}

			sum( n, ns, t, buffer );
		}

		System.out.print( buffer );
	}

	private void sum( int n, int[] ns, int t, StringBuilder buffer ) {
		Solution sol = new Solution();
		Set<Solution> sums = new HashSet<Solution>();

		for ( int state = 1; state <= states[n - 1]; ++state ) {
			int curSum = 0;

			for ( int i = 0; i < n; ++i ) {
				if ( ( state & masks[i] ) == masks[i] ) {
					curSum += ns[i];

					if ( curSum > t ) {
						break;
					}
				}
			}

			sol.reset();
			if ( curSum == t ) {
				for ( int i = 0; i < n; ++i ) {
					if ( ( state & masks[i] ) == masks[i] ) {
						sol.nums[sol.len++] = ns[i];
					}
				}

				sums.add( new Solution( sol ) );
			}
		}

		appendSums( t, sums, buffer );
	}

	private void appendSums( int t, Set<Solution> sums, StringBuilder buffer ) {
		buffer.append( "Sums of " ).append( t ).append( ":\n" );
		if ( sums.size() == 0 ) {
			buffer.append( "NONE\n" );
			return;
		}

		List<Solution> sols = new ArrayList<Solution>( sums );
		Collections.sort( sols );
		for ( Solution sol : sols ) {
			boolean first = true;

			for ( int i = 0; i < sol.len; ++i ) {
				if ( !first ) {
					buffer.append( '+' );
				}

				buffer.append( sol.nums[i] );
				first = false;
			}
			buffer.append( '\n' );
		}
	}

	private static class Solution implements Comparable<Solution> {
		private static final int[] Z = new int[ 12 ];
		private int len;
		private int[] nums = new int[ 12 ];

		public Solution() {

		}

		public Solution( Solution other ) {
			this.len = other.len;
			System.arraycopy( other.nums, 0, nums, 0, 12 );
		}

		public void reset() {
			len = 0;
			System.arraycopy( Z, 0, nums, 0, 12 );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + len;
			result = prime * result + Arrays.hashCode( nums );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Solution other = (Solution) obj;
			if ( len != other.len )
				return false;
			if ( !Arrays.equals( nums, other.nums ) )
				return false;
			return true;
		}

		@Override
		public int compareTo( Solution o ) {
			int lim = Math.min( o.len, len );

			for ( int i = 0; i < lim; ++i ) {
				int dif = o.nums[i] - nums[i];

				if ( dif != 0 ) {
					return dif;
				}
			}

			return 0;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
