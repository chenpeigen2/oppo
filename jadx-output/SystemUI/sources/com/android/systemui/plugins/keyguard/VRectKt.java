package com.android.systemui.plugins.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VRectKt {
    private static final long BOTTOM_MASK = 65535;
    private static final long LEFT_MASK = -281474976710656L;
    private static final long RIGHT_MASK = 4294901760L;
    private static final long TOP_MASK = 281470681743360L;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long pack(short s, short s2, short s3, short s4) {
        return ((s2 << 32) & TOP_MASK) | ((s << 48) & LEFT_MASK) | ((s3 << 16) & RIGHT_MASK) | (s4 & BOTTOM_MASK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: unpackBottom-VKZWuLQ, reason: not valid java name */
    public static final short m6376unpackBottomVKZWuLQ(long j) {
        return (short) (j & BOTTOM_MASK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: unpackLeft-VKZWuLQ, reason: not valid java name */
    public static final short m6377unpackLeftVKZWuLQ(long j) {
        return (short) ((j & LEFT_MASK) >>> 48);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: unpackRight-VKZWuLQ, reason: not valid java name */
    public static final short m6378unpackRightVKZWuLQ(long j) {
        return (short) ((j & RIGHT_MASK) >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: unpackTop-VKZWuLQ, reason: not valid java name */
    public static final short m6379unpackTopVKZWuLQ(long j) {
        return (short) ((j & TOP_MASK) >>> 32);
    }
}
