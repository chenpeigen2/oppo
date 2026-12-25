package com.android.wm.shell.splitscreen;

import android.content.Context;
import com.android.internal.protolog.ProtoLog;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.StageTaskListener;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StageOrderOperator {
    private boolean isActive;
    private boolean isVisible;
    private final int MAX_STAGES = 3;
    private List<Integer> stageIds = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 4});
    private final List<StageTaskListener> activeStages = new ArrayList();
    private final List<StageTaskListener> allStages = new ArrayList();
    private int currentLayout = 10;

    public StageOrderOperator(Context context, ShellTaskOrganizer shellTaskOrganizer, int i, StageTaskListener.StageListenerCallbacks stageListenerCallbacks, SyncTransactionQueue syncTransactionQueue, IconProvider iconProvider, Optional<WindowDecorViewModel> optional, Optional<BubbleController> optional2) {
        for (int i2 = 0; i2 < 3; i2++) {
            this.allStages.add(new StageTaskListener(context, shellTaskOrganizer, i, stageListenerCallbacks, syncTransactionQueue, iconProvider, optional, this.stageIds.get(i2).intValue(), optional2));
        }
    }

    @SplitScreenConstants.SnapPosition
    private static /* synthetic */ void getCurrentLayout$annotations() {
    }

    public static /* synthetic */ StageTaskListener getStageForLegacyPosition$default(StageOrderOperator stageOrderOperator, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return stageOrderOperator.getStageForLegacyPosition(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onEnteringSplit$lambda$1(StageTaskListener stageTaskListener) {
        return SplitScreen.stageTypeToString(stageTaskListener.getId());
    }

    public final List<StageTaskListener> getActiveStages() {
        return this.activeStages;
    }

    public final List<StageTaskListener> getAllStages() {
        return this.allStages;
    }

    @SplitScreenConstants.SplitPosition
    public final int getLegacyPositionForStage(StageTaskListener stageTaskListener) {
        if (Intrinsics.areEqual(this.allStages.get(0), stageTaskListener)) {
            return 0;
        }
        return Intrinsics.areEqual(this.allStages.get(1), stageTaskListener) ? 1 : -1;
    }

    public final StageTaskListener getStageForIndex(@SplitScreenConstants.SplitIndex int i) {
        List<StageTaskListener> list = this.isActive ? this.activeStages : this.allStages;
        if (i == 0) {
            return list.get(0);
        }
        if (i == 1) {
            return list.get(1);
        }
        if (i == 2) {
            return list.get(2);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No stage for the given splitIndex");
        return null;
    }

    public final StageTaskListener getStageForLegacyPosition(@SplitScreenConstants.SplitPosition int i, boolean z) {
        if (this.activeStages.size() != 2 && !z) {
            return null;
        }
        List<StageTaskListener> list = z & this.activeStages.isEmpty() ? this.allStages : this.activeStages;
        if (i == 0) {
            return list.get(0);
        }
        if (i == 1) {
            return list.get(1);
        }
        Path$$ExternalSyntheticBUOutline0.m("No stage for invalid position");
        return null;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void onDoubleTappedDivider() {
        if (this.activeStages.isEmpty()) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "Stages not active, ignoring swap request", new Object[0]);
        } else {
            Collections.swap(this.activeStages, 0, 1);
            Collections.swap(this.allStages, 0, 1);
        }
    }

    public final void onEnteringSplit(@SplitScreenConstants.SnapPosition int i) {
        if (i == this.currentLayout) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "Entering Split requested same layout split is in: %d", new Object[]{Integer.valueOf(i)});
            return;
        }
        List<StageTaskListener> list = this.allStages;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!this.activeStages.contains((StageTaskListener) obj)) {
                arrayList.add(obj);
            }
        }
        if ((i == 0 || i == 1 || i == 2) && this.activeStages.size() < 2) {
            int size = 2 - this.activeStages.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.activeStages.add((StageTaskListener) arrayList.get(i2));
            }
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "Activated stages: %d ids=%s", new Object[]{Integer.valueOf(this.activeStages.size()), CollectionsKt___CollectionsKt.joinToString$default(this.activeStages, ",", null, null, new StageOrderOperator$$ExternalSyntheticLambda0(), 30)});
        this.isActive = true;
    }

    public final void onExitingSplit() {
        this.activeStages.clear();
        this.isActive = false;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public final void setVisible(boolean z) {
        this.isVisible = z;
    }
}
