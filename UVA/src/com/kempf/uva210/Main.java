package com.kempf.uva210;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] vars;
	private LinkedList<Program> execq;
	private LinkedList<Program> waitq;
	private int lockHolder = 0;
	private int[] execTimes;
	private int quantum;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int j = 0; j < cases; ++j ) {
			if ( j > 0 ) {
				buffer.append( '\n' );

			}

			int progs = reader.nextInt();
			execTimes = new int[] { reader.nextInt(), reader.nextInt(), reader.nextInt(), reader.nextInt(), reader.nextInt() };
			quantum = reader.nextInt();
			execq = new LinkedList<Program>();
			waitq = new LinkedList<Program>();

			for ( int i = 1; i <= progs; ++i ) {
				Program prog = new Program( i );

				String ins = null;
				while ( ( ins = reader.readln() ) != null ) {
					ins = ins.trim();
					if ( !ins.isEmpty() ) {
						prog.ins.add( ins.replaceAll( " ", "" ) );
					}
					if ( ins.equals( "end" ) ) {
						break;
					}
				}

				execq.add( prog );
			}

			run();
		}

		System.out.print( buffer );
	}

	private void run() {
		vars = new int[ 26 ];

		while ( !execq.isEmpty() ) {
			Program live = execq.remove();

			int timeLeft = quantum;
			while ( timeLeft > 0 ) {
				String ins = live.ins.get( live.exec );
				InstructionType insType = InstructionType.classify( ins );
				String[] tokens = null;

				switch ( insType ) {
					case assignment :
						tokens = ins.split( "=" );
						vars[tokens[0].charAt( 0 ) - 'a'] = Integer.parseInt( tokens[1] );
						timeLeft -= execTimes[InstructionType.assignment.ordinal()];
						++live.exec;
						break;
					case print :
						ins = ins.replaceAll( "print", "" );
						buffer.append( live.id ).append( ": " ).append( vars[ins.charAt( 0 ) - 'a'] ).append( '\n' );
						timeLeft -= execTimes[InstructionType.print.ordinal()];
						++live.exec;
						break;
					case unlock :
						lockHolder = 0;

						if ( !waitq.isEmpty() ) {
							Program wasWaiting = waitq.removeFirst();
							wasWaiting.blocked = false;
							execq.addFirst( wasWaiting );
						}

						timeLeft -= execTimes[InstructionType.unlock.ordinal()];
						++live.exec;
						break;
					case lock :
						if ( lockHolder != 0 ) {
							live.blocked = true;
							waitq.add( live );
							timeLeft = 0;
						} else {
							lockHolder = live.id;
							timeLeft -= execTimes[InstructionType.lock.ordinal()];
							++live.exec;
						}
						break;
					case end :
						timeLeft = 0;
						++live.exec;
				}
			}

			if ( !live.done() && !live.blocked ) {
				execq.add( live );
			}
		}
	}

	private class Program {
		private int id;
		private List<String> ins = new ArrayList<String>();
		private int exec;
		private boolean blocked;

		public Program( int id ) {
			this.id = id;
		}

		public boolean done() {
			return exec == ins.size();
		}
	}

	private enum InstructionType {
		assignment, print, lock, unlock, end;

		public static InstructionType classify( String instr ) {
			if ( instr.startsWith( "lock" ) ) {
				return lock;
			} else if ( instr.startsWith( "unlock" ) ) {
				return unlock;
			} else if ( instr.startsWith( "print" ) ) {
				return print;
			} else if ( instr.startsWith( "end" ) ) {
				return end;
			} else {
				return assignment;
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
		new Main().solve();
	}

}
