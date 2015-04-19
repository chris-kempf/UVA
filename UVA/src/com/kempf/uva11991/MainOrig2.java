package com.kempf.uva11991;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class MainOrig2 {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = MainOrig2.readln() ) != null ) {
			data = new StringTokenizer( input );

			int els = Integer.parseInt( data.nextToken() );
			int qs = Integer.parseInt( data.nextToken() );
			NumAndLoc[] nums = new NumAndLoc[ els ];
			data = new StringTokenizer( MainOrig2.readln() );

			for ( int i = 0; i < els; ++i ) {
				NumAndLoc numAndLoc = new NumAndLoc( Integer.parseInt( data.nextToken() ), i + 1 );
				nums[i] = numAndLoc;
			}

			Arrays.sort( nums );
			int cur = -1;
			Map<Integer, Integer> intToStartIdx = new HashMap<Integer, Integer>();
			for ( int i = 0; i < nums.length; ++i ) {
				int next = nums[i].num;

				if ( next != cur ) {
					intToStartIdx.put( next, i );
					cur = next;
				}
			}

			StringBuilder buffer = new StringBuilder( 16000 );
			for ( int i = 0; i < qs; ++i ) {
				data = new StringTokenizer( MainOrig2.readln() );
				int occ = Integer.parseInt( data.nextToken() );
				int num = Integer.parseInt( data.nextToken() );

				Integer loc = intToStartIdx.get( num );
				if ( loc == null ) {
					buffer.append( 0 );
				} else {
					int idx = loc + occ - 1;

					if ( idx < nums.length && nums[idx].num == num ) {
						buffer.append( ( nums[idx].loc ) );
					} else {
						buffer.append( 0 );
					}
				}

				buffer.append( '\n' );
			}

			System.out.println( buffer.toString() );
		}
	}

	private static class IntKey {
		private int key;

		public IntKey( int key ) {
			this.key = key;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + key;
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
			IntKey other = (IntKey) obj;
			if ( key != other.key )
				return false;
			return true;
		}

	}

	private static class NumAndLoc implements Comparable<NumAndLoc> {
		private int num;
		private int loc;

		public NumAndLoc( int num, int loc ) {
			this.num = num;
			this.loc = loc;
		}

		@Override
		public int compareTo( NumAndLoc o ) {
			if ( num != o.num ) {
				return num - o.num;
			}

			return loc - o.loc;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		MainOrig2 solver = new MainOrig2();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
