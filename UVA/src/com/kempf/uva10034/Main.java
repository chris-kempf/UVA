package com.kempf.uva10034;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Point> points = new ArrayList<Point>();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			points.clear();

			int N = reader.nextInt();
			for ( int j = 0; j < N; ++j ) {
				points.add( new Point( j, reader.nextD(), reader.nextD() ) );
			}

			freckleDist( points, N );
		}
	}

	private void freckleDist( List<Point> points, int N ) {
		if ( N == 1 ) {
			System.out.println( "0.00" );
			return;
		}

		List<Dist> dists = calcDists( points );
		UF uf = new UF( N );
		double mst = 0.0;

		for ( int i = 0, limit = dists.size(); i < limit; ++i ) {
			Dist d = dists.get( i );

			if ( !uf.connected( d.id1, d.id2 ) ) {
				uf.union( d.id1, d.id2 );
				mst += d.dist;
			}
		}

		System.out.println( String.format( "%.2f", mst ) );
	}

	private List<Dist> calcDists( List<Point> points ) {
		int ps = points.size();
		List<Dist> dists = new ArrayList<Dist>( ps * ps / 2 );

		for ( int i = 0; i < ps; ++i ) {
			Point p1 = points.get( i );

			for ( int j = i + 1; j < ps; ++j ) {
				dists.add( new Dist( p1.id, points.get( j ).id, p1.dist( points.get( j ) ) ) );
			}
		}

		Collections.sort( dists );
		return dists;
	}

	private static class Dist implements Comparable<Dist> {
		private int id1;
		private int id2;
		private double dist;

		public Dist( int id1, int id2, double dist ) {
			this.id1 = id1;
			this.id2 = id2;
			this.dist = dist;
		}

		@Override
		public int compareTo( Dist o ) {
			return Double.compare( dist, o.dist );
		}
	}

	private static class Point {
		private int id;
		private double x;
		private double y;

		public Point( int id, double x, double y ) {
			this.id = id;
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
		}

	}

	private static class UF {
		private int[] id; // id[i] = parent of i
		private byte[] rank; // rank[i] = rank of subtree rooted at i (cannot be more than 31)
		private int count; // number of components

		/**
		 * Initializes an empty union-find data structure with <tt>N</tt>
		 * isolated components <tt>0</tt> through <tt>N-1</tt>
		 * @throws java.lang.IllegalArgumentException if <tt>N &lt; 0</tt>
		 * @param N the number of sites
		 */
		public UF( int N ) {
			if ( N < 0 )
				throw new IllegalArgumentException();
			count = N;
			id = new int[ N ];
			rank = new byte[ N ];
			for ( int i = 0; i < N; i++ ) {
				id[i] = i;
				rank[i] = 0;
			}
		}

		/**
		 * Returns the component identifier for the component containing site <tt>p</tt>.
		 * @param p the integer representing one object
		 * @return the component identifier for the component containing site <tt>p</tt>
		 * @throws java.lang.IndexOutOfBoundsException unless <tt>0 &le; p &lt; N</tt>
		 */
		public int find( int p ) {
			if ( p < 0 || p >= id.length )
				throw new IndexOutOfBoundsException();
			while ( p != id[p] ) {
				id[p] = id[id[p]]; // path compression by halving
				p = id[p];
			}
			return p;
		}

		/**
		 * Returns the number of components.
		 * @return the number of components (between <tt>1</tt> and <tt>N</tt>)
		 */
		public int count() {
			return count;
		}

		/**
		 * Are the two sites <tt>p</tt> and <tt>q</tt> in the same component?
		 * @param p the integer representing one site
		 * @param q the integer representing the other site
		 * @return true if the two sites <tt>p</tt> and <tt>q</tt> are in the same component; false otherwise
		 * @throws java.lang.IndexOutOfBoundsException unless
		 *      both <tt>0 &le; p &lt; N</tt> and <tt>0 &le; q &lt; N</tt>
		 */
		public boolean connected( int p, int q ) {
			return find( p ) == find( q );
		}

		/**
		 * Merges the component containing site <tt>p</tt> with the 
		 * the component containing site <tt>q</tt>.
		 * @param p the integer representing one site
		 * @param q the integer representing the other site
		 * @throws java.lang.IndexOutOfBoundsException unless
		 *      both <tt>0 &le; p &lt; N</tt> and <tt>0 &le; q &lt; N</tt>
		 */
		public void union( int p, int q ) {
			int i = find( p );
			int j = find( q );
			if ( i == j )
				return;

			// make root of smaller rank point to root of larger rank
			if ( rank[i] < rank[j] )
				id[i] = j;
			else if ( rank[i] > rank[j] )
				id[j] = i;
			else {
				id[j] = i;
				rank[i]++;
			}
			count--;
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

		public double nextD() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
