package com.kempf.algo.codejam201611a;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class B {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][] grid;
	private int N;
	private List<Soldiers> arrayed = new ArrayList<Soldiers>();
	private int[] order;
	private boolean done;
	private List<Soldiers> battalion = new ArrayList<Soldiers>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			N = reader.nextInt();
			battalion.clear();

			for ( int j = 0, lim = 2 * N - 1; j < lim; ++j ) {
				int[] line = new int[ N ];

				for ( int k = 0; k < N; ++k ) {
					line[k] = reader.nextInt();
				}

				Soldiers s = new Soldiers( line );
				battalion.add( s );
			}

			Collections.sort( battalion );
			order = new int[ 2 * N ];
			done = false;
			grid = new int[ N ][ N ];
			backtrack( 0 );

			buffer.append( "Case #" ).append( i ).append( ":" );
			Set<Soldiers> bset = new HashSet<Soldiers>( arrayed );
			for ( Soldiers ar : arrayed ) {
				if ( !bset.contains( ar ) ) {
					for ( int k = 0; k < ar.line.length; ++k ) {
						buffer.append( ' ' ).append( ar.line[k] );
					}

					buffer.append( '\n' );
					break;
				}
			}
		}

		System.out.print( buffer );
	}

	public void backtrack( int idx ) {
		if ( idx == 2 * N ) {
			if ( ordered() ) {
				collectSoldiers();
				done = true;
			}
		} else if ( !done ) {
			order[idx] = idx;
			order[idx + 1] = idx + 1;
			backtrack( idx + 2 );
			order[idx] = idx + 1;
			order[idx + 1] = idx;
			backtrack( idx + 2 );
		}
	}

	private boolean ordered() {
		for ( int i = 0; i < 2 * N - 1; ++i ) {
			if ( order[i] >= battalion.size() ) {
				return false;
			}
			Soldiers cur = battalion.get( order[i] );

			if ( i % 2 == 0 ) {
				int r = i / 2;

				for ( int j = 0; j < N; ++j ) {
					grid[r][j] = cur.line[j];
				}
			} else {
				int c = i / 2;

				for ( int j = 0; j < N; ++j ) {
					grid[j][c] = cur.line[j];
				}
			}
		}

		for ( int i = 0; i < N; ++i ) {
			for ( int j = 1; j < N; ++j ) {
				if ( grid[i][j - 1] >= grid[i][j] ) {
					return false;
				}
			}
		}

		return true;
	}

	private void collectSoldiers() {
		arrayed.clear();

		for ( int r = 0; r < N; ++r ) {
			int[] row = new int[ N ];
			System.arraycopy( grid[r], 0, row, 0, N );
			arrayed.add( new Soldiers( row ) );

			int[] col = new int[ N ];
			for ( int c = 0; c < N; ++c ) {
				col[c] = grid[c][r];
			}

			arrayed.add( new Soldiers( col ) );
		}
	}

	private static class Soldiers implements Comparable<Soldiers> {
		private int[] line;

		public Soldiers( int[] line ) {
			this.line = line;
		}

		@Override
		public int compareTo( Soldiers o ) {
			return line[0] - o.line[0];
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( line );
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
			Soldiers other = (Soldiers) obj;
			if ( !Arrays.equals( line, other.line ) )
				return false;
			return true;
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
		new B().solve();
	}

}
