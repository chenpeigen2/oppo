package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.graphics.Rect;
import android.window.ActivityTransitionInfo;
import android.window.AppCompatTransitionInfo;
import android.window.TransitionInfo;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActivityLetterboxLifecycleEventFactory implements LetterboxLifecycleEventFactory {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ActivityLetterboxLifecycleEventFactory";
    private final LetterboxDependenciesHelper letterboxDependenciesHelper;
    private final LetterboxTaskInfoRepository taskRepository;

    public ActivityLetterboxLifecycleEventFactory(LetterboxTaskInfoRepository letterboxTaskInfoRepository, LetterboxDependenciesHelper letterboxDependenciesHelper) {
        this.taskRepository = letterboxTaskInfoRepository;
        this.letterboxDependenciesHelper = letterboxDependenciesHelper;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public boolean canHandle(TransitionInfo.Change change) {
        return change.getActivityTransitionInfo() != null;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public LetterboxLifecycleEvent createLifecycleEvent(TransitionInfo.Change change) {
        AppCompatTransitionInfo appCompatTransitionInfo;
        ActivityTransitionInfo activityTransitionInfo = change.getActivityTransitionInfo();
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect rect = null;
        Rect letterboxBounds = (activityTransitionInfo == null || (appCompatTransitionInfo = activityTransitionInfo.getAppCompatTransitionInfo()) == null) ? null : appCompatTransitionInfo.getLetterboxBounds();
        int taskId = activityTransitionInfo != null ? activityTransitionInfo.getTaskId() : -1;
        LetterboxTaskInfoState letterboxTaskInfoStateFind = this.taskRepository.find(taskId);
        if (letterboxTaskInfoStateFind == null) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, Bundler$$ExternalSyntheticOutline0.m(TAG, ": Task not found for taskId: %d"), new Object[]{Integer.valueOf(taskId)});
            return null;
        }
        if (Intrinsics.areEqual(letterboxBounds, endAbsBounds)) {
            letterboxBounds = null;
        }
        Rect rect2 = new Rect(endAbsBounds);
        rect2.offset(-endAbsBounds.left, -endAbsBounds.top);
        if (letterboxBounds != null) {
            rect = new Rect(letterboxBounds);
            rect.offset(-endAbsBounds.left, -endAbsBounds.top);
        }
        return new LetterboxLifecycleEvent(LetterboxLifecycleEventKt.asLetterboxLifecycleEventType(change), taskId, 0, rect2, rect, letterboxTaskInfoStateFind.getContainerToken(), letterboxTaskInfoStateFind.getContainerLeash(), null, false, LetterboxLifecycleEventKt.isTranslucent(change), this.letterboxDependenciesHelper.shouldSupportInputSurface(change), LetterboxLifecycleEventKt.mainWindowHasRoundedCorners(change), 388, null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getTAG$annotations() {
        }

        private Companion() {
        }
    }
}
