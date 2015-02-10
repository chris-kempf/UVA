package com.kempf.uva144;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

			int N = Integer.parseInt( data.nextToken() );
			int k = Integer.parseInt( data.nextToken() );

			if ( N == 0 && k == 0 ) {
				break;
			}

			simulate( N, k );
		}
	}

	private void simulate( int N, int k ) {
		Slot slot = new Slot( k );
		Queue<Student> students = getStudentQueue( N );

		while ( !students.isEmpty() ) {
			Student head = students.remove();
			int owed = head.owed;

			int withdrawn = slot.dispense( owed );
			head.makeWithdrawl( withdrawn );

			if ( head.done() ) {
				System.out.printf( "%3d", head.id );
			} else {
				students.add( head );
			}
		}

		System.out.println();
	}

	private Queue<Student> getStudentQueue( int N ) {
		Queue<Student> students = new LinkedList<Student>();

		for ( int i = 1; i <= N; ++i ) {
			students.add( new Student( i ) );
		}

		return students;
	}

	private static class Student {
		private int id;
		private int owed;

		public Student( int id ) {
			this.id = id;
			owed = 40;
		}

		public int getOwed() {
			return owed;
		}

		public boolean done() {
			return owed == 0;
		}

		public void makeWithdrawl( int withdrawl ) {
			owed -= withdrawl;
		}

	}

	private static class Slot {
		private int k;
		private int current;
		private int nextInc;

		public Slot( int k ) {
			this.k = k;
			nextInc = k == 1 ? 1 : 2;
			current = 1;
		}

		public int dispense( int needed ) {
			int nextWithdrawl = current;

			if ( needed >= nextWithdrawl ) {
				current = nextInc;
				++nextInc;

				if ( nextInc > k ) {
					nextInc = 1;
				}

				return nextWithdrawl;
			} else {
				current -= needed;
				return needed;
			}
		}
	}

	protected int[] readInts( int num ) {
		int[] ints = new int[ num ];

		String input = Main.readln( 1024 );
		StringTokenizer data = new StringTokenizer( input );
		for ( int i = 0; i < ints.length; ++i ) {
			ints[i] = Integer.parseInt( data.nextToken() );
		}

		return ints;
	}

	protected int readInt() {
		String input = Main.readln( 32 );
		StringTokenizer data = new StringTokenizer( input );
		return Integer.parseInt( data.nextToken() );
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
