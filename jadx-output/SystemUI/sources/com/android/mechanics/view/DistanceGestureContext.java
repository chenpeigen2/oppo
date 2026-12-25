package com.android.mechanics.view;

import android.content.Context;
import android.view.ViewConfiguration;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.android.mechanics.spec.InputDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DistanceGestureContext implements ViewGestureContext {
    public static final Companion Companion = new Companion();
    private final List<GestureContextUpdateListener> callbacks;
    private InputDirection direction;
    public final float directionChangeSlop;
    public float dragOffset;
    public float furthestDragOffset;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DistanceGestureContext create(Context context, float f, InputDirection inputDirection) {
            return new DistanceGestureContext(f, inputDirection, ViewConfiguration.get(context).getScaledTouchSlop());
        }
    }

    public DistanceGestureContext(float f, InputDirection inputDirection, float f2) {
        this.directionChangeSlop = f2;
        if (f2 <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Protection$$ExternalSyntheticOutline0.m(f2, "directionChangeSlop must be greater than 0, was "));
            throw null;
        }
        this.callbacks = new ArrayList();
        this.dragOffset = f;
        this.direction = inputDirection;
        this.furthestDragOffset = f;
    }

    public static final DistanceGestureContext create(Context context, float f, InputDirection inputDirection) {
        return Companion.create(context, f, inputDirection);
    }

    @Override // com.android.mechanics.view.ViewGestureContext
    public void addUpdateCallback(GestureContextUpdateListener gestureContextUpdateListener) {
        this.callbacks.add(gestureContextUpdateListener);
    }

    @Override // com.android.mechanics.view.ViewGestureContext
    public InputDirection getDirection() {
        return this.direction;
    }

    @Override // com.android.mechanics.view.ViewGestureContext
    public float getDragOffset() {
        return this.dragOffset;
    }

    @Override // com.android.mechanics.view.ViewGestureContext
    public void removeUpdateCallback(GestureContextUpdateListener gestureContextUpdateListener) {
        this.callbacks.remove(gestureContextUpdateListener);
    }

    public final void reset(float f, InputDirection inputDirection) {
        setDragOffset(f);
        this.direction = inputDirection;
        this.furthestDragOffset = f;
        List<GestureContextUpdateListener> list = this.callbacks;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ImperativeComputations) list.get(i)).ensureFrameRequested();
        }
    }

    public void setDragOffset(float f) {
        InputDirection inputDirection;
        if (this.dragOffset == f) {
            return;
        }
        this.dragOffset = f;
        int iOrdinal = getDirection().ordinal();
        float f2 = this.directionChangeSlop;
        if (iOrdinal == 0) {
            float f3 = this.furthestDragOffset;
            if (f - f3 > f2) {
                this.furthestDragOffset = f;
                inputDirection = InputDirection.Max;
            } else {
                this.furthestDragOffset = Math.min(f, f3);
                inputDirection = InputDirection.Min;
            }
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            float f4 = this.furthestDragOffset;
            if (f4 - f > f2) {
                this.furthestDragOffset = f;
                inputDirection = InputDirection.Min;
            } else {
                this.furthestDragOffset = Math.max(f, f4);
                inputDirection = InputDirection.Max;
            }
        }
        this.direction = inputDirection;
        List<GestureContextUpdateListener> list = this.callbacks;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ImperativeComputations) list.get(i)).ensureFrameRequested();
        }
    }
}
