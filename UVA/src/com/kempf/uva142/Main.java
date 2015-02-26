package com.kempf.uva142;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		List<Icon> icons = new ArrayList<Icon>();
		List<Region> regions = new ArrayList<Region>();
		int iconIdx = 1;
		int regionIdx = 0;
		boolean removeInvisibleIcons = true;

		while ( ( input = Main.readln() ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				String type = data.nextToken();

				if ( "I".equals( type ) ) {
					icons.add( new Icon( loadPoint( data ), iconIdx++ ) );
				} else if ( "R".equals( type ) ) {
					char region = (char) ( regionIdx + 'A' );
					regions.add( new Region( loadPoint( data ), loadPoint( data ), region ) );
					++regionIdx;
				} else if ( "M".equals( type ) ) {
					if ( removeInvisibleIcons ) {
						removeInvisibleIcons( regions, icons );
						removeInvisibleIcons = false;
					}

					processClick( loadPoint( data ), regions, icons );
				}
			}
		}
	}

	private void removeInvisibleIcons( List<Region> regions, List<Icon> icons ) {
		Set<Icon> invisibleIcons = new HashSet<Icon>();

		for ( Icon icon : icons ) {
			for ( Region region : regions ) {
				if ( region.pointIsOnOrInside( icon.center ) ) {
					invisibleIcons.add( icon );
				}
			}
		}

		icons.removeAll( invisibleIcons );
	}

	private void processClick( Point click, List<Region> regions, List<Icon> icons ) {
		if ( !isInRegion( click, regions ) ) {
			getNearestIcon( click, icons );
		}
	}

	private void getNearestIcon( Point click, List<Icon> icons ) {
		int nearest = Integer.MAX_VALUE;
		List<Integer> iconIdxs = new ArrayList<Integer>();

		for ( Icon icon : icons ) {
			int dist = icon.distSquared( click );

			if ( dist < nearest ) {
				iconIdxs.clear();
				nearest = dist;
				iconIdxs.add( icon.id );
			} else if ( dist == nearest ) {
				iconIdxs.add( icon.id );
			}
		}

		Collections.sort( iconIdxs );
		for ( int iconIdx : iconIdxs ) {
			System.out.print( String.format( "%3d", iconIdx ) );
		}

		System.out.println();
	}

	private boolean isInRegion( Point click, List<Region> region ) {
		for ( int regionIdx = region.size() - 1; regionIdx >= 0; --regionIdx ) {
			if ( region.get( regionIdx ).pointIsOnOrInside( click ) ) {
				System.out.println( region.get( regionIdx ).name );
				return true;
			}
		}

		return false;
	}

	private Point loadPoint( StringTokenizer data ) {
		return new Point( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
	}

	private static class Icon {
		private Point center;
		private int id;

		public Icon( Point center, int id ) {
			this.center = center;
			this.id = id;
		}

		public int distSquared( Point click ) {
			return ( click.x - center.x ) * ( click.x - center.x ) + ( click.y - center.y ) * ( click.y - center.y );
		}

	}

	private static class Region {
		private static final double EPS = 0.00001;

		private Point upperLeft;
		private Point bottomRight;
		private Point bottomLeft;
		private Point upperRight;
		private char name;
		private double area;

		public Region( Point topLeft, Point bottomRight, char name ) {
			this.upperLeft = topLeft;
			this.bottomRight = bottomRight;
			this.name = name;

			upperRight = new Point( bottomRight.x, topLeft.y );
			bottomLeft = new Point( topLeft.x, bottomRight.y );
			area = Math.abs( ( bottomRight.x - bottomLeft.x ) * ( upperLeft.y - bottomLeft.y ) );
		}

		public boolean pointIsOnOrInside( Point click ) {
			double compositeTriangleAreas = triangleArea( upperLeft, click, bottomLeft ) + triangleArea( bottomLeft, click, bottomRight )
					+ triangleArea( bottomRight, click, upperRight ) + triangleArea( upperRight, click, upperLeft );

			return Math.abs( compositeTriangleAreas - area ) < EPS;
		}

		private double triangleArea( Point A, Point B, Point C ) {
			double top = A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y );
			return Math.abs( top / 2.0 );
		}
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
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
