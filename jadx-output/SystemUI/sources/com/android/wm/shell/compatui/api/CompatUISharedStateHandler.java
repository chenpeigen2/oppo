package com.android.wm.shell.compatui.api;

import android.app.TaskInfo;
import android.graphics.Rect;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.dagger.WMSingleton;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class CompatUISharedStateHandler implements CompatUIHandler {
    private final DisplayController displayController;
    private final CompatUISharedStateRepository sharedStateRepository;

    public CompatUISharedStateHandler(CompatUISharedStateRepository compatUISharedStateRepository, DisplayController displayController) {
        this.sharedStateRepository = compatUISharedStateRepository;
        this.displayController = displayController;
    }

    private final void updateDisplayLayout(TaskInfo taskInfo) {
        CompatUISharedState compatUISharedStateFind = this.sharedStateRepository.find(taskInfo.taskId);
        Rect stableBounds = compatUISharedStateFind != null ? compatUISharedStateFind.getStableBounds() : null;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(taskInfo.displayId);
        Rect rect = new Rect();
        if (displayLayout != null) {
            displayLayout.getStableBounds(rect);
        }
        CompatUISharedStateRepository compatUISharedStateRepository = this.sharedStateRepository;
        int i = taskInfo.taskId;
        CompatUISharedStateHandler$$ExternalSyntheticLambda0 compatUISharedStateHandler$$ExternalSyntheticLambda0 = new CompatUISharedStateHandler$$ExternalSyntheticLambda0();
        compatUISharedStateHandler$$ExternalSyntheticLambda0.f$0 = rect;
        compatUISharedStateHandler$$ExternalSyntheticLambda0.f$1 = stableBounds;
        compatUISharedStateHandler$$ExternalSyntheticLambda0.f$2 = taskInfo;
        VarHandle.storeStoreFence();
        compatUISharedStateRepository.update(i, compatUISharedStateHandler$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CompatUISharedState updateDisplayLayout$lambda$0(Rect rect, Rect rect2, TaskInfo taskInfo, CompatUISharedState compatUISharedState) {
        return CompatUISharedState.copy$default(compatUISharedState, 0, rect, !Intrinsics.areEqual(rect, rect2), taskInfo.configuration, null, null, null, AFConstants.ACTION_DEVICE_CONNECTION_FAILED, null);
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void onCompatInfoChanged(CompatUIInfo compatUIInfo) {
        this.sharedStateRepository.insert(compatUIInfo.getTaskInfo().taskId, new CompatUISharedState(compatUIInfo.getTaskInfo().taskId, null, false, compatUIInfo.getTaskInfo().configuration, null, null, null, 118, null), false);
        updateDisplayLayout(compatUIInfo.getTaskInfo());
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void sendCompatUIRequest(CompatUIRequest compatUIRequest) {
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void setCallback(Consumer<CompatUIEvent> consumer) {
    }
}
