package com.kempf.uva11368;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private List<Doll> dolls = new ArrayList<Doll>( 20000 );
	private List<Integer> ws = new ArrayList<Integer>( 20000 );
	private StringBuilder buffer = new StringBuilder( 8096 );

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );

		int cases = reader.nextInt();
		for ( int i = 0; i < cases; ++i ) {
			dolls.clear();
			int dollCount = reader.nextInt();

			for ( int j = 0; j < dollCount; ++j ) {
				dolls.add( new Doll( reader.nextInt(), reader.nextInt() ) );
			}

			Collections.sort( dolls );
			russianDolls();
		}

		System.out.print( buffer );
	}

	private void russianDolls() {
		ws.clear();

		for ( Doll doll : dolls ) {
			int wn = ws.size();
			int curw = doll.w;
			int bidx = Collections.binarySearch( ws, curw );

			if ( bidx < 0 ) {
				bidx = -( bidx + 1 );

				if ( bidx == 0 && wn == 0 ) {
					ws.add( curw );
				} else if ( bidx >= wn ) {
					ws.add( curw );
				} else {
					ws.remove( bidx );
					ws.add( bidx, Integer.valueOf( curw ) );
				}
			} else {
				++bidx;

				while ( bidx < wn && ws.get( bidx ) == curw ) {
					++bidx;
				}

				if ( bidx >= wn ) {
					ws.add( curw );
				} else {
					ws.remove( bidx );
					ws.add( bidx, Integer.valueOf( curw ) );
				}
			}
		}

		buffer.append( ws.size() ).append( '\n' );
	}

	private static class Doll implements Comparable<Doll> {
		private int w;
		private int h;

		public Doll( int w, int h ) {
			this.w = w;
			this.h = h;
		}

		@Override
		public int compareTo( Doll o ) {
			int hdif = o.h - h;

			if ( hdif != 0 ) {
				return hdif;
			}

			return w - o.w;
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
