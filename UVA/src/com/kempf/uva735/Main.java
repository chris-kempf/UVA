package com.kempf.uva735;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	private static int[] darts;

	static {
		Set<Integer> unique = new HashSet<Integer>();
		unique.add( 0 );
		unique.add( 50 );

		for ( int i = 1; i <= 20; ++i ) {
			unique.add( i );
			unique.add( 2 * i );
			unique.add( 3 * i );
		}

		darts = new int[ unique.size() ];
		int idx = 0;
		for ( int dart : unique ) {
			darts[idx++] = dart;
		}

		Arrays.sort( darts );
	}

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 16000 );
		InputReader reader = new InputReader( System.in );
		int score;

		while ( ( score = reader.nextInt() ) > 0 ) {
			Set<Combo> combos = new HashSet<Combo>();
			int perms = 0;

			for ( int d1 = 0; d1 < darts.length && darts[d1] <= score; ++d1 ) {
				for ( int d2 = 0; d2 < darts.length && darts[d1] + darts[d2] <= score; ++d2 ) {
					for ( int d3 = 0; d3 < darts.length && darts[d1] + darts[d2] + darts[d3] <= score; ++d3 ) {
						if ( darts[d1] + darts[d2] + darts[d3] == score ) {
							combos.add( new Combo( new int[] { d1, d2, d3 } ) );
							++perms;
						}
					}
				}
			}

			if ( combos.size() == 0 ) {
				buffer.append( String.format( "THE SCORE OF %d CANNOT BE MADE WITH THREE DARTS.", score ) ).append( '\n' );
			} else {
				buffer.append( String.format( "NUMBER OF COMBINATIONS THAT SCORES %d IS %d.", score, combos.size() ) ).append( '\n' );
				buffer.append( String.format( "NUMBER OF PERMUTATIONS THAT SCORES %d IS %d.", score, perms ) ).append( '\n' );
			}

			buffer.append( "**********************************************************************" ).append( '\n' );
		}

		buffer.append( "END OF OUTPUT" );
		System.out.println( buffer );
	}

	private static class Combo {
		private int[] darts;

		public Combo( int[] darts ) {
			this.darts = darts;
			Arrays.sort( this.darts );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( darts );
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
			Combo other = (Combo) obj;
			if ( !Arrays.equals( darts, other.darts ) )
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
