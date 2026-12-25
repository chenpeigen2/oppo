package com.android.systemui.statusbar.notification.collection.render;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NodeSpec {
    List<NodeSpec> getChildren();

    NodeController getController();

    boolean getKeepGone();

    NodeSpec getParent();

    void setKeepGone(boolean z);
}
