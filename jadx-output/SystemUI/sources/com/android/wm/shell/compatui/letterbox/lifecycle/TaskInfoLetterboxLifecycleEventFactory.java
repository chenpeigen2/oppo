package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.app.ActivityManager;
import android.app.AppCompatTaskInfo;
import android.graphics.Rect;
import android.window.TransitionInfo;
import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepositoryKt;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TaskInfoLetterboxLifecycleEventFactory implements LetterboxLifecycleEventFactory {
    private final LetterboxDependenciesHelper letterboxDependenciesHelper;
    private final LetterboxTaskInfoRepository letterboxTaskInfoRepository;
    private final TaskIdResolver taskIdResolver;

    public TaskInfoLetterboxLifecycleEventFactory(LetterboxDependenciesHelper letterboxDependenciesHelper, LetterboxTaskInfoRepository letterboxTaskInfoRepository, TaskIdResolver taskIdResolver) {
        this.letterboxDependenciesHelper = letterboxDependenciesHelper;
        this.letterboxTaskInfoRepository = letterboxTaskInfoRepository;
        this.taskIdResolver = taskIdResolver;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public boolean canHandle(TransitionInfo.Change change) {
        return change.getTaskInfo() != null;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public LetterboxLifecycleEvent createLifecycleEvent(TransitionInfo.Change change) {
        Rect rect;
        AppCompatTaskInfo appCompatTaskInfo;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            AppCompatTaskInfo appCompatTaskInfo2 = taskInfo.appCompatTaskInfo;
            boolean zIsTopActivityLetterboxRunning = appCompatTaskInfo2 != null ? appCompatTaskInfo2.isTopActivityLetterboxRunning() : false;
            Rect endAbsBounds = change.getEndAbsBounds();
            Rect rect2 = new Rect(endAbsBounds);
            rect2.offset(-endAbsBounds.left, -endAbsBounds.top);
            Rect rect3 = (!zIsTopActivityLetterboxRunning || (appCompatTaskInfo = taskInfo.appCompatTaskInfo) == null) ? null : appCompatTaskInfo.topActivityLetterboxBounds;
            if (rect3 != null) {
                Rect rect4 = new Rect(rect3);
                rect4.offset(-endAbsBounds.left, -endAbsBounds.top);
                rect = rect4;
            } else {
                rect = null;
            }
            boolean zShouldSupportInputSurface = this.letterboxDependenciesHelper.shouldSupportInputSurface(change);
            boolean zMainWindowHasRoundedCorners = LetterboxLifecycleEventKt.mainWindowHasRoundedCorners(change);
            LetterboxTaskInfoRepositoryKt.updateConfiguration(this.letterboxTaskInfoRepository, taskInfo, change.getLeash());
            LetterboxTaskInfoRepositoryKt.updateTaskLeafState(this.letterboxTaskInfoRepository, taskInfo, change.getLeash());
            int letterboxTaskId = this.taskIdResolver.getLetterboxTaskId(taskInfo);
            LetterboxTaskInfoState letterboxTaskInfoStateFind = this.letterboxTaskInfoRepository.find(letterboxTaskId);
            if (letterboxTaskInfoStateFind != null) {
                return new LetterboxLifecycleEvent(LetterboxLifecycleEventKt.asLetterboxLifecycleEventType(change), letterboxTaskId, taskInfo.displayId, rect2, rect, letterboxTaskInfoStateFind.getContainerToken(), letterboxTaskInfoStateFind.getContainerLeash(), null, taskInfo.isAppBubble, LetterboxLifecycleEventKt.isTranslucent(change), zShouldSupportInputSurface, zMainWindowHasRoundedCorners);
            }
        }
        return null;
    }
}
