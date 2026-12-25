package com.android.mechanics.view;

import com.android.mechanics.spec.InputDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ViewGestureContext {
    void addUpdateCallback(GestureContextUpdateListener gestureContextUpdateListener);

    InputDirection getDirection();

    float getDragOffset();

    void removeUpdateCallback(GestureContextUpdateListener gestureContextUpdateListener);
}
