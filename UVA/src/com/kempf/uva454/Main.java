package com.kempf.uva454;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Main {

	void solve() throws IOException {
		int testCases = Integer.parseInt( Main.readln().trim() );
		Main.readln();

		List<Paly> pals = new ArrayList<Paly>();
		for ( int i = 0; i < testCases; ++i ) {
			while ( true ) {
				String next = Main.readln();

				if ( next.isEmpty() ) {
					break;
				}

				pals.add( new Paly( next ) );
			}

			processPals( pals );
			pals.clear();
			System.out.println();
		}
	}

	private void processPals( List<Paly> paly ) {
		List<PalPair> pairs = new ArrayList<PalPair>();

		for ( int i = 0; i < paly.size(); ++i ) {
			for ( int j = i + 1; j < paly.size(); ++j ) {
				if ( paly.get( i ).equals( paly.get( j ) ) ) {
					pairs.add( new PalPair( paly.get( i ).pal, paly.get( j ).pal ) );
				}
			}
		}

		Collections.sort( pairs );

		for ( PalPair pair : pairs ) {
			System.out.println( pair.one + " = " + pair.two );
		}
	}

	private static class PalPair implements Comparable<PalPair> {
		private String one;
		private String two;

		public PalPair( String one, String two ) {
			this.one = one;
			this.two = two;

			if ( two.compareTo( one ) < 0 ) {
				this.two = one;
				this.one = two;
			}
		}

		@Override
		public int compareTo( PalPair o ) {
			int dFirst = one.compareTo( o.one );

			if ( dFirst != 0 ) {
				return dFirst;
			}

			return two.compareTo( o.two );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( one == null ) ? 0 : one.hashCode() );
			result = prime * result + ( ( two == null ) ? 0 : two.hashCode() );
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
			PalPair other = (PalPair) obj;
			if ( one == null ) {
				if ( other.one != null )
					return false;
			} else if ( !one.equals( other.one ) )
				return false;
			if ( two == null ) {
				if ( other.two != null )
					return false;
			} else if ( !two.equals( other.two ) )
				return false;
			return true;
		}

	}

	private static class Paly {
		private String pal;
		private int[] count;

		public Paly( String pal ) {
			this.pal = pal;
			count = new int[ 26 ];

			for ( char c : pal.toLowerCase().toCharArray() ) {
				if ( c == ' ' ) {
					continue;
				}

				++count[c - 'a'];
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( count );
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
			Paly other = (Paly) obj;
			if ( !Arrays.equals( count, other.count ) )
				return false;
			return true;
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
