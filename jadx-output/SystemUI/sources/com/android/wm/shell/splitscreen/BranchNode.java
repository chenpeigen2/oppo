package com.android.wm.shell.splitscreen;

import android.graphics.Rect;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BranchNode implements LayoutNode {
    public static final Companion Companion = new Companion(null);
    public static final int ORIENTATION_HORIZONTAL = 1;
    public static final int ORIENTATION_VERTICAL = 0;
    private final Rect bounds;
    private final List<LayoutNode> childrenInternal;
    private final String debugName;
    private final int dividerSize;
    private final boolean isOffscreen;
    private final int mainChildIndex;
    private final int orientation;
    private BranchNode parent;
    private float weight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Orientation {
    }

    public BranchNode(@Orientation int i, List<? extends LayoutNode> list, float f, int i2, boolean z, int i3, String str) {
        this.orientation = i;
        this.weight = f;
        this.dividerSize = i2;
        this.isOffscreen = z;
        this.mainChildIndex = i3;
        this.debugName = str;
        this.childrenInternal = new ArrayList();
        this.bounds = new Rect();
        for (LayoutNode layoutNode : list) {
            layoutNode.setParent(this);
            this.childrenInternal.add(layoutNode);
        }
    }

    public final void addChild(LayoutNode layoutNode, int i) {
        layoutNode.setParent(this);
        this.childrenInternal.add(i, layoutNode);
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public Rect getBounds() {
        return this.bounds;
    }

    public final List<LayoutNode> getChildren() {
        return this.childrenInternal;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public String getDebugName() {
        return this.debugName;
    }

    public final int getDividerSize() {
        return this.dividerSize;
    }

    public final int getMainChildIndex() {
        return this.mainChildIndex;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public BranchNode getParent() {
        return this.parent;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public float getWeight() {
        return this.weight;
    }

    public final boolean isOffscreen() {
        return this.isOffscreen;
    }

    public final boolean removeChild(LayoutNode layoutNode) {
        return this.childrenInternal.remove(layoutNode);
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public void setParent(BranchNode branchNode) {
        this.parent = branchNode;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public void setWeight(float f) {
        this.weight = f;
    }

    public String toString() {
        String str = this.orientation == 0 ? "V" : "H";
        String debugName = getDebugName();
        if (debugName == null) {
            debugName = "";
        }
        float weight = getWeight();
        int size = getChildren().size();
        boolean z = this.isOffscreen;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("BranchNode(", debugName, ", ", str, ", w=");
        ChildHelper$$ExternalSyntheticOutline0.m(weight, size, ", children=", ", offscreen=", sbM);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ BranchNode(int i, List list, float f, int i2, boolean z, int i3, String str, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, list, (i4 & 4) != 0 ? 1.0f : f, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? null : str);
    }
}
