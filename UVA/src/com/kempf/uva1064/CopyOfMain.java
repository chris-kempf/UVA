package com.kempf.uva1064;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseId = 1;

		while ( true ) {
			int numMessages = reader.nextInt();
			int packets = reader.nextInt();

			if ( numMessages == 0 && packets == 0 ) {
				break;
			}

			Message[] messages = new Message[ numMessages ];
			for ( int i = 0; i < numMessages; ++i ) {
				messages[i] = new Message( reader.nextInt() );
			}

			processPackets( caseId++, messages, packets, reader );
			System.out.println();
		}
	}

	private void processPackets( int caseId, Message[] messages, int numPackets, InputReader reader ) {
		int maxBufferSize = 0;

		for ( int i = 0; i < numPackets; ++i ) {
			Packet packet = new Packet( reader );
			Message message = messages[packet.id];
			message.processPacket( packet );

			int currentBuffer = 0;
			for ( Message mess : messages ) {
				currentBuffer += mess.getBufferedBytes();
			}

			if ( currentBuffer > maxBufferSize ) {
				maxBufferSize = currentBuffer;
			}
		}

		System.out.println( String.format( "Case %d: %d", caseId, maxBufferSize ) );
	}

	private static class Message {
		private int size;
		private boolean sent;
		private List<Packet> unsent = new ArrayList<Packet>();
		private int startOfNextSend = 1;

		public Message( int size ) {
			this.size = size;
		}

		public boolean isSent() {
			if ( !sent ) {
				if ( startOfNextSend > size ) {
					sent = true;
				}
			}

			return false;
		}

		public void processPacket( Packet packet ) {
			if ( packet.start == startOfNextSend ) {
				startOfNextSend = packet.end + 1;
				Collections.sort( unsent );

				int idx = 0;
				int limit = unsent.size();
				while ( idx < limit && unsent.get( idx ).start == startOfNextSend ) {
					startOfNextSend = packet.end + 1;
					++idx;
				}

				for ( int i = idx - 1; i >= 0; --i ) {
					unsent.remove( i );
				}
			} else {
				unsent.add( packet );
			}
		}

		public int getBufferedBytes() {
			int bytes = 0;

			for ( Packet packet : unsent ) {
				bytes += packet.len();
			}

			return bytes;
		}
	}

	private static class Packet implements Comparable<Packet> {
		private int id;
		private int start;
		private int end;

		public Packet( InputReader reader ) {
			id = reader.nextInt() - 1;
			start = reader.nextInt();
			end = reader.nextInt();
		}

		public int len() {
			return end - start + 1;
		}

		@Override
		public int compareTo( Packet o ) {
			return start - o.start;
		}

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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
