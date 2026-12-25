package com.android.wm.shell.draganddrop;

import android.content.ClipDescription;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DragAndDropEventLogger {
    private ActivityInfo mActivityInfo;
    private final InstanceIdSequence mIdSequence = new InstanceIdSequence(Integer.MAX_VALUE);
    private InstanceId mInstanceId;
    private final UiEventLogger mUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public enum DragAndDropUiEventEnum implements UiEventLogger.UiEventEnum {
        GLOBAL_APP_DRAG_START_ACTIVITY(884),
        GLOBAL_APP_DRAG_START_SHORTCUT(885),
        GLOBAL_APP_DRAG_START_TASK(888),
        GLOBAL_APP_DRAG_DROPPED(887),
        GLOBAL_APP_DRAG_END(886);

        private final int mId;

        DragAndDropUiEventEnum(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    public DragAndDropEventLogger(UiEventLogger uiEventLogger) {
        this.mUiEventLogger = uiEventLogger;
    }

    private DragAndDropUiEventEnum getStartEnum(ClipDescription clipDescription) {
        if (clipDescription.hasMimeType("application/vnd.android.activity")) {
            return DragAndDropUiEventEnum.GLOBAL_APP_DRAG_START_ACTIVITY;
        }
        if (clipDescription.hasMimeType("application/vnd.android.shortcut")) {
            return DragAndDropUiEventEnum.GLOBAL_APP_DRAG_START_SHORTCUT;
        }
        if (clipDescription.hasMimeType("application/vnd.android.task")) {
            return DragAndDropUiEventEnum.GLOBAL_APP_DRAG_START_TASK;
        }
        Path$$ExternalSyntheticBUOutline0.m("Not an app drag");
        return null;
    }

    private void log(UiEventLogger.UiEventEnum uiEventEnum, ActivityInfo activityInfo) {
        this.mUiEventLogger.logWithInstanceId(uiEventEnum, activityInfo == null ? 0 : activityInfo.applicationInfo.uid, activityInfo == null ? null : activityInfo.applicationInfo.packageName, this.mInstanceId);
    }

    public void logDrop() {
        log(DragAndDropUiEventEnum.GLOBAL_APP_DRAG_DROPPED, this.mActivityInfo);
    }

    public void logEnd() {
        log(DragAndDropUiEventEnum.GLOBAL_APP_DRAG_END, this.mActivityInfo);
    }

    public InstanceId logStart(DragSession dragSession) {
        Intent intent = dragSession.appData;
        InstanceId instanceId = intent != null ? (InstanceId) intent.getParcelableExtra("android.intent.extra.LOGGING_INSTANCE_ID", InstanceId.class) : null;
        this.mInstanceId = instanceId;
        if (instanceId == null) {
            this.mInstanceId = this.mIdSequence.newInstanceId();
        }
        ActivityInfo activityInfo = dragSession.activityInfo;
        this.mActivityInfo = activityInfo;
        if (dragSession.appData != null) {
            log(getStartEnum(dragSession.getClipDescription()), this.mActivityInfo);
        } else {
            log(DragAndDropUiEventEnum.GLOBAL_APP_DRAG_START_ACTIVITY, activityInfo);
        }
        return this.mInstanceId;
    }
}
