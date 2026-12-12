/*
 * Copyright (C) 2017 Genymobile
 * Copyright (C) 2026 David MANZI
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package d3fault.gnirehtet;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.junit.Assert;
import org.junit.Test;

public class TestForwarder {
  @Test
  public void testReadBufferFitsInOneWritablePacket() throws IOException {
    Assert.assertTrue(
        "Forwarder.BUFSIZE must not exceed the largest write IPPacketOutputStream accepts",
        Forwarder.BUFSIZE <= IPPacketOutputStream.MAX_IP_PACKET_LENGTH);

    byte[] packet = new byte[Forwarder.BUFSIZE];
    packet[0] = (byte) (6 << 4); // IPv6
    int payloadLength = packet.length - 40;
    packet[4] = (byte) (payloadLength >>> 8);
    packet[5] = (byte) payloadLength;
    packet[6] = 59; // no next header
    packet[7] = 64; // hop limit

    ByteArrayOutputStream target = new ByteArrayOutputStream();
    new IPPacketOutputStream(target).write(packet, 0, packet.length);

    Assert.assertEquals(packet.length, target.size());
  }
}
