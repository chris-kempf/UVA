package com.kempf.uva11995;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private int N;
	private Op[] ops = new Op[ 1001 ];
	private Stack<Integer> stack = new Stack<Integer>();
	private Queue<Integer> queue = new LinkedList<Integer>();
	private PriorityQueue<Integer> pq = new PriorityQueue<Integer>( 10, new LargestToSmallestLongComparator() );

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		StringBuilder buffer = new StringBuilder( 65556 );

		while ( ( input = Main.readln() ) != null ) {
			N = Integer.parseInt( input.trim() );

			for ( int i = 0; i < N; ++i ) {
				data = new StringTokenizer( Main.readln() );

				int op = "2".equals( data.nextToken() ) ? 2 : 1;
				if ( op == 2 ) {
					ops[i] = new Op( OpType.Pop, Integer.parseInt( data.nextToken() ) );
				} else {
					ops[i] = new Op( OpType.Push, Integer.parseInt( data.nextToken() ) );
				}
			}

			buffer.append( bagIt().desc ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private BagType bagIt() {
		BagType bag = BagType.None;

		int typesPassed = 0;
		if ( passForStack() ) {
			bag = BagType.Stack;
			++typesPassed;
		}

		if ( passForQ( queue ) ) {
			bag = BagType.Queue;
			++typesPassed;
		}

		if ( typesPassed == 2 ) {
			return BagType.Unsure;
		}

		if ( passForQ( pq ) ) {
			bag = BagType.PriorityQueue;
			++typesPassed;
		}

		if ( typesPassed == 0 ) {
			return BagType.None;
		}

		if ( typesPassed == 1 ) {
			return bag;
		}

		return BagType.Unsure;
	}

	private boolean passForQ( Queue<Integer> q ) {
		q.clear();

		for ( int i = 0; i < N; ++i ) {
			if ( ops[i].type == OpType.Push ) {
				q.add( ops[i].val );
			} else {
				if ( q.isEmpty() ) {
					return false;
				} else {
					if ( ops[i].val != q.remove() ) {
						return false;
					}
				}
			}
		}

		return true;
	}

	private boolean passForStack() {
		stack.clear();

		for ( int i = 0; i < N; ++i ) {
			if ( ops[i].type == OpType.Push ) {
				stack.push( ops[i].val );
			} else {
				if ( stack.isEmpty() ) {
					return false;
				} else {
					if ( ops[i].val != stack.pop() ) {
						return false;
					}
				}
			}
		}

		return true;
	}

	private static class LargestToSmallestLongComparator implements Comparator<Integer> {

		@Override
		public int compare( Integer o1, Integer o2 ) {
			return o2 - o1;
		}

	}

	private static enum BagType {
		Stack( "stack" ), Queue( "queue" ), PriorityQueue( "priority queue" ), None( "impossible" ), Unsure( "not sure" );

		private String desc;

		private BagType( String desc ) {
			this.desc = desc;
		}
	}

	private static class Op {
		private OpType type;
		private int val;

		public Op( OpType type, int val ) {
			this.type = type;
			this.val = val;
		}

	}

	private static enum OpType {
		Push, Pop;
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
