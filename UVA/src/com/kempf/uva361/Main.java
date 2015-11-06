package com.kempf.uva361;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1E-8;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Point[] cops;
	private Point[] robbers;
	private Point[] citizens;
	private Point[] tri = new Point[ 3 ];
	private Comparator<Point> xcomp = new XComp();
	private Comparator<Point> ycomp = new YComp();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int id = 1;

		while ( true ) {
			int numCops = reader.nextInt();
			int numRobbers = reader.nextInt();
			int numCitizens = reader.nextInt();

			if ( numCops == 0 && numRobbers == 0 && numCitizens == 0 ) {
				break;
			}

			buffer.append( "Data set " ).append( id++ ).append( ":\n" );
			cops = new Point[ numCops ];
			robbers = new Point[ numRobbers ];
			citizens = new Point[ numCitizens ];
			load( numCops, cops, reader );
			load( numRobbers, robbers, reader );
			load( numCitizens, citizens, reader );

			process();
		}

		System.out.print( buffer );
	}

	private void process() {
		CitizenStatus[] status = init();

		for ( int i = 0; i < status.length; ++i ) {
			if ( enclosed( citizens[i], cops ) ) {
				status[i] = CitizenStatus.safe;
			} else if ( enclosed( citizens[i], robbers ) ) {
				status[i] = CitizenStatus.robbed;
			}
		}

		for ( int i = 0; i < status.length; ++i ) {
			buffer.append( "     Citizen at (" ).append( citizens[i].getX() ).append( ',' ).append( citizens[i].getY() ).append( ") is " )
					.append( status[i] ).append( ".\n" );
		}

		buffer.append( '\n' );
	}

	private boolean enclosed( Point citizen, Point[] enclosingArray ) {
		int len = enclosingArray.length;

		for ( int a = 0; a < len; ++a ) {
			for ( int b = a + 1; b < len; ++b ) {
				for ( int c = b + 1; c < len; ++c ) {
					if ( collinear( enclosingArray[a], enclosingArray[b], enclosingArray[c] )
							&& collinear( citizen, enclosingArray[a], enclosingArray[b] ) ) {

						tri[0] = enclosingArray[a];
						tri[1] = enclosingArray[b];
						tri[2] = enclosingArray[c];
						Arrays.sort( tri, xcomp );

						if ( citizen.getX() >= tri[0].getX() && citizen.getX() <= tri[2].getX() ) {
							Arrays.sort( tri, ycomp );

							if ( citizen.getY() >= tri[0].getY() && citizen.getY() <= tri[2].getY() ) {
								return true;
							}
						}
					} else if ( contains( citizen, enclosingArray[a], enclosingArray[b], enclosingArray[c] ) ) {
						return true;
					}

				}
			}
		}

		return false;
	}

	private CitizenStatus[] init() {
		CitizenStatus[] status = new CitizenStatus[ citizens.length ];

		for ( int i = 0; i < status.length; ++i ) {
			status[i] = CitizenStatus.neither;
		}

		return status;
	}

	private void load( int np, Point[] points, InputReader reader ) {
		for ( int i = 0; i < np; ++i ) {
			points[i] = new Point( reader.nextDouble(), reader.nextDouble() );
		}
	}

	protected double triangleArea( Point A, Point B, Point C ) {
		return Math.abs( ( A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y ) ) / 2.0 );
	}

	protected boolean collinear( Point A, Point B, Point C ) {
		return triangleArea( A, B, C ) < EPS;
	}

	public boolean contains( Point p, Point a, Point b, Point c ) {
		return Math.abs( triangleArea( a, p, b ) + triangleArea( b, p, c ) + triangleArea( c, p, a ) - triangleArea( a, b, c ) ) < EPS;
	}

	private static enum CitizenStatus {
		safe,
		robbed,
		neither;
	}

	private static class Point {
		private final double x;
		private final double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public int getX() {
			return (int) x;
		}

		public int getY() {
			return (int) y;
		}

	}

	private static class XComp implements Comparator<Point> {

		@Override
		public int compare( Point o1, Point o2 ) {
			return o1.getX() - o2.getY();
		}

	}

	private static class YComp implements Comparator<Point> {

		@Override
		public int compare( Point o1, Point o2 ) {
			return o1.getY() - o2.getY();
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
