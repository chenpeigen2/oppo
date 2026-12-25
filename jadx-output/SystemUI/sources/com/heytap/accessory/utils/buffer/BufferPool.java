package com.heytap.accessory.utils.buffer;

import android.util.Log;
import com.heytap.accessory.utils.buffer.BufferPoolImpl;
import java.util.LinkedList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BufferPool {
    public static boolean recycle(byte[] bArr) {
        LinkedList linkedList;
        if (!BufferPoolImpl.isInitialised()) {
            Log.w("BufferPoolImpl", "Failed to recycle buffer - Bufferpool not initialised!");
            return false;
        }
        if (bArr == null) {
            Log.w("BufferPoolImpl", "Cannot recycle null buffer!");
            return false;
        }
        int length = bArr.length;
        Object obj = BufferPoolImpl.d;
        synchronized (obj) {
            try {
                if (length > BufferPoolImpl.f) {
                    Log.w("BufferPoolImpl", "Cannot recycle buffer '" + length + "', Non-matcing size!");
                    return false;
                }
                Integer num = (Integer) BufferPoolImpl.b.floorKey(Integer.valueOf(length));
                int iIntValue = num == null ? length : num.intValue();
                synchronized (obj) {
                    BufferPoolImpl.Chunk chunkD = BufferPoolImpl.d(iIntValue);
                    if (chunkD == null) {
                        return false;
                    }
                    synchronized (chunkD) {
                        try {
                            if (chunkD.b == null) {
                                chunkD.b = new LinkedList();
                            }
                            linkedList = chunkD.b;
                        } finally {
                        }
                    }
                    synchronized (chunkD) {
                        chunkD.d++;
                        int size = chunkD.b.size();
                        int i = chunkD.e;
                        if (size == i) {
                            float f = chunkD.d;
                            int i2 = chunkD.c;
                            if ((f == 0.0f ? i2 : i2 / f) < 0.9f) {
                                return false;
                            }
                            chunkD.e = ((i * 3) / 2) + 1;
                        }
                        if (BufferPoolImpl.i + length > BufferPoolImpl.e) {
                            int iH = ((int) chunkD.h()) / iIntValue;
                            if (linkedList.size() >= iH) {
                                Log.w("BufferPoolImpl", "Cannot recycle buffer '" + iIntValue + "', Buffer chunk count(" + linkedList.size() + ") exceeded the limit" + iH + "!");
                                return false;
                            }
                            BufferPoolImpl.c();
                            if (BufferPoolImpl.i + length > BufferPoolImpl.e) {
                                Log.w("BufferPoolImpl", "Cannot recycle buffer '" + iIntValue + "', Buffer cache limit exceeded!!!");
                                return false;
                            }
                        }
                        if (iIntValue == length) {
                            linkedList.addLast(bArr);
                        } else {
                            linkedList.addFirst(bArr);
                        }
                        BufferPoolImpl.i += length;
                        return true;
                    }
                }
            } finally {
            }
        }
    }
}
