package com.android.systemui.screenrecord;

import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public enum Events$ScreenRecordEvent implements UiEventLogger.UiEventEnum {
    SCREEN_RECORD_START(299),
    SCREEN_RECORD_END_QS_TILE(300),
    SCREEN_RECORD_END_NOTIFICATION(HierarchySnapshot.CHANGED_INSETS);

    private final int mId;

    Events$ScreenRecordEvent(int i) {
        this.mId = i;
    }

    public int getId() {
        return this.mId;
    }
}
