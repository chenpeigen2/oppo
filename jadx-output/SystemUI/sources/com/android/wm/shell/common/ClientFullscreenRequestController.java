package com.android.wm.shell.common;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.FullscreenRequestHandler;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IRemoteCallback;
import android.os.RemoteException;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClientFullscreenRequestController implements Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ClientFullscreenRequestController";
    private final List<FullscreenRequestHandler> handlers;
    private final Function1 invalidationMonitorSupplier;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Map<Integer, ExitFullscreenInvalidationMonitor> taskToInvalidationMonitor;
    private final Map<Integer, FullscreenRequestHandler.EnterResult.Approved.RestorableState> taskToRestorableState;
    private final Transitions transitions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class ExitFullscreenInvalidationMonitor implements Transitions.TransitionObserver, ShellTaskOrganizer.TaskVanishedListener {
        private final ShellTaskOrganizer shellTaskOrganizer;
        private final int taskId;
        private final Transitions transitions;

        public ExitFullscreenInvalidationMonitor(int i, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer) {
            this.taskId = i;
            this.transitions = transitions;
            this.shellTaskOrganizer = shellTaskOrganizer;
        }

        private final List<TransitionInfo.Change> findTaskChanges(TransitionInfo transitionInfo, int i) {
            List changes = transitionInfo.getChanges();
            ArrayList arrayList = new ArrayList();
            for (Object obj : changes) {
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) obj).getTaskInfo();
                if (taskInfo != null && taskInfo.taskId == i) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        private final void invalidate(WindowContainerToken windowContainerToken, String str) {
            logV("Invalidating exit for taskId=%d reason=%s", Integer.valueOf(this.taskId), str);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.setFullscreenRequestAllowMode(windowContainerToken, 0);
            this.shellTaskOrganizer.applyTransaction(windowContainerTransaction);
        }

        private final void logV(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, ClientFullscreenRequestController.TAG, objArr);
            ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        public void close(String str) {
            logV("Closing monitor for taskId=%d, reason=%s", Integer.valueOf(this.taskId), str);
            this.transitions.unregisterObserver(this);
            this.shellTaskOrganizer.removeTaskVanishedListener(this);
        }

        @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
        public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
            if (runningTaskInfo == null || runningTaskInfo.taskId != this.taskId) {
                return;
            }
            close("task vanished");
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            for (TransitionInfo.Change change : findTaskChanges(transitionInfo, this.taskId)) {
                if (change.getMode() == 2) {
                    close("transit close");
                    return;
                }
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && taskInfo.getWindowingMode() != 1) {
                    invalidate(taskInfo.token, "mode change");
                    close("mode change");
                    return;
                }
            }
        }

        public void start() {
            logV("Starting monitor for taskId=%d", Integer.valueOf(this.taskId));
            this.transitions.registerObserver(this);
            this.shellTaskOrganizer.addTaskVanishedListener(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class FallbackFullscreenRequestHandler implements FullscreenRequestHandler {
        private final String name = "FallbackFullscreenRequestHandler";

        @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
        public String getName() {
            return this.name;
        }

        @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
        public FullscreenRequestHandler.EnterResult handleEnterFullscreen(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo) {
            return runningTaskInfo.getWindowingMode() == 1 ? new FullscreenRequestHandler.EnterResult.Failed(3, this) : new FullscreenRequestHandler.EnterResult.Failed(4, this);
        }

        @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
        public FullscreenRequestHandler.ExitResult handleExitFullscreen(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, FullscreenRequestHandler.EnterResult.Approved.RestorableState restorableState) {
            return runningTaskInfo.getWindowingMode() != 1 ? new FullscreenRequestHandler.ExitResult.Failed(1, this) : new FullscreenRequestHandler.ExitResult.Failed(4, this);
        }
    }

    public ClientFullscreenRequestController(ShellInit shellInit, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, Function1 function1) {
        this.transitions = transitions;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.invalidationMonitorSupplier = function1;
        this.handlers = CollectionsKt__CollectionsKt.mutableListOf(new FallbackFullscreenRequestHandler());
        this.taskToRestorableState = new LinkedHashMap();
        this.taskToInvalidationMonitor = new LinkedHashMap();
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.common.ClientFullscreenRequestController.2
            @Override // java.lang.Runnable
            public final void run() {
                ClientFullscreenRequestController.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitFullscreenInvalidationMonitor _init_$lambda$0(Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, int i) {
        return new ExitFullscreenInvalidationMonitor(i, transitions, shellTaskOrganizer);
    }

    private final WindowContainerTransaction handle(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, int i, IRemoteCallback iRemoteCallback) {
        FullscreenRequestHandler.ExitResult exitResult;
        FullscreenRequestHandler.ExitResult exitResult2;
        FullscreenRequestHandler.EnterResult enterResultHandleEnterFullscreen;
        logV("handle mode=%s task=%d hasCallback=%b transition=%s", Activity.fullscreenModeRequestToString(i), Integer.valueOf(runningTaskInfo.taskId), Boolean.valueOf(iRemoteCallback != null), iBinder);
        if (i == 0) {
            FullscreenRequestHandler.EnterResult.Approved.RestorableState restorableStateRemoveRestorableState = removeRestorableState(runningTaskInfo.taskId);
            Iterator<T> it = this.handlers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    exitResult = null;
                    break;
                }
                FullscreenRequestHandler.ExitResult exitResultHandleExitFullscreen = ((FullscreenRequestHandler) it.next()).handleExitFullscreen(iBinder, runningTaskInfo, restorableStateRemoveRestorableState);
                if (exitResultHandleExitFullscreen != null) {
                    exitResult = exitResultHandleExitFullscreen;
                    break;
                }
            }
            if (exitResult == null) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("No element of the collection was transformed to a non-null value.");
                return null;
            }
            handleExitResult(runningTaskInfo, exitResult);
            exitResult2 = exitResult;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "Unexpected fullscreen request mode: "));
                return null;
            }
            Iterator<T> it2 = this.handlers.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    enterResultHandleEnterFullscreen = null;
                    break;
                }
                enterResultHandleEnterFullscreen = ((FullscreenRequestHandler) it2.next()).handleEnterFullscreen(iBinder, runningTaskInfo);
                if (enterResultHandleEnterFullscreen != null) {
                    break;
                }
            }
            if (enterResultHandleEnterFullscreen == null) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("No element of the collection was transformed to a non-null value.");
                return null;
            }
            handleEnterResult(runningTaskInfo, enterResultHandleEnterFullscreen);
            exitResult2 = enterResultHandleEnterFullscreen;
        }
        logV("handle result=%s", exitResult2);
        reportResult(iRemoteCallback, exitResult2);
        return exitResult2.getWct();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleEnterResult(ActivityManager.RunningTaskInfo runningTaskInfo, FullscreenRequestHandler.EnterResult enterResult) {
        if (!(enterResult instanceof FullscreenRequestHandler.EnterResult.Approved)) {
            if (enterResult instanceof FullscreenRequestHandler.EnterResult.Failed) {
                return;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        FullscreenRequestHandler.EnterResult.Approved approved = (FullscreenRequestHandler.EnterResult.Approved) enterResult;
        saveRestorableState(runningTaskInfo.taskId, approved);
        approved.getWct().setFullscreenRequestAllowMode(runningTaskInfo.token, 3);
        Map<Integer, ExitFullscreenInvalidationMonitor> map = this.taskToInvalidationMonitor;
        Integer numValueOf = Integer.valueOf(runningTaskInfo.taskId);
        Object objInvoke = this.invalidationMonitorSupplier.invoke(Integer.valueOf(runningTaskInfo.taskId));
        ((ExitFullscreenInvalidationMonitor) objInvoke).start();
        map.put(numValueOf, objInvoke);
    }

    private final void handleExitResult(ActivityManager.RunningTaskInfo runningTaskInfo, FullscreenRequestHandler.ExitResult exitResult) {
        if (!(exitResult instanceof FullscreenRequestHandler.ExitResult.Approved)) {
            if (exitResult instanceof FullscreenRequestHandler.ExitResult.Failed) {
                return;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        } else {
            ((FullscreenRequestHandler.ExitResult.Approved) exitResult).getWct().setFullscreenRequestAllowMode(runningTaskInfo.token, 0);
            ExitFullscreenInvalidationMonitor exitFullscreenInvalidationMonitor = this.taskToInvalidationMonitor.get(Integer.valueOf(runningTaskInfo.taskId));
            if (exitFullscreenInvalidationMonitor != null) {
                exitFullscreenInvalidationMonitor.close("exit approved");
            }
        }
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.transitions.addHandler(this);
    }

    private final FullscreenRequestHandler.EnterResult.Approved.RestorableState removeRestorableState(int i) {
        return this.taskToRestorableState.remove(Integer.valueOf(i));
    }

    private final void reportResult(IRemoteCallback iRemoteCallback, FullscreenRequestHandler.Result result) {
        logV("reportResult code=%s callback=%s", android.app.FullscreenRequestHandler.requestResultToString(result.getResultCode()), iRemoteCallback);
        if (iRemoteCallback == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("result", result.getResultCode());
        try {
            iRemoteCallback.sendResult(bundle);
        } catch (RemoteException e) {
            logW("Failed to send result to client: %s", e);
        }
    }

    private final void saveRestorableState(int i, FullscreenRequestHandler.EnterResult.Approved approved) {
        logV("saveRestorableState taskId=%d state=%s", Integer.valueOf(i), approved.getRestorableState());
        this.taskToRestorableState.put(Integer.valueOf(i), approved.getRestorableState());
    }

    public final void addHandler(FullscreenRequestHandler fullscreenRequestHandler) {
        this.handlers.add(r1.size() - 1, fullscreenRequestHandler);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo triggerTask;
        TransitionRequestInfo.FullscreenRequestChange fullscreenRequestChange = transitionRequestInfo.getFullscreenRequestChange();
        if (fullscreenRequestChange == null || (triggerTask = transitionRequestInfo.getTriggerTask()) == null) {
            return null;
        }
        return handle(iBinder, triggerTask, fullscreenRequestChange.getModeRequest(), fullscreenRequestChange.getRemoteCallback());
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface FullscreenRequestHandler {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public abstract class EnterResult implements Result {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Failed extends EnterResult {
                private final FullscreenRequestHandler handler;
                private final int resultCode;
                private final WindowContainerTransaction wct;

                public Failed(@FullscreenRequestHandler.RequestResult int i, FullscreenRequestHandler fullscreenRequestHandler) {
                    super(null);
                    this.resultCode = i;
                    this.handler = fullscreenRequestHandler;
                    if (getResultCode() != 0) {
                        return;
                    }
                    Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                    throw null;
                }

                public static /* synthetic */ Failed copy$default(Failed failed, int i, FullscreenRequestHandler fullscreenRequestHandler, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = failed.resultCode;
                    }
                    if ((i2 & 2) != 0) {
                        fullscreenRequestHandler = failed.handler;
                    }
                    return failed.copy(i, fullscreenRequestHandler);
                }

                public final int component1() {
                    return this.resultCode;
                }

                public final FullscreenRequestHandler component2() {
                    return this.handler;
                }

                public final Failed copy(@FullscreenRequestHandler.RequestResult int i, FullscreenRequestHandler fullscreenRequestHandler) {
                    return new Failed(i, fullscreenRequestHandler);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Failed)) {
                        return false;
                    }
                    Failed failed = (Failed) obj;
                    return this.resultCode == failed.resultCode && Intrinsics.areEqual(this.handler, failed.handler);
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public FullscreenRequestHandler getHandler() {
                    return this.handler;
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public int getResultCode() {
                    return this.resultCode;
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public WindowContainerTransaction getWct() {
                    return this.wct;
                }

                public int hashCode() {
                    return this.handler.hashCode() + (Integer.hashCode(this.resultCode) * 31);
                }

                public String toString() {
                    return CarZone$$ExternalSyntheticOutline0.m("Failed(resultCode=", android.app.FullscreenRequestHandler.requestResultToString(getResultCode()), ", handler=", getHandler().getName(), ")");
                }
            }

            public /* synthetic */ EnterResult(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Approved extends EnterResult {
                private final FullscreenRequestHandler handler;
                private final RestorableState restorableState;
                private final int resultCode;
                private final WindowContainerTransaction wct;

                private Approved(@FullscreenRequestHandler.RequestResult int i, FullscreenRequestHandler fullscreenRequestHandler, WindowContainerTransaction windowContainerTransaction, RestorableState restorableState) {
                    super(null);
                    this.resultCode = i;
                    this.handler = fullscreenRequestHandler;
                    this.wct = windowContainerTransaction;
                    this.restorableState = restorableState;
                }

                private final Approved copy(@FullscreenRequestHandler.RequestResult int i, FullscreenRequestHandler fullscreenRequestHandler, WindowContainerTransaction windowContainerTransaction, RestorableState restorableState) {
                    return new Approved(i, fullscreenRequestHandler, windowContainerTransaction, restorableState);
                }

                public static /* synthetic */ Approved copy$default(Approved approved, int i, FullscreenRequestHandler fullscreenRequestHandler, WindowContainerTransaction windowContainerTransaction, RestorableState restorableState, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = approved.resultCode;
                    }
                    if ((i2 & 2) != 0) {
                        fullscreenRequestHandler = approved.handler;
                    }
                    if ((i2 & 4) != 0) {
                        windowContainerTransaction = approved.wct;
                    }
                    if ((i2 & 8) != 0) {
                        restorableState = approved.restorableState;
                    }
                    return approved.copy(i, fullscreenRequestHandler, windowContainerTransaction, restorableState);
                }

                public final int component1() {
                    return this.resultCode;
                }

                public final FullscreenRequestHandler component2() {
                    return this.handler;
                }

                public final WindowContainerTransaction component3() {
                    return this.wct;
                }

                public final RestorableState component4() {
                    return this.restorableState;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Approved)) {
                        return false;
                    }
                    Approved approved = (Approved) obj;
                    return this.resultCode == approved.resultCode && Intrinsics.areEqual(this.handler, approved.handler) && Intrinsics.areEqual(this.wct, approved.wct) && Intrinsics.areEqual(this.restorableState, approved.restorableState);
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public FullscreenRequestHandler getHandler() {
                    return this.handler;
                }

                public final RestorableState getRestorableState() {
                    return this.restorableState;
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public int getResultCode() {
                    return this.resultCode;
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public WindowContainerTransaction getWct() {
                    return this.wct;
                }

                public int hashCode() {
                    return this.restorableState.hashCode() + ((this.wct.hashCode() + ((this.handler.hashCode() + (Integer.hashCode(this.resultCode) * 31)) * 31)) * 31);
                }

                public String toString() {
                    String strRequestResultToString = android.app.FullscreenRequestHandler.requestResultToString(getResultCode());
                    String name = getHandler().getName();
                    RestorableState restorableState = this.restorableState;
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Approved(resultCode=", strRequestResultToString, ", handler=", name, ", restorableState=");
                    sbM.append(restorableState);
                    sbM.append(")");
                    return sbM.toString();
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                public abstract class RestorableState {

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    public final class Desktop extends RestorableState {
                        private final Rect bounds;
                        private final int originalDeskId;

                        public Desktop(int i, Rect rect) {
                            super(null);
                            this.originalDeskId = i;
                            this.bounds = rect;
                        }

                        public static /* synthetic */ Desktop copy$default(Desktop desktop, int i, Rect rect, int i2, Object obj) {
                            if ((i2 & 1) != 0) {
                                i = desktop.originalDeskId;
                            }
                            if ((i2 & 2) != 0) {
                                rect = desktop.bounds;
                            }
                            return desktop.copy(i, rect);
                        }

                        public final int component1() {
                            return this.originalDeskId;
                        }

                        public final Rect component2() {
                            return this.bounds;
                        }

                        public final Desktop copy(int i, Rect rect) {
                            return new Desktop(i, rect);
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof Desktop)) {
                                return false;
                            }
                            Desktop desktop = (Desktop) obj;
                            return this.originalDeskId == desktop.originalDeskId && Intrinsics.areEqual(this.bounds, desktop.bounds);
                        }

                        public final Rect getBounds() {
                            return this.bounds;
                        }

                        public final int getOriginalDeskId() {
                            return this.originalDeskId;
                        }

                        public int hashCode() {
                            return this.bounds.hashCode() + (Integer.hashCode(this.originalDeskId) * 31);
                        }

                        public String toString() {
                            return "Desktop(originalDeskId=" + this.originalDeskId + ", bounds=" + this.bounds + ")";
                        }
                    }

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    public final class SplitScreen extends RestorableState {
                        private final int originalSnapPosition;
                        private final int originalSplitPosition;
                        private final int otherTaskId;

                        public SplitScreen(@SplitScreenConstants.SplitPosition int i, @SplitScreenConstants.PersistentSnapPosition int i2, int i3) {
                            super(null);
                            this.originalSplitPosition = i;
                            this.originalSnapPosition = i2;
                            this.otherTaskId = i3;
                        }

                        public static /* synthetic */ SplitScreen copy$default(SplitScreen splitScreen, int i, int i2, int i3, int i4, Object obj) {
                            if ((i4 & 1) != 0) {
                                i = splitScreen.originalSplitPosition;
                            }
                            if ((i4 & 2) != 0) {
                                i2 = splitScreen.originalSnapPosition;
                            }
                            if ((i4 & 4) != 0) {
                                i3 = splitScreen.otherTaskId;
                            }
                            return splitScreen.copy(i, i2, i3);
                        }

                        public final int component1() {
                            return this.originalSplitPosition;
                        }

                        public final int component2() {
                            return this.originalSnapPosition;
                        }

                        public final int component3() {
                            return this.otherTaskId;
                        }

                        public final SplitScreen copy(@SplitScreenConstants.SplitPosition int i, @SplitScreenConstants.PersistentSnapPosition int i2, int i3) {
                            return new SplitScreen(i, i2, i3);
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof SplitScreen)) {
                                return false;
                            }
                            SplitScreen splitScreen = (SplitScreen) obj;
                            return this.originalSplitPosition == splitScreen.originalSplitPosition && this.originalSnapPosition == splitScreen.originalSnapPosition && this.otherTaskId == splitScreen.otherTaskId;
                        }

                        public final int getOriginalSnapPosition() {
                            return this.originalSnapPosition;
                        }

                        public final int getOriginalSplitPosition() {
                            return this.originalSplitPosition;
                        }

                        public final int getOtherTaskId() {
                            return this.otherTaskId;
                        }

                        public int hashCode() {
                            return Integer.hashCode(this.otherTaskId) + MonoSpline$$ExternalSyntheticOutline0.m(this.originalSnapPosition, Integer.hashCode(this.originalSplitPosition) * 31, 31);
                        }

                        public String toString() {
                            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.otherTaskId, ")", FloatList$$ExternalSyntheticOutline0.m("SplitScreen(originalSplitPosition=", this.originalSplitPosition, this.originalSnapPosition, ", originalSnapPosition=", ", otherTaskId="));
                        }
                    }

                    public /* synthetic */ RestorableState(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private RestorableState() {
                    }
                }

                public Approved(WindowContainerTransaction windowContainerTransaction, FullscreenRequestHandler fullscreenRequestHandler, RestorableState restorableState) {
                    this(0, fullscreenRequestHandler, windowContainerTransaction, restorableState);
                }
            }

            private EnterResult() {
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public interface Result {
            @FullscreenRequestHandler.RequestResult
            static /* synthetic */ void getResultCode$annotations() {
            }

            FullscreenRequestHandler getHandler();

            int getResultCode();

            WindowContainerTransaction getWct();
        }

        String getName();

        EnterResult handleEnterFullscreen(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo);

        ExitResult handleExitFullscreen(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, EnterResult.Approved.RestorableState restorableState);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public abstract class ExitResult implements Result {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Failed extends ExitResult {
                private final FullscreenRequestHandler handler;
                private final int resultCode;
                private final WindowContainerTransaction wct;

                public Failed(@FullscreenRequestHandler.RequestResult int i, FullscreenRequestHandler fullscreenRequestHandler) {
                    super(null);
                    this.resultCode = i;
                    this.handler = fullscreenRequestHandler;
                    if (getResultCode() != 0) {
                        return;
                    }
                    Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                    throw null;
                }

                public static /* synthetic */ Failed copy$default(Failed failed, int i, FullscreenRequestHandler fullscreenRequestHandler, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = failed.resultCode;
                    }
                    if ((i2 & 2) != 0) {
                        fullscreenRequestHandler = failed.handler;
                    }
                    return failed.copy(i, fullscreenRequestHandler);
                }

                public final int component1() {
                    return this.resultCode;
                }

                public final FullscreenRequestHandler component2() {
                    return this.handler;
                }

                public final Failed copy(@FullscreenRequestHandler.RequestResult int i, FullscreenRequestHandler fullscreenRequestHandler) {
                    return new Failed(i, fullscreenRequestHandler);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Failed)) {
                        return false;
                    }
                    Failed failed = (Failed) obj;
                    return this.resultCode == failed.resultCode && Intrinsics.areEqual(this.handler, failed.handler);
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public FullscreenRequestHandler getHandler() {
                    return this.handler;
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public int getResultCode() {
                    return this.resultCode;
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public WindowContainerTransaction getWct() {
                    return this.wct;
                }

                public int hashCode() {
                    return this.handler.hashCode() + (Integer.hashCode(this.resultCode) * 31);
                }

                public String toString() {
                    return CarZone$$ExternalSyntheticOutline0.m("Failed(resultCode=", android.app.FullscreenRequestHandler.requestResultToString(getResultCode()), ", handler=", getHandler().getName(), ")");
                }
            }

            public /* synthetic */ ExitResult(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private ExitResult() {
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Approved extends ExitResult {
                private final FullscreenRequestHandler handler;
                private final int resultCode;
                private final WindowContainerTransaction wct;

                private Approved(@FullscreenRequestHandler.RequestResult int i, FullscreenRequestHandler fullscreenRequestHandler, WindowContainerTransaction windowContainerTransaction) {
                    super(null);
                    this.resultCode = i;
                    this.handler = fullscreenRequestHandler;
                    this.wct = windowContainerTransaction;
                }

                private final Approved copy(@FullscreenRequestHandler.RequestResult int i, FullscreenRequestHandler fullscreenRequestHandler, WindowContainerTransaction windowContainerTransaction) {
                    return new Approved(i, fullscreenRequestHandler, windowContainerTransaction);
                }

                public static /* synthetic */ Approved copy$default(Approved approved, int i, FullscreenRequestHandler fullscreenRequestHandler, WindowContainerTransaction windowContainerTransaction, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = approved.resultCode;
                    }
                    if ((i2 & 2) != 0) {
                        fullscreenRequestHandler = approved.handler;
                    }
                    if ((i2 & 4) != 0) {
                        windowContainerTransaction = approved.wct;
                    }
                    return approved.copy(i, fullscreenRequestHandler, windowContainerTransaction);
                }

                public final int component1() {
                    return this.resultCode;
                }

                public final FullscreenRequestHandler component2() {
                    return this.handler;
                }

                public final WindowContainerTransaction component3() {
                    return this.wct;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Approved)) {
                        return false;
                    }
                    Approved approved = (Approved) obj;
                    return this.resultCode == approved.resultCode && Intrinsics.areEqual(this.handler, approved.handler) && Intrinsics.areEqual(this.wct, approved.wct);
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public FullscreenRequestHandler getHandler() {
                    return this.handler;
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public int getResultCode() {
                    return this.resultCode;
                }

                @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler.Result
                public WindowContainerTransaction getWct() {
                    return this.wct;
                }

                public int hashCode() {
                    return this.wct.hashCode() + ((this.handler.hashCode() + (Integer.hashCode(this.resultCode) * 31)) * 31);
                }

                public String toString() {
                    return CarZone$$ExternalSyntheticOutline0.m("Approved(resultCode=", android.app.FullscreenRequestHandler.requestResultToString(getResultCode()), ", handler=", getHandler().getName(), ")");
                }

                public Approved(WindowContainerTransaction windowContainerTransaction, FullscreenRequestHandler fullscreenRequestHandler) {
                    this(0, fullscreenRequestHandler, windowContainerTransaction);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ClientFullscreenRequestController(ShellInit shellInit, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer) {
        ClientFullscreenRequestController$$ExternalSyntheticLambda0 clientFullscreenRequestController$$ExternalSyntheticLambda0 = new ClientFullscreenRequestController$$ExternalSyntheticLambda0();
        clientFullscreenRequestController$$ExternalSyntheticLambda0.f$0 = transitions;
        clientFullscreenRequestController$$ExternalSyntheticLambda0.f$1 = shellTaskOrganizer;
        VarHandle.storeStoreFence();
        this(shellInit, transitions, shellTaskOrganizer, clientFullscreenRequestController$$ExternalSyntheticLambda0);
    }
}
