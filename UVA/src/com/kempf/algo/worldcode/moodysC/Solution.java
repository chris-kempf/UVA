package com.kempf.algo.worldcode.moodysC;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private static final long MOD = 1000000007;
	private static final BigInteger BMOD = BigInteger.valueOf( MOD );

	private StringBuilder ansBuffer = new StringBuilder( 16384 );
	private StringBuilder parseBuffer = new StringBuilder( 32 );
	private int idx;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			try {
				long ans = eval( reader.readln().trim() );
				ansBuffer.append( ans ).append( '\n' );
			} catch ( Throwable t ) {
				ansBuffer.append( "Syntax Error\n" );
			}
		}

		System.out.print( ansBuffer );
	}

	private long eval( String exp ) throws Exception {
		List<Token> allTokens = new ArrayList<Token>();
		tokenize( exp, allTokens );

		if ( !valid( allTokens ) ) {
			throw new Exception( "malformed expression" );
		}

		List<Token> mults = new ArrayList<Token>();
		mults.add( allTokens.get( 0 ) );
		for ( int i = 1, limit = allTokens.size(); i < limit; i += 2 ) {
			Token nextOp = allTokens.get( i );

			if ( nextOp.op == Op.Exp ) {
				Token next = mults.remove( mults.size() - 1 );
				mults.add( new Token( this.exponentiate( next.val, allTokens.get( i + 1 ).val ) ) );
			} else {
				mults.add( nextOp );
				mults.add( allTokens.get( i + 1 ) );
			}
		}

		long ans = 1;
		for ( int i = 0, limit = mults.size(); i < limit; i += 2 ) {
			ans *= ( mults.get( i ).val % MOD );
			ans = mod( ans );
		}

		return ans % MOD;
	}

	private boolean valid( List<Token> toks ) {
		for ( int i = 0, limit = toks.size(); i < limit; ++i ) {
			if ( i % 2 == 0 ) {
				if ( !toks.get( i ).isNum() ) {
					return false;
				}
			} else if ( !toks.get( i ).isOp() ) {
				return false;
			}
		}

		return true;
	}

	private void tokenize( String exp, List<Token> tokens ) throws Exception {
		idx = 0;

		long base = number( exp );
		tokens.add( new Token( base ) );

		if ( idx == exp.length() ) {
			return;
		}

		exp = exp.substring( idx );

		int asterisks = countAsterisk( exp );
		exp = exp.substring( asterisks );

		if ( asterisks == 1 ) {
			tokens.add( new Token( Op.Mult ) );
			tokenize( exp, tokens );
		} else if ( asterisks == 2 ) {
			tokens.add( new Token( Op.Exp ) );
			tokenize( exp, tokens );
		} else {
			throw new Exception( "expression contains invalid # of *s" );
		}
	}

	private long exponentiate( long base, long desiredPower ) {
		return BigInteger.valueOf( base ).modPow( BigInteger.valueOf( desiredPower ), BMOD ).longValue();
	}

	private int countAsterisk( String exp ) {
		int asts = 0;

		for ( int i = 0; i < exp.length(); ++i ) {
			if ( exp.charAt( i ) != '*' ) {
				break;
			} else {
				++asts;
			}
		}

		return asts;
	}

	private long number( String exp ) throws Exception {
		parseBuffer.setLength( 0 );

		for ( int i = 0; i < exp.length(); ++i ) {
			if ( exp.charAt( i ) >= '0' && exp.charAt( i ) <= '9' ) {
				parseBuffer.append( exp.charAt( i ) );
			} else {
				break;
			}
		}

		idx += parseBuffer.length();
		return Long.parseLong( parseBuffer.toString() );
	}

	private long mod( long num ) {
		if ( num > MOD ) {
			return num % MOD;
		}

		return num;
	}

	private static class Token {
		private Op op;
		private long val;

		public Token( Op op ) {
			this.op = op;
		}

		public Token( long val ) {
			this.val = val;
		}

		public boolean isOp() {
			return op != null;
		}

		public boolean isNum() {
			return op == null;
		}

	}

	private static enum Op {
		Mult, Exp, Error;

		public static Op isOp( int asterisks ) {
			if ( asterisks == 1 ) {
				return Mult;
			} else if ( asterisks == 2 ) {
				return Exp;
			} else {
				return Error;
			}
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
		new Solution().solve();
	}

}
