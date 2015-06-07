package com.kempf.uva677;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		boolean processedOne = false;

		while ( true ) {
			int n = reader.nextInt();
			int len = reader.nextInt();

			if ( n == -1 && len == -1 ) {
				break;
			}

			if ( processedOne ) {
				System.out.println();
			}
			processedOne = true;

			int[][] adj = new int[ n ][ n ];
			for ( int i = 0; i < n; ++i ) {
				for ( int j = 0; j < n; ++j ) {
					adj[i][j] = reader.nextInt();
				}
			}

			walk( adj, n, len );
			reader.nextInt();
		}
	}

	private void walk( int[][] adj, int n, int len ) {
		Stack<Walk> walks = getInitalStepsFromStart( adj, n );
		Set<String> walkReps = new HashSet<String>();

		while ( !walks.isEmpty() ) {
			Walk next = walks.pop();

			if ( next.len() == len ) {
				walkReps.add( next.toString() );
			} else {
				int last = next.nodes.get( next.len() );

				for ( int i = 0; i < n; ++i ) {
					if ( adj[last][i] == 1 && !next.contains( i ) ) {
						Walk nextStartingHere = new Walk( next );
						nextStartingHere.nodes.add( i );
						walks.add( nextStartingHere );
					}
				}
			}
		}

		print( walkReps, len );
	}

	private void print( Set<String> walks, int len ) {
		if ( walks.size() == 0 ) {
			System.out.println( "no walk of length " + len );
			return;
		}

		List<String> sorted = new ArrayList<String>( walks );
		Collections.sort( sorted );
		StringBuilder buffer = new StringBuilder( 4096 );

		for ( String walk : sorted ) {
			buffer.append( walk ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private Stack<Walk> getInitalStepsFromStart( int[][] adj, int n ) {
		Stack<Walk> walks = new Stack<Walk>();

		for ( int i = 0; i < n; ++i ) {
			if ( adj[0][i] == 1 ) {
				Walk walk = new Walk();

				walk.nodes.add( 0 );
				walk.nodes.add( i );

				walks.push( walk );
			}
		}

		return walks;
	}

	private static class Walk {
		private List<Integer> nodes;

		public Walk() {
			nodes = new ArrayList<Integer>();
		}

		public Walk( Walk other ) {
			nodes = new ArrayList<Integer>( other.nodes.size() );

			for ( int n : other.nodes ) {
				nodes.add( n );
			}
		}

		public int len() {
			return nodes.size() - 1;
		}

		public boolean contains( int n ) {
			return nodes.contains( n );
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 32 );
			buffer.append( '(' );

			for ( int i = 0, len = nodes.size(); i < len; ++i ) {
				buffer.append( nodes.get( i ) + 1 );

				if ( i < len - 1 ) {
					buffer.append( ',' );
				}
			}

			buffer.append( ')' );
			return buffer.toString();
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( nodes == null ) ? 0 : nodes.hashCode() );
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
			Walk other = (Walk) obj;
			if ( nodes == null ) {
				if ( other.nodes != null )
					return false;
			} else if ( !nodes.equals( other.nodes ) )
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
