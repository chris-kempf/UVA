package com.kempf.uva837;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		List<Film> films = new ArrayList<Film>();
		List<Point> points = new ArrayList<Point>();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			films.clear();
			points.clear();
			int numFilms = reader.nextInt();

			for ( int j = 0; j < numFilms; ++j ) {
				Point p1 = point( reader );
				Point p2 = point( reader );
				films.add( new Film( p1, p2, reader.nextDouble() ) );
				points.add( p1 );
				points.add( p2 );
			}

			Collections.sort( points );
			processFilms( films, points );
			reader.readln();
		}

		System.out.print( buffer );
	}

	private void processFilms( List<Film> films, List<Point> points ) {
		buffer.append( points.size() + 1 ).append( '\n' );
		buffer.append( String.format( "-inf %.3f %.3f\n", points.get( 0 ).x, 1.0 ) );

		for ( int i = 0, lim = points.size() - 1; i < lim; ++i ) {
			Point point = points.get( i );
			double refract = 1.0;
			double targetX = point.x + 0.000001;

			for ( Film film : films ) {
				if ( film.xInRange( targetX ) ) {
					refract *= film.r;
				}
			}

			append( point.x, points.get( i + 1 ).x, refract );
		}

		buffer.append( String.format( "%.3f +inf %.3f\n", points.get( points.size() - 1 ).x, 1.0 ) );
	}

	private void append( double x1, double x2, double light ) {
		buffer.append( String.format( "%.3f %.3f %.3f\n", x1, x2, light ) );
	}

	private Point point( InputReader reader ) {
		return new Point( reader.nextDouble(), reader.nextDouble() );
	}

	private static class Film {
		private double slope;
		private double yIntercept;
		private boolean vertical;
		private Point left;
		private Point right;
		private double r;

		public Film( Point right, Point left, double r ) {
			this.right = right;
			this.left = left;
			this.r = r;

			if ( left.x > right.x ) {
				this.right = left;
				this.left = right;
			}

			slope = slope( right, left );
			yIntercept = right.y - ( slope * right.x );
		}

		public boolean xInRange( double x ) {
			return x > left.x && x < right.x;
		}

		public double evaluate( double x ) {
			if ( eq( left.x, x ) ) {
				return left.y;
			} else if ( eq( right.x, x ) ) {
				return right.y;
			}

			return x * slope + yIntercept;
		}

		private boolean eq( double x1, double x2 ) {
			return Math.abs( x1 - x2 ) < EPS;
		}

		private double slope( Point x1, Point x2 ) {
			if ( eq( x1.x, x2.x ) ) {
				vertical = true;
				return Double.NaN;
			}

			return ( x1.y - x2.y ) / ( x1.x - x2.x );
		}
	}

	private static class Point implements Comparable<Point> {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		@Override
		public int compareTo( Point o ) {
			double dif = x - o.x;

			if ( Math.abs( dif ) < EPS ) {
				return 0;
			}

			return dif < 0 ? -1 : 1;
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
