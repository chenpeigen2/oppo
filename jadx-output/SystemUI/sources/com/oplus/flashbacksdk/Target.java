package com.oplus.flashbacksdk;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Target {
    public static final int ALL = Integer.MAX_VALUE;
    public static final int AOD = 2;
    public static final int FLASHBACK = 1;
    public static final int GLASS = 8;
    public static final Target INSTANCE = new Target();
    public static final int WATCH = 4;

    private Target() {
    }

    public final int validParameter(int i) {
        if (i <= 0 || i > Integer.MAX_VALUE) {
            return 1;
        }
        return i;
    }
}
