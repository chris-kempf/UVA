package com.kempf.uva1592;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			int rows = reader.nextInt();
			if ( rows == -1 ) {
				break;
			}

			int cols = reader.nextInt();
			TableManager table = new TableManager( cols );
			PNFViolation v = null;

			for ( int r = 0; r < rows; ++r ) {
				String[] values = reader.readln().split( "," );

				if ( v == null ) {
					v = table.checkForPnfViolation( r, values );
				}
			}

			if ( v == null ) {
				buffer.append( "YES\n" );
			} else {
				buffer.append( "NO\n" );
				v.append( buffer );
			}
		}

		System.out.print( buffer );
	}

	private static class TableManager {
		private int cols;
		private ColumnManager[] colManagers;

		public TableManager( int cols ) {
			this.cols = cols;
			colManagers = new ColumnManager[ cols ];

			for ( int i = 0; i < cols; ++i ) {
				colManagers[i] = new ColumnManager();
			}
		}

		public PNFViolation checkForPnfViolation( int row, String[] vals ) {
			boolean[] colsWithDoubles = new boolean[ cols ];
			int dupCount = 0;

			for ( int col = 0; col < cols; ++col ) {
				if ( colManagers[col].containsValue( vals[col] ) ) {
					colsWithDoubles[col] = true;
					++dupCount;
				}

				colManagers[col].addOcc( vals[col], row );
			}

			if ( dupCount >= 2 ) {
				for ( int c1 = 0; c1 < cols; ++c1 ) {
					for ( int c2 = c1 + 1; c2 < cols; ++c2 ) {
						if ( colsWithDoubles[c1] && colsWithDoubles[c2] ) {
							PNFViolation violation = findPnfViolation( row, c1, c2, vals );

							if ( violation != null ) {
								return violation;
							}
						}
					}
				}
			}

			return null;
		}

		public PNFViolation findPnfViolation( int row, int c1, int c2, String[] vals ) {
			Set<Integer> c2Rows = colManagers[c2].getSet( vals[c2] );

			for ( int r2 : colManagers[c1].getSet( vals[c1] ) ) {
				if ( r2 != row && c2Rows.contains( r2 ) ) {
					return new PNFViolation( row, r2, c1, c2 );
				}
			}

			return null;
		}
	}

	private static class ColumnManager {
		private Map<String, Set<Integer>> columnValueToOccs = new HashMap<String, Set<Integer>>();

		public boolean containsValue( String value ) {
			return !getSet( value ).isEmpty();
		}

		public void addOcc( String value, int row ) {
			getSet( value ).add( row );
		}

		public Set<Integer> getSet( String value ) {
			Set<Integer> set = columnValueToOccs.get( value );

			if ( set == null ) {
				set = new HashSet<Integer>();
				columnValueToOccs.put( value, set );
			}

			return set;
		}

	}

	private static class PNFViolation {
		private int r1;
		private int r2;
		private int c1;
		private int c2;

		public PNFViolation( int r1, int r2, int c1, int c2 ) {
			this.r1 = r1 + 1;
			this.r2 = r2 + 1;
			this.c1 = c1 + 1;
			this.c2 = c2 + 1;
		}

		public void append( StringBuilder buffer ) {
			if ( r2 > r1 ) {
				buffer.append( r1 ).append( ' ' ).append( r2 ).append( '\n' );
			} else {
				buffer.append( r2 ).append( ' ' ).append( r1 ).append( '\n' );
			}

			if ( c2 > c1 ) {
				buffer.append( c1 ).append( ' ' ).append( c2 ).append( '\n' );
			} else {
				buffer.append( c2 ).append( ' ' ).append( c1 ).append( '\n' );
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
