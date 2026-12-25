package com.android.wm.shell.hierarchy.updates;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.graphics.Rect;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.window.ActivityTransitionInfo;
import android.window.TaskAppearedInfo;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.FoldLockSettingsObserver;
import com.android.internal.protolog.ProtoLog;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.modes.FormFactorModes;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.properties.ActivityContainerProperties;
import com.android.wm.shell.hierarchy.properties.ContainerProperties;
import com.android.wm.shell.hierarchy.properties.DeviceState;
import com.android.wm.shell.hierarchy.properties.DisplayAreaContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayContainerProperties;
import com.android.wm.shell.hierarchy.properties.TaskContainerProperties;
import com.android.wm.shell.hierarchy.properties.WallpaperContainerProperties;
import com.android.wm.shell.hierarchy.utils.HierarchyDebugUtils;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import com.android.wm.shell.transition.AnimationPlan;
import com.android.wm.shell.transition.ITransitionPlanner;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HierarchyUpdater {
    private final Context appContext;
    private final DeviceStateManager deviceStateManager;
    private final DisplayInsetsController displayInsetsController;
    public DeviceStateManager.FoldStateListener foldStateListener;
    private final FormFactorModes formFactorModes;
    private final ContainerHierarchy hierarchy;
    private final ShellExecutor mainExecutor;
    private final Handler mainHandler;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Transitions transitions;
    private UpdaterTestHook updaterTestHook;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.hierarchy.updates.HierarchyUpdater$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final /* synthetic */ class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HierarchyUpdater.this.onInit();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class ContainerHierarchyMixpatcherHandler implements ITransitionPlanner {
        public ContainerHierarchyMixpatcherHandler() {
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        public String getDebugName() {
            return "ContainerHierarchy";
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        public void plan(AnimationPlan animationPlan, TransitionInfo transitionInfo, IBinder iBinder, TransitionInfo transitionInfo2, SurfaceControl.Transaction transaction) {
            HierarchyUpdater.this.handleTransition(iBinder, animationPlan, transitionInfo, transaction);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class ContainerHierarchyRootTaskHook implements ShellTaskOrganizer.ContainerHierarchyRootTaskListener {
        public ContainerHierarchyRootTaskHook() {
        }

        @Override // com.android.wm.shell.ShellTaskOrganizer.ContainerHierarchyRootTaskListener
        public void onRootTaskCreated(TaskAppearedInfo taskAppearedInfo, String str) {
            HierarchyUpdater.this.handleCreateRootTask(taskAppearedInfo, str);
        }

        @Override // com.android.wm.shell.ShellTaskOrganizer.ContainerHierarchyRootTaskListener
        public void onRootTaskRemoved(WindowContainerToken windowContainerToken) {
            HierarchyUpdater.this.handleRemoveRootTask(windowContainerToken);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class ContainerHierarchyTaskInfoListener implements ShellTaskOrganizer.TaskInfoChangedListener {
        public ContainerHierarchyTaskInfoListener() {
        }

        @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
        public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
            HierarchyUpdater hierarchyUpdater = HierarchyUpdater.this;
            runningTaskInfo.getClass();
            hierarchyUpdater.handleTaskInfoChanged(runningTaskInfo);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class DeviceStateUpdater implements DeviceStateManager.DeviceStateCallback {
        public DeviceStateUpdater() {
        }

        public void onDeviceStateChanged(DeviceState deviceState) {
            HierarchyUpdater.this.handleDeviceStateChanged(deviceState);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class DisplayContainerInsetsUpdater implements DisplayInsetsController.OnInsetsChangedListener {
        public DisplayContainerInsetsUpdater() {
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(int i, InsetsState insetsState) {
            HierarchyUpdater hierarchyUpdater = HierarchyUpdater.this;
            insetsState.getClass();
            hierarchyUpdater.handleDisplayInsetsChanged(i, insetsState);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class FoldSettingsUpdater extends FoldLockSettingsObserver {
        public FoldSettingsUpdater(Context context, Handler handler) {
            super(handler, context);
        }

        public void onChange(boolean z) {
            super.onChange(z);
            HierarchyUpdater.this.handleOnFoldSettingsChanged(isStayAwakeOnFold() ? DeviceState.OnFoldSetting.StayAwake : isSelectiveStayAwake() ? DeviceState.OnFoldSetting.SelectiveStayAwake : DeviceState.OnFoldSetting.Sleep);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class KeyguardStateUpdater implements KeyguardChangeListener {
        public KeyguardStateUpdater() {
        }

        @Override // com.android.wm.shell.sysui.KeyguardChangeListener
        public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
            HierarchyUpdater.this.handleKeyguardVisibilityChanged((z && z2) ? DeviceState.KeyguardState.Occluded : z ? DeviceState.KeyguardState.Locked : DeviceState.KeyguardState.Unlocked);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface UpdaterTestHook {
        default void onHierarchyUpdated() {
        }

        default void onModesNotified() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class UserChangeUpdater implements UserChangeListener {
        public UserChangeUpdater() {
        }

        @Override // com.android.wm.shell.sysui.UserChangeListener
        public void onUserChanged(int i, Context context) {
            HierarchyUpdater.this.handleUserChanged(i);
        }

        @Override // com.android.wm.shell.sysui.UserChangeListener
        public void onUserProfilesChanged(List<? extends UserInfo> list) {
            HierarchyUpdater.this.handleUserProfilesChanged(CollectionsKt___CollectionsKt.filterNotNull(list));
        }
    }

    public HierarchyUpdater(Context context, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, DisplayInsetsController displayInsetsController, DeviceStateManager deviceStateManager, ContainerHierarchy containerHierarchy, FormFactorModes formFactorModes, ShellInit shellInit, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler) {
        this.appContext = context;
        this.shellController = shellController;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.transitions = transitions;
        this.displayInsetsController = displayInsetsController;
        this.deviceStateManager = deviceStateManager;
        this.hierarchy = containerHierarchy;
        this.formFactorModes = formFactorModes;
        this.mainExecutor = shellExecutor;
        this.mainHandler = handler;
    }

    private final Container createContainerFromChange(TransitionInfo.Change change) {
        int endDisplayId = change.getEndDisplayId();
        if (change.hasFlags(32)) {
            WindowContainerToken container = change.getContainer();
            container.getClass();
            return new Container(container, new DisplayContainerProperties(endDisplayId), null, 4, null);
        }
        if (change.hasFlags(8388608)) {
            WindowContainerToken container2 = change.getContainer();
            container2.getClass();
            return new Container(container2, new DisplayAreaContainerProperties(1), null, 4, null);
        }
        if (change.getTaskInfo() != null) {
            WindowContainerToken container3 = change.getContainer();
            container3.getClass();
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            taskInfo.getClass();
            return new Container(container3, new TaskContainerProperties(taskInfo), null, 4, null);
        }
        if ((change.getFlags() & 2) != 0) {
            WindowContainerToken container4 = change.getContainer();
            container4.getClass();
            return new Container(container4, new WallpaperContainerProperties(), null, 4, null);
        }
        if (change.getActivityTransitionInfo() == null) {
            WindowContainerToken container5 = change.getContainer();
            container5.getClass();
            Container container6 = new Container(container5, new ContainerProperties(0, 1, null), null, 4, null);
            container6.setTemporaryAnimatingContainer(true);
            return container6;
        }
        WindowContainerToken container7 = change.getContainer();
        container7.getClass();
        ActivityTransitionInfo activityTransitionInfo = change.getActivityTransitionInfo();
        activityTransitionInfo.getClass();
        Container container8 = new Container(container7, new ActivityContainerProperties(activityTransitionInfo.getTaskId()), null, 4, null);
        container8.setTemporaryAnimatingContainer(true);
        return container8;
    }

    @VisibleForTesting
    public static /* synthetic */ void getFoldStateListener$annotations() {
    }

    public static /* synthetic */ void notifyModes$default(HierarchyUpdater hierarchyUpdater, Mode.UpdateContext updateContext, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan, int i, Object obj) {
        if ((i & 4) != 0) {
            animationPlan = null;
        }
        hierarchyUpdater.notifyModes(updateContext, hierarchySnapshot, animationPlan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        Log.e("ShellModes", "Expected mixpatcher base flag to be enabled");
        this.shellController.addUserChangeListener(new UserChangeUpdater());
        this.shellController.addKeyguardChangeListener(new KeyguardStateUpdater());
        this.transitions.addPlanner(new ContainerHierarchyMixpatcherHandler());
        this.shellTaskOrganizer.setContainerHierarchyCreateRootTaskListener(new ContainerHierarchyRootTaskHook());
        this.shellTaskOrganizer.addTaskInfoChangedListener(new ContainerHierarchyTaskInfoListener());
        this.displayInsetsController.addGlobalInsetsChangedListener(new DisplayContainerInsetsUpdater());
        setFoldStateListener(new DeviceStateManager.FoldStateListener(this.appContext));
        this.deviceStateManager.registerCallback(this.mainExecutor, new DeviceStateUpdater());
        new FoldSettingsUpdater(this.appContext, this.mainHandler).register();
    }

    private final void updateHierarchyFromChange(TransitionInfo.Change change) {
        WindowContainerToken container = change.getContainer();
        if (container == null) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tChange skipped (no window token): %s", new Object[]{change});
            return;
        }
        Container container2 = this.hierarchy.getContainer(container);
        if (TransitionUtil.isClosingMode(change.getMode())) {
            if (container2 != null && change.getMode() == 2) {
                container2.setParent(null);
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tRemoving: %s", new Object[]{container2.getName()});
                return;
            } else if (container2 == null) {
                return;
            }
        }
        if (container2 == null) {
            container2 = createContainerFromChange(change);
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tAdding: %s", new Object[]{container2.getName()});
        }
        container2.updateFromWindowChange(this.hierarchy.getRoot(), change);
        int mode = change.getMode();
        if (mode == 3) {
            Container parent = container2.getParent();
            parent.getClass();
            parent.reorderChild(container2, true);
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tMoving to front: %s", new Object[]{container2.getName()});
            return;
        }
        if (mode != 4) {
            if (mode != 6) {
                return;
            }
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tChanging: %s", new Object[]{container2.getName()});
        } else {
            Container parent2 = container2.getParent();
            parent2.getClass();
            parent2.reorderChild(container2, false);
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tMoving to back: %s", new Object[]{container2.getName()});
        }
    }

    public final DeviceStateManager.FoldStateListener getFoldStateListener() {
        DeviceStateManager.FoldStateListener foldStateListener = this.foldStateListener;
        if (foldStateListener != null) {
            return foldStateListener;
        }
        return null;
    }

    public final UpdaterTestHook getUpdaterTestHook() {
        return this.updaterTestHook;
    }

    public final Container handleCreateRootTask(TaskAppearedInfo taskAppearedInfo, String str) {
        WindowContainerToken windowContainerToken = taskAppearedInfo.getTaskInfo().token;
        Container container = this.hierarchy.getContainer(windowContainerToken);
        if (container != null) {
            return container;
        }
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "Adding root task into hierarchy: %d", new Object[]{Integer.valueOf(taskAppearedInfo.getTaskInfo().taskId)});
        int i = taskAppearedInfo.getTaskInfo().parentTaskId;
        int i2 = taskAppearedInfo.getTaskInfo().displayId;
        ContainerHierarchy containerHierarchy = this.hierarchy;
        Container task = i > 0 ? containerHierarchy.getTask(i) : containerHierarchy.getTaskDisplayArea(i2);
        Container container2 = new Container(windowContainerToken, new TaskContainerProperties(taskAppearedInfo.getTaskInfo()), null, 4, null);
        container2.setName(container2.getName() + " (" + str + ")");
        container2.setParent(task);
        container2.setLeash(taskAppearedInfo.getLeash());
        container2.getProps().getConfig().setTo(taskAppearedInfo.getTaskInfo().configuration);
        if (container2.getMode() != null) {
            container2.setMode(container2.getMode());
        }
        return container2;
    }

    public final void handleDeviceStateChanged(android.hardware.devicestate.DeviceState deviceState) {
        getFoldStateListener().onDeviceStateChanged(deviceState);
        Boolean folded = getFoldStateListener().getFolded();
        boolean zBooleanValue = folded != null ? folded.booleanValue() : false;
        if (this.hierarchy.getRoot().rootProps().getDeviceState().isFolded() == zBooleanValue) {
            return;
        }
        HierarchySnapshot hierarchySnapshot = new HierarchySnapshot(this.hierarchy.toContainerList());
        this.hierarchy.getRoot().rootProps().getDeviceState().setFolded(zBooleanValue);
        notifyModes$default(this, new Mode.UpdateContext(KeyguardLogger$$ExternalSyntheticOutline0.m("Update folded state: ", zBooleanValue), null, null, 6, null), hierarchySnapshot, null, 4, null);
    }

    public final void handleDisplayInsetsChanged(int i, InsetsState insetsState) {
        Container display = this.hierarchy.getDisplay(i);
        if (display == null) {
            return;
        }
        HierarchySnapshot hierarchySnapshot = new HierarchySnapshot(this.hierarchy.toContainerList());
        if (display.displayProps().updateInsetsState(insetsState)) {
            notifyModes$default(this, new Mode.UpdateContext(Bundler$$ExternalSyntheticOutline0.m(display.getName(), " insets changed"), null, null, 6, null), hierarchySnapshot, null, 4, null);
        }
    }

    public final void handleKeyguardVisibilityChanged(DeviceState.KeyguardState keyguardState) {
        if (this.hierarchy.getRoot().rootProps().getDeviceState().getKeyguardState() == keyguardState) {
            return;
        }
        HierarchySnapshot hierarchySnapshot = new HierarchySnapshot(this.hierarchy.toContainerList());
        this.hierarchy.getRoot().rootProps().getDeviceState().setKeyguardState(keyguardState);
        notifyModes$default(this, new Mode.UpdateContext("Update keyguard state: " + keyguardState, null, null, 6, null), hierarchySnapshot, null, 4, null);
    }

    public final void handleOnFoldSettingsChanged(DeviceState.OnFoldSetting onFoldSetting) {
        this.hierarchy.getRoot().rootProps().getDeviceState().setOnFoldSetting(onFoldSetting);
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "Hierarchy updated requested: On fold setting=%s", new Object[]{onFoldSetting});
    }

    public final void handleRemoveRootTask(WindowContainerToken windowContainerToken) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "Removing root task from hierarchy: %s", new Object[]{windowContainerToken});
        Container container = this.hierarchy.getContainer(windowContainerToken);
        if (container != null) {
            container.setParent(null);
        }
    }

    public final void handleTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Container container = this.hierarchy.getContainer(runningTaskInfo.token);
        if (container == null || !(container.getProps() instanceof TaskContainerProperties)) {
            return;
        }
        HierarchySnapshot hierarchySnapshot = new HierarchySnapshot(this.hierarchy.toContainerList());
        container.taskProps().updateFromTaskInfoChanged(runningTaskInfo);
        if (hierarchySnapshot.hasChanges(container)) {
            notifyModes$default(this, new Mode.UpdateContext(Bundler$$ExternalSyntheticOutline0.m(container.getName(), " info change"), null, container, 2, null), hierarchySnapshot, null, 4, null);
        }
    }

    public final HierarchySnapshot handleTransition(IBinder iBinder, AnimationPlan animationPlan, final TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "Updating hierarchy from transition: %d", new Object[]{Integer.valueOf(transitionInfo.getDebugId())});
        HierarchySnapshot hierarchySnapshot = new HierarchySnapshot(this.hierarchy.toContainerList());
        this.hierarchy.getRoot().rootProps().updateFromTransition(transitionInfo);
        for (TransitionInfo.Change change : CollectionsKt___CollectionsKt.reversed(transitionInfo.getChanges())) {
            change.getClass();
            updateHierarchyFromChange(change);
        }
        notifyModes(new Mode.UpdateContext(ListPopupWindow$$ExternalSyntheticOutline0.m(transitionInfo.getDebugId(), "Transition #"), transaction, null, 4, null), hierarchySnapshot, animationPlan);
        if (HierarchyUtils.Companion.hasTemporaryAnimatingContainers(this.hierarchy.getRoot())) {
            this.transitions.runOnIdle(new Runnable() { // from class: com.android.wm.shell.hierarchy.updates.HierarchyUpdater.handleTransition.1
                @Override // java.lang.Runnable
                public final void run() {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "Cleaning up temporary animating containers from transition: %d", new Object[]{Integer.valueOf(transitionInfo.getDebugId())});
                    HierarchySnapshot hierarchySnapshot2 = new HierarchySnapshot(this.hierarchy.toContainerList());
                    HierarchyUtils.Companion.removeAllTemporaryAnimatingContainers(this.hierarchy.getRoot());
                    HierarchyUpdater.notifyModes$default(this, new Mode.UpdateContext("Removing temporary animating containers", null, null, 6, null), hierarchySnapshot2, null, 4, null);
                }
            });
        }
        return hierarchySnapshot;
    }

    public final void handleUserChanged(int i) {
        if (this.hierarchy.getRoot().rootProps().getUserState().getCurrentUserId() == i) {
            return;
        }
        HierarchySnapshot hierarchySnapshot = new HierarchySnapshot(this.hierarchy.toContainerList());
        this.hierarchy.getRoot().rootProps().getUserState().setCurrentUserId(i);
        notifyModes$default(this, new Mode.UpdateContext(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Update current user: "), null, null, 6, null), hierarchySnapshot, null, 4, null);
    }

    public final void handleUserProfilesChanged(List<? extends UserInfo> list) {
        if (Intrinsics.areEqual(this.hierarchy.getRoot().rootProps().getUserState().getCurrentUserProfiles(), list)) {
            return;
        }
        HierarchySnapshot hierarchySnapshot = new HierarchySnapshot(this.hierarchy.toContainerList());
        this.hierarchy.getRoot().rootProps().getUserState().getCurrentUserProfiles().clear();
        this.hierarchy.getRoot().rootProps().getUserState().getCurrentUserProfiles().addAll(list);
        notifyModes$default(this, new Mode.UpdateContext("Update current user profiles", null, null, 6, null), hierarchySnapshot, null, 4, null);
    }

    public final void notifyModes(Mode.UpdateContext updateContext, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan) {
        SurfaceControl.Transaction transaction;
        boolean z;
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "Hierarchy updated requested: %s", new Object[]{updateContext.getReason()});
        UpdaterTestHook updaterTestHook = this.updaterTestHook;
        if (updaterTestHook != null) {
            updaterTestHook.onHierarchyUpdated();
        }
        if (updateContext.getPreTransitionTx() == null) {
            SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
            updateContext.setPreTransitionTx(transaction2);
            transaction = transaction2;
        } else {
            transaction = null;
        }
        List<Container> containerList = this.hierarchy.toContainerList();
        Set set = CollectionsKt___CollectionsKt.toSet(containerList);
        List<Container> preUpdateContainers = hierarchySnapshot.getPreUpdateContainers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : preUpdateContainers) {
            Container container = (Container) obj;
            SavedContainerState savedContainerState = hierarchySnapshot.getSnapshots().get(container);
            savedContainerState.getClass();
            Mode mode = savedContainerState.getMode();
            if (mode != null && !mode.equals(HierarchyUtils.Companion.getMode(container))) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            SavedContainerState savedContainerState2 = hierarchySnapshot.getSnapshots().get((Container) obj2);
            savedContainerState2.getClass();
            Mode mode2 = savedContainerState2.getMode();
            mode2.getClass();
            Object arrayList2 = linkedHashMap.get(mode2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(mode2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Mode mode3 = (Mode) entry.getKey();
            List<? extends Container> list = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (!set.contains((Container) obj3)) {
                    arrayList3.add(obj3);
                }
            }
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_MODES;
            ProtoLog.v(shellProtoLogGroup, "\tLeaving: %s from %s", new Object[]{list, mode3.getId()});
            if (!arrayList3.isEmpty()) {
                ProtoLog.v(shellProtoLogGroup, "\tRemoving: %s from %s", new Object[]{arrayList3, mode3.getId()});
            }
            mode3.containersRemoved(updateContext, list, arrayList3, hierarchySnapshot, animationPlan);
        }
        HierarchySnapshot hierarchySnapshot2 = hierarchySnapshot;
        List<Container> preUpdateContainers2 = hierarchySnapshot2.getPreUpdateContainers();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : preUpdateContainers2) {
            if (((Container) obj4).getProps() instanceof DisplayContainerProperties) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : containerList) {
            if (((Container) obj5).getProps() instanceof DisplayContainerProperties) {
                arrayList5.add(obj5);
            }
        }
        for (Container container2 : CollectionsKt___CollectionsKt.minus((Iterable) arrayList4, (Iterable) arrayList5)) {
            Iterator<Mode> it = this.formFactorModes.getAvailableModesForDisplay(container2.displayProps().getDisplayId()).iterator();
            while (it.hasNext()) {
                it.next().cleanupForDisplay(updateContext, container2);
            }
        }
        for (Container container3 : CollectionsKt___CollectionsKt.minus((Iterable) arrayList5, (Iterable) arrayList4)) {
            Iterator<Mode> it2 = this.formFactorModes.getAvailableModesForDisplay(container3.displayProps().getDisplayId()).iterator();
            while (it2.hasNext()) {
                it2.next().prepareForDisplay(updateContext, container3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : containerList) {
            if (HierarchyUtils.Companion.getMode((Container) obj6) != null) {
                arrayList6.add(obj6);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size2 = arrayList6.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj7 = arrayList6.get(i2);
            i2++;
            Mode mode4 = HierarchyUtils.Companion.getMode((Container) obj7);
            mode4.getClass();
            Object arrayList7 = linkedHashMap2.get(mode4);
            if (arrayList7 == null) {
                arrayList7 = new ArrayList();
                linkedHashMap2.put(mode4, arrayList7);
            }
            ((List) arrayList7).add(obj7);
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Mode mode5 = (Mode) entry2.getKey();
            List list2 = (List) entry2.getValue();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Object obj8 : list2) {
                Container modeContainer = HierarchyUtils.Companion.getModeContainer((Container) obj8);
                Object arrayList8 = linkedHashMap3.get(modeContainer);
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                    linkedHashMap3.put(modeContainer, arrayList8);
                }
                ((List) arrayList8).add(obj8);
            }
            Set<Container> setKeySet = linkedHashMap3.keySet();
            if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                z = false;
            } else {
                for (Container container4 : setKeySet) {
                    Map<Container, SavedContainerState> snapshots = hierarchySnapshot2.getSnapshots();
                    container4.getClass();
                    if (snapshots.containsKey(container4) && !hierarchySnapshot2.getChangedAncestors(container4).isEmpty()) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            ArrayList arrayList9 = new ArrayList();
            for (Object obj9 : list2) {
                SavedContainerState savedContainerState3 = hierarchySnapshot2.getSnapshots().get((Container) obj9);
                Mode mode6 = savedContainerState3 != null ? savedContainerState3.getMode() : null;
                if (mode6 == null || !mode6.equals(mode5)) {
                    arrayList9.add(obj9);
                }
            }
            List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) list2, (Iterable) CollectionsKt___CollectionsKt.toSet(arrayList9));
            boolean z2 = z;
            ArrayList arrayList10 = new ArrayList();
            for (Object obj10 : listMinus) {
                if (hierarchySnapshot2.hasChanges((Container) obj10)) {
                    arrayList10.add(obj10);
                }
            }
            if (!arrayList9.isEmpty() || !arrayList10.isEmpty() || z2) {
                if (!arrayList9.isEmpty()) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tAdding: %s to %s", new Object[]{arrayList9, mode5.getId()});
                }
                if (!arrayList10.isEmpty()) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tChanged: %s in %s", new Object[]{arrayList10, mode5.getId()});
                }
                if (z2) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "\tGlobal state changed", new Object[0]);
                }
                HierarchySnapshot hierarchySnapshot3 = hierarchySnapshot2;
                mode5.containersChanged(updateContext, arrayList9, arrayList10, z2, hierarchySnapshot3, animationPlan);
                hierarchySnapshot2 = hierarchySnapshot3;
            }
        }
        UpdaterTestHook updaterTestHook2 = this.updaterTestHook;
        if (updaterTestHook2 != null) {
            updaterTestHook2.onModesNotified();
        }
        if (transaction != null) {
            transaction.apply();
        }
        if (updateContext.getDumpOnlyContainer() == null) {
            HierarchyDebugUtils.Companion.dumpHierarchy(this.hierarchy, hierarchySnapshot2);
            return;
        }
        HierarchyDebugUtils.Companion companion = HierarchyDebugUtils.Companion;
        Container dumpOnlyContainer = updateContext.getDumpOnlyContainer();
        dumpOnlyContainer.getClass();
        companion.dumpContainer(dumpOnlyContainer, hierarchySnapshot2);
    }

    public final void setFoldStateListener(DeviceStateManager.FoldStateListener foldStateListener) {
        this.foldStateListener = foldStateListener;
    }

    public final void setUpdaterTestHook(UpdaterTestHook updaterTestHook) {
        this.updaterTestHook = updaterTestHook;
    }

    public final void updateDisplay(int i, DisplayLayout displayLayout, WindowContainerTransaction windowContainerTransaction) {
        Container display = this.hierarchy.getDisplay(i);
        display.getClass();
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "Updating display: %s", new Object[]{display.getName()});
        DisplayContainerProperties displayContainerPropertiesCopy = display.displayProps().copy();
        TransitionInfo.Change change = new TransitionInfo.Change(display.getToken(), display.getLeash());
        change.setEndAbsBounds(new Rect(0, 0, displayLayout.width(), displayLayout.height()));
        change.setRotation(display.getProps().getRotation(), displayLayout.rotation());
        displayContainerPropertiesCopy.updateFromWindowChange(change);
        for (Container container : CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(this.hierarchy.getRoot()), (Iterable) HierarchyUtils.Companion.toContainersList(display))) {
            if (container.getMode() != null) {
                Mode mode = container.getMode();
                mode.getClass();
                mode.requestUpdateForDisplayChange(container, display.displayProps(), displayContainerPropertiesCopy, windowContainerTransaction);
            }
        }
    }
}
