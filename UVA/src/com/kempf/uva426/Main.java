package com.kempf.uva426;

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
		reader.readln();
		String entry;
		List<Check> checks = new ArrayList<Check>();
		StringBuilder buffer = new StringBuilder( 20000 );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			while ( ( entry = reader.readln() ) != null ) {
				if ( entry.isEmpty() ) {
					ledger( checks, buffer );
					checks.clear();
					break;
				} else {
					Check check = new Check( entry );

					if ( check.val < 1000000.00 ) {
						checks.add( new Check( entry ) );
					}
				}
			}
		}

		if ( checks.size() > 0 ) {
			ledger( checks, buffer );
		}

		System.out.print( buffer );
	}

	private void ledger( List<Check> checks, StringBuilder buffer ) {
		Collections.sort( checks );
		checkOrder( checks );

		Check[][] grid = grid( checks );
		for ( int r = 0; r < grid.length; ++r ) {
			for ( int c = 0; c < 3; ++c ) {
				Check next = grid[r][c];

				if ( next == null ) {
					break;
				} else {
					if ( c > 0 ) {
						buffer.append( "   " );
					}
					next.enterCheck( buffer );
				}
			}

			buffer.append( '\n' );
		}
	}

	private void checkOrder( List<Check> checks ) {
		for ( int i = 1, limit = checks.size(); i < limit; ++i ) {
			if ( checks.get( i ).num - checks.get( i - 1 ).num != 1 ) {
				checks.get( i ).outOfOrder = true;
			}
		}
	}

	private Check[][] grid( List<Check> checks ) {
		int count = checks.size();
		int rows = count / 3;

		if ( count % 3 != 0 ) {
			++rows;
		}

		Check[][] grid = new Check[ rows ][ 3 ];
		int col = 0;
		int row = 0;
		for ( int i = 0; i < count; ++i ) {
			if ( row == rows ) {
				row = 0;
				++col;
			}

			grid[row][col] = checks.get( i );
			++row;
		}

		return grid;
	}

	private static class Check implements Comparable<Check> {
		private int num;
		private double val;
		private String date;
		private boolean outOfOrder;

		public Check( String check ) {
			String[] cs = check.split( "\\s+" );

			date = cs[0];
			num = Integer.parseInt( cs[1] );

			if ( cs.length > 2 ) {
				String vStr = cs[2];
				int decSpot = vStr.indexOf( '.' );

				if ( decSpot != -1 ) {
					int dec = vStr.length() - decSpot;

					if ( dec > 2 ) {
						val = Double.parseDouble( vStr.substring( 0, decSpot + 3 ) );
					} else {
						val = Double.parseDouble( vStr );
					}
				} else {
					val = Double.parseDouble( vStr );
				}
			}
		}

		public void enterCheck( StringBuilder buffer ) {
			if ( outOfOrder ) {
				appendNum( buffer );
				buffer.append( "* " );
				appendVal( buffer );
				buffer.append( ' ' );
				buffer.append( date );
			} else {
				appendNum( buffer );
				buffer.append( "  " );
				appendVal( buffer );
				buffer.append( ' ' );
				buffer.append( date );
			}
		}

		private void appendVal( StringBuilder buffer ) {
			String vStr = String.valueOf( val );
			int decSpot = vStr.indexOf( '.' );
			int dec = vStr.length() - decSpot;

			if ( dec > 2 ) {
				vStr = vStr.substring( 0, decSpot + 3 );
			} else if ( dec == 2 ) {
				vStr += '0';
			} 

			while ( vStr.length() < 9 ) {
				vStr = ' ' + vStr;
			}

			buffer.append( vStr );
		}

		private void appendNum( StringBuilder buffer ) {
			String n = String.valueOf( num );

			while ( n.length() < 4 ) {
				n = ' ' + n;
			}

			buffer.append( n );
		}

		@Override
		public int compareTo( Check o ) {
			return num - o.num;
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
