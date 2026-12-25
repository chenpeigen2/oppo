package com.android.mechanics;

import com.android.mechanics.spec.InputDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MutableDragOffsetGestureContext extends GestureContext {
    @Override // com.android.mechanics.GestureContext
    /* synthetic */ InputDirection getDirection();

    @Override // com.android.mechanics.GestureContext
    float getDragOffset();

    void setDragOffset(float f);
}
