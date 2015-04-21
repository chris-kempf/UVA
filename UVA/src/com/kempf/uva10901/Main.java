package com.kempf.uva10901;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		int cases = Integer.parseInt( Main.readln().trim() );
		Queue<Integer> right = new LinkedList<Integer>();
		Queue<Integer> left = new LinkedList<Integer>();

		for ( int i = 0; i < cases; ++i ) {
			data = new StringTokenizer( Main.readln() );

			int cars = Integer.parseInt( data.nextToken() );
			int time = Integer.parseInt( data.nextToken() );
			int m = Integer.parseInt( data.nextToken() );

			for ( int j = 0; j < m; ++j ) {
				data = new StringTokenizer( Main.readln() );

				int nextTime = Integer.parseInt( data.nextToken() );
				if ( "right".equals( data.nextToken() ) ) {
					right.add( nextTime );
				} else {
					left.add( nextTime );
				}
			}

			runFerry( cars, time, right, left );
		}
	}

	private void runFerry( int cars, int timeToCross, Queue<Integer> right, Queue<Integer> left ) {
		boolean onLeft = true;
		int curTime = 0;

		while ( !( left.isEmpty() && right.isEmpty() ) ) {
			if ( onLeft ) {
				curTime = processQueue( curTime, cars, timeToCross, left );
			} else {
				curTime = processQueue( curTime, cars, timeToCross, left );
			}

			onLeft = !onLeft;
		}
	}

	private int processQueue( int curTime, int cars, int timeToCross, Queue<Integer> q ) {
		if ( q.isEmpty() ) {
			return curTime + timeToCross;
		}

		int carsCrossing = 1;
		int nextCar = q.remove();
		if ( nextCar > curTime ) {
			curTime = nextCar;
		}

		while ( !q.isEmpty() && q.peek() <= curTime ) {
			++carsCrossing;
		}

		curTime += timeToCross;

		for ( int i = 0; i < carsCrossing; ++i ) {
			System.out.println( curTime );
		}
		
		return curTime;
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
