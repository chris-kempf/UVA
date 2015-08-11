package com.kempf.uva381;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int classes = reader.nextInt();
		Student[] studs = new Student[ 31 ];
		System.out.println( "MAKING THE GRADE OUTPUT" );

		for ( int i = 0; i < classes; ++i ) {
			int S = reader.nextInt();
			int T = reader.nextInt();

			for ( int j = 0; j < S; ++j ) {
				studs[j] = new Student( T );

				for ( int k = 0; k < T; ++k ) {
					studs[j].addTest( reader.nextInt() );
				}

				studs[j].bp = reader.nextInt();
				studs[j].abs = reader.nextInt();
			}

			score( studs, S, T );
		}

		System.out.println( "END OF OUTPUT" );
	}

	private void score( Student[] studs, int S, int T ) {
		double avg = avg( studs, S, T );
		double stddev = stddev( studs, S, avg );
		double[] cuts = scoreCuts( avg, stddev );

		double rawGradePoints = 0.0;
		for ( int i = 0; i < S; ++i ) {
			rawGradePoints += studs[i].grade( cuts ).gradePoints;
		}

		System.out.println( String.format( "%.1f", rawGradePoints / S ) );
	}

	private double[] scoreCuts( double avg, double stddev ) {
		double[] cuts = new double[ 3 ];

		cuts[0] = avg + stddev;
		cuts[1] = avg;
		cuts[2] = avg - stddev;

		return cuts;
	}

	private double stddev( Student[] studs, int S, double cavg ) {
		double sumSq = 0.0;

		for ( int i = 0; i < S; ++i ) {
			double delta = studs[i].studentAvg() - cavg;
			delta *= delta;
			sumSq += delta;
		}

		double sd = Math.sqrt( sumSq / S );
		return sd < 1.0 ? 1.0 : sd;
	}

	private double avg( Student[] studs, int S, int T ) {
		double raw = 0.0;

		for ( int i = 0; i < S; ++i ) {
			raw += studs[i].rawTotalScore();
		}

		double testMult = T > 2 ? T - 1 : T;
		return raw / ( S * testMult );
	}

	public static enum Grade {
		A(
				4.0 ),
		B(
				3.0 ),
		C(
				2.0 ),
		D(
				1.0 ),
		F(
				0.0 );

		public static Grade bumpDown( Grade grade ) {
			switch ( grade ) {
				case A :
					return B;
				case B :
					return C;
				case C :
					return D;
				case D :
					return F;
				case F :
					return F;
			}

			return grade;
		}

		public static Grade bumpUp( Grade grade ) {
			switch ( grade ) {
				case A :
					return A;
				case B :
					return A;
				case C :
					return B;
				case D :
					return C;
				case F :
					return D;
			}

			return grade;
		}

		private double gradePoints;

		private Grade( double gradePoints ) {
			this.gradePoints = gradePoints;
		}

	}

	private static class Student {
		private double[] tests;
		private int idx;
		private int bp;
		private int abs;

		public Student( int nt ) {
			tests = new double[ nt ];
		}

		public Grade grade( double[] cuts ) {
			Grade grade = unadjustedForAbs( cuts );

			if ( abs == 0 ) {
				return Grade.bumpUp( grade );
			}

			while ( abs >= 4 ) {
				grade = Grade.bumpDown( grade );
				abs -= 4;
			}

			return grade;
		}

		private Grade unadjustedForAbs( double[] cuts ) {
			double avg = studentAvg();
			avg += bp / 2 * 3.0;

			for ( int i = 0; i < cuts.length; ++i ) {
				if ( avg >= cuts[i] ) {
					return Grade.values()[i];
				}
			}

			return Grade.D;
		}

		public double studentAvg() {
			return rawTotalScore() / numTests();
		}

		public double numTests() {
			if ( idx > 2 ) {
				return idx - 1;
			}

			return idx;
		}

		public double rawTotalScore() {
			int sidx = 0;

			if ( idx > 2 ) {
				Arrays.sort( tests );
				sidx = 1;
			}

			double raw = 0.0;
			for ( int i = sidx; i < tests.length; ++i ) {
				raw += tests[i];
			}

			return raw;
		}

		public void addTest( double test ) {
			tests[idx++] = test;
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
