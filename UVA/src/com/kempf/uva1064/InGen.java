package com.kempf.uva1064;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @author anacharsis 
 * born on - Jun 11, 2015
 */

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		PacketGenerator gen = new PacketGenerator();
		int messages = 6;

		for ( int i = 0; i < 20; ++i ) {
			List<Packet> packets = new ArrayList<Packet>();
			List<Integer> sz = new ArrayList<Integer>();

			for ( int j = 1; j <= messages; ++j ) {
				int size = randy.nextInt( 44 ) + 20;
				packets.addAll( gen.generate( j, size, randy ) );
				sz.add( size );
			}

			System.out.println( messages + " " + packets.size() );
			for ( int size : sz ) {
				System.out.print( size + " " );
			}

			System.out.println();

			while ( !packets.isEmpty() ) {
				int next = randy.nextInt( packets.size() );
				Packet packet = packets.get( next );
				System.out.println( packet.mess + " " + packet.start + " " + packet.end );
				packets.remove( next );
			}
		}

		System.out.println( "0 0" );
	}

	private static class PacketGenerator {

		private List<Packet> generate( int mess, int sz, Random randy ) {
			List<Packet> packets = new ArrayList<Packet>();
			int bytes = 0;
			int start = 1;

			for ( int i = randy.nextInt( 4 ) + 1; i < sz; i += randy.nextInt( 4 ) + 1 ) {
				packets.add( new Packet( mess, start, i ) );
				bytes -= ( ( i - start ) + 1 );
				start = i + 1;
			}

			if ( bytes != 0 ) {
				packets.add( new Packet( mess, start, sz ) );
			}

			return packets;
		}

	}

	private static class Packet {
		private int mess;
		private int start;
		private int end;

		public Packet( int mess, int start, int end ) {
			this.mess = mess;
			this.start = start;
			this.end = end;
		}

	}
}
