package com.kempf.uva759;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 256 );
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Map<String, Integer> r = new HashMap<String, Integer>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		loadMap();

		while ( true ) {
			String num = reader.readln();

			if ( num == null || num.equals( "fr" ) ) {
				break;
			}

			num = num.trim();
			if ( num.isEmpty() ) {
				buffer.append( "0\n" );
				continue;
			}

			Integer arabic = r.get( num );

			if ( arabic != null ) {
				buffer.append( arabic ).append( '\n' );
			} else {
				buffer.append( "This is not a valid number\n" );
			}
		}

		System.out.print( buffer );
	}

	private void loadMap() {
		for ( int i = 1; i < 4000; ++i ) {
			r.put( convertToRoman( i ), i );
		}
	}

	private int convertToArabic( String num ) {
		int idx = 0;
		int lim = num.length();
		int arabic = 0;

		while ( idx < lim ) {
			Roman next = getDual( idx, num, lim );
			String numeral = num.substring( idx, idx + 1 );

			if ( next == null ) {
				next = Roman.fromString( numeral );
			} else {
				++idx;
			}

			arabic += next.getArabic();
			++idx;
		}

		return arabic;
	}

	private Roman getDual( int idx, String num, int lim ) {
		if ( idx + 1 < lim ) {
			return Roman.fromString( num.substring( idx, idx + 2 ) );
		}

		return null;
	}

	private String convertToRoman( int num ) {
		aux.setLength( 0 );

		while ( num > 0 ) {
			Roman next = Roman.next( num );
			aux.append( next );
			num -= next.getArabic();
		}

		return aux.toString();
	}

	private static enum Roman {
		I( 1 ), IV( 4 ), V( 5 ), IX( 9 ), X( 10 ), XL( 40 ), L( 50 ), XC( 90 ), C( 100 ), CD( 400 ), D( 500 ), CM( 900 ), M( 1000 );

		public static Roman next( int num ) {
			Roman[] romans = Roman.values();

			for ( int i = romans.length - 1; i >= 0; --i ) {
				if ( num >= romans[i].getArabic() ) {
					return romans[i];
				}
			}

			return I;
		}

		public static boolean isRoman( String num ) {
			return Character.isAlphabetic( num.charAt( 0 ) );
		}

		public static Roman fromString( String v ) {
			if ( v.equals( "I" ) ) {
				return I;
			}
			if ( v.equals( "IV" ) ) {
				return IV;
			}
			if ( v.equals( "V" ) ) {
				return V;
			}
			if ( v.equals( "IX" ) ) {
				return IX;
			}
			if ( v.equals( "X" ) ) {
				return X;
			}
			if ( v.equals( "XL" ) ) {
				return XL;
			}
			if ( v.equals( "L" ) ) {
				return L;
			}
			if ( v.equals( "XC" ) ) {
				return XC;
			}
			if ( v.equals( "C" ) ) {
				return C;
			}
			if ( v.equals( "CD" ) ) {
				return CD;
			}
			if ( v.equals( "D" ) ) {
				return D;
			}
			if ( v.equals( "CM" ) ) {
				return CM;
			}
			if ( v.equals( "M" ) ) {
				return M;
			}

			return null;
		}

		public int getArabic() {
			return arabic;
		}

		private int arabic;

		private Roman( int val ) {
			this.arabic = val;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return 0;
			}

			return Long.parseLong( next );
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
