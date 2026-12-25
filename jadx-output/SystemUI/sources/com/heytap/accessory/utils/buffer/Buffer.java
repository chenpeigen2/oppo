package com.heytap.accessory.utils.buffer;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Buffer {
    public byte[] b;
    public final int c;
    public boolean a = false;
    public int e = 0;
    public int d = 0;

    public Buffer(byte[] bArr, int i) {
        this.b = bArr;
        this.c = i;
    }

    public final synchronized void extractFrom(byte[] bArr, int i) {
        if (this.a) {
            throw new IllegalStateException("Failed to extract from a recycled buffer!");
        }
        int i2 = this.d + this.e;
        if (i2 + i > this.c) {
            throw new BufferException("Cannot extract from byte[]. Buffer length exceeded! [buff offset=" + this.d + "; payload len=" + this.e + "; length to write = " + i + "; buff len = " + this.c + "]");
        }
        System.arraycopy(bArr, 0, this.b, i2, i);
        this.e += i;
    }

    public synchronized byte[] getBuffer() {
        if (this.a) {
            throw new IllegalStateException("Cannot refer to a recycled buffer!");
        }
        return this.b;
    }

    public synchronized int getBufferLength() {
        if (this.a) {
            throw new IllegalStateException("Cannot refer to a recycled buffer!");
        }
        return this.b.length;
    }

    public synchronized int getLength() {
        if (this.a) {
            throw new IllegalStateException("Cannot refer to a recycled buffer!");
        }
        return this.c;
    }

    public synchronized int getOffset() {
        if (this.a) {
            throw new IllegalStateException("Cannot refer to a recycled buffer!");
        }
        return this.d;
    }

    public synchronized int getPayloadLength() {
        if (this.a) {
            throw new IllegalStateException("Cannot refer to a recycled buffer!");
        }
        return this.e;
    }

    public final synchronized void recycle() {
        if (this.a) {
            return;
        }
        this.a = BufferPool.recycle(this.b);
    }

    public synchronized void setBuffer(byte[] bArr) {
        if (this.a) {
            throw new IllegalStateException("Cannot refer to a recycled buffer!");
        }
        this.b = bArr;
    }

    public synchronized void setOffset(int i) {
        if (this.a) {
            throw new IllegalStateException("Cannot refer to a recycled buffer!");
        }
        this.d = i;
    }

    public synchronized void setPayloadLength(int i) {
        if (this.a) {
            throw new IllegalStateException("Cannot refer to a recycled buffer!");
        }
        this.e = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Buffer{data=");
        sb.append(Arrays.toString(this.b));
        sb.append(", length=");
        sb.append(this.c);
        sb.append(", offset=");
        sb.append(this.d);
        sb.append(", payloadLength=");
        sb.append(this.e);
        sb.append(", isRecycled=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.a, '}');
    }
}
