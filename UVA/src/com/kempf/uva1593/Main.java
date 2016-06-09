package com.kempf.uva1593;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int longest;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<String> code = new ArrayList<String>();
		String line = null;

		while ( ( line = reader.readln() ) != null ) {
			if ( "kempf".equals( line ) ) {
				break;
			}

			code.add( line );
		}

		process( code );
		System.out.print( buffer );
	}

	private void process( List<String> code ) {
		String[][] p = parse( code );
		StringBuilder[] bufs = new StringBuilder[ p.length ];
		for ( int i = 0; i < bufs.length; ++i ) {
			bufs[i] = new StringBuilder( 256 );
		}

		for ( int idx = 0; idx < longest; ++idx ) {
			int len = 0;

			for ( int j = 0; j < p.length; ++j ) {
				if ( idx < p[j].length ) {
					len = Math.max( len, p[j][idx].length() );
				}
			}

			for ( int j = 0; j < p.length; ++j ) {
				if ( idx < p[j].length ) {
					bufs[j].append( ' ' ).append( p[j][idx] );
					append( bufs[j], len - p[j][idx].length() );
				}
			}
		}

		for ( StringBuilder buf : bufs ) {
			buffer.append( buf.toString().trim() ).append( '\n' );
		}
	}

	private void append( StringBuilder buf, int spaces ) {
		for ( int s = 0; s < spaces; ++s ) {
			buf.append( ' ' );
		}
	}

	private String[][] parse( List<String> code ) {
		String[][] prog = new String[ code.size() ][];

		for ( int i = 0, lim = code.size(); i < lim; ++i ) {
			prog[i] = code.get( i ).trim().split( "\\s+" );

			if ( prog[i].length > longest ) {
				longest = prog[i].length;
			}
		}

		return prog;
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
