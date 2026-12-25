package com.oplus.systemui.plugins.qs.customize.view.animation.drag.data;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class InputDragData {
    private final Object dragItemInfo;
    public final int dragStartX;
    public final int dragStartY;

    public InputDragData(Object obj, int i, int i2) {
        this.dragItemInfo = obj;
        this.dragStartX = i;
        this.dragStartY = i2;
    }

    public final Object component1() {
        return this.dragItemInfo;
    }

    public final InputDragData copy(Object obj, int i, int i2) {
        return new InputDragData(obj, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputDragData)) {
            return false;
        }
        InputDragData inputDragData = (InputDragData) obj;
        return Intrinsics.areEqual(this.dragItemInfo, inputDragData.dragItemInfo) && this.dragStartX == inputDragData.dragStartX && this.dragStartY == inputDragData.dragStartY;
    }

    public final Object getDragItemInfo() {
        return this.dragItemInfo;
    }

    public final int getDragStartX() {
        return this.dragStartX;
    }

    public final int getDragStartY() {
        return this.dragStartY;
    }

    public final int hashCode() {
        Object obj = this.dragItemInfo;
        return Integer.hashCode(this.dragStartY) + MonoSpline$$ExternalSyntheticOutline0.m(this.dragStartX, (obj == null ? 0 : obj.hashCode()) * 31, 31);
    }

    public String toString() {
        Object obj = this.dragItemInfo;
        StringBuilder sb = new StringBuilder("InputDragData(dragItemInfo=");
        sb.append(obj);
        sb.append(", dragStartX=");
        sb.append(this.dragStartX);
        sb.append(", dragStartY=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.dragStartY, ")", sb);
    }
}
