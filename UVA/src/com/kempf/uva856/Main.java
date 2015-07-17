package com.kempf.uva856;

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
		String code;
		Vigenere cipher = new Vigenere();
		boolean first = true;

		while ( ( code = reader.readln() ) != null ) {
			List<EncodedNumber> encoded = cipher.decrypt( code );
			Collections.sort( encoded );

			if ( !first ) {
				System.out.println();
			}

			for ( EncodedNumber enc : encoded ) {
				System.out.println( enc );
			}

			first = false;
		}
	}

	private static class Vigenere {
		private static char[][] alphabets = new char[ 26 ][];

		static {
			String alphabet = "BCDEFGHIJKLMNOPQRSTUVWXYZA";
			alphabets[0] = alphabet.toCharArray();

			for ( int i = 1; i < 26; ++i ) {
				alphabet = alphabet.substring( 1 ) + alphabet.charAt( 0 );
				alphabets[i] = alphabet.toCharArray();
			}
		}

		public List<EncodedNumber> decrypt( String cipher ) {
			StringBuilder buffer = new StringBuilder( 32 );
			List<EncodedNumber> properEncodings = new ArrayList<EncodedNumber>();
			Number[] nums = Number.values();

			for ( int i = 0; i < nums.length; ++i ) {
				for ( int j = 0; j < nums.length; ++j ) {
					for ( int k = 0; k < nums.length; ++k ) {
						EncodedNumber encoding = encode( cipher, nums[i], nums[j], nums[k], buffer );

						if ( encoding != null
								&& encoding.first.name.length() + encoding.second.name.length() + encoding.third.name.length() == cipher.length() ) {

							properEncodings.add( encoding );
						}
					}
				}
			}

			return properEncodings;
		}

		private EncodedNumber encode( String cipher, Number one, Number two, Number three, StringBuilder buffer ) {
			buffer.setLength( 0 );

			if ( encode( 0, cipher, one, buffer ) ) {
				if ( encode( one.name.length(), cipher, two, buffer ) ) {
					if ( encode( one.name.length() + two.name.length(), cipher, three, buffer ) ) {
						return new EncodedNumber( buffer.toString(), one, two, three );
					}
				}
			}

			return null;
		}

		private boolean encode( int cidx, String cipher, Number num, StringBuilder buffer ) {
			String plain = num.name;

			for ( char pc : plain.toCharArray() ) {
				if ( cidx >= cipher.length() ) {
					return false;
				}

				char nextC = cipher.charAt( cidx++ );
				int colIdx = pc - 'a';
				for ( int keyC = 0; keyC < 26; ++keyC ) {
					if ( alphabets[keyC][colIdx] == nextC ) {
						buffer.append( (char) ( keyC + 'A' ) );
						break;
					}
				}
			}

			return true;
		}
	}

	private static class EncodedNumber implements Comparable<EncodedNumber> {
		private String impliedKey;
		private Number first;
		private Number second;
		private Number third;

		public EncodedNumber( String impliedKey, Number first, Number second, Number third ) {
			this.impliedKey = impliedKey;
			this.first = first;
			this.second = second;
			this.third = third;
		}

		public String toString() {
			return impliedKey + " -> " + first.name + second.name + third.name;
		}

		@Override
		public int compareTo( EncodedNumber o ) {
			int dif = o.first.ordinal() - first.ordinal();
			if ( dif != 0 ) {
				return dif;
			}

			dif = o.second.ordinal() - second.ordinal();
			if ( dif != 0 ) {
				return dif;
			}

			return o.third.ordinal() - third.ordinal();
		}
	}

	private static enum Number {
		zero(
				"zero" ),
		one(
				"one" ),
		two(
				"two" ),
		three(
				"three" ),
		four(
				"four" ),
		five(
				"five" ),
		six(
				"six" ),
		seven(
				"seven" ),
		eight(
				"eight" ),
		nine(
				"nine" );

		private String name;

		private Number( String name ) {
			this.name = name;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
