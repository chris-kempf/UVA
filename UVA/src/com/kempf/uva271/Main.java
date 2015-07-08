package com.kempf.uva271;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private int idx;
	private boolean isSentence;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String sentence;

		while ( ( sentence = reader.readln() ) != null ) {
			idx = 0;
			isSentence = true;
			parse( sentence );

			if ( isSentence ) {
				isSentence = idx == sentence.length();
			}
			System.out.println( isSentence ? "YES" : "NO" );
		}
	}

	private void parse( String sentence ) {
		if ( idx >= sentence.length() ) {
			isSentence = false;
			return;
		}

		char next = sentence.charAt( idx );
		Generator gen = Generator.parse( next );

		if ( gen != null ) {
			++idx;
			for ( int i = 0; i < gen.components; ++i ) {
				parse( sentence );
			}
		} else if ( Sentence.parse( next ) != null ) {
			++idx;
		}
	}

	private static enum Sentence {
		p,
		q,
		r,
		s,
		t,
		u,
		v,
		w,
		x,
		y,
		z;

		public static Sentence parse( char c ) {
			if ( pos.indexOf( c ) == -1 ) {
				return null;
			}

			return Sentence.values()[c - 'p'];
		}

		private static final String pos = "pqrstuvwxyz";
	}

	public static enum Generator {
		N(
				1 ),
		C(
				2 ),
		D(
				2 ),
		E(
				2 ),
		I(
				2 );

		public static Generator parse( char c ) {
			switch ( c ) {
				case 'N' :
					return N;
				case 'C' :
					return C;
				case 'D' :
					return D;
				case 'E' :
					return E;
				case 'I' :
					return I;
				default:
					return null;
			}
		}

		private int components;

		private Generator( int components ) {
			this.components = components;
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
