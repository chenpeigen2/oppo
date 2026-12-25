package com.android.wm.shell.splitscreen;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface LayoutNode {
    Rect getBounds();

    String getDebugName();

    BranchNode getParent();

    float getWeight();

    default void setBounds(Rect rect) {
        getBounds().set(rect);
    }

    void setParent(BranchNode branchNode);

    void setWeight(float f);
}
