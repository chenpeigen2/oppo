package com.android.systemui.statusbar.notification.collection.render;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotifViewController extends NotifGroupController, NotifRowController, NodeController {
    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    /* bridge */ /* synthetic */ default void addChildAt(NodeController nodeController, int i) {
        super.addChildAt(nodeController, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    /* bridge */ /* synthetic */ default View getChildAt(int i) {
        return super.getChildAt(i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    /* bridge */ /* synthetic */ default int getChildCount() {
        return super.getChildCount();
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    /* synthetic */ String getNodeLabel();

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    /* synthetic */ View getView();

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    /* bridge */ /* synthetic */ default void moveChildTo(NodeController nodeController, int i) {
        super.moveChildTo(nodeController, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    /* bridge */ /* synthetic */ default void removeChild(NodeController nodeController, boolean z) {
        super.removeChild(nodeController, z);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifRowController
    /* synthetic */ void setLastAudibleMs(long j);

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifGroupController
    /* synthetic */ void setNotificationGroupWhen(long j);

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifRowController
    /* synthetic */ void setSystemExpanded(boolean z);

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifGroupController
    /* synthetic */ void setUntruncatedChildCount(int i);
}
