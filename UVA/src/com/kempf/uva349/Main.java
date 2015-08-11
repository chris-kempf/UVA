package com.kempf.uva349;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int electionId = 1;
		List<Voter> voters = new ArrayList<Voter>();
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			voters.clear();
			int cand = reader.nextInt();
			int nvoters = reader.nextInt();

			if ( cand == 0 && nvoters == 0 ) {
				break;
			}

			int invalidBallots = 0;
			for ( int i = 0; i < nvoters; ++i ) {
				Voter curVoter = new Voter( cand );

				for ( int j = 0; j < cand; ++j ) {
					curVoter.add( reader.nextInt() );
				}

				if ( curVoter.isValid() ) {
					voters.add( curVoter );
				} else {
					++invalidBallots;
				}
			}

			boolean electionOver = false;
			while ( !electionOver ) {
				Election round = new Election( cand, voters );

				if ( round.haveWinner() ) {
					appendResults( buffer, electionId++, invalidBallots, round.winners );
					electionOver = true;
				} else {
					Integer loser = round.getUnluckyLoser();

					for ( Voter voter : voters ) {
						voter.cullCandidate( loser );
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private void appendResults( StringBuilder buffer, int electionId, int invalidBallots, List<Integer> winners ) {
		buffer.append( "Election #" ).append( electionId ).append( '\n' );

		if ( invalidBallots > 0 ) {
			buffer.append( "   " ).append( invalidBallots ).append( " bad ballot(s)\n" );
		}

		if ( winners.size() == 1 ) {
			buffer.append( "   Candidate " ).append( winners.get( 0 ) ).append( " is elected." );
		} else {
			buffer.append( "   The following candidates are tied:" );

			for ( int win : winners ) {
				buffer.append( ' ' ).append( win );
			}
		}

		buffer.append( '\n' );
	}

	private static class Election {
		private int[] totals;
		private int max;
		private int min;
		private int votesNeededToWinOutright;
		private List<Integer> winners = new ArrayList<Integer>();

		public Election( int cands, List<Voter> voters ) {
			totals = new int[ cands ];
			vote( voters );
			initExtrema();

			int sz = voters.size();
			votesNeededToWinOutright = sz / 2 + 1;
		}

		public int getUnluckyLoser() {
			for ( int i = 0; i < totals.length; ++i ) {
				if ( totals[i] == min ) {
					return i;
				}
			}

			return -1;
		}

		public boolean haveWinner() {
			if ( max >= votesNeededToWinOutright ) {
				appendWinners();
				return true;
			}

			if ( max == min ) {
				appendWinners();
				return true;
			}

			return false;
		}

		private void appendWinners() {
			for ( int i = 0; i < totals.length; ++i ) {
				if ( totals[i] == max ) {
					winners.add( i + 1 );
				}
			}
		}

		private void initExtrema() {
			max = 0;
			min = Integer.MAX_VALUE;

			for ( int i = 0; i < totals.length; ++i ) {
				int cur = totals[i];

				if ( cur > max ) {
					max = cur;
				}

				if ( cur > 0 && cur < min ) {
					min = cur;
				}
			}
		}

		private void vote( List<Voter> voters ) {
			for ( Voter voter : voters ) {
				++totals[voter.getActiveHighestVote()];
			}
		}
	}

	private static class Voter {
		private LinkedList<Integer> order = new LinkedList<Integer>();
		private boolean[] represented;
		private int cand;

		public Voter( int cand ) {
			this.cand = cand;
			represented = new boolean[ cand ];
		}

		public void cullCandidate( Integer deadMan ) {
			order.remove( deadMan );
		}

		public int getActiveHighestVote() {
			return order.getFirst();
		}

		public boolean isValid() {
			for ( int i = 0; i < cand; ++i ) {
				if ( !represented[i] ) {
					return false;
				}
			}

			return true;
		}

		public void add( int candId ) {
			--candId;
			order.add( candId );

			if ( candId >= 0 && candId < cand ) {
				represented[candId] = true;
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
