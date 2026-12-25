package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.app.TaskInfo;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoState;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class TaskIdResolver {
    private final LetterboxTaskInfoRepository letterboxTaskInfoRepository;

    public TaskIdResolver(LetterboxTaskInfoRepository letterboxTaskInfoRepository) {
        this.letterboxTaskInfoRepository = letterboxTaskInfoRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getLetterboxTaskId$lambda$1(int i, int i2, LetterboxTaskInfoState letterboxTaskInfoState) {
        return letterboxTaskInfoState.getParentTaskId() == i;
    }

    public final int getLetterboxTaskId(TaskInfo taskInfo) {
        int i = taskInfo.taskId;
        if (this.letterboxTaskInfoRepository.find(i) == null && TaskInfoKt.isMultiWindow(taskInfo)) {
            LetterboxTaskInfoRepository letterboxTaskInfoRepository = this.letterboxTaskInfoRepository;
            TaskIdResolver$$ExternalSyntheticLambda0 taskIdResolver$$ExternalSyntheticLambda0 = new TaskIdResolver$$ExternalSyntheticLambda0();
            taskIdResolver$$ExternalSyntheticLambda0.f$0 = i;
            VarHandle.storeStoreFence();
            List<LetterboxTaskInfoState> listFind = letterboxTaskInfoRepository.find((Function2) taskIdResolver$$ExternalSyntheticLambda0);
            if (!listFind.isEmpty()) {
                return ((LetterboxTaskInfoState) CollectionsKt___CollectionsKt.first((List) listFind)).getTaskId();
            }
        }
        return i;
    }
}
