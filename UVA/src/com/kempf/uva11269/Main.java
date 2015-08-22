package com.kempf.uva11269;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {
	private static Comparator<Task> gcomp = new GComp();
	private static Comparator<Task> scomp = new SComp();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		List<Task> tasks = new ArrayList<Task>();

		while ( ( N = reader.nextInt() ) != -1 ) {
			tasks.clear();
			for ( int i = 0; i < N; ++i ) {
				tasks.add( new Task( reader.nextInt() ) );
			}

			for ( int i = 0; i < N; ++i ) {
				tasks.get( i ).setGTime( reader.nextInt() );
			}

			schedule2( tasks );
		}
	}

	private void schedule2( List<Task> tasks ) {
		List<Task> byS = new ArrayList<Task>( tasks );
		Collections.sort( byS, scomp );
		List<Task> byG = new ArrayList<Task>( tasks );
		Collections.sort( byG, gcomp );

		Task[] tasky = new Task[ tasks.size() ];
		int headIdx = 0;
		int tailIdx = tasky.length - 1;

		while ( !byS.isEmpty() ) {
			Task s = byS.get( 0 );
			Task g = byG.get( 0 );

			if ( s.stime <= g.gtime ) {
				tasky[headIdx++] = s;
				byS.remove( s );
				byG.remove( s );
			} else {
				tasky[tailIdx--] = g;
				byS.remove( g );
				byG.remove( g );
			}
		}

		calcSpan2( tasky );
	}

	//TODO why dont these fucking qs work??
	private void schedule( List<Task> tasks ) {
		PriorityQueue<Task> sq = new PriorityQueue<Task>( tasks.size(), scomp );
		sq.addAll( tasks );
		PriorityQueue<Task> gq = new PriorityQueue<Task>( tasks.size(), gcomp );
		gq.addAll( tasks );

		LinkedList<Task> linky = new LinkedList<Task>();
		while ( !gq.isEmpty() ) {
			Task s = sq.peek();
			Task g = gq.peek();

			if ( s.stime <= g.gtime ) {
				linky.addFirst( s );
				sq.remove();
				gq.remove( g );
			} else {
				linky.addLast( g );
				gq.remove();
				sq.remove( s );
			}
		}

		calcSpan( linky );
	}

	private void calcSpan2( Task[] orderedTasks ) {
		int stime = orderedTasks[0].stime;
		int gtime = stime + orderedTasks[0].gtime;

		for ( int i = 1; i < orderedTasks.length; ++i ) {
			Task task = orderedTasks[i];
			stime += task.stime;

			if ( stime > gtime ) {
				gtime = stime + task.gtime;
			} else {
				gtime += task.gtime;
			}
		}

		System.out.println( gtime );
	}

	private void calcSpan( LinkedList<Task> linky ) {
		int stime = linky.getFirst().stime;
		int gtime = stime + linky.getFirst().gtime;

		for ( int i = 1, lim = linky.size(); i < lim; ++i ) {
			Task task = linky.get( i );
			stime += task.stime;

			if ( stime > gtime ) {
				gtime = stime + task.gtime;
			} else {
				gtime += task.gtime;
			}
		}

		System.out.println( gtime );
	}

	private static class GComp implements Comparator<Task> {

		@Override
		public int compare( Task o1, Task o2 ) {
			return o1.gtime - o2.gtime;
		}

	}

	private static class SComp implements Comparator<Task> {

		@Override
		public int compare( Task o1, Task o2 ) {
			return o1.stime - o2.stime;
		}

	}

	private static class Task {
		private int stime;
		private int gtime;

		public Task( int stime ) {
			this.stime = stime;
		}

		public void setGTime( int gtime ) {
			this.gtime = gtime;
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
