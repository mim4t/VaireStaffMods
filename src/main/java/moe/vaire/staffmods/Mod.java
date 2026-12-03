package moe.vaire.staffmods;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import lombok.Getter;

@Getter
class Mod {
    private String id;
    private byte[] enabled;
    private byte[] disabled;

    Mod(String id) {
        this.id = id;
        this.enabled = this.createPacket(id, true);
        this.disabled = this.createPacket(id, false);
    }

    private byte[] createPacket(String id, boolean state) {
        ByteBuf buf = Unpooled.buffer();

        buf.writeByte(12);

        byte[] b = id.getBytes();
        int length = b.length;

        while ((length & -128) != 0) {
            buf.writeByte(length & 127 | 128);
            length >>>= 7;
        }
        buf.writeByte(length);
        buf.writeBytes(b);

        buf.writeBoolean(state);

        byte[] packet = new byte[buf.readableBytes()];
        buf.getBytes(0, packet);
        buf.release();
        return packet;
    }
}
