package com.kempf.uva10703;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int width = reader.nextInt();
			int height = reader.nextInt();
			int numSq = reader.nextInt();

			if ( width == 0 && height == 0 && numSq == 0 ) {
				break;
			}

			List<Square> sqs = new ArrayList<Square>();
			for ( int i = 0; i < numSq; ++i ) {
				sqs.add( new Square( reader.nextInt(), reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			Collections.sort( sqs );
			for ( int i = 0; i < numSq; ++i ) {
				Square cur = sqs.get( i );

				for ( int j = i + 1; j < numSq; ++j ) {

				}
			}

			long covered = totalArea( sqs );
			long open = (long) ( width * height ) - covered;
		}
	}

	private long totalArea( List<Square> sqs ) {
		long area = 0;

		for ( Square sq : sqs ) {
			area += sq.area();
		}

		return area;
	}

	protected static class Square implements Comparable<Square> {
		private static final YComp yComp = new YComp();

		private int leftX;
		private int rightX;
		private int upperY;
		private int lowerY;

		public Square( int x1, int y1, int x2, int y2 ) {
			this.leftX = x1;
			this.rightX = x2;

			if ( x1 > x2 ) {
				this.leftX = x2;
				this.rightX = x1;
			}

			this.upperY = y1;
			this.lowerY = y2;

			if ( y2 > y1 ) {
				this.upperY = y2;
				this.lowerY = y1;
			}
		}

		public boolean overlaps( Square other ) {
			return yOverlaps( other ) && xOverlaps( other );
		}

		private int yOverlapUnits( Square other ) {
			if ( yComp.compare( this, other ) < 0 ) {
				return other.upperY - lowerY;
			} else {
				return upperY - other.lowerY;
			}
		}

		private int xOverlapUnits( Square other ) {
			if ( this.compareTo( other ) < 0 ) {
				return rightX - other.leftX;
			} else {
				return other.rightX - leftX;
			}
		}

		private boolean yOverlaps( Square other ) {
			if ( yComp.compare( this, other ) < 0 ) {
				return other.upperY > lowerY;
			} else {
				return upperY > other.lowerY;
			}
		}

		private boolean xOverlaps( Square other ) {
			if ( this.compareTo( other ) < 0 ) {
				return other.leftX < rightX;
			} else {
				return leftX < other.rightX;
			}
		}

		public long intersectionArea( Square other ) {
			if ( this.overlaps( other ) ) {
				int overlap = this.xOverlapUnits( other ) * this.yOverlapUnits( other );

				if ( overlap > area() ) {
					return area();
				}

				return overlap;
			}

			return 0;
		}

		public long area() {
			return ( rightX - leftX ) * ( upperY - lowerY );
		}

		public int getLeftX() {
			return leftX;
		}

		public int getRightX() {
			return rightX;
		}

		public int getUpperY() {
			return upperY;
		}

		public int getLowerY() {
			return lowerY;
		}

		@Override
		public int compareTo( Square o ) {
			return leftX - o.leftX;
		}

		private static class YComp implements Comparator<Square> {

			@Override
			public int compare( Square o1, Square o2 ) {
				if ( o1.upperY > o2.upperY ) {
					return -1;
				} else if ( o2.upperY > o1.upperY ) {
					return 1;
				} else {
					return 0;
				}
			}

		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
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
