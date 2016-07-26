package com.kempf.algo.worldcode.dojo.icp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int goal = reader.nextInt();
			int N = reader.nextInt();

			Item[] its = new Item[ N ];
			ItemManager manager = new ItemManager();
			for ( int n = 0; n < N; ++n ) {
				its[n] = new Item( reader.nextInt(), n + 1 );
				manager.add( its[n] );
			}

			for ( int n = 0; n < N; ++n ) {
				Item cur = its[n];
				int need = goal - cur.cost;

				if ( manager.contains( need ) ) {
					List<Item> needed = manager.get( need );
					if ( need == cur.cost && needed.size() == 1 ) {
						continue;
					}
					
					if ( need == cur.cost && needed.size() > 1 ) {
						buffer.append( n + 1 ).append( ' ' ).append( needed.get( 1 ).idx ).append( '\n' );
					} else {
						buffer.append( n + 1 ).append( ' ' ).append( needed.get( 0 ).idx ).append( '\n' );
					}

					break;
				}
			}
		}

		System.out.print( buffer );
	}

	private static class ItemManager {
		private Map<Integer, List<Item>> valToItem = new HashMap<Integer, List<Item>>();

		public void add( Item item ) {
			List<Item> i = valToItem.get( item.cost );

			if ( i == null ) {
				i = new ArrayList<Item>();
				valToItem.put( item.cost, i );
			}

			i.add( item );
		}

		public List<Item> get( int cost ) {
			return valToItem.get( cost );
		}

		public boolean contains( int cost ) {
			return valToItem.containsKey( cost );
		}
	}

	private static class Item {
		private int cost;
		private int idx;

		public Item( int cost, int idx ) {
			this.cost = cost;
			this.idx = idx;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
