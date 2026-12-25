package com.oplus.flashback.manager;

import android.os.SystemProperties;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlavorsHelper {
    public static final FlavorsHelper INSTANCE = new FlavorsHelper();
    private static final String REGION_CN = "CN";
    private static final String REGION_EXP = "EXP";
    private static final String REGION_MARK = "ro.vendor.oplus.regionmark";
    public static int flavor = 0;
    public static boolean isExpRegion = false;
    private static String regionMark = "CN";
    public static int support = 15;

    public static void init(int i, boolean z) {
        setFlavor(i, z);
        regionMark = SystemProperties.get(REGION_MARK, REGION_CN);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setFlavor(int r2, boolean r3) {
        /*
            com.oplus.flashback.manager.FlavorsHelper.flavor = r2
            r0 = -1
            if (r2 == r0) goto L1c
            r0 = 1
            if (r2 == 0) goto L1e
            r1 = 2
            if (r2 == r0) goto L1a
            if (r2 == r1) goto L18
            r1 = 10
            if (r2 == r1) goto L1e
            r0 = 11
            if (r2 == r0) goto L18
            r0 = 15
            goto L1e
        L18:
            r0 = 4
            goto L1e
        L1a:
            r0 = r1
            goto L1e
        L1c:
            r0 = 8
        L1e:
            com.oplus.flashback.manager.FlavorsHelper.support = r0
            com.oplus.flashback.manager.FlavorsHelper.isExpRegion = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.manager.FlavorsHelper.setFlavor(int, boolean):void");
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println("FlavorHelper:");
        printWriter.println("  region: ".concat(isExpRegion ? REGION_EXP : REGION_CN));
        printWriter.println("  regionMark: " + regionMark);
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  flavor: "), flavor, printWriter, "  support: "), support, printWriter);
    }

    public final boolean enableRegion(String str) {
        return REGION_EXP.equals(str) == isExpRegion;
    }

    public final int getFlavor() {
        return flavor;
    }

    public final String getRegionMark() {
        return regionMark;
    }

    public final int getSupport() {
        return support;
    }

    public final void setRegionMark(String str) {
        regionMark = str;
    }
}
