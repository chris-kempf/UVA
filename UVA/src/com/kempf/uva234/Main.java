package com.kempf.uva234;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<AlignmentTime> aTimes = new ArrayList<AlignmentTime>();
		int caseId = 1;
		int p;

		while ( ( p = reader.nextInt() ) != 0 ) {
			if ( p == 0 ) {
				break;
			}

			if ( caseId > 1 ) {
				System.out.println();
			}
			int[] progs = new int[ p ];
			for ( int i = 0; i < p; ++i ) {
				progs[i] = reader.nextInt();
			}

			aTimes.clear();
			int a = reader.nextInt();
			for ( int i = 0; i < a; ++i ) {
				aTimes.add( new AlignmentTime( reader.nextInt(), reader.nextInt() ) );
			}

			Collections.sort( aTimes );
			order( caseId++, progs, aTimes );
		}
	}

	private void order( int caseId, int[] progs, List<AlignmentTime> aTimes ) {
		int[] pIdx = getPermIdxs( progs.length );
		int[] order = getPermIdxs( progs.length );
		MissScore best = score( order, progs, aTimes );
		DijkstrasPermutationGenerator permGen = new DijkstrasPermutationGenerator( pIdx );

		while ( permGen.hasNextPermutation() ) {
			int[] next = permGen.nextPermutation().permIndices;

			MissScore score = score( next, progs, aTimes );
			if ( score.compareTo( best ) < 0 ) {
				best = score;
				System.arraycopy( next, 0, order, 0, progs.length );
			}
		}

		print( caseId, order, progs, best );
	}

	private void print( int caseId, int[] perms, int[] progs, MissScore score ) {
		StringBuilder buffer = new StringBuilder( 128 );
		buffer.append( "Data set " ).append( caseId ).append( '\n' );
		buffer.append( "Order:" );

		for ( int i = 0; i < perms.length; ++i ) {
			buffer.append( ' ' ).append( progs[perms[i]] );
		}

		buffer.append( '\n' );
		buffer.append( "Error: " ).append( score.getError() );

		System.out.println( buffer );
	}

	private MissScore score( int[] permIdx, int[] progs, List<AlignmentTime> aTimes ) {
		MissScore score = new MissScore();
		int aIdx = 0;
		int time = 0;

		for ( int i = 0; i < permIdx.length; ++i ) {
			int nextTime = progs[permIdx[i]];
			int prevTime = time;
			time += nextTime;

			while ( aIdx < aTimes.size() && aTimes.get( aIdx ).time <= time ) {
				AlignmentTime nextA = aTimes.get( aIdx++ );

				int penalty = Math.min( Math.abs( nextA.time - prevTime ), Math.abs( nextA.time - time ) );
				score.scorePriority( nextA.priority, penalty );
			}
		}

		return score;
	}

	private int[] getPermIdxs( int p ) {
		int[] permIdx = new int[ p ];

		for ( int i = 0; i < p; ++i ) {
			permIdx[i] = i;
		}

		return permIdx;
	}

	private static class MissScore implements Comparable<MissScore> {
		private int[] missTimes = new int[ 5 ];

		public void scorePriority( int priority, int miss ) {
			missTimes[priority - 1] += miss;
		}

		public int getError() {
			int error = 0;

			for ( int e : missTimes ) {
				error += e;
			}

			return error;
		}

		@Override
		public int compareTo( MissScore o ) {
			for ( int i = 0; i < missTimes.length; ++i ) {
				int dif = missTimes[i] - o.missTimes[i];

				if ( dif != 0 ) {
					return dif;
				}
			}

			return 0;
		}
	}

	private static class AlignmentTime implements Comparable<AlignmentTime> {
		private int priority;
		private int time;

		public AlignmentTime( int priority, int time ) {
			this.priority = priority;
			this.time = time;
		}

		@Override
		public int compareTo( AlignmentTime o ) {
			return time - o.time;
		}

	}

	private static class DijkstrasPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;

		public DijkstrasPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasNextPermutation() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public Permutation nextPermutation() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}

			return new Permutation( indices );
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
		}

	}

	private static class Permutation {
		private final int[] permIndices;

		public Permutation( int[] permIndices ) {
			this.permIndices = permIndices;
		}

		public int[] getPermIndices() {
			return permIndices;
		}

		@Override
		public String toString() {
			return "Permutation [permIndices=" + Arrays.toString( permIndices ) + "]";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( permIndices );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Permutation other = (Permutation) obj;
			if ( !Arrays.equals( permIndices, other.permIndices ) )
				return false;
			return true;
		}

	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
