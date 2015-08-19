package com.kempf.uva11236;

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

class Main {
	private static final double INC = 0.01;
	private static final double EPS = 0.001;

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 8096 );
		Set<Solution> sols = new HashSet<Solution>();

		for ( double a = 0.08; a <= 1.25; a += INC ) {
			for ( double b = 1.00; b <= 6.00; b += INC ) {
				double sumab = a + b;
				double prodab = a * b;

				for ( double c = 1.00; c <= 10.0; c += INC ) {
					double sumabc = sumab + c;
					double prodabc = prodab * c;

					for ( double d = 1.25; d <= 20.0; d += INC ) {
						if ( prodabc * d > 20.0 ) {
							break;
						}
						if ( Math.abs( sumabc + d ) - ( prodabc * d ) < EPS ) {
							sols.add( new Solution( a, b, c, d ) );
						}
					}
				}
			}
		}

		List<Solution> s = new ArrayList<Solution>( sols );
		Collections.sort( s );
		System.out.println( sols.size() );
		for ( Solution sol : s ) {
			sol.append( buffer );
		}

		System.out.print( buffer );
	}

	private static class Solution implements Comparable<Solution> {
		private String string;

		public Solution( double... sol ) {
			Arrays.sort( sol );
			string = String.format( "%.2f %.2f %.2f %.2f\n", sol[0], sol[1], sol[2], sol[3] );
		}

		public void append( StringBuilder buffer ) {
			buffer.append( string );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( string == null ) ? 0 : string.hashCode() );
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
			Solution other = (Solution) obj;
			if ( string == null ) {
				if ( other.string != null )
					return false;
			} else if ( !string.equals( other.string ) )
				return false;
			return true;
		}

		@Override
		public int compareTo( Solution o ) {
			return string.compareTo( o.string );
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
