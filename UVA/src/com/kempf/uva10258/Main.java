package com.kempf.uva10258;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		int cases = Integer.parseInt( Main.readln().trim() );
		Main.readln();

		for ( int caseId = 0; caseId < cases; ++caseId ) {
			if ( caseId > 0 ) {
				System.out.println();
			}

			Map<Integer, Contestant> idToContestant = new HashMap<Integer, Contestant>();
			while ( ( input = Main.readln() ) != null ) {
				if ( input.trim().isEmpty() ) {
					break;
				}

				data = new StringTokenizer( input );
				int contestantId = Integer.parseInt( data.nextToken() );
				int problemId = Integer.parseInt( data.nextToken() );
				int time = Integer.parseInt( data.nextToken() );
				String result = data.nextToken();

				Contestant contestant = getContestant( idToContestant, contestantId );
				if ( "C".equals( result ) ) {
					contestant.solvedProblem( problemId, time );
				} else if ( "I".equals( result ) ) {
					contestant.badSubmission( problemId );
				}
			}

			printScores( new ArrayList<Contestant>( idToContestant.values() ) );
		}
	}

	private void printScores( List<Contestant> contestants ) {
		Collections.sort( contestants );

		for ( Contestant contestant : contestants ) {
			System.out.println( contestant.id + " " + contestant.getNumSolved() + " " + contestant.getTimePenalty() );
		}
	}

	private Contestant getContestant( Map<Integer, Contestant> idToContestant, int id ) {
		Contestant contestant = idToContestant.get( id );

		if ( contestant == null ) {
			contestant = new Contestant( id );
			idToContestant.put( id, contestant );
		}

		return contestant;
	}

	private static class Problem {
		private int subs;
		private int time = -1;

		public void badSubmission() {
			if ( !isSolved() ) {
				++subs;
			}
		}

		public boolean isSolved() {
			return time != -1;
		}

		public int penalty() {
			return subs * 20 + time;
		}

		public void solved( int time ) {
			if ( !isSolved() ) {
				this.time = time;
			}
		}

	}

	private static class Contestant implements Comparable<Contestant> {
		private int id;
		private Problem[] problems = new Problem[ 10 ];
		private int numSolved;
		private int timePenalty;

		public Contestant( int id ) {
			this.id = id;
		}

		public int getNumSolved() {
			return numSolved;
		}

		public int getTimePenalty() {
			return timePenalty;
		}

		public void badSubmission( int problemId ) {
			getProblem( problemId ).badSubmission();
		}

		public void solvedProblem( int problemId, int time ) {
			getProblem( problemId ).solved( time );
			tallyScore();
		}

		private void tallyScore() {
			numSolved = 0;
			timePenalty = 0;

			for ( Problem problem : problems ) {
				if ( problem != null && problem.isSolved() ) {
					++numSolved;
					timePenalty += problem.penalty();
				}
			}
		}

		private Problem getProblem( int problemId ) {
			if ( problems[problemId] == null ) {
				problems[problemId] = new Problem();
			}

			return problems[problemId];
		}

		@Override
		public int compareTo( Contestant o ) {
			int problemDif = o.numSolved - numSolved;

			if ( problemDif != 0 ) {
				return problemDif;
			}

			int timePenaltyDif = timePenalty - o.timePenalty;

			if ( timePenaltyDif != 0 ) {
				return timePenaltyDif;
			}

			return id - o.id;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
