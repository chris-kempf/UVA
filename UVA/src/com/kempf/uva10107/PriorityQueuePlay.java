package com.kempf.uva10107;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueuePlay {

	public void play() {
		smallest();
		biggest();
	}

	private void biggest() {
		PriorityQueue<Integer> pqInt = new PriorityQueue<Integer>( 10, new BigComp() );
		
		pqInt.add( 23 );
		pqInt.add( 10 );
		pqInt.add( 101 );
		pqInt.add( 1 );

		System.out.println( pqInt.remove() );
	}

	private void smallest() {
		PriorityQueue<Integer> pqInt = new PriorityQueue<Integer>();

		pqInt.add( 23 );
		pqInt.add( 10 );
		pqInt.add( 101 );
		pqInt.add( 1 );

		System.out.println( pqInt.remove() );
	}

	private static class BigComp implements Comparator<Integer> {

		@Override
		public int compare( Integer o1, Integer o2 ) {
			return o2 - o1;
		}

	}

	public static void main( String[] args ) {
		new PriorityQueuePlay().play();
	}

}
