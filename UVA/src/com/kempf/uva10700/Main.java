package com.kempf.uva10700;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder results = new StringBuilder( 8096 );
		StringBuilder parse = new StringBuilder( 32 );

		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			process( reader.readln(), results, parse );
		}

		System.out.print( results );
	}

	private void process( String exp, StringBuilder buffer, StringBuilder parse ) {
		parse.setLength( 0 );
		List<Op> ops = new ArrayList<Op>();
		List<Long> operands = new ArrayList<Long>();

		for ( char ch : exp.toCharArray() ) {
			if ( ch == '*' || ch == '+' ) {
				operands.add( Long.parseLong( parse.toString() ) );
				parse.setLength( 0 );
				ops.add( Op.parse( ch ) );
			} else {
				parse.append( ch );
			}
		}

		operands.add( Long.parseLong( parse.toString() ) );

		buffer.append( "The maximum and minimum are " ).append( res( Op.plus, ops, operands ) ).append( " and " )
				.append( res( Op.mult, ops, operands ) ).append( ".\n" );
	}

	private long res( Op first, List<Op> ops, List<Long> operands ) {
		List<Op> opCopy = new ArrayList<Op>( ops );
		List<Long> operandCopy = new ArrayList<Long>( operands );

		for ( int opIdx = 0; opIdx < opCopy.size(); ++opIdx ) {
			Op iOp = opCopy.get( opIdx );

			if ( iOp == first ) {
				long res = iOp.eval( operandCopy.get( opIdx ), operandCopy.get( opIdx + 1 ) );

				opCopy.remove( opIdx );
				operandCopy.remove( opIdx );
				operandCopy.remove( opIdx );
				operandCopy.add( opIdx, res );
				opIdx = -1;
			}
		}

		while ( operandCopy.size() > 1 ) {
			Op head = opCopy.remove( 0 );

			long a = operandCopy.remove( 0 );
			long b = operandCopy.remove( 0 );
			operandCopy.add( head.eval( a, b ) );
		}

		return operandCopy.get( 0 );
	}

	private static enum Op {
		plus {

			@Override
			public long eval( long a, long b ) {
				return a + b;
			}

		},
		mult {

			@Override
			public long eval( long a, long b ) {
				return a * b;
			}

		};

		public static Op parse( char op ) {
			switch ( op ) {
				case '+' :
					return plus;
				case '*' :
					return mult;
				default:
					return null;
			}
		}

		public abstract long eval( long a, long b );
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
