package com.kempf.algo.worldcode.sprint4.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Solution {
	private InputReader reader;
	private Cylinder A;
	private Cylinder B;
	private Cylinder C;

	void solve() throws IOException {
		reader = new InputReader( System.in );

		PriorityQueue<Cylinder> cyls = new PriorityQueue<Cylinder>();
		int[] disks = new int[] { reader.nextInt(), reader.nextInt(), reader.nextInt() };
		A = load( disks[0] );
		B = load( disks[1] );
		C = load( disks[2] );
		cyls.add( A );
		cyls.add( B );
		cyls.add( C );

		while ( !sameHeight() ) {
			Cylinder tallest = cyls.remove();
			tallest.pluck();
			cyls.add( tallest );
		}

		System.out.println( A.height );
	}

	private boolean sameHeight() {
		return A.height == B.height && B.height == C.height;
	}

	private Cylinder load( int cyl ) {
		Cylinder c = new Cylinder();

		for ( int i = 0; i < cyl; ++i ) {
			c.add( reader.nextInt() );
		}

		return c;
	}

	private static class Cylinder implements Comparable<Cylinder> {
		private LinkedList<Integer> cyl = new LinkedList<Integer>();
		private int height;

		public void add( int h ) {
			cyl.add( h );
			height += h;
		}

		public void pluck() {
			if ( !cyl.isEmpty() ) {
				int d = cyl.removeFirst();
				height -= d;
			}
		}

		@Override
		public int compareTo( Cylinder o ) {
			return o.height - height;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + height;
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
			Cylinder other = (Cylinder) obj;
			if ( height != other.height )
				return false;
			return true;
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
