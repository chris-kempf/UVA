package com.kempf.uva10060;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-7;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int P;
		List<Point> verts = new ArrayList<Point>();

		while ( ( P = reader.nextInt() ) != 0 ) {
			double area = 0.0;

			for ( int p = 0; p < P; ++p ) {
				verts.clear();
				double T = reader.nextDouble();
				Point first = new Point( reader.nextDouble(), reader.nextDouble() );
				verts.add( first );

				while ( true ) {
					Point next = new Point( reader.nextDouble(), reader.nextDouble() );
					verts.add( next );

					if ( next.eq( first ) ) {
						break;
					}
				}

				area += T * area( verts );
			}

			double rad = reader.nextDouble();
			double thick = reader.nextDouble();

			double man = Math.PI * rad * rad * thick;
			buffer.append( (int) Math.floor( area / man ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private double area( List<Point> ps ) {
		double area = 0.0;
		int last = ps.size() - 1;

		for ( int v = 0, V = ps.size(); v < V; ++v ) {
			area += ( ps.get( last ).x + ps.get( v ).x ) * ( ps.get( last ).y - ps.get( v ).y );
			last = v;
		}

		return Math.abs( area / 2.0 );
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public boolean eq( Point other ) {
			return eq( x, other.x ) && eq( y, other.y );
		}

		private boolean eq( double a, double b ) {
			return Math.abs( a - b ) < EPS;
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
		new Main().solve();
	}

}
