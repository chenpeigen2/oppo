package com.coui.appcompat.state;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DrawableStateProxy {
    int getTouchType();

    void onViewStateChanged(int i);

    void setDrawableEnabled(boolean z);

    void setFocusEntered();

    void setFocusExited();

    void setHoverEntered();

    void setHoverExited();

    void setStateLocked(int i, boolean z, boolean z2, boolean z3);

    void setTouchEntered();

    void setTouchExited();

    void setTouchSelectEntered();

    void setTouchSelectExited();
}
