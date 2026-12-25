package com.android.systemui.statusbar.layout;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class StatusBarContentInsetsProviderKt {
    private static final String TAG = "StatusBarInsetsProvider";

    /* JADX WARN: Removed duplicated region for block: B:104:0x01ac A[PHI: r1
  0x01ac: PHI (r1v21 boolean) = (r1v20 boolean), (r1v22 boolean), (r1v22 boolean), (r1v22 boolean) binds: [B:103:0x01aa, B:100:0x01a4, B:97:0x019f, B:94:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Rect calculateInsetsForRotationWithRotatedResources(int r17, int r18, com.android.systemui.SysUICutoutInformation r19, android.graphics.Rect r20, int r21, int r22, int r23, boolean r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderKt.calculateInsetsForRotationWithRotatedResources(int, int, com.android.systemui.SysUICutoutInformation, android.graphics.Rect, int, int, int, boolean, int, int, int):android.graphics.Rect");
    }

    public static final Rect getPrivacyChipBoundingRectForInsets(Rect rect, int i, int i2, boolean z) {
        if (z) {
            int i3 = rect.left;
            return new Rect(i3 - i, rect.top, i3 + i2, rect.bottom);
        }
        int i4 = rect.right;
        return new Rect(i4 - i2, rect.top, i4 + i, rect.bottom);
    }
}
