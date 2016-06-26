package com.kempf.algo.worldcode.sprint4;

import java.util.Arrays;
import java.util.Scanner;

public class MinimumDist {

	public static void main( String[] args ) {
		Scanner in = new Scanner( System.in );
		int n = in.nextInt();
		Num[] A = new Num[ n ];

		for ( int i = 0; i < n; i++ ) {
			A[i] = new Num( in.nextInt(), i );
		}

		Arrays.sort( A );
		int min = Integer.MAX_VALUE;
		for ( int i = 0; i < A.length - 1; ++i ) {
			if ( A[i].num == A[i + 1].num ) {
				int d = A[i + 1].idx - A[i].idx;

				if ( d < min ) {
					min = d;
				}
			}
		}

		if ( min == Integer.MAX_VALUE ) {
			System.out.println( -1 );
		} else {
			System.out.println( min );
		}
	}

	private static class Num implements Comparable<Num> {
		private int num;
		private int idx;

		public Num( int num, int idx ) {
			this.num = num;
			this.idx = idx;
		}

		@Override
		public int compareTo( Num o ) {
			int dif = num - o.num;

			if ( dif != 0 ) {
				return dif;
			}

			return idx - o.idx;
		}

	}

}
