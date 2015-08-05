package com.kempf.uva10142;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		VotingBooth booth = new VotingBooth();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}
			
			booth.clear();
			int numCands = reader.nextInt();

			for ( int j = 0; j < numCands; ++j ) {
				booth.addCand( reader.readln() );
			}

			String ballot;
			while ( ( ballot = reader.readln() ) != null ) {
				if ( ballot.isEmpty() ) {
					break;
				}

				booth.addBallot( new Ballot( ballot ) );
			}

			booth.holdElection( buffer );
		}

		System.out.print( buffer );
	}

	private static class VotingBooth {
		private String[] candNames = new String[ 20 ];
		private Ballot[] ballots = new Ballot[ 1000 ];
		private int cidx;
		private int bidx;

		public void holdElection( StringBuilder buffer ) {
			while ( true ) {
				VoteCount count = new VoteCount( cidx );
				for ( int i = 0; i < bidx; ++i ) {
					count.countBallot( ballots[i] );
				}

				int maj = count.haveMajorityWinner();
				if ( maj != VoteCount.NO_MAJORITY ) {
					buffer.append( candNames[maj] ).append( '\n' );
					break;
				}

				int plurVoteCount = count.havePlurality();
				if ( plurVoteCount != VoteCount.NO_PLURALITY ) {
					for ( int i = 0; i < count.votes.length; ++i ) {
						if ( count.votes[i] == plurVoteCount ) {
							buffer.append( candNames[i] ).append( '\n' );
						}
					}

					break;
				}

				removeLosers( count );
			}
		}

		private void removeLosers( VoteCount count ) {
			int losingTotal = count.getMinTotal();

			for ( int i = 0; i < count.votes.length; ++i ) {
				if ( count.votes[i] == losingTotal ) {
					removeCandidateFromAllBallots( i );
				}
			}
		}

		private void removeCandidateFromAllBallots( int cidx ) {
			for ( int i = 0; i < bidx; ++i ) {
				ballots[i].removeCandidate( cidx );
			}
		}

		public void addCand( String name ) {
			candNames[cidx++] = name;
		}

		public void addBallot( Ballot ballot ) {
			ballots[bidx++] = ballot;
		}

		public void clear() {
			cidx = 0;
			bidx = 0;
		}

	}

	private static class VoteCount {
		public static final int NO_MAJORITY = -1;
		private static final int NO_PLURALITY = -1;

		private int[] votes;
		private int cast;

		public VoteCount( int cands ) {
			votes = new int[ cands ];
		}

		public void countBallot( Ballot ballot ) {
			if ( ballot.rankedOne() ) {
				++votes[ballot.getFirstChoice()];
				++cast;
			}
		}

		public int havePlurality() {
			int max = getMaxTotal();

			for ( int i = 0; i < votes.length; ++i ) {
				if ( votes[i] > 0 && votes[i] != max ) {
					return NO_PLURALITY;
				}
			}

			return max;
		}

		private int getMinTotal() {
			int min = Integer.MAX_VALUE;

			for ( int i = 0; i < votes.length; ++i ) {
				if ( votes[i] > 0 && votes[i] < min ) {
					min = votes[i];
				}
			}

			return min;
		}

		private int getMaxTotal() {
			int max = 0;

			for ( int v : votes ) {
				if ( v > max ) {
					max = v;
				}
			}

			return max;
		}

		public int haveMajorityWinner() {
			int winningTally = cast / 2;

			for ( int i = 0; i < votes.length; ++i ) {
				if ( votes[i] > winningTally ) {
					return i;
				}
			}

			return NO_MAJORITY;
		}

	}

	private static class Ballot {
		private LinkedList<Integer> votes = new LinkedList<Integer>();

		public Ballot( String ballot ) {
			StringTokenizer tokes = new StringTokenizer( ballot );

			while ( tokes.hasMoreTokens() ) {
				add( Integer.parseInt( tokes.nextToken() ) - 1 );
			}
		}

		public void removeCandidate( Integer candIdx ) {
			votes.remove( candIdx );
		}

		public int getFirstChoice() {
			return votes.getFirst();
		}

		public boolean rankedOne() {
			return votes.size() > 0;
		}

		public void add( int candId ) {
			votes.add( candId );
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
