package com.kempf.uva10576;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {

	private BigInteger maxSurp;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String surp = reader.next();
			String deficit = reader.next();

			if ( surp == null && deficit == null ) {
				break;
			}

			processYearEnd( new BigInteger( surp ), new BigInteger( "-" + deficit ) );
		}
	}

	private void processYearEnd( BigInteger surp, BigInteger deficit ) {
		maxSurp = BigInteger.valueOf( -1 );
		backtrack( new BigInteger[ 12 ], 0, surp, deficit );

		if ( maxSurp.compareTo( BigInteger.ZERO ) < 0 ) {
			System.out.println( "Deficit" );
		} else {
			System.out.println( maxSurp );
		}
	}

	private void backtrack( BigInteger[] monthlies, int month, BigInteger surp, BigInteger deficit ) {
		if ( month == 12 ) {
			BigInteger ledgerEntry = calcLedger( monthlies, month - 5, month );
			
			if ( ledgerEntry.compareTo( BigInteger.ZERO ) < 0 ) {
				ledgerEntry = calcLedger( monthlies, 0, 12 );

				if ( ledgerEntry.compareTo( maxSurp ) > 0 ) {
					maxSurp = ledgerEntry;
				}
			}
		} else {
			if ( month >= 5 ) {
				BigInteger ledgerEntry = calcLedger( monthlies, month - 5, month );

				if ( ledgerEntry.compareTo( BigInteger.ZERO ) < 0 ) {
					monthlies[month] = deficit;
					backtrack( monthlies, month + 1, surp, deficit );
					monthlies[month] = surp;
					backtrack( monthlies, month + 1, surp, deficit );
				}
			} else {
				monthlies[month] = deficit;
				backtrack( monthlies, month + 1, surp, deficit );
				monthlies[month] = surp;
				backtrack( monthlies, month + 1, surp, deficit );
			}
		}
	}

	private BigInteger calcLedger( BigInteger[] monthlies, int start, int end ) {
		BigInteger total = BigInteger.ZERO;

		for ( int i = start; i < end; ++i ) {
			total = total.add( monthlies[i] );
		}

		return total;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
