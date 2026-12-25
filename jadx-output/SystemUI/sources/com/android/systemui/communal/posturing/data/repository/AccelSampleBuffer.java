package com.android.systemui.communal.posturing.data.repository;

import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccelSampleBuffer {
    public final int capacity;
    public int head;
    public int size;
    private final long[] timestamps;
    private final float[] xValues;
    private final float[] yValues;
    private final float[] zValues;

    public AccelSampleBuffer(int i) {
        this.capacity = i;
        this.timestamps = new long[i];
        this.xValues = new float[i];
        this.yValues = new float[i];
        this.zValues = new float[i];
    }

    public final void add(float f, float f2, float f3, long j) {
        int i = this.size;
        int i2 = this.capacity;
        if (i == i2) {
            this.head = (this.head + 1) % i2;
            this.size = i - 1;
        }
        int i3 = this.head;
        int i4 = this.size;
        int i5 = (i3 + i4) % i2;
        this.timestamps[i5] = j;
        this.xValues[i5] = f;
        this.yValues[i5] = f2;
        this.zValues[i5] = f3;
        this.size = i4 + 1;
    }

    public final long firstTimestamp() {
        if (this.size > 0) {
            return this.timestamps[this.head];
        }
        return 0L;
    }

    public final void forEach(Function3 function3) {
        int i = this.head;
        int size = getSize();
        for (int i2 = 0; i2 < size; i2++) {
            function3.invoke(Float.valueOf(this.xValues[i]), Float.valueOf(this.yValues[i]), Float.valueOf(this.zValues[i]));
            i++;
            if (i == this.capacity) {
                i = 0;
            }
        }
    }

    public final int getSize() {
        return this.size;
    }
}
