package com.kempf.uva448;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	protected static int[] hexPos = new int[ 4 ];
	protected static int[] mask = new int[ 16 ];

	static {
		hexPos[0] = 1;
		hexPos[1] = 16;
		hexPos[2] = hexPos[1] * 16;
		hexPos[3] = hexPos[2] * 16;

		mask[0] = 1;
		for ( int i = 1; i < mask.length; ++i ) {
			mask[i] = mask[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 16384 );
		InputReader reader = new InputReader( System.in );
		String line;

		while ( ( line = reader.readln() ) != null ) {
			buffer.append( line );

			if ( line.length() != 30 ) {
				break;
			}
		}

		deassemble( buffer );
	}

	private void deassemble( StringBuilder binary ) {
		int binLen = binary.length();
		StringBuilder prog = new StringBuilder( binLen );

		int idx = 0;
		while ( idx < binLen ) {
			char op = binary.charAt( idx++ );
			OpCode code = OpCode.parse( op );
			prog.append( code ).append( ' ' );

			for ( int i = 0; i < code.args; ++i ) {
				if ( i > 0 ) {
					prog.append( ',' );
				}

				appendOperand( binary.substring( idx, idx += 4 ), prog );
			}

			prog.append( '\n' );
		}

		System.out.print( prog );
	}

	private void appendOperand( String op, StringBuilder prog ) {
		int oper = parseHex( op );
		OpType.getType( oper ).appendOp( prog, oper );
	}

	private int parseHex( String op ) {
		return getHexVal( op.charAt( 0 ) ) * hexPos[3] + getHexVal( op.charAt( 1 ) ) * hexPos[2] + getHexVal( op.charAt( 2 ) ) * hexPos[1]
				+ getHexVal( op.charAt( 3 ) ) * hexPos[0];
	}

	private int getHexVal( char hex ) {
		return OpCode.parse( hex ).ordinal();
	}

	private static enum OpType {
		Reg {

			@Override
			public void appendOp( StringBuilder buffer, int op ) {
				buffer.append( 'R' ).append( op );
			}

		},
		Abs {

			@Override
			public void appendOp( StringBuilder buffer, int op ) {
				buffer.append( '$' ).append( op - mask[14] );
			}

		},
		PC {

			@Override
			public void appendOp( StringBuilder buffer, int op ) {
				buffer.append( "PC+" ).append( op - mask[15] );
			}

		},
		Cons {

			@Override
			public void appendOp( StringBuilder buffer, int op ) {
				buffer.append( op - mask[14] - mask[15] );
			}

		};

		public static OpType getType( int op ) {
			boolean f1 = ( mask[15] & op ) == mask[15];
			boolean f2 = ( mask[14] & op ) == mask[14];

			if ( f1 && f2 ) {
				return Cons;
			} else if ( f1 && !f2 ) {
				return PC;
			} else if ( !f1 && f2 ) {
				return Abs;
			} else {
				return Reg;
			}
		}

		public abstract void appendOp( StringBuilder buffer, int op );
	}

	protected static enum OpCode {
		ADD(
				'0',
				2 ),
		SUB(
				'1',
				2 ),
		MUL(
				'2',
				2 ),
		DIV(
				'3',
				2 ),
		MOV(
				'4',
				2 ),
		BREQ(
				'5',
				1 ),
		BRLE(
				'6',
				1 ),
		BRLS(
				'7',
				1 ),
		BRGE(
				'8',
				1 ),
		BRGR(
				'9',
				1 ),
		BRNE(
				'A',
				1 ),
		BR(
				'B',
				1 ),
		AND(
				'C',
				3 ),
		OR(
				'D',
				3 ),
		XOR(
				'E',
				3 ),
		NOT(
				'F',
				1 );

		public static OpCode parse( char code ) {
			int idx = code - '0';

			if ( code >= 'A' && code <= 'F' ) {
				idx = code - 'A' + 10;
			}

			return OpCode.values()[idx];
		}

		public char getHex() {
			return hex;
		}

		public int getArgs() {
			return args;
		}

		private char hex;
		private int args;

		private OpCode( char hex, int args ) {
			this.hex = hex;
			this.args = args;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
