package com.coui.appcompat.scroll;

import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface COUIIOverScroller {
    void abortAnimation();

    boolean computeScrollOffset();

    void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    int getCOUICurrX();

    int getCOUICurrY();

    int getCOUIFinalX();

    int getCOUIFinalY();

    float getCurrVelocity();

    float getCurrVelocityX();

    float getCurrVelocityY();

    boolean isCOUIFinished();

    void notifyHorizontalEdgeReached(int i, int i2, int i3);

    void notifyVerticalEdgeReached(int i, int i2, int i3);

    void setCOUIFriction(float f);

    void setCurrVelocityX(float f);

    void setCurrVelocityY(float f);

    default void setDurationRatio(float f) {
    }

    void setFinalX(int i);

    void setFinalY(int i);

    void setFlingFriction(float f);

    void setInterpolator(Interpolator interpolator);

    void setIsScrollView(boolean z);

    default void setVelocityXRatio(float f) {
    }

    default void setVelocityYRatio(float f) {
    }

    void startScroll(int i, int i2, int i3, int i4, int i5);
}
