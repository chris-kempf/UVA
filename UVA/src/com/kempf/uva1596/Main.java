package com.kempf.uva1596;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String progLine = reader.readln();

			if ( ".".equals( progLine ) ) {
				break;
			}

			int line = 1;
			int errorLine = 0;
			Program p = new Program();
			if ( !p.process( progLine ) ) {
				errorLine = 1;
			}

			while ( !( progLine = reader.readln() ).equals( "." ) ) {
				++line;

				if ( !p.process( progLine ) ) {
					if ( errorLine == 0 ) {
						errorLine = line;
					}
				}
			}

			buffer.append( errorLine ).append( '\n' );
		}

		System.out.print( buffer );
	}

	protected static class Program {
		private Map<String, Array> nameToArray = new HashMap<String, Array>();

		protected boolean process( String line ) {
			if ( line.contains( "=" ) ) {
				String[] exp = line.split( "=" );
				ArrayNameAndIndex anidx = processArray( exp[0] );

				if ( !defined( anidx.name ) ) {
					return false;
				}

				int value = eval( exp[1] );
				if ( value == -1 ) {
					return false;
				}

				return nameToArray.get( anidx.name ).assign( anidx.idx, value );
			} else {
				ArrayNameAndIndex anidx = processArray( line );

				if ( anidx.valid() ) {
					nameToArray.put( anidx.name, new Array( anidx.name, anidx.idx ) );
					return true;
				}
			}

			return false;
		}

		protected boolean defined( String array ) {
			return nameToArray.containsKey( array );
		}

		protected boolean inRange( String array, int idx ) {
			return nameToArray.get( array ).inRange( idx );
		}

		protected boolean initialized( String array, int idx ) {
			if ( defined( array ) ) {
				return nameToArray.get( array ).initialized( idx );
			}

			return false;
		}

		protected int getValueForIdx( String array, int idx ) {
			return nameToArray.get( array ).read( idx );
		}

		protected ArrayNameAndIndex processArray( String line ) {
			String name = String.valueOf( line.charAt( 0 ) );
			int idx = eval( line.substring( 2, line.length() - 1 ) );

			return new ArrayNameAndIndex( name, idx );
		}

		protected int eval( String line ) {
			if ( Character.isDigit( line.charAt( 0 ) ) ) {
				return Integer.parseInt( line );
			} else {
				String name = String.valueOf( line.charAt( 0 ) );
				int idx = eval( line.substring( 2, line.length() - 1 ) );

				if ( defined( name ) && initialized( name, idx ) ) {
					return getValueForIdx( name, idx );
				}

				return -1;
			}
		}

	}

	protected static class ArrayNameAndIndex {
		private final String name;
		private final int idx;

		public ArrayNameAndIndex( String name, int idx ) {
			this.name = name;
			this.idx = idx;
		}

		public boolean valid() {
			return idx != -1;
		}

	}

	private static class Array {
		private String name;
		private int len;
		private Map<Integer, Integer> idxToValue = new HashMap<Integer, Integer>();

		public Array( String name, int len ) {
			this.name = name;
			this.len = len;
		}

		public int read( int idx ) {
			return idxToValue.get( idx );
		}

		public boolean inRange( int idx ) {
			if ( idx >= len ) {
				return false;
			}

			return true;
		}

		public boolean assign( int idx, int value ) {
			if ( inRange( idx ) ) {
				idxToValue.put( idx, value );
				return true;
			}

			return false;
		}

		public boolean initialized( int idx ) {
			return idxToValue.containsKey( idx );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
