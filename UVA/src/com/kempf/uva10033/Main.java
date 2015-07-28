package com.kempf.uva10033;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		
		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			System.out.println( new VM( reader ).interpret() );
		}
	}

	private static class VM {
		private static final int Xmx = 1000;

		private int[] registers = new int[ 10 ];
		private int[] RAM = new int[ 1000 ];
		private int instructionsExecuted;
		private int pc;

		public VM( InputReader reader ) throws IOException {
			init( reader );
		}

		public int interpret() {
			Instruction instruction = new Instruction();

			do {
				++instructionsExecuted;
				instruction.setIns( RAM[pc++] );
				process( instruction );
			} while ( !instruction.halt() );

			return instructionsExecuted;
		}

		private void process( Instruction ins ) {
			switch ( ins.opCode ) {
				case 2 :
					registers[ins.b2] = ins.b3;
					break;
				case 3 :
					registers[ins.b2] += ins.b3;
					registers[ins.b2] %= Xmx;
					break;
				case 4 :
					registers[ins.b2] *= ins.b3;
					registers[ins.b2] %= Xmx;
					break;
				case 5 :
					registers[ins.b2] = registers[ins.b3];
					break;
				case 6 :
					registers[ins.b2] += registers[ins.b3];
					registers[ins.b2] %= Xmx;
					break;
				case 7 :
					registers[ins.b2] *= registers[ins.b3];
					registers[ins.b2] %= Xmx;
					break;
				case 8 :
					registers[ins.b2] = RAM[registers[ins.b3]];
					break;
				case 9 :
					RAM[registers[ins.b3]] = registers[ins.b2];
					break;
				case 0 :
					if ( registers[ins.b3] != 0 ) {
						pc = registers[ins.b2];
					}

					break;
			}
		}

		private void init( InputReader reader ) throws IOException {
			String instruction;
			int idx = 0;

			while ( ( instruction = reader.readln() ) != null ) {
				if ( instruction.isEmpty() ) {
					break;
				}

				RAM[idx++] = Integer.parseInt( instruction );
			}
		}
	}

	private static class Instruction {
		private byte opCode;
		private byte b2;
		private byte b3;

		public void setIns( int ins ) {
			opCode = (byte) ( ins / 100 );
			b2 = (byte) ( ( ins % 100 ) / 10 );
			b3 = (byte) ( ins % 10 );
		}

		public boolean halt() {
			return opCode == 1 && b2 == 0 && b3 == 0;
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
