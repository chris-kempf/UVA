package com.kempf.uva584;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final String GAME_OVER = "Game Over";
	private static final String STRIKE = "X";
	private static final String SPARE = "/";

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		List<Frame> frames = new ArrayList<Frame>();

		while ( ( input = Main.readln() ) != null ) {
			frames.clear();
			if ( GAME_OVER.equals( input.trim() ) ) {
				break;
			}

			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				String rollOne = data.nextToken();

				if ( STRIKE.equals( rollOne ) ) {
					frames.add( getStrike() );
					continue;
				} else {
					int firstBallScore = Integer.parseInt( rollOne );

					if ( data.hasMoreTokens() ) {
						String rollTwo = data.nextToken();

						if ( SPARE.equals( rollTwo ) ) {
							frames.add( new Frame( firstBallScore, 10 - firstBallScore ) );
						} else {
							frames.add( new Frame( firstBallScore, Integer.parseInt( rollTwo ) ) );
						}
					} else {
						frames.add( new Frame( firstBallScore, 0 ) );
					}
				}
			}

			scoreGame( frames );
		}
	}

	private void scoreGame( List<Frame> frames ) {
		int score = 0;

		for ( int frameIdx = 0; frameIdx < 10; ++frameIdx ) {
			Frame frame = frames.get( frameIdx );

			switch ( frame.result ) {
				case Rolls :
					score += frame.rollOne + frame.rollTwo;
					break;
				case Strike :
					score += scoreStrike( frames, frameIdx );
					break;
				case Spare :
					score += 10 + frames.get( frameIdx + 1 ).rollOne;
					break;
			}
		}

		System.out.println( score );
	}

	private int scoreStrike( List<Frame> frames, int frameIdx ) {
		Frame next = frames.get( frameIdx + 1 );

		if ( next.result == FrameResult.Strike ) {
			return 20 + frames.get( frameIdx + 2 ).rollOne;
		} else {
			return 10 + next.rollOne + next.rollTwo;
		}
	}

	private Frame getStrike() {
		return new Frame( 10, FrameResult.Strike );
	}

	private static class Frame {
		private int rollOne;
		private int rollTwo;
		private FrameResult result;

		public Frame( int rollOne, FrameResult result ) {
			this.rollOne = rollOne;
			this.result = result;
		}

		public Frame( int rollOne, int rollTwo ) {
			this.rollOne = rollOne;
			this.rollTwo = rollTwo;

			if ( rollOne + rollTwo == 10 ) {
				result = FrameResult.Spare;
			} else {
				result = FrameResult.Rolls;
			}
		}

	}

	private static enum FrameResult {
		Rolls, Spare, Strike
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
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
