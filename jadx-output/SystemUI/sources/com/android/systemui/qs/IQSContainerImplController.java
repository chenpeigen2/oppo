package com.android.systemui.qs;

import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IQSContainerImplController {
    default void attchQsNode(QSNode qSNode) {
    }

    default void dump(PrintWriter printWriter, String[] strArr) {
    }

    IQSContainerImpl getView();

    default void setCustomizing(boolean z) {
    }

    default void setExpanded(boolean z) {
    }

    default void setExpansion(float f) {
    }

    default void setListening(boolean z) {
    }
}
