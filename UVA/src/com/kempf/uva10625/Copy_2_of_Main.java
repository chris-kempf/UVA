package com.kempf.uva10625;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Copy_2_of_Main {

	private static long[] masks;

	static {
		masks = new long[ 64 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		ExpansionSet[] rules = new ExpansionSet[ 10 ];

		for ( int i = 0; i < cases; ++i ) {
			int numRules = reader.nextInt();

			for ( int j = 0; j < numRules; ++j ) {
				String[] ruleStr = reader.readln().split( "->" );
				rules[j] = new ExpansionSet( ruleStr[0].charAt( 0 ), ruleStr[1] );
			}

			int qs = reader.nextInt();
			for ( int j = 0; j < qs; ++j ) {
				processExpansion( numRules, rules, reader.readln() );
			}
		}
	}

	private void processExpansion( int numRules, ExpansionSet[] rules, String exp ) {
		String[] expChunks = exp.split( " " );
		char countChar = expChunks[1].charAt( 0 );
		int numExps = Integer.parseInt( expChunks[2] );

		long[] activeCounts = new long[ 129 ];
		long[] curCounts = new long[ 129 ];

		for ( char ch : expChunks[0].toCharArray() ) {
			++activeCounts[ch];
		}

		for ( int k = 0; k < numExps; ++k ) {
			System.arraycopy( activeCounts, 0, curCounts, 0, 129 );

			for ( int i = 0; i < numRules; ++i ) {
				ExpansionSet expSet = rules[i];
				long numReplacementChars = activeCounts[expSet.key];

				for ( int j = 0, exps = expSet.exps.size(); j < exps; ++j ) {
					Expansion expansion = expSet.exps.get( j );
					curCounts[expansion.c] += numReplacementChars * expansion.count;
				}

				curCounts[expSet.key] -= numReplacementChars;
			}

			System.arraycopy( curCounts, 0, activeCounts, 0, 129 );
		}

		printNumber( activeCounts[countChar] );
	}

	private void printNumber( long number ) {
		BigInteger total = BigInteger.ZERO;

		for ( int i = 0; i < 64; ++i ) {
			if ( ( number & masks[i] ) == masks[i] ) {
				total = total.add( BigInteger.valueOf( masks[i] ) );
			}
		}

		if ( total.signum() == -1 ) {
			total = new BigInteger( total.toString().substring( 1 ) );
		}

		System.out.println( total );
	}

	protected static class ExpansionSet {
		private char key;
		private List<Expansion> exps = new ArrayList<Expansion>();

		public ExpansionSet( char key, String exp ) {
			this.key = key;
			init( exp );
		}

		public List<Expansion> getExps() {
			return exps;
		}

		public void setExps( List<Expansion> exps ) {
			this.exps = exps;
		}

		private void init( String exp ) {
			byte[] counts = new byte[ 129 ];

			for ( char ch : exp.toCharArray() ) {
				++counts[ch];
			}

			for ( int i = 0; i < counts.length; ++i ) {
				if ( counts[i] > 0 ) {
					exps.add( new Expansion( (char) i, counts[i] ) );
				}
			}
		}
	}

	protected static class Expansion {
		private char c;
		private int count;

		public Expansion( char c, int count ) {
			this.c = c;
			this.count = count;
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
