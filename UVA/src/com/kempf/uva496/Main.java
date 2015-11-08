package com.kempf.uva496;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String A = reader.readln();

			if ( A == null || "no".equals( A ) ) {
				break;
			}

			String B = reader.readln();

			Set<Integer> a = toSet( A );
			Set<Integer> b = toSet( B );

			if ( a.equals( b ) ) {
				buffer.append( "A equals B\n" );
			} else if ( a.containsAll( b ) ) {
				buffer.append( "B is a proper subset of A\n" );
			} else if ( b.containsAll( a ) ) {
				buffer.append( "A is a proper subset of B\n" );
			} else {
				boolean disjoint = true;

				for ( int i : a ) {
					if ( b.contains( i ) ) {
						disjoint = false;
						break;
					}
				}

				if ( disjoint ) {
					buffer.append( "A and B are disjoint\n" );
				} else {
					buffer.append( "I'm confused!\n" );
				}
			}
		}

		System.out.print( buffer );
	}

	private Set<Integer> toSet( String n ) {
		Set<Integer> set = new HashSet<Integer>();
		String[] chunks = n.split( " " );

		for ( String str : chunks ) {
			set.add( Integer.parseInt( str ) );
		}

		return set;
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
