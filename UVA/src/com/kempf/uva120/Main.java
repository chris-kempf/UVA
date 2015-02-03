package com.kempf.uva120;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			System.out.println( input.trim() );

			List<Integer> flapjacks = new ArrayList<Integer>();
			int min = Integer.MAX_VALUE;
			int max = Integer.MIN_VALUE;

			while ( data.hasMoreTokens() ) {
				int next = Integer.parseInt( data.nextToken() );
				flapjacks.add( next );

				if ( next > max ) {
					max = next;
				}

				if ( next < min ) {
					min = next;
				}
			}

			processStack( flapjacks, min, max );
		}
	}

	private void processStack( List<Integer> flapjacks, int min, int max ) {
		Stack<Integer> jackStack = getStack( flapjacks );
		int[] flips = new int[] { -1, -1, -1, -1, -1 };
		int idx = 0;

		if ( isSorted( jackStack, min, max ) ) {
			flips[idx] = 0;
			printFlips( flips );
			return;
		}

		//flip biggest to top
		if ( max != jackStack.peek() ) {
			flips[idx++] = flipToTop( jackStack, max );
		}

		if ( isSorted( jackStack, min, max ) ) {
			flips[idx++] = 0;
			printFlips( flips );
			return;
		}

		//flip top to bottom to get biggest on bottom 
		Collections.reverse( jackStack );
		flips[idx++] = 1;
		if ( isSorted( jackStack, min, max ) ) {
			flips[idx++] = 0;
			printFlips( flips );
			return;
		}

		//flip min to top
		flips[idx++] = flipToTop( jackStack, min );
		flips[idx++] = 0;
		printFlips( flips );
	}

	private void printFlips( int[] flips ) {
		for ( int i = 0; i < flips.length && flips[i] != -1; ++i ) {
			System.out.print( flips[i] );

			if ( flips[i + 1] != -1 ) {
				System.out.print( " " );
			}
		}

		System.out.println();
	}

	private int flipToTop( Stack<Integer> stack, int element ) {
		Queue<Integer> queue = new LinkedList<Integer>();

		while ( stack.peek() != element ) {
			queue.add( stack.pop() );
		}

		queue.add( stack.pop() );
		int res = stack.size() + 1;

		while ( !queue.isEmpty() ) {
			stack.push( queue.remove() );
		}

		return res;
	}

	private Stack<Integer> getStack( List<Integer> flapjacks ) {
		Stack<Integer> stack = new Stack<Integer>();

		for ( int i = flapjacks.size() - 1; i >= 0; --i ) {
			stack.push( flapjacks.get( i ) );
		}

		return stack;
	}

	private boolean isSorted( Stack<Integer> flapjacks, int min, int max ) {
		return flapjacks.peek() == min && flapjacks.get( 0 ) == max;
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
