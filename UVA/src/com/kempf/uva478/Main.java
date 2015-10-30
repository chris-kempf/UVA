package com.kempf.uva478;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1E-7;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		List<Figure> figures = new ArrayList<Figure>();

		int id = 1;
		String next;
		while ( !( next = reader.next() ).equals( "*" ) ) {
			if ( "r".equals( next ) ) {
				figures.add( new Rectangle( id++, new Point( reader.nextDouble(), reader.nextDouble() ), new Point( reader.nextDouble(), reader
						.nextDouble() ) ) );
			} else if ( "c".equals( next ) ) {
				figures.add( new Circle( id++, new Point( reader.nextDouble(), reader.nextDouble() ), reader.nextDouble() ) );
			} else if ( "t".equals( next ) ) {
				figures.add( new Triangle( id++, new Point( reader.nextDouble(), reader.nextDouble() ), new Point( reader.nextDouble(), reader
						.nextDouble() ), new Point( reader.nextDouble(), reader.nextDouble() ) ) );
			}
		}

		int pid = 0;
		while ( true ) {
			Point p = new Point( reader.nextDouble(), reader.nextDouble() );
			if ( p.isTerminal() ) {
				break;
			}

			++pid;
			boolean contained = false;
			for ( Figure fig : figures ) {
				if ( fig.contains( p ) ) {
					buffer.append( "Point " ).append( pid ).append( " is contained in figure " ).append( fig.getId() ).append( '\n' );
					contained = true;
				}
			}

			if ( !contained ) {
				buffer.append( "Point " ).append( pid ).append( " is not contained in any figure\n" );
			}
		}

		System.out.print( buffer );
	}

	private static interface Figure {

		public boolean contains( Point p );

		public int getId();

	}

	private static abstract class AbstractFigure implements Figure {

		protected double triangleArea( Point A, Point B, Point C ) {
			return Math.abs( ( A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y ) ) / 2.0 );
		}

		protected boolean collinear( Point A, Point B, Point C ) {
			return triangleArea( A, B, C ) < EPS;
		}
	}

	private static class Triangle extends AbstractFigure {
		private int id;
		private Point a;
		private Point b;
		private Point c;
		private double area;

		public Triangle( int id, Point a, Point b, Point c ) {
			this.id = id;
			this.a = a;
			this.b = b;
			this.c = c;

			area = this.triangleArea( a, b, c );
		}

		@Override
		public boolean contains( Point p ) {
			return Math.abs( triangleArea( a, p, b ) + triangleArea( b, p, c ) + triangleArea( c, p, a ) - area ) < EPS && !collinear( a, p, b )
					&& !collinear( b, p, c ) && !collinear( c, p, a );
		}

		@Override
		public int getId() {
			return id;
		}

	}

	private static class Rectangle extends AbstractFigure {
		private int id;
		private Point upperLeft;
		private Point lowerRight;
		private Point lowerLeft;
		private Point upperRight;
		private double area;

		public Rectangle( int id, Point upperLeft, Point lowerRight ) {
			this.id = id;
			this.upperLeft = upperLeft;
			this.lowerRight = lowerRight;

			if ( upperLeft.getX() > lowerRight.getX() ) {
				this.upperLeft = lowerRight;
				this.lowerRight = upperLeft;
			}

			area = ( upperLeft.getY() - lowerRight.getY() ) * ( lowerRight.getX() - upperLeft.getX() );
			lowerLeft = new Point( upperLeft.getX(), lowerRight.getY() );
			upperRight = new Point( lowerRight.getX(), upperLeft.getY() );
		}

		@Override
		public boolean contains( Point p ) {
			double totalArea = triangleArea( upperLeft, p, upperRight ) + triangleArea( upperRight, p, lowerRight )
					+ triangleArea( lowerRight, p, lowerLeft ) + triangleArea( lowerLeft, p, upperLeft );

			return Math.abs( totalArea - area ) < EPS && !collinear( upperLeft, p, upperRight ) && !collinear( upperRight, p, lowerRight )
					&& !collinear( lowerRight, p, lowerLeft ) && !collinear( lowerLeft, p, upperLeft );
		}

		@Override
		public int getId() {
			return id;
		}

	}

	private static class Circle implements Figure {
		private int id;
		private Point center;
		private double radius;
		private double rsq;

		public Circle( int id, Point center, double radius ) {
			this.id = id;
			this.center = center;
			this.radius = radius;
			rsq = radius * radius;
		}

		@Override
		public boolean contains( Point p ) {
			double xd = center.getX() - p.getX();
			double yd = center.getY() - p.getY();

			double spot = xd * xd + yd * yd;
			return spot < rsq;
		}

		@Override
		public int getId() {
			return id;
		}

	}

	private static class Point {
		private static final double TERMINAL = 9999.9;

		private final double x;
		private final double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public boolean isTerminal() {
			return Math.abs( x - TERMINAL ) < EPS && Math.abs( y - TERMINAL ) < EPS;
		}

		public double getX() {
			return x;
		}

		public double getY() {
			return y;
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
