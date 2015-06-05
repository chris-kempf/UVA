package com.kempf.uva947;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;
		int cases = Integer.parseInt( Main.readln().trim() );
		CodeGenerator master = new CodeGenerator();

		for ( int i = 0; i < cases; ++i ) {
			data = new StringTokenizer( Main.readln() );

			Code code = new Code( data.nextToken() );
			Match match = new Match( data.nextToken().charAt( 0 ) - '0', data.nextToken().charAt( 0 ) - '0' );
			process( master, code, match );
		}
	}

	private void process( CodeGenerator codeGen, Code code, Match match ) {
		int matches = 0;
		Set<Integer> used = new HashSet<Integer>();
		int len = code.len();

		for ( String solution : codeGen.getSolutionSet( len ) ) {
			used.clear();

			int[] sol = new int[ len ];
			for ( int i = 0; i < sol.length; ++i ) {
				sol[i] = solution.charAt( i ) - '0';
			}

			Match next = new Match( strongMatches( sol, code.code, used ), weakMatches( sol, code.code, used ) );
			if ( next.equals( match ) ) {
				++matches;
			}
		}

		System.out.println( matches );
	}

	private int weakMatches( int[] ns, int[] gs, Set<Integer> is ) {
		Set<Integer> js = new HashSet<Integer>( is );
		int ws = 0;

		for ( int i = 0; i < ns.length; ++i ) {
			if ( is.contains( i ) ) {
				continue;
			}

			for ( int j = 0; j < ns.length; ++j ) {
				if ( js.contains( j ) ) {
					continue;
				}

				if ( ns[i] == gs[j] ) {
					++ws;
					is.add( i );
					js.add( j );
					break;
				}
			}
		}

		return ws;
	}

	private int strongMatches( int[] ns, int[] gs, Set<Integer> is ) {
		int ms = 0;

		for ( int i = 0; i < ns.length; ++i ) {
			if ( ns[i] == gs[i] ) {
				++ms;
				is.add( i );
			}
		}

		return ms;
	}

	private static class CodeGenerator {

		@SuppressWarnings("rawtypes")
		private Set[] posForLen = new Set[ 6 ];

		public CodeGenerator() {
			for ( int i = 2; i < 6; ++i ) {
				posForLen[i] = new HashSet<String>();
			}

			init();
		}

		@SuppressWarnings("unchecked")
		public Set<String> getSolutionSet( int balls ) {
			return posForLen[balls];
		}

		private void init() {
			backtrack( new int[ 5 ], 0, new StringBuilder( 5 ) );
		}

		private void backtrack( int[] code, int idx, StringBuilder buffer ) {
			if ( idx >= 2 ) {
				processCode( code, idx, buffer );
			}

			if ( idx < 5 ) {
				for ( int i = 1; i < 10; ++i ) {
					code[idx] = i;
					backtrack( code, idx + 1, buffer );
				}
			}
		}

		@SuppressWarnings("unchecked")
		private void processCode( int[] code, int len, StringBuilder buffer ) {
			buffer.setLength( 0 );

			for ( int i = 0; i < len; ++i ) {
				buffer.append( code[i] );
			}

			String codeStr = buffer.toString();
			posForLen[len].add( codeStr );
		}

	}

	private static class Match {
		private int stong;
		private int weak;

		public Match( int stong, int weak ) {
			this.stong = stong;
			this.weak = weak;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + stong;
			result = prime * result + weak;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj ) {
				return true;
			}
			if ( obj == null ) {
				return false;
			}
			if ( getClass() != obj.getClass() ) {
				return false;
			}
			Match other = (Match) obj;
			if ( stong != other.stong ) {
				return false;
			}
			if ( weak != other.weak ) {
				return false;
			}
			return true;
		}

	}

	private static class Code {
		private int[] code;

		public Code( String code ) {
			this.code = new int[ code.length() ];

			for ( int i = 0; i < code.length(); ++i ) {
				this.code[i] = code.charAt( i ) - '0';
			}
		}

		public int len() {
			return code.length;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
