package com.kempf.uva216;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Point[] ps;
	private int[] order;
	private double minD;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int network = 1;

		while ( ( N = reader.nextInt() ) != 0 ) {
			buffer.append( "**********************************************************\n" );
			buffer.append( "Network #" ).append( network++ ).append( '\n' );
			ps = new Point[ N ];

			for ( int n = 0; n < N; ++n ) {
				ps[n] = new Point( reader.nextInt(), reader.nextInt() );
			}

			minD = Double.MAX_VALUE;
			order = new int[ N ];
			int[] idx = new int[ N ];
			for ( int n = 0; n < N; ++n ) {
				idx[n] = n;
			}

			check( idx );
			PermutationGenerator perm = new LexicographicPermutationGenerator( idx );
			while ( perm.hasNext() ) {
				perm.next();
				check( idx );
			}

			for ( int i = 0; i < idx.length - 1; ++i ) {
				Point a = ps[order[i]];
				Point b = ps[order[i + 1]];
				buffer.append( "Cable requirement to connect (" ).append( a.x ).append( ',' ).append( a.y ).append( ") to (" ).append( b.x )
						.append( ',' ).append( b.y ).append( ") is " ).append( String.format( "%.2f feet.%n", a.dist( b ) + 16.0 ) );
			}

			buffer.append( String.format( "Number of feet of cable required is %.2f.%n", minD ) );
		}

		System.out.print( buffer );
	}

	private void check( int[] idx ) {
		double d = 0.0;

		for ( int i = 0; i < idx.length - 1; ++i ) {
			d += ps[idx[i]].dist( ps[idx[i + 1]] ) + 16.0;
		}

		if ( d < minD ) {
			minD = d;
			System.arraycopy( idx, 0, order, 0, ps.length );
		}
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point o ) {
			return Math.sqrt( ( x - o.x ) * ( x - o.x ) + ( y - o.y ) * ( y - o.y ) );
		}

	}

	public class LexicographicPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;
		private int inspected;

		public LexicographicPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasPrevious() {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public void previous() {
			// TODO Auto-generated method stub

		}

		@Override
		public boolean hasNext() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public void next() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}
		}

		@Override
		public int getInspectedCount() {
			return inspected;
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
		}

	}

	private static interface PermutationGenerator {

		public boolean hasPrevious();

		public void previous();

		public boolean hasNext();

		public void next();

		public int getInspectedCount();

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
		new Main().solve();
	}

}
