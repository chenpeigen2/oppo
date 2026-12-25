package com.android.systemui.statusbar.notification.collection.render;

import android.os.Trace;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeNode {
    private final NodeController controller;
    private ShadeNode parent;

    public ShadeNode(NodeController nodeController) {
        this.controller = nodeController;
    }

    public final void addChildAt(ShadeNode shadeNode, int i) {
        String strM = Trace.isTagEnabled(4096L) ? Bundler$$ExternalSyntheticOutline0.m("ShadeNode#", Reflection.getOrCreateKotlinClass(getController().getClass()).getSimpleName(), "#addChildAt") : null;
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            this.controller.addChildAt(shadeNode.controller, i);
            shadeNode.controller.onViewAdded();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final View getChildAt(int i) {
        return this.controller.getChildAt(i);
    }

    public final int getChildCount() {
        return this.controller.getChildCount();
    }

    public final NodeController getController() {
        return this.controller;
    }

    public final String getLabel() {
        return this.controller.getNodeLabel();
    }

    public final ShadeNode getParent() {
        return this.parent;
    }

    public final View getView() {
        return this.controller.getView();
    }

    public final void moveChildTo(ShadeNode shadeNode, int i) {
        String strM = Trace.isTagEnabled(4096L) ? Bundler$$ExternalSyntheticOutline0.m("ShadeNode#", Reflection.getOrCreateKotlinClass(getController().getClass()).getSimpleName(), "#moveChildTo") : null;
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            this.controller.moveChildTo(shadeNode.controller, i);
            shadeNode.controller.getClass();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final boolean offerToKeepInParentForAnimation() {
        return this.controller.offerToKeepInParentForAnimation();
    }

    public final void removeChild(ShadeNode shadeNode, boolean z) {
        String strM = Trace.isTagEnabled(4096L) ? Bundler$$ExternalSyntheticOutline0.m("ShadeNode#", Reflection.getOrCreateKotlinClass(getController().getClass()).getSimpleName(), "#removeChild") : null;
        boolean z2 = strM != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            this.controller.removeChild(shadeNode.controller, z);
            shadeNode.controller.getClass();
        } finally {
            if (z2) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final boolean removeFromParentIfKeptForAnimation() {
        return this.controller.removeFromParentIfKeptForAnimation();
    }

    public final void resetKeepInParentForAnimation() {
        this.controller.resetKeepInParentForAnimation();
    }

    public final void setParent(ShadeNode shadeNode) {
        this.parent = shadeNode;
    }
}
