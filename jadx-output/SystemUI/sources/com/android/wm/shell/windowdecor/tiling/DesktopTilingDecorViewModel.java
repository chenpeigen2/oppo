package com.android.wm.shell.windowdecor.tiling;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.SparseArray;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.core.util.SparseArrayKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopTilingDecorViewModel implements DisplayChangeController.OnDisplayChangingListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopTilingDecorViewModel";
    private final CoroutineScope bgScope;
    private final Context context;
    private final DesktopModeEventLogger desktopModeEventLogger;
    private final DesktopState desktopState;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private final FocusTransitionObserver focusTransitionObserver;
    private final InteractionJankMonitor interactionJankMonitor;
    private final MainCoroutineDispatcher mainDispatcher;
    private final ShellExecutor mainExecutor;
    private final CoroutineScope mainImmediateScope;
    private final ReturnToDragStartAnimator returnToDragStartAnimator;
    private final RootTaskDisplayAreaOrganizer rootTdaOrganizer;
    private final ShellController shellController;
    private final ShellInit shellInit;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final SyncTransactionQueue syncQueue;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private final ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler;
    private final Transitions transitions;
    private SparseArray<SparseArray<DesktopTilingWindowDecoration>> tilingHandlerByUserAndDeskId = new SparseArray<>();
    private int currentUserId = -1;

    public DesktopTilingDecorViewModel(Context context, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThreadImmediate CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SyncTransactionQueue syncTransactionQueue, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, ReturnToDragStartAnimator returnToDragStartAnimator, DesktopUserRepositories desktopUserRepositories, DesktopModeEventLogger desktopModeEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, FocusTransitionObserver focusTransitionObserver, ShellExecutor shellExecutor, DesktopState desktopState, ShellInit shellInit, ShellController shellController, InteractionJankMonitor interactionJankMonitor) {
        this.context = context;
        this.mainDispatcher = mainCoroutineDispatcher;
        this.mainImmediateScope = coroutineScope;
        this.bgScope = coroutineScope2;
        this.displayController = displayController;
        this.rootTdaOrganizer = rootTaskDisplayAreaOrganizer;
        this.syncQueue = syncTransactionQueue;
        this.transitions = transitions;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.toggleResizeDesktopTaskTransitionHandler = toggleResizeDesktopTaskTransitionHandler;
        this.returnToDragStartAnimator = returnToDragStartAnimator;
        this.desktopUserRepositories = desktopUserRepositories;
        this.desktopModeEventLogger = desktopModeEventLogger;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.focusTransitionObserver = focusTransitionObserver;
        this.mainExecutor = shellExecutor;
        this.desktopState = desktopState;
        this.shellInit = shellInit;
        this.shellController = shellController;
        this.interactionJankMonitor = interactionJankMonitor;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTilingDecorViewModel.this.displayController.addDisplayChangingController(DesktopTilingDecorViewModel.this);
            }
        }, this);
    }

    @VisibleForTesting
    public static /* synthetic */ void getTilingHandlerByUserAndDeskId$annotations() {
    }

    private final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void resetAllDesksWithDisplayId(int i) {
        Iterator itValueIterator = SparseArrayKt.valueIterator(this.tilingHandlerByUserAndDeskId);
        while (itValueIterator.hasNext()) {
            Iterator itValueIterator2 = SparseArrayKt.valueIterator((SparseArray) itValueIterator.next());
            while (itValueIterator2.hasNext()) {
                DesktopTilingWindowDecoration desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) itValueIterator2.next();
                if (i == desktopTilingWindowDecoration.getDisplayId()) {
                    DesktopTilingWindowDecoration.resetTilingSession$default(desktopTilingWindowDecoration, false, 1, null);
                }
            }
        }
    }

    public static /* synthetic */ boolean snapToHalfScreen$default(DesktopTilingDecorViewModel desktopTilingDecorViewModel, ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorationWrapper windowDecorationWrapper, DesktopTasksController.SnapPosition snapPosition, Rect rect, Rect rect2, int i, Object obj) {
        if ((i & 16) != 0) {
            rect2 = null;
        }
        return desktopTilingDecorViewModel.snapToHalfScreen(runningTaskInfo, windowDecorationWrapper, snapPosition, rect, rect2);
    }

    public final Integer getCurrentActiveDeskForDisplay(int i) {
        return this.desktopUserRepositories.getCurrent().getActiveDeskId(i);
    }

    public final int getCurrentUserId() {
        return this.currentUserId;
    }

    public final Rect getDividerBounds(int i) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        Rect dividerBounds;
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        return (sparseArray == null || (desktopTilingWindowDecoration = sparseArray.get(i)) == null || (dividerBounds = desktopTilingWindowDecoration.getDividerBounds()) == null) ? new Rect() : dividerBounds;
    }

    public final Rect getLeftSnapBoundsIfTiled(int i) {
        Rect leftSnapBoundsIfTiled;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        Context displayContext = this.displayController.getDisplayContext(i);
        if (displayContext == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        if (displayLayout != null) {
            displayLayout.getStableBounds(rect);
        }
        int i2 = rect.left;
        Rect rect2 = new Rect(i2, rect.top, ((rect.width() / 2) + i2) - (displayContext.getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width) / 2), rect.bottom);
        Integer currentActiveDeskForDisplay = getCurrentActiveDeskForDisplay(i);
        if (currentActiveDeskForDisplay != null) {
            int iIntValue = currentActiveDeskForDisplay.intValue();
            SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
            DesktopTilingWindowDecoration desktopTilingWindowDecoration = sparseArray != null ? sparseArray.get(iIntValue) : null;
            if (desktopTilingWindowDecoration != null && (leftSnapBoundsIfTiled = desktopTilingWindowDecoration.getLeftSnapBoundsIfTiled()) != null) {
                return leftSnapBoundsIfTiled;
            }
        }
        return rect2;
    }

    public final Rect getRightSnapBoundsIfTiled(int i) {
        Rect rightSnapBoundsIfTiled;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        Context displayContext = this.displayController.getDisplayContext(i);
        if (displayContext == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        if (displayLayout != null) {
            displayLayout.getStableBounds(rect);
        }
        Rect rect2 = new Rect((displayContext.getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width) / 2) + (rect.width() / 2) + rect.left, rect.top, rect.right, rect.bottom);
        Integer currentActiveDeskForDisplay = getCurrentActiveDeskForDisplay(i);
        if (currentActiveDeskForDisplay != null) {
            int iIntValue = currentActiveDeskForDisplay.intValue();
            SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
            DesktopTilingWindowDecoration desktopTilingWindowDecoration = sparseArray != null ? sparseArray.get(iIntValue) : null;
            if (desktopTilingWindowDecoration != null && (rightSnapBoundsIfTiled = desktopTilingWindowDecoration.getRightSnapBoundsIfTiled()) != null) {
                return rightSnapBoundsIfTiled;
            }
        }
        return rect2;
    }

    public final SparseArray<SparseArray<DesktopTilingWindowDecoration>> getTilingHandlerByUserAndDeskId() {
        return this.tilingHandlerByUserAndDeskId;
    }

    public final boolean moveTaskToFrontIfTiled(ActivityManager.RunningTaskInfo runningTaskInfo) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        Integer currentActiveDeskForDisplay = getCurrentActiveDeskForDisplay(runningTaskInfo.displayId);
        if (currentActiveDeskForDisplay != null) {
            int iIntValue = currentActiveDeskForDisplay.intValue();
            SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
            if (sparseArray != null && (desktopTilingWindowDecoration = sparseArray.get(iIntValue)) != null) {
                return desktopTilingWindowDecoration.moveTiledPairToFront(runningTaskInfo.taskId, true);
            }
        }
        return false;
    }

    public final void onDeskDeactivated(int i) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null || (desktopTilingWindowDecoration = sparseArray.get(i)) == null) {
            return;
        }
        desktopTilingWindowDecoration.hideDividerBar();
    }

    public final void onDeskRemoved(int i) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray != null && (desktopTilingWindowDecoration = sparseArray.get(i)) != null) {
            DesktopTilingWindowDecoration.resetTilingSession$default(desktopTilingWindowDecoration, false, 1, null);
        }
        SparseArray<DesktopTilingWindowDecoration> sparseArray2 = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray2 != null) {
            sparseArray2.remove(i);
        }
    }

    public final void onDeskSwitchAnimationEnded(int i, int i2) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null || (desktopTilingWindowDecoration = sparseArray.get(i2)) == null) {
            return;
        }
        desktopTilingWindowDecoration.showDividerBar(false);
    }

    public final void onDeskSwitchAnimationStarting(int i, int i2, int i3) {
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null) {
            return;
        }
        DesktopTilingWindowDecoration desktopTilingWindowDecoration = sparseArray.get(i2);
        if (desktopTilingWindowDecoration != null) {
            desktopTilingWindowDecoration.hideDividerBar();
        }
        DesktopTilingWindowDecoration desktopTilingWindowDecoration2 = sparseArray.get(i3);
        if (desktopTilingWindowDecoration2 != null) {
            desktopTilingWindowDecoration2.hideDividerBar();
        }
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i2 % 2 == i3 % 2) {
            return;
        }
        resetAllDesksWithDisplayId(i);
    }

    public final void onDisplayDisconnected(int i) {
        Iterator itValueIterator = SparseArrayKt.valueIterator(this.tilingHandlerByUserAndDeskId);
        while (itValueIterator.hasNext()) {
            SparseArray sparseArray = (SparseArray) itValueIterator.next();
            ArrayList arrayList = new ArrayList();
            IntIterator intIteratorKeyIterator = SparseArrayKt.keyIterator(sparseArray);
            while (intIteratorKeyIterator.hasNext()) {
                int iNextInt = intIteratorKeyIterator.nextInt();
                DesktopTilingWindowDecoration desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) sparseArray.get(iNextInt);
                if (i == desktopTilingWindowDecoration.getDisplayId()) {
                    desktopTilingWindowDecoration.resetTilingSession(true);
                    arrayList.add(Integer.valueOf(iNextInt));
                }
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                sparseArray.remove(((Number) obj).intValue());
            }
        }
    }

    public final void onDisplayLayoutChange(int i, Configuration configuration, Rect rect, double d) {
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null || configuration == null) {
            return;
        }
        Iterator itValueIterator = SparseArrayKt.valueIterator(sparseArray);
        while (itValueIterator.hasNext()) {
            DesktopTilingWindowDecoration desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) itValueIterator.next();
            if (desktopTilingWindowDecoration.getDisplayId() == i) {
                desktopTilingWindowDecoration.onDensityChanged(configuration, rect, d);
            }
        }
    }

    public final void onExplodedViewReorder(int i, int i2) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null || (desktopTilingWindowDecoration = sparseArray.get(i)) == null) {
            return;
        }
        desktopTilingWindowDecoration.onExplodedViewReorder(i2);
    }

    public final void onOverviewAnimationEndedToSameDesk() {
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null) {
            return;
        }
        Iterator itValueIterator = SparseArrayKt.valueIterator(sparseArray);
        while (itValueIterator.hasNext()) {
            ((DesktopTilingWindowDecoration) itValueIterator.next()).onRecentsAnimationEndedToSameDesk();
        }
    }

    public final void onTaskLaunchStarted() {
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null) {
            return;
        }
        Iterator itValueIterator = SparseArrayKt.valueIterator(sparseArray);
        while (itValueIterator.hasNext()) {
            ((DesktopTilingWindowDecoration) itValueIterator.next()).onTaskLaunchStarted();
        }
    }

    public final void onUserChange(int i) {
        int i2 = this.currentUserId;
        if (i == i2) {
            return;
        }
        try {
            SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(i2);
            if (sparseArray == null) {
                return;
            }
            Iterator itValueIterator = SparseArrayKt.valueIterator(sparseArray);
            while (itValueIterator.hasNext()) {
                ((DesktopTilingWindowDecoration) itValueIterator.next()).hideDividerBar();
            }
        } finally {
            this.currentUserId = i;
        }
    }

    public final void removeTaskIfTiled(int i, int i2) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        Integer currentActiveDeskForDisplay = getCurrentActiveDeskForDisplay(i);
        if (currentActiveDeskForDisplay != null) {
            int iIntValue = currentActiveDeskForDisplay.intValue();
            SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
            if (sparseArray == null || (desktopTilingWindowDecoration = sparseArray.get(iIntValue)) == null) {
                return;
            }
            DesktopTilingWindowDecoration.removeTaskIfTiled$default(desktopTilingWindowDecoration, i2, false, false, 6, null);
        }
    }

    public final void setCurrentUserId(int i) {
        this.currentUserId = i;
    }

    public final void setTilingHandlerByUserAndDeskId(SparseArray<SparseArray<DesktopTilingWindowDecoration>> sparseArray) {
        this.tilingHandlerByUserAndDeskId = sparseArray;
    }

    public final boolean snapToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorationWrapper windowDecorationWrapper, DesktopTasksController.SnapPosition snapPosition, Rect rect, Rect rect2) {
        Integer currentActiveDeskForDisplay = getCurrentActiveDeskForDisplay(runningTaskInfo.displayId);
        if (currentActiveDeskForDisplay == null) {
            return false;
        }
        int iIntValue = currentActiveDeskForDisplay.intValue();
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.tilingHandlerByUserAndDeskId.set(this.currentUserId, sparseArray);
        }
        DesktopTilingWindowDecoration desktopTilingWindowDecoration = sparseArray.get(iIntValue);
        if (desktopTilingWindowDecoration == null) {
            SparseArray<DesktopTilingWindowDecoration> sparseArray2 = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
            DesktopTilingWindowDecoration desktopTilingWindowDecoration2 = new DesktopTilingWindowDecoration(this.context, this.mainDispatcher, this.mainImmediateScope, this.bgScope, this.syncQueue, this.displayController, this.taskResourceLoader, runningTaskInfo.displayId, iIntValue, this.rootTdaOrganizer, this.transitions, this.shellTaskOrganizer, this.toggleResizeDesktopTaskTransitionHandler, this.returnToDragStartAnimator, this.desktopUserRepositories, this.desktopModeEventLogger, this.focusTransitionObserver, this.mainExecutor, this.desktopState, this.shellController, this.interactionJankMonitor, null, 2097152, null);
            sparseArray2.set(iIntValue, desktopTilingWindowDecoration2);
            desktopTilingWindowDecoration = desktopTilingWindowDecoration2;
        }
        DesktopTilingWindowDecoration desktopTilingWindowDecoration3 = desktopTilingWindowDecoration;
        this.transitions.registerObserver(desktopTilingWindowDecoration3);
        return desktopTilingWindowDecoration3.onAppTiled(runningTaskInfo, windowDecorationWrapper, snapPosition, rect, rect2);
    }

    public final boolean tilingDeskActive(int i) {
        SparseArray<DesktopTilingWindowDecoration> sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray != null) {
            return sparseArray.contains(i);
        }
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
