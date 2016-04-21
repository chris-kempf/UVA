package com.kempf.uva201;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private BarKeep bk;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int serial = 1;

		while ( ( N = reader.nextInt() ) != -1 ) {
			if ( serial > 1 ) {
				buffer.append( "\n**********************************\n\n" );
			}

			buffer.append( "Problem #" ).append( serial++ ).append( "\n\n" );
			bk = new BarKeep();
			int edges = reader.nextInt();

			for ( int i = 0; i < edges; ++i ) {
				String type = reader.next();
				int start = reader.nextInt();
				int end = reader.nextInt();

				bk.addBar( new Bar( BarType.valueOf( type ), start, end ) );
			}

			int[] cts = new int[ N + 1 ];
			for ( int i = 1; i <= N; ++i ) {
				for ( int row = 1; row <= N; ++row ) {
					for ( int col = 1; col <= N; ++col ) {
						if ( haveBar( BarType.H, row, col, i ) && haveBar( BarType.H, row + i, col, i ) && haveBar( BarType.V, row, col, i )
								&& haveBar( BarType.V, row, col + i, i ) ) {

							++cts[i];
						}
					}
				}
			}

			boolean haveOne = false;
			for ( int i = 1; i <= N; ++i ) {
				if ( cts[i] > 0 ) {
					buffer.append( cts[i] ).append( " square (s) of size " ).append( i ).append( '\n' );
					haveOne = true;
				}
			}

			if ( !haveOne ) {
				buffer.append( "No completed squares can be found.\n" );
			}
		}

		System.out.print( buffer );
	}

	private boolean haveBar( BarType type, int row, int col, int len ) {
		for ( int i = 0; i < len; ++i ) {
			if ( type == BarType.H ) {
				if ( !bk.haveBar( type, row, col + i ) ) {
					return false;
				}
			} else if ( type == BarType.V ) {
				if ( !bk.haveBar( type, row + i, col ) ) {
					return false;
				}
			}
		}

		return true;
	}

	private static class BarKeep {
		private Set<Bar> bars = new HashSet<Bar>();
		private Bar placeHolder = new Bar( BarType.H, -1, -1 );

		public boolean haveBar( BarType type, int row, int col ) {
			placeHolder.type = type;
			placeHolder.row = row;
			placeHolder.col = col;

			return bars.contains( placeHolder );
		}

		public void addBar( Bar bar ) {
			bars.add( bar );
		}
	}

	private static class Bar {
		private BarType type;
		private int row;
		private int col;

		public Bar( BarType type, int row, int col ) {
			this.type = type;
			this.row = row;
			this.col = col;

			if ( type == BarType.V ) {
				this.row = col;
				this.col = row;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + col;
			result = prime * result + row;
			result = prime * result + ( ( type == null ) ? 0 : type.hashCode() );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Bar other = (Bar) obj;
			if ( col != other.col )
				return false;
			if ( row != other.row )
				return false;
			if ( type != other.type )
				return false;
			return true;
		}

	}

	private static enum BarType {
		V, H;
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
