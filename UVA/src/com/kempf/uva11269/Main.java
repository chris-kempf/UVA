package com.kempf.uva11269;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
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
				tasks.add( new Task( i, reader.nextInt() ) );
			}

			for ( int i = 0; i < N; ++i ) {
				tasks.get( i ).setGTime( reader.nextInt() );
			}

			schedule( tasks );
		}
	}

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

		calcElapsed( linky );
	}

	private void calcElapsed( LinkedList<Task> linky ) {
		int stime = 0;
		int gtime = 0;

		for ( Task task : linky ) {
			stime += task.stime;

			if ( gtime < stime ) {
				gtime = stime;
			}

			gtime += task.gtime;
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
		private int id;

		public Task( int id, int stime ) {
			this.id = id;
			this.stime = stime;
		}

		public void setGTime( int gtime ) {
			this.gtime = gtime;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + id;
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
			Task other = (Task) obj;
			if ( id != other.id )
				return false;
			return true;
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
