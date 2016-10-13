package com.kempf.uva10911;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int serial = 1;

		while ( ( N = reader.nextInt() ) != 0 ) {
			List<Point> kids = new ArrayList<Point>();

			for ( int i = 0, lim = 2 * N; i < lim; ++i ) {
				reader.next();
				kids.add( new Point( i, reader.nextInt(), reader.nextInt() ) );
			}

			buffer.append( "Case " ).append( serial++ ).append( ": " ).append( String.format( "%.2f", cluster( kids ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private double cluster( List<Point> kids ) {
		List<Edge> edges = new ArrayList<Edge>();
		for ( int i = 0, lim = kids.size(); i < lim; ++i ) {
			for ( int j = i + 1; j < lim; ++j ) {
				edges.add( new Edge( i, j, kids.get( i ).dist( kids.get( j ) ) ) );
			}
		}

		Collections.sort( edges );
		List<Edge> mst = new ArrayList<Edge>();
		boolean[] seen = new boolean[ kids.size() ];

		for ( Edge e : edges ) {
			if ( !seen[e.v1] && !seen[e.v2] ) {
				mst.add( e );
				seen[e.v1] = true;
				seen[e.v2] = true;
			}
		}

		double dist = 0.0;
		for ( int i = 0; i < kids.size() / 2; ++i ) {
			dist += mst.get( i ).dist;
		}

		return dist;
	}

	private static class Edge implements Comparable<Edge> {
		private int v1;
		private int v2;
		private double dist;

		public Edge( int v1, int v2, double dist ) {
			this.v1 = v1;
			this.v2 = v2;
			this.dist = dist;
		}

		@Override
		public int compareTo( Edge o ) {
			return Double.compare( dist, o.dist );
		}

	}

	private static class Point {
		private int vert;
		private double x;
		private double y;

		public Point( int vert, double x, double y ) {
			this.vert = vert;
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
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

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

}
