package com.android.systemui.plugins.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VPointKt {
    private static final long X_MASK = -4294967296L;
    private static final long Y_MASK = 4294967295L;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long pack(int i, int i2) {
        return (i2 & Y_MASK) | ((i << 32) & X_MASK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: unpackX-VKZWuLQ, reason: not valid java name */
    public static final int m6315unpackXVKZWuLQ(long j) {
        return (int) ((j & X_MASK) >>> 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: unpackY-VKZWuLQ, reason: not valid java name */
    public static final int m6316unpackYVKZWuLQ(long j) {
        return (int) (j & Y_MASK);
    }
}
