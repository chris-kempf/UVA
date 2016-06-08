package com.kempf.uva10875;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			boolean fiveNonNulls = true;
			String[] exp = new String[ 5 ];

			for ( int i = 0; i < 5; ++i ) {
				exp[i] = reader.readln();

				if ( exp[i] == null ) {
					fiveNonNulls = false;
				}
			}
			reader.readln();

			if ( !fiveNonNulls ) {
				break;
			}

			if ( !evaluate( exp ) ) {
				break;
			}
		}

		System.out.print( buffer );
	}

	private boolean evaluate( String[] exp ) {
		Token[] toks = getTokens( exp );

		if ( toks.length == 1 && toks[0] == Token.Zero ) {
			return false;
		}

		Stack<Integer> operands = new Stack<Integer>();
		List<Token> ops = new ArrayList<Token>();
		StringBuilder buffer = new StringBuilder( 64 );
		for ( int i = 0; i < toks.length; ++i ) {
			Token next = toks[i];

			if ( Token.isOp( next ) ) {
				operands.add( Integer.parseInt( buffer.toString() ) );
				ops.add( next );
				buffer.setLength( 0 );
			} else {
				buffer.append( Token.toC( next ) );
			}
		}

		operands.add( Integer.parseInt( buffer.toString() ) );

		return true;
	}

	private Token[] getTokens( String[] exp ) {
		String[][] parts = new String[ 5 ][];
		for ( int i = 0; i < 5; ++i ) {
			parts[i] = exp[i].trim().split( "\\s+" );
		}

		int numToks = parts[0].length;
		Token[] toks = new Token[ numToks ];
		String[] placeHolder = new String[ 5 ];
		for ( int tidx = 0; tidx < numToks; ++tidx ) {
			for ( int lineidx = 0; lineidx < 5; ++lineidx ) {
				placeHolder[lineidx] = parts[lineidx][tidx];
			}

			toks[tidx] = Token.parse( placeHolder );
		}

		return toks;
	}

	private static enum Token {
		Zero( new String[] { "000", "0.0", "0.0", "0.0", "000" } ),
		One( new String[] { ".0.", ".0.", ".0.", ".0.", ".0." } ),
		Two( new String[] { "000", "..0", "000", "0..", "000" } ),
		Three( new String[] { "000", "..0", "000", "..0", "000" } ),
		Four( new String[] { "0.0", "0.0", "000", "..0", "..0" } ),
		Five( new String[] { "000", "0..", "000", "..0", "000" } ),
		Six( new String[] { "0..", "0..", "000", "0.0", "000" } ),
		Seven( new String[] { "000", "..0", "..0", "..0", "..0" } ),
		Eight( new String[] { "000", "0.0", "000", "0.0", "000" } ),
		Nine( new String[] { "000", "0.0", "000", "..0", "..0" } ),
		Plus( new String[] { ".0.", ".0.", "000", ".0.", ".0." } ),
		Minus( new String[] { "...", "...", "000", "...", "..." } ),
		Times( new String[] { "0.0", "0.0", ".0.", "0.0", "0.0" } ),
		Div( new String[] { ".0.", "...", "000", "...", ".0." } );

		public static boolean isOp( Token tok ) {
			return tok == Plus || tok == Minus || tok == Times || tok == Div;
		}

		public static boolean isHigherPrecedenceOp( Token tok ) {
			return tok == Times || tok == Div;
		}

		public static Token parse( String[] t ) {
			for ( Token tok : Token.values() ) {
				if ( Arrays.equals( tok.tok, t ) ) {
					return tok;
				}
			}

			return null;
		}

		public static char toC( Token tok ) {
			switch ( tok ) {
				case Zero :
					return '0';
				case One :
					return '1';
				case Two :
					return '2';
				case Three :
					return '3';
				case Four :
					return '4';
				case Five :
					return '5';
				case Six :
					return '6';
				case Seven :
					return '7';
				case Eight :
					return '8';
				case Nine :
					return '9';
				case Plus :
					return '+';
				case Minus :
					return '-';
				case Times :
					return 'X';
				default:
					return '/';
			}
		}

		public static Token fromChar( char c ) {
			return Token.values()[c - '0'];
		}

		private String[] tok;

		private Token( String[] tok ) {
			this.tok = tok;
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
		new Main2().solve();
	}

}
