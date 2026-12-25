package com.oplus.ocs.icdf.grpcchannel.inner;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class h {
    private String a;
    private int b;
    private int c;
    private int d;
    private byte e;
    private byte[] f;
    private InputStream g;

    public h(String str, int i, byte b, byte[] bArr, int i2, int i3) {
        this.g = null;
        this.a = str;
        this.b = i;
        this.e = b;
        this.f = bArr;
        this.c = i2;
        this.d = i3;
    }

    public byte[] a(boolean z) throws IOException {
        int iAvailable;
        int i = this.d;
        int i2 = this.b;
        if (i == -1) {
            return c.a(i2, this.e, this.f, z);
        }
        byte b = this.e;
        InputStream inputStream = this.g;
        int i3 = c.b;
        int i4 = z ? 4 : 0;
        if (inputStream != null) {
            try {
                iAvailable = inputStream.available();
            } catch (Exception unused) {
            }
        } else {
            iAvailable = 0;
        }
        int i5 = iAvailable + 11;
        int i6 = i4 + 19;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iAvailable + 19 + i4);
        if (i4 != 0) {
            byteBufferAllocate.put(new byte[i4]);
        }
        byteBufferAllocate.put((byte) 73);
        byteBufferAllocate.put((byte) 67);
        byteBufferAllocate.put((byte) 68);
        byteBufferAllocate.put((byte) 70);
        byteBufferAllocate.put((byte) ((i5 >> 24) & 255));
        byteBufferAllocate.put((byte) ((i5 >> 16) & 255));
        byteBufferAllocate.put((byte) ((i5 >> 8) & 255));
        byteBufferAllocate.put((byte) (i5 & 255));
        byteBufferAllocate.put((byte) (i2 >> 8));
        byteBufferAllocate.put((byte) i2);
        byteBufferAllocate.put(b);
        byteBufferAllocate.put((byte) (i >> 24));
        byteBufferAllocate.put((byte) (i >> 16));
        byteBufferAllocate.put((byte) (i >> 8));
        byteBufferAllocate.put((byte) i);
        byteBufferAllocate.put((byte) (iAvailable >> 24));
        byteBufferAllocate.put((byte) (iAvailable >> 16));
        byteBufferAllocate.put((byte) (iAvailable >> 8));
        byteBufferAllocate.put((byte) iAvailable);
        if (iAvailable > 0) {
            if (iAvailable != inputStream.read(byteBufferAllocate.array(), i6, iAvailable)) {
                byteBufferAllocate = null;
            }
        }
        Preconditions.checkState(byteBufferAllocate != null, "send data, pack fault!");
        return byteBufferAllocate.array();
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public h(String str, int i, byte b, InputStream inputStream, int i2, int i3) {
        this.f = null;
        this.a = str;
        this.b = i;
        this.e = b;
        this.g = inputStream;
        this.c = i2;
        this.d = i3;
    }

    public String a() {
        return this.a;
    }
}
