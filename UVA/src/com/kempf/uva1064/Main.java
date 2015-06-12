package com.kempf.uva1064;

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
		int caseId = 1;
		List<Message> messages = new ArrayList<Message>();
		List<Packet> packets = new ArrayList<Packet>();

		while ( true ) {
			int numMessages = reader.nextInt();
			int numPackets = reader.nextInt();

			if ( numMessages == 0 && numPackets == 0 ) {
				break;
			}

			messages.clear();
			packets.clear();

			for ( int i = 0; i < numMessages; ++i ) {
				messages.add( new Message( reader.nextInt() ) );
			}

			for ( int i = 0; i < numPackets; ++i ) {
				Packet packet = new Packet( reader );
				packets.add( packet );
				messages.get( packet.id ).addPacket( packet );
			}

			processPackets( caseId++, messages, packets );
			System.out.println();
		}
	}

	private void processPackets( int caseId, List<Message> messages, List<Packet> packets ) {
		int[] pidx = getPermIdx( messages.size() );
		int globalBuffer = costOfProcessingOrder( messages, packets, pidx );

		PermutationGenerator perms = new DijkstrasPermutationGenerator( pidx );
		while ( perms.hasNextPermutation() ) {
			int localBuffer = costOfProcessingOrder( messages, packets, perms.nextPermutation().permIndices );

			if ( localBuffer < globalBuffer ) {
				globalBuffer = localBuffer;
			}
		}

		System.out.println( String.format( "Case %d: %d", caseId, globalBuffer ) );
	}

	private void resetMessages( List<Message> messages ) {
		for ( Message message : messages ) {
			message.reset();
		}
	}

	private int costOfProcessingOrder( List<Message> messages, List<Packet> packets, int[] pidx ) {
		resetMessages( messages );

		int maxBufferSize = 0;
		int packetIdx = 0;
		for ( int i = 0; i < pidx.length; ++i ) {
			int messageId = pidx[i];
			Message messageBeingSent = messages.get( pidx[i] );
			messageBeingSent.setAsCurrentMessage();

			while ( !messageBeingSent.readyToSend() ) {
				Packet packet = packets.get( packetIdx++ );

				if ( packet.id == messageId ) {
					messageBeingSent.processPacket( packet );
					messageBeingSent.processCurrentMessageBufferPassThrough( packet );

					if ( messageBeingSent.readyToSend() ) {
						break;
					} else {
						packet.buffer();
					}
				} else {
					messages.get( packet.id ).processPacket( packet );
					packet.buffer();
				}

				int curBuffer = getCurrentBufferSize( messages );

				if ( curBuffer > maxBufferSize ) {
					maxBufferSize = curBuffer;
				}
			}

			int curBuffer = getCurrentBufferSize( messages );

			if ( curBuffer > maxBufferSize ) {
				maxBufferSize = curBuffer;
			}

			messageBeingSent.markAllPacketsSent();
		}

		return maxBufferSize;
	}

	private int getCurrentBufferSize( List<Message> messages ) {
		int bufferedBytes = 0;

		for ( Message message : messages ) {
			bufferedBytes += message.getBufferedBytes();
		}

		return bufferedBytes;
	}

	private int[] getPermIdx( int m ) {
		int[] idx = new int[ m ];

		for ( int i = 0; i < m; ++i ) {
			idx[i] = i;
		}

		return idx;
	}

	private static class Message {
		private int size;
		private List<Packet> packets = new ArrayList<Packet>();
		private int bytesLeft;
		private List<Packet> unsent = new ArrayList<Packet>();
		private int startOfNextSend = 1;

		public Message( int size ) {
			this.size = size;
		}

		public void reset() {
			bytesLeft = size;

			for ( Packet packet : packets ) {
				packet.reset();
			}

			unsent.clear();
			startOfNextSend = 1;
		}

		public void processPacket( Packet packet ) {
			bytesLeft -= packet.len();
		}

		public void setAsCurrentMessage() {
			unsent.clear();

			for ( Packet packet : packets ) {
				if ( packet.buffered && !packet.sent ) {
					unsent.add( packet );
				}

				Collections.sort( unsent );
				if ( !unsent.isEmpty() ) {
					if ( unsent.get( 0 ).start == startOfNextSend ) {
						sendPacket( unsent.get( 0 ) );
					}
				}
			}
		}

		public void processCurrentMessageBufferPassThrough( Packet packet ) {
			if ( packet.start == startOfNextSend ) {
				sendPacket( packet );
			} else {
				unsent.add( packet );
			}
		}

		private void sendPacket( Packet packet ) {
			packet.send();
			startOfNextSend = packet.end + 1;
			Collections.sort( unsent );

			int idx = 0;
			int limit = unsent.size();
			while ( idx < limit && unsent.get( idx ).start == startOfNextSend ) {
				startOfNextSend = unsent.get( idx ).end + 1;
				++idx;
			}

			for ( int i = idx - 1; i >= 0; --i ) {
				unsent.get( i ).send();
				unsent.remove( i );
			}
		}

		public void markAllPacketsSent() {
			for ( Packet packet : packets ) {
				packet.send();
			}
		}

		public boolean readyToSend() {
			return bytesLeft == 0;
		}

		public void addPacket( Packet packet ) {
			packets.add( packet );
		}

		public int getBufferedBytes() {
			int bytes = 0;

			for ( Packet packet : packets ) {
				if ( !packet.sent && packet.buffered ) {
					bytes += packet.len();
				}
			}

			return bytes;
		}
	}

	private static class Packet implements Comparable<Packet> {
		private int id;
		private int start;
		private int end;

		private boolean sent;
		private boolean buffered;

		public Packet( InputReader reader ) {
			id = reader.nextInt() - 1;
			start = reader.nextInt();
			end = reader.nextInt();
		}

		public void reset() {
			sent = false;
			buffered = false;
		}

		public void buffer() {
			buffered = true;
		}

		public void send() {
			sent = true;
		}

		public int len() {
			return end - start + 1;
		}

		@Override
		public int compareTo( Packet o ) {
			return start - o.start;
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
