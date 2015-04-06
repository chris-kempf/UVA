package com.kempf.uva10107;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		PriorityQueue<Long> smallSide = new PriorityQueue<Long>( 10000, new LargestToSmallestLongComparator() );
		PriorityQueue<Long> largeSide = new PriorityQueue<Long>();

		StringBuilder buffer = new StringBuilder( 4096 );
		int processed = 0;
		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );
			Long next = Long.parseLong( data.nextToken() );

			if ( next < 0 ) {
				break;
			}
			if ( processed == 0 ) {
				buffer.append( next );
				smallSide.add( next );
			} else if ( processed == 1 ) {
				long small = smallSide.remove();
				buffer.append( ( small + next ) / 2 );

				if ( small < next ) {
					smallSide.add( small );
					largeSide.add( next );
				} else {
					smallSide.add( next );
					largeSide.add( small );
				}
			} else {
				long large = largeSide.peek();

				if ( next > large ) {
					largeSide.add( next );
				} else {
					smallSide.add( next );
				}

				balance( smallSide, largeSide );
				if ( ( processed + 1 ) % 2 == 0 ) {
					buffer.append( ( smallSide.peek() + largeSide.peek() ) / 2 );
				} else if ( smallSide.size() > largeSide.size() ) {
					buffer.append( smallSide.peek() );
				} else {
					buffer.append( largeSide.peek() );
				}
			}

			++processed;
			buffer.append( '\n' );
		}

		System.out.print( buffer.toString() );
	}

	private void balance( PriorityQueue<Long> small, PriorityQueue<Long> big ) {
		if ( big.size() > small.size() ) {
			while ( Math.abs( big.size() - small.size() ) > 1 ) {
				small.add( big.remove() );
			}
		} else {
			while ( Math.abs( big.size() - small.size() ) > 1 ) {
				big.add( small.remove() );
			}
		}
	}

	private static class LargestToSmallestLongComparator implements Comparator<Long> {

		@Override
		public int compare( Long o1, Long o2 ) {
			return (int) ( o2 - o1 );
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
