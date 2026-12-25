package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.graphics.PointF;
import com.android.systemui.navigationbar.GesturePointContainerEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GesturePointContainer extends GesturePointContainerEx {
    public final PointF mPoint;
    public final int mRotation;
    public final int mSide;
    public final int mState;

    public GesturePointContainer(PointF pointF, int i, int i2, int i3) {
        this.mPoint = pointF;
        this.mState = i;
        this.mSide = i2;
        this.mRotation = i3;
    }

    @Override // com.android.systemui.navigationbar.GesturePointContainerEx
    public PointF getPoint() {
        return this.mPoint;
    }

    @Override // com.android.systemui.navigationbar.GesturePointContainerEx
    public int getRotation() {
        return this.mRotation;
    }

    @Override // com.android.systemui.navigationbar.GesturePointContainerEx
    public int getSide() {
        return this.mSide;
    }

    @Override // com.android.systemui.navigationbar.GesturePointContainerEx
    public int getState() {
        return this.mState;
    }
}
