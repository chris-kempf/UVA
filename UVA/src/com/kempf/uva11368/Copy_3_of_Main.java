package com.kempf.uva11368;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Copy_3_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<NestedDoll> dolls = new ArrayList<NestedDoll>( 20000 );

		for ( int i = 0; i < cases; ++i ) {
			dolls.clear();
			int numDolls = reader.nextInt();

			for ( int j = 0; j < numDolls; ++j ) {
				dolls.add( new NestedDoll( reader.nextInt(), reader.nextInt() ) );
			}

			putDollsTogether( dolls, numDolls );
		}
	}

	private void putDollsTogether( List<NestedDoll> dolls, int numDolls ) {
		Collections.sort( dolls );
		WidthWrapper widthKey = new WidthWrapper();
		List<WidthWrapper> widths = loadWrappers( numDolls );
		int built = 1;
		widths.get( 0 ).w = dolls.get( 0 ).w;

		for ( int i = 1; i < numDolls; ++i ) {
			int nextW = dolls.get( i ).w;
			widthKey.w = nextW;
			int nextWIdx = Collections.binarySearch( widths, widthKey );

			if ( nextWIdx == 0 ) {
				for ( int j = built; j > 0; --j ) {
					widths.get( j ).w = widths.get( j - 1 ).w;
				}

				widths.get( 0 ).w = nextW;
				++built;
			} else if ( nextWIdx > 0 ) {
				while ( nextWIdx < numDolls && nextW == widths.get( nextWIdx ).w ) {
					++nextWIdx;
				}

				if ( nextWIdx >= built ) {
					widths.get( built ).w = nextW;
					++built;
				} else {
					widths.get( nextWIdx ).w = nextW;
				}
			} else {
				nextWIdx = -( nextWIdx + 1 );

				if ( nextWIdx >= built ) {
					widths.get( built ).w = nextW;
					++built;
				} else if ( nextWIdx == 0 ) {
					for ( int j = built; j > 0; --j ) {
						widths.get( j ).w = widths.get( j - 1 ).w;
					}

					widths.get( 0 ).w = nextW;
					++built;
				} else {
					widths.get( built ).w = nextW;

					while ( nextWIdx > 0 && nextW < widths.get( nextWIdx - 1 ).w ) {
						int temp = widths.get( nextWIdx - 1 ).w;
						widths.get( nextWIdx - 1 ).w = widths.get( nextWIdx ).w;
						widths.get( nextWIdx ).w = temp;
					}
				}
			}
		}

		System.out.println( built );
	}

	private List<WidthWrapper> loadWrappers( int N ) {
		List<WidthWrapper> wrappers = new ArrayList<WidthWrapper>( N );

		for ( int i = 0; i < N; ++i ) {
			wrappers.add( new WidthWrapper() );
		}

		return wrappers;
	}

	private static class WidthWrapper implements Comparable<WidthWrapper> {
		private int w;

		public WidthWrapper() {
			this( Integer.MAX_VALUE );
		}

		public WidthWrapper( int w ) {
			this.w = w;
		}

		@Override
		public int compareTo( WidthWrapper o ) {
			return w - o.w;
		}

	}

	private static class NestedDoll implements Comparable<NestedDoll> {
		private int w;
		private int h;

		public NestedDoll( int w, int h ) {
			this.w = w;
			this.h = h;
		}

		public boolean fitsIn( NestedDoll other ) {
			return h < other.h && w < other.w;
		}

		@Override
		public int compareTo( NestedDoll o ) {
			int dif = o.h - h;

			if ( dif != 0 ) {
				return dif;
			}

			return w - o.w;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Copy_3_of_Main solver = new Copy_3_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
