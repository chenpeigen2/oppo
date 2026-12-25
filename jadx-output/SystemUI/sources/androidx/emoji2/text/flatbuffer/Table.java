package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Table {
    public ByteBuffer bb;
    public int bb_pos;
    public final Utf8 utf8 = Utf8.getDefault();
    public int vtable_size;
    public int vtable_start;

    public final int __offset(int i) {
        if (i < this.vtable_size) {
            return this.bb.getShort(this.vtable_start + i);
        }
        return 0;
    }

    public ByteBuffer getByteBuffer() {
        return this.bb;
    }
}
