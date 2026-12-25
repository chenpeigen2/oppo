package com.android.systemui.shade.transition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface LargeScreenShadeInterpolator {
    float getBehindScrimAlpha(float f);

    float getNotificationContentAlpha(float f);

    float getNotificationFooterAlpha(float f);

    float getNotificationScrimAlpha(float f);

    float getQsAlpha(float f);
}
