package com.kempf.uva11205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	private static int[] masks;

	static {
		masks = new int[ 15 ];

		masks[0] = 1;
		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int LEDs = reader.nextInt();
			int numNumerals = reader.nextInt();

			List<Numeral> numerals = new ArrayList<Numeral>();
			for ( int j = 0; j < numNumerals; ++j ) {
				Numeral numeral = new Numeral( LEDs );
				numerals.add( numeral );

				for ( int k = 0; k < LEDs; ++k ) {
					if ( reader.nextInt() == 1 ) {
						numeral.setLED( k );
					}
				}
			}

			lightItUp( numerals, LEDs, numNumerals );
		}
	}

	private void lightItUp( List<Numeral> numerals, int LEDs, int numNumerals ) {
		int state = (int) Math.pow( 2, LEDs );
		Set<Numeral> fired = new HashSet<Numeral>();
		int minLEDs = LEDs;

		for ( int i = 1; i <= state; ++i ) {
			clear( numerals );
			fired.clear();
			int numLEDsOn = 0;

			for ( int j = 0; j < LEDs; ++j ) {
				if ( ( i & masks[j] ) == masks[j] ) {
					++numLEDsOn;

					for ( int k = 0; k < numNumerals; ++k ) {
						numerals.get( k ).fireLED( j );
					}
				}
			}

			for ( Numeral numeral : numerals ) {
				fired.add( numeral );
			}

			if ( fired.size() == numNumerals && numLEDsOn < minLEDs ) {
				minLEDs = numLEDsOn;
			}
		}

		System.out.println( minLEDs );
	}

	private void clear( List<Numeral> numerals ) {
		for ( Numeral numeral : numerals ) {
			numeral.clear();
		}
	}

	private static class Numeral {
		private static byte ZERO = 0;

		private byte[] rep;
		private byte[] on;

		public Numeral( int LEDs ) {
			rep = new byte[ LEDs ];
			on = new byte[ LEDs ];
		}

		public void clear() {
			Arrays.fill( on, ZERO );
		}

		public void setLED( int idx ) {
			rep[idx] = 1;
		}

		public void fireLED( int idx ) {
			if ( rep[idx] == 1 ) {
				on[idx] = 1;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( on );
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
			Numeral other = (Numeral) obj;
			if ( !Arrays.equals( on, other.on ) )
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
