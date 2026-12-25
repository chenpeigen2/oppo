package com.oplus.systemui.plugins.qs.customize.view.animation.drag.data;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OutputDragData {
    private final CrossDragDataDelegate crossDataDelegate;
    public final Object dragItemInfo;
    public final int dragViewHeight;
    public final int dragViewWidth;
    private final IntentTarget fromTarget;

    public OutputDragData(Object obj, IntentTarget intentTarget, int i, int i2, CrossDragDataDelegate crossDragDataDelegate) {
        this.dragItemInfo = obj;
        this.fromTarget = intentTarget;
        this.dragViewWidth = i;
        this.dragViewHeight = i2;
        this.crossDataDelegate = crossDragDataDelegate;
    }

    public final IntentTarget component2() {
        return this.fromTarget;
    }

    public final CrossDragDataDelegate component5() {
        return this.crossDataDelegate;
    }

    public final OutputDragData copy(Object obj, IntentTarget intentTarget, int i, int i2, CrossDragDataDelegate crossDragDataDelegate) {
        return new OutputDragData(obj, intentTarget, i, i2, crossDragDataDelegate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutputDragData)) {
            return false;
        }
        OutputDragData outputDragData = (OutputDragData) obj;
        return Intrinsics.areEqual(this.dragItemInfo, outputDragData.dragItemInfo) && this.fromTarget == outputDragData.fromTarget && this.dragViewWidth == outputDragData.dragViewWidth && this.dragViewHeight == outputDragData.dragViewHeight && Intrinsics.areEqual(this.crossDataDelegate, outputDragData.crossDataDelegate);
    }

    public final CrossDragDataDelegate getCrossDataDelegate() {
        return this.crossDataDelegate;
    }

    public final Object getDragItemInfo() {
        return this.dragItemInfo;
    }

    public final int getDragViewHeight() {
        return this.dragViewHeight;
    }

    public final int getDragViewWidth() {
        return this.dragViewWidth;
    }

    public final IntentTarget getFromTarget() {
        return this.fromTarget;
    }

    public final int hashCode() {
        Object obj = this.dragItemInfo;
        return this.crossDataDelegate.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.dragViewHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.dragViewWidth, (this.fromTarget.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31)) * 31, 31), 31);
    }

    public String toString() {
        IntentTarget intentTarget = this.fromTarget;
        CrossDragDataDelegate crossDragDataDelegate = this.crossDataDelegate;
        StringBuilder sb = new StringBuilder("OutputDragData(dragItemInfo=");
        sb.append(this.dragItemInfo);
        sb.append(", fromTarget=");
        sb.append(intentTarget);
        sb.append(", dragViewWidth=");
        RectList$$ExternalSyntheticOutline0.m(this.dragViewWidth, this.dragViewHeight, ", dragViewHeight=", ", crossDataDelegate=", sb);
        sb.append(crossDragDataDelegate);
        sb.append(")");
        return sb.toString();
    }
}
