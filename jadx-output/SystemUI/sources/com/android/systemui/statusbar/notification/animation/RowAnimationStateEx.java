package com.android.systemui.statusbar.notification.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface RowAnimationStateEx {
    int getClipWidth(Object obj);

    Object getEffectiveClipWidthSource();

    AlphaState getRowAlpha(Object obj);

    ScaleState getRowScale(Object obj);

    void requestClipWidth(Object obj, int i);

    void requestRowAlpha(Object obj, AlphaState alphaState);

    void requestRowScale(Object obj, ScaleState scaleState);
}
