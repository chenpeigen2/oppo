package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.PendingIntent;
import android.content.ClipDescription;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.HardwareRenderer;
import android.util.Slog;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.draganddrop.GlobalDragListener;
import com.android.wm.shell.draganddrop.IDragAndDrop;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ExternalMainThread;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DragAndDropController implements RemoteCallable<DragAndDropController>, GlobalDragListener.GlobalDragListenerCallback, DisplayController.OnDisplaysChangedListener, ShellTaskOrganizer.TaskVanishedListener, View.OnDragListener, ComponentCallbacks2 {
    private static final String TAG = "DragAndDropController";
    private final BubbleFeatureConfig mBubbleFeatureConfig;
    private final Context mContext;
    private final DesktopState mDesktopState;
    private final DisplayController mDisplayController;
    private Lazy mDragToBubbleController;
    private final GlobalDragListener mGlobalDragListener;
    private final IconProvider mIconProvider;
    private final DragAndDropEventLogger mLogger;
    private ShellExecutor mMainExecutor;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final ShellTaskOrganizer mShellTaskOrganizer;
    private SplitScreenController mSplitScreen;
    private final Transitions mTransitions;
    private ArrayList<DragAndDropListener> mListeners = new ArrayList<>();
    private final SparseArray<PerDisplay> mDisplayDropTargets = new SparseArray<>();
    private int mActiveDragDisplay = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DragAndDropListener {
        default void onConfigurationChanged() {
        }

        default void onDragEnded() {
        }

        default void onDragStarted() {
        }

        default boolean onUnhandledDrag(PendingIntent pendingIntent, int i, DragEvent dragEvent, Consumer<Boolean> consumer) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class IDragAndDropImpl extends IDragAndDrop.Stub implements ExternalInterfaceBinder {
        private DragAndDropController mController;

        public IDragAndDropImpl(DragAndDropController dragAndDropController) {
            this.mController = dragAndDropController;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$isReadyToHandleDrag$0(boolean[] zArr, DragAndDropController dragAndDropController) {
            zArr[0] = dragAndDropController.isReadyToHandleDrag();
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
        }

        @Override // com.android.wm.shell.draganddrop.IDragAndDrop
        public boolean isReadyToHandleDrag() {
            boolean[] zArr = new boolean[1];
            DragAndDropController dragAndDropController = this.mController;
            DragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0 dragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0 = new DragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0();
            dragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0.f$0 = zArr;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(dragAndDropController, "isReadyToHandleDrag", dragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0, true);
            return zArr[0];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PerDisplay implements HardwareRenderer.FrameDrawingCallback {
        int activeDragCount;
        final Context context;
        final int displayId;
        final DragLayoutProvider dragLayout;
        DragSession dragSession;
        boolean hasDrawn;
        boolean isHandlingDrag;
        final FrameLayout rootView;
        final WindowManager wm;

        public PerDisplay(int i, Context context, WindowManager windowManager, FrameLayout frameLayout, DragLayoutProvider dragLayoutProvider) {
            this.displayId = i;
            this.context = context;
            this.wm = windowManager;
            this.rootView = frameLayout;
            this.dragLayout = dragLayoutProvider;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWindowVisibility(int i) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 2483469667165484778L, 5L, Long.valueOf(this.displayId), Long.valueOf(i));
            }
            this.rootView.setVisibility(i);
            if (i != 0) {
                this.hasDrawn = false;
                return;
            }
            this.rootView.requestApplyInsets();
            if (this.hasDrawn || this.rootView.getViewRootImpl() == null) {
                return;
            }
            this.rootView.getViewRootImpl().registerRtFrameCallback(this);
        }

        public void dump(PrintWriter printWriter, String str) {
            String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
            OplusLockIconView$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(Bundler$$ExternalSyntheticOutline0.m16m(strM, "displayId="), this.displayId, printWriter, strM, "hasDrawn="), this.hasDrawn, printWriter, strM, "isHandlingDrag="), this.isHandlingDrag, printWriter, strM, "activeDragCount="), this.activeDragCount, printWriter);
            this.dragLayout.dump(printWriter, strM);
        }

        public void onFrameDraw(long j) {
            this.hasDrawn = true;
        }
    }

    public DragAndDropController(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, UiEventLogger uiEventLogger, IconProvider iconProvider, GlobalDragListener globalDragListener, Transitions transitions, Lazy lazy, ShellExecutor shellExecutor, DesktopState desktopState, BubbleFeatureConfig bubbleFeatureConfig) {
        this.mContext = context;
        this.mShellController = shellController;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mDisplayController = displayController;
        this.mLogger = new DragAndDropEventLogger(uiEventLogger);
        this.mIconProvider = iconProvider;
        this.mGlobalDragListener = globalDragListener;
        this.mTransitions = transitions;
        this.mDragToBubbleController = lazy;
        this.mMainExecutor = shellExecutor;
        this.mDesktopState = desktopState;
        this.mBubbleFeatureConfig = bubbleFeatureConfig;
        DragAndDropController$$ExternalSyntheticLambda2 dragAndDropController$$ExternalSyntheticLambda2 = new DragAndDropController$$ExternalSyntheticLambda2(1);
        dragAndDropController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(dragAndDropController$$ExternalSyntheticLambda2, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IDragAndDropImpl(this);
    }

    private boolean handleDrop(DragEvent dragEvent, PerDisplay perDisplay) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        SurfaceControl dragSurface = dragEvent.getDragSurface();
        perDisplay.activeDragCount--;
        int i = perDisplay.dragSession.hideDragSourceTaskId;
        WindowContainerToken windowContainerToken = (i == -1 || (runningTaskInfo = this.mShellTaskOrganizer.getRunningTaskInfo(i)) == null) ? null : runningTaskInfo.token;
        DragLayoutProvider dragLayoutProvider = perDisplay.dragLayout;
        DragAndDropController$$ExternalSyntheticLambda0 dragAndDropController$$ExternalSyntheticLambda0 = new DragAndDropController$$ExternalSyntheticLambda0(0);
        dragAndDropController$$ExternalSyntheticLambda0.f$0 = this;
        dragAndDropController$$ExternalSyntheticLambda0.f$1 = perDisplay;
        VarHandle.storeStoreFence();
        return dragLayoutProvider.drop(dragEvent, dragSurface, windowContainerToken, dragAndDropController$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isReadyToHandleDrag() {
        for (int i = 0; i < this.mDisplayDropTargets.size(); i++) {
            if (this.mDisplayDropTargets.valueAt(i).hasDrawn) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleDrop$5(PerDisplay perDisplay) {
        if (perDisplay.activeDragCount == 0) {
            setDropTargetWindowVisibility(perDisplay, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConfigurationChanged$6(Configuration configuration) {
        int i = 0;
        for (int i2 = 0; i2 < this.mDisplayDropTargets.size(); i2++) {
            this.mDisplayDropTargets.get(i2).dragLayout.onConfigChanged(configuration);
        }
        ArrayList<DragAndDropListener> arrayList = this.mListeners;
        int size = arrayList.size();
        while (i < size) {
            DragAndDropListener dragAndDropListener = arrayList.get(i);
            i++;
            dragAndDropListener.onConfigurationChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onDrag$1(DragAndDropListener dragAndDropListener) {
        dragAndDropListener.onDragStarted();
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDrag$2(PerDisplay perDisplay) {
        if (perDisplay.activeDragCount == 0) {
            setDropTargetWindowVisibility(perDisplay, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onDrag$3(DragAndDropListener dragAndDropListener) {
        dragAndDropListener.onDragEnded();
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$0() {
        this.mDisplayController.addDisplayWindowListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onUnhandledDrop$4(PendingIntent pendingIntent, int i, DragEvent dragEvent, Consumer consumer, DragAndDropListener dragAndDropListener) {
        return Boolean.valueOf(dragAndDropListener.onUnhandledDrag(pendingIntent, i, dragEvent, consumer));
    }

    private boolean notifyListeners(Function<DragAndDropListener, Boolean> function) {
        for (int i = 0; i < this.mListeners.size(); i++) {
            if (function.apply(this.mListeners.get(i)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private void setDropTargetWindowVisibility(PerDisplay perDisplay, int i) {
        perDisplay.setWindowVisibility(i);
    }

    public void addDisplayDropTarget(int i, Context context, WindowManager windowManager, FrameLayout frameLayout, DragLayoutProvider dragLayoutProvider) {
        this.mDisplayDropTargets.put(i, new PerDisplay(i, context, windowManager, frameLayout, dragLayoutProvider));
    }

    public void addListener(DragAndDropListener dragAndDropListener) {
        this.mListeners.add(dragAndDropListener);
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "listeners=" + this.mListeners.size());
        printWriter.println(strM.concat("Per display:"));
        for (int i = 0; i < this.mDisplayDropTargets.size(); i++) {
            this.mDisplayDropTargets.valueAt(i).dump(printWriter, strM);
        }
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    @Override // android.content.ComponentCallbacks
    @ExternalMainThread
    public void onConfigurationChanged(Configuration configuration) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        DragAndDropController$$ExternalSyntheticLambda0 dragAndDropController$$ExternalSyntheticLambda0 = new DragAndDropController$$ExternalSyntheticLambda0(2);
        dragAndDropController$$ExternalSyntheticLambda0.f$0 = this;
        dragAndDropController$$ExternalSyntheticLambda0.f$1 = configuration;
        VarHandle.storeStoreFence();
        shellExecutor.execute(dragAndDropController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.draganddrop.GlobalDragListener.GlobalDragListenerCallback
    public void onCrossWindowDrop(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo.isVisible) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reorder(runningTaskInfo.token, true, true);
        this.mTransitions.startTransition(3, windowContainerTransaction, null);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        int i2;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 2150044987932031977L, 1L, Long.valueOf(i));
        }
        if (i != 0) {
            return;
        }
        DragToBubbleController dragToBubbleController = null;
        Context contextCreateWindowContext = this.mDisplayController.getDisplayContext(i).createWindowContext(2038, null);
        WindowManager windowManager = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 16777224, -3);
        layoutParams.privateFlags |= -2147483568;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle("ShellDropTarget");
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.global_drop_target, (ViewGroup) null);
        frameLayout.setOnDragListener(this);
        frameLayout.setVisibility(4);
        if (contextCreateWindowContext.getDisplayId() == i && this.mBubbleFeatureConfig.areAppBubblesSupported()) {
            dragToBubbleController = (DragToBubbleController) this.mDragToBubbleController.get();
            frameLayout.addView(dragToBubbleController.getDropTargetContainer());
        }
        DragLayoutProvider dragLayout = new DragLayout(contextCreateWindowContext, this.mSplitScreen, dragToBubbleController, this.mIconProvider);
        dragLayout.addDraggingView(frameLayout);
        try {
            windowManager.addView(frameLayout, layoutParams);
            i2 = i;
            try {
                addDisplayDropTarget(i2, contextCreateWindowContext, windowManager, frameLayout, dragLayout);
                contextCreateWindowContext.registerComponentCallbacks(this);
            } catch (WindowManager.InvalidDisplayException unused) {
                Slog.w(TAG, "Unable to add view for display id: " + i2);
            }
        } catch (WindowManager.InvalidDisplayException unused2) {
            i2 = i;
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -1937012838822497354L, 1L, Long.valueOf(i));
        }
        PerDisplay perDisplay = this.mDisplayDropTargets.get(i);
        if (perDisplay == null) {
            return;
        }
        onConfigurationChanged(configuration);
        perDisplay.rootView.requestApplyInsets();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 5861505718780965768L, 1L, Long.valueOf(i));
        }
        PerDisplay perDisplay = this.mDisplayDropTargets.get(i);
        if (perDisplay == null) {
            return;
        }
        perDisplay.context.unregisterComponentCallbacks(this);
        perDisplay.wm.removeViewImmediate(perDisplay.rootView);
        this.mDisplayDropTargets.remove(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        DragSession dragSession;
        final int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 6161155429892961383L, 680L, String.valueOf(DragEvent.actionToString(dragEvent.getAction())), Double.valueOf(dragEvent.getX()), Double.valueOf(dragEvent.getY()), Double.valueOf(dragEvent.getOffsetX()), Double.valueOf(dragEvent.getOffsetY()));
        }
        int displayId = view.getDisplay().getDisplayId();
        PerDisplay perDisplay = this.mDisplayDropTargets.get(displayId);
        ClipDescription clipDescription = dragEvent.getClipDescription();
        if (perDisplay == null || perDisplay.dragLayout.isInPocketStudioMode(dragEvent)) {
            return false;
        }
        final int i2 = 1;
        if (dragEvent.getAction() != 1) {
            dragSession = null;
        } else {
            if (dragEvent.getClipData() == null) {
                Slog.e(TAG, "received null clip data");
                return false;
            }
            this.mActiveDragDisplay = displayId;
            dragSession = new DragSession(ActivityTaskManager.getInstance(), this.mDisplayController.getDisplayLayout(displayId), dragEvent.getClipData(), dragEvent.getDragFlags());
            dragSession.updateRunningTask();
            ActivityManager.RunningTaskInfo runningTaskInfo = dragSession.runningTaskInfo;
            boolean z = DragUtils.canHandleDrag(dragEvent) && !(runningTaskInfo != null && runningTaskInfo.isFreeform() && this.mDesktopState.canEnterDesktopMode());
            perDisplay.isHandlingDrag = z;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 7890563632905928192L, 7L, Boolean.valueOf(z), Long.valueOf(dragEvent.getClipData() != null ? dragEvent.getClipData().getItemCount() : -1L), String.valueOf(DragUtils.getMimeTypesConcatenated(clipDescription)), String.valueOf(DragUtils.dragFlagsToString(dragEvent.getDragFlags())));
            }
        }
        if (!perDisplay.isHandlingDrag) {
            return false;
        }
        switch (dragEvent.getAction()) {
            case 1:
                if (perDisplay.activeDragCount != 0) {
                    Slog.w(TAG, "Unexpected drag start during an active drag");
                    return false;
                }
                dragSession.initialize(true);
                perDisplay.dragSession = dragSession;
                perDisplay.activeDragCount++;
                perDisplay.dragLayout.prepare(dragSession, this.mLogger.logStart(dragSession));
                int i3 = perDisplay.dragSession.hideDragSourceTaskId;
                if (i3 != -1) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -2922974451172233144L, 1L, Long.valueOf(i3));
                    }
                    this.mShellTaskOrganizer.setTaskSurfaceVisibility(perDisplay.dragSession.hideDragSourceTaskId, false);
                }
                setDropTargetWindowVisibility(perDisplay, 0);
                notifyListeners(new Function() { // from class: com.android.wm.shell.draganddrop.DragAndDropController$$ExternalSyntheticLambda5
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        DragAndDropController.DragAndDropListener dragAndDropListener = (DragAndDropController.DragAndDropListener) obj;
                        switch (i) {
                            case 0:
                                return DragAndDropController.lambda$onDrag$1(dragAndDropListener);
                            default:
                                return DragAndDropController.lambda$onDrag$3(dragAndDropListener);
                        }
                    }
                });
                return true;
            case 2:
                perDisplay.dragLayout.update(dragEvent);
                return true;
            case 3:
                perDisplay.dragLayout.update(dragEvent);
                return handleDrop(dragEvent, perDisplay);
            case 4:
                if (perDisplay.dragLayout.hasDropped()) {
                    this.mLogger.logDrop();
                } else {
                    int i4 = perDisplay.dragSession.hideDragSourceTaskId;
                    if (i4 != -1) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -1075144303163786144L, 1L, Long.valueOf(i4));
                        }
                        this.mShellTaskOrganizer.setTaskSurfaceVisibility(perDisplay.dragSession.hideDragSourceTaskId, true);
                    }
                    perDisplay.activeDragCount--;
                    DragLayoutProvider dragLayoutProvider = perDisplay.dragLayout;
                    DragAndDropController$$ExternalSyntheticLambda0 dragAndDropController$$ExternalSyntheticLambda0 = new DragAndDropController$$ExternalSyntheticLambda0(i2);
                    dragAndDropController$$ExternalSyntheticLambda0.f$0 = this;
                    dragAndDropController$$ExternalSyntheticLambda0.f$1 = perDisplay;
                    VarHandle.storeStoreFence();
                    dragLayoutProvider.hide(dragEvent, dragAndDropController$$ExternalSyntheticLambda0);
                }
                this.mLogger.logEnd();
                this.mActiveDragDisplay = -1;
                notifyListeners(new Function() { // from class: com.android.wm.shell.draganddrop.DragAndDropController$$ExternalSyntheticLambda5
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        DragAndDropController.DragAndDropListener dragAndDropListener = (DragAndDropController.DragAndDropListener) obj;
                        switch (i2) {
                            case 0:
                                return DragAndDropController.lambda$onDrag$1(dragAndDropListener);
                            default:
                                return DragAndDropController.lambda$onDrag$3(dragAndDropListener);
                        }
                    }
                });
                return true;
            case 5:
                perDisplay.dragLayout.show();
                return true;
            case 6:
                perDisplay.dragLayout.hide(dragEvent, null);
                return true;
            default:
                return true;
        }
    }

    public void onInit() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        DragAndDropController$$ExternalSyntheticLambda2 dragAndDropController$$ExternalSyntheticLambda2 = new DragAndDropController$$ExternalSyntheticLambda2(0);
        dragAndDropController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(dragAndDropController$$ExternalSyntheticLambda2, 0L);
        ShellController shellController = this.mShellController;
        DragAndDropController$$ExternalSyntheticLambda3 dragAndDropController$$ExternalSyntheticLambda3 = new DragAndDropController$$ExternalSyntheticLambda3();
        dragAndDropController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IDragAndDrop.DESCRIPTOR, dragAndDropController$$ExternalSyntheticLambda3, this);
        this.mShellTaskOrganizer.addTaskVanishedListener(this);
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        DragAndDropController$$ExternalSyntheticLambda4 dragAndDropController$$ExternalSyntheticLambda4 = new DragAndDropController$$ExternalSyntheticLambda4();
        dragAndDropController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(dragAndDropController$$ExternalSyntheticLambda4, this);
        this.mGlobalDragListener.setListener(this);
        if (this.mBubbleFeatureConfig.areAppBubblesSupported()) {
            addListener((DragAndDropListener) this.mDragToBubbleController.get());
        }
    }

    @Override // android.content.ComponentCallbacks
    @ExternalMainThread
    public void onLowMemory() {
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        PerDisplay perDisplayValueAt;
        if (runningTaskInfo.baseIntent == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.mDisplayDropTargets.size()) {
                perDisplayValueAt = null;
                break;
            }
            perDisplayValueAt = this.mDisplayDropTargets.valueAt(i);
            if (perDisplayValueAt.isHandlingDrag) {
                break;
            } else {
                i++;
            }
        }
        if (perDisplayValueAt == null || perDisplayValueAt.activeDragCount <= 0 || !perDisplayValueAt.isHandlingDrag) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -3119176285175531349L, 1L, Long.valueOf(runningTaskInfo.taskId), String.valueOf(runningTaskInfo.baseIntent.getComponent()));
        }
        perDisplayValueAt.dragSession.updateRunningTask();
        perDisplayValueAt.dragLayout.updateSession(perDisplayValueAt.dragSession);
    }

    @Override // android.content.ComponentCallbacks2
    @ExternalMainThread
    public void onTrimMemory(int i) {
    }

    @Override // com.android.wm.shell.draganddrop.GlobalDragListener.GlobalDragListenerCallback
    public void onUnhandledDrop(DragEvent dragEvent, Consumer<Boolean> consumer) {
        PendingIntent launchIntent = DragUtils.getLaunchIntent(dragEvent);
        if (launchIntent == null) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        int identifier = launchIntent.getCreatorUserHandle().getIdentifier();
        DragAndDropController$$ExternalSyntheticLambda1 dragAndDropController$$ExternalSyntheticLambda1 = new DragAndDropController$$ExternalSyntheticLambda1();
        dragAndDropController$$ExternalSyntheticLambda1.f$0 = launchIntent;
        dragAndDropController$$ExternalSyntheticLambda1.f$1 = identifier;
        dragAndDropController$$ExternalSyntheticLambda1.f$2 = dragEvent;
        dragAndDropController$$ExternalSyntheticLambda1.f$3 = consumer;
        VarHandle.storeStoreFence();
        if (notifyListeners(dragAndDropController$$ExternalSyntheticLambda1)) {
            return;
        }
        consumer.accept(Boolean.FALSE);
    }

    public void removeListener(DragAndDropListener dragAndDropListener) {
        this.mListeners.remove(dragAndDropListener);
    }

    public void setSplitScreenController(SplitScreenController splitScreenController) {
        this.mSplitScreen = splitScreenController;
    }
}
