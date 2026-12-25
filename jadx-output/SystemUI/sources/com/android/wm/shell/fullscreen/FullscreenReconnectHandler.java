package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.TaskInfo;
import android.content.Context;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.view.Display;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FullscreenReconnectHandler implements KeyguardChangeListener, UserChangeListener, DisplayController.OnDisplaysChangedListener {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "FullscreenReconnectHandler";
    private final DesktopState desktopState;
    private final DisplayController displayController;
    private final KeyguardManager keyguardManager;
    private final RecentTasksController recentTasksController;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Optional<SplitScreenController> splitScreenController;
    private final Transitions transitions;
    private final Map<Integer, String> uniqueIdByDisplayId = new LinkedHashMap();
    private final CopyOnWriteArraySet<Integer> mDesktopDisplayIds = new CopyOnWriteArraySet<>();
    private final ArrayMap<Integer, PreservedDisplayRepository> preservedDisplaysByUser = new ArrayMap<>();
    private final FullscreenReconnectHandler$rootTaskDisplayAreaListener$1 rootTaskDisplayAreaListener = new RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener() { // from class: com.android.wm.shell.fullscreen.FullscreenReconnectHandler$rootTaskDisplayAreaListener$1
        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo) {
            FullscreenReconnectHandler fullscreenReconnectHandler = this.this$0;
            fullscreenReconnectHandler.handlePotentialReconnect(displayAreaInfo.displayId, fullscreenReconnectHandler.shellController.getCurrentUserId(), "display area changed");
        }
    };

    /* JADX WARN: Type inference failed for: r1v4, types: [com.android.wm.shell.fullscreen.FullscreenReconnectHandler$rootTaskDisplayAreaListener$1] */
    public FullscreenReconnectHandler(KeyguardManager keyguardManager, DisplayController displayController, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, RecentTasksController recentTasksController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesktopState desktopState, Optional<SplitScreenController> optional, ShellController shellController, ShellInit shellInit) {
        this.keyguardManager = keyguardManager;
        this.displayController = displayController;
        this.transitions = transitions;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.recentTasksController = recentTasksController;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.desktopState = desktopState;
        this.splitScreenController = optional;
        this.shellController = shellController;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.fullscreen.FullscreenReconnectHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                FullscreenReconnectHandler.this.onInit();
            }
        }, this);
    }

    private final List<ActivityManager.RunningTaskInfo> getRestoreIneligibleTasks() {
        if (this.desktopState.isDesktopModeSupportedOnDisplay(0)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList<ActivityManager.RunningTaskInfo> runningTasks = this.shellTaskOrganizer.getRunningTasks(0);
        ArrayList arrayList = new ArrayList();
        int size = runningTasks.size();
        int i = 0;
        while (i < size) {
            ActivityManager.RunningTaskInfo runningTaskInfo = runningTasks.get(i);
            i++;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
            boolean z = runningTaskInfo2.isFocused;
            boolean z2 = runningTaskInfo2.isVisible;
            boolean z3 = this.splitScreenController.isPresent() && this.splitScreenController.get().isTaskInSplitScreen(runningTaskInfo2.taskId);
            if (z || (z2 && z3)) {
                arrayList.add(runningTaskInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePotentialReconnect(int i, int i2, String str) {
        String uniqueId;
        Map<String, PreservedDisplay> preservedDisplaysByUniqueId;
        logV("handlePotentialReconnect: displayId=%d, userId=%d, reason=%s", Integer.valueOf(i), Integer.valueOf(i2), str);
        boolean zIsExternalDisplay = FlexibleUtils.isExternalDisplay(i, this.rootTaskDisplayAreaOrganizer.getContext(i));
        if (zIsExternalDisplay) {
            recordDesktopDisplayId(i);
        }
        if (this.keyguardManager.isKeyguardLocked()) {
            logV("handlePotentialReconnect: Keyguard is locked; aborting.", new Object[0]);
            return;
        }
        Display display = this.displayController.getDisplay(i);
        if (display == null || (uniqueId = display.getUniqueId()) == null) {
            return;
        }
        PreservedDisplayRepository preservedDisplayRepository = this.preservedDisplaysByUser.get(Integer.valueOf(i2));
        PreservedDisplay preservedDisplayRemove = (preservedDisplayRepository == null || (preservedDisplaysByUniqueId = preservedDisplayRepository.getPreservedDisplaysByUniqueId()) == null) ? null : preservedDisplaysByUniqueId.remove(uniqueId);
        if (preservedDisplayRemove == null) {
            logV("handlePotentialReconnect: No preserved display found for uniqueDisplayId=%s; aborting.", uniqueId);
            return;
        }
        List<ActivityManager.RunningTaskInfo> restoreIneligibleTasks = getRestoreIneligibleTasks();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(restoreIneligibleTasks, 10));
        Iterator<T> it = restoreIneligibleTasks.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it.next()).taskId));
        }
        final Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        preservedDisplayRemove.getTasks().removeIf(new Predicate() { // from class: com.android.wm.shell.fullscreen.FullscreenReconnectHandler.handlePotentialReconnect.1
            @Override // java.util.function.Predicate
            public final boolean test(Integer num) {
                return set.contains(num);
            }
        });
        if (preservedDisplayRemove.getTasks().isEmpty()) {
            logV("handlePotentialReconnect: No tasks to restore.", new Object[0]);
        } else {
            if (zIsExternalDisplay) {
                return;
            }
            restoreDisplay(i, preservedDisplayRemove);
        }
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.displayController.addDisplayWindowListener(this);
        this.shellController.addKeyguardChangeListener(this);
        this.shellController.addUserChangeListener(this);
    }

    private final void recordDesktopDisplayId(int i) {
        this.mDesktopDisplayIds.add(Integer.valueOf(i));
        logV("recordDesktopDisplayId: displayId=%d", Integer.valueOf(i));
    }

    private final void restoreDisplay(int i, PreservedDisplay preservedDisplay) {
        logV("restoreDisplay: displayId=%d, preservedDisplay=%s", Integer.valueOf(i), preservedDisplay);
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        if (displayAreaInfo == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Iterator<Integer> it = preservedDisplay.getTasks().iterator();
        while (true) {
            if (!it.hasNext()) {
                this.transitions.startTransition(6, windowContainerTransaction, null);
                return;
            }
            int iIntValue = it.next().intValue();
            TaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(iIntValue);
            if (runningTaskInfo == null) {
                RecentTasksController recentTasksController = this.recentTasksController;
                ActivityManager.RecentTaskInfo recentTaskInfoFindTaskInBackground = recentTasksController != null ? recentTasksController.findTaskInBackground(iIntValue) : null;
                if (recentTaskInfoFindTaskInBackground != null) {
                    runningTaskInfo = recentTaskInfoFindTaskInBackground;
                }
            }
            WindowContainerToken windowContainerToken = runningTaskInfo.token;
            WindowContainerToken windowContainerToken2 = displayAreaInfo.token;
            Integer topTaskId = preservedDisplay.getTopTaskId();
            windowContainerTransaction.reparent(windowContainerToken, windowContainerToken2, topTaskId != null && topTaskId.intValue() == iIntValue);
        }
    }

    public final void clearDesktopDisplayId(int i) {
        this.mDesktopDisplayIds.remove(Integer.valueOf(i));
        logV("clearDesktopDisplayId: displayId=%d", Integer.valueOf(i));
    }

    public final boolean isDesktopDisplayConnected(int i) {
        return this.mDesktopDisplayIds.contains(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        String uniqueId;
        this.rootTaskDisplayAreaOrganizer.registerListener(i, this.rootTaskDisplayAreaListener);
        Display display = this.displayController.getDisplay(i);
        if (display == null || (uniqueId = display.getUniqueId()) == null) {
            return;
        }
        logV("onDisplayAdded: displayId=%d, uniqueId=%s", Integer.valueOf(i), uniqueId);
        this.uniqueIdByDisplayId.put(Integer.valueOf(i), uniqueId);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        String strRemove = this.uniqueIdByDisplayId.remove(Integer.valueOf(i));
        clearDesktopDisplayId(i);
        logV("onDisplayRemoved: displayId=%d, uniqueId=%s", Integer.valueOf(i), strRemove);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        Map<String, Integer> allDisplaysByUniqueId;
        if (z || (allDisplaysByUniqueId = this.displayController.getAllDisplaysByUniqueId()) == null) {
            return;
        }
        Iterator<Map.Entry<String, Integer>> it = allDisplaysByUniqueId.entrySet().iterator();
        while (it.hasNext()) {
            handlePotentialReconnect(it.next().getValue().intValue(), this.shellController.getCurrentUserId(), "keyguard unlocked.");
        }
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserChanged(int i, Context context) {
        Collection<Integer> collectionValues;
        Map<String, Integer> allDisplaysByUniqueId = this.displayController.getAllDisplaysByUniqueId();
        if (allDisplaysByUniqueId == null || (collectionValues = allDisplaysByUniqueId.values()) == null) {
            return;
        }
        for (Integer num : collectionValues) {
            num.getClass();
            handlePotentialReconnect(num.intValue(), i, "user changed");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void preserveTask(int i, int i2, int i3, boolean z) {
        String str = this.uniqueIdByDisplayId.get(Integer.valueOf(i2));
        if (str == null) {
            return;
        }
        logV("preserveTask: taskId=%d, uniqueDisplayId=%s, userId=%d", Integer.valueOf(i), str, Integer.valueOf(i3));
        ArrayMap<Integer, PreservedDisplayRepository> arrayMap = this.preservedDisplaysByUser;
        Integer numValueOf = Integer.valueOf(i3);
        PreservedDisplayRepository preservedDisplayRepository = arrayMap.get(numValueOf);
        if (preservedDisplayRepository == null) {
            preservedDisplayRepository = new PreservedDisplayRepository(null, 1, 0 == true ? 1 : 0);
            arrayMap.put(numValueOf, preservedDisplayRepository);
        }
        Map<String, PreservedDisplay> preservedDisplaysByUniqueId = preservedDisplayRepository.getPreservedDisplaysByUniqueId();
        PreservedDisplay preservedDisplay = preservedDisplaysByUniqueId.get(str);
        if (preservedDisplay == null) {
            PreservedDisplay preservedDisplay2 = new PreservedDisplay(str, new ArrayList(), null, 4, null);
            preservedDisplaysByUniqueId.put(str, preservedDisplay2);
            preservedDisplay = preservedDisplay2;
        }
        PreservedDisplay preservedDisplay3 = preservedDisplay;
        preservedDisplay3.getTasks().add(Integer.valueOf(i));
        if (z) {
            preservedDisplay3.setTopTaskId(Integer.valueOf(i));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class PreservedDisplay {
        private final List<Integer> tasks;
        private Integer topTaskId;
        private final String uniqueDisplayId;

        public PreservedDisplay(String str, List<Integer> list, Integer num) {
            this.uniqueDisplayId = str;
            this.tasks = list;
            this.topTaskId = num;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PreservedDisplay copy$default(PreservedDisplay preservedDisplay, String str, List list, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = preservedDisplay.uniqueDisplayId;
            }
            if ((i & 2) != 0) {
                list = preservedDisplay.tasks;
            }
            if ((i & 4) != 0) {
                num = preservedDisplay.topTaskId;
            }
            return preservedDisplay.copy(str, list, num);
        }

        public final String component1() {
            return this.uniqueDisplayId;
        }

        public final List<Integer> component2() {
            return this.tasks;
        }

        public final Integer component3() {
            return this.topTaskId;
        }

        public final PreservedDisplay copy(String str, List<Integer> list, Integer num) {
            return new PreservedDisplay(str, list, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreservedDisplay)) {
                return false;
            }
            PreservedDisplay preservedDisplay = (PreservedDisplay) obj;
            return Intrinsics.areEqual(this.uniqueDisplayId, preservedDisplay.uniqueDisplayId) && Intrinsics.areEqual(this.tasks, preservedDisplay.tasks) && Intrinsics.areEqual(this.topTaskId, preservedDisplay.topTaskId);
        }

        public final List<Integer> getTasks() {
            return this.tasks;
        }

        public final Integer getTopTaskId() {
            return this.topTaskId;
        }

        public final String getUniqueDisplayId() {
            return this.uniqueDisplayId;
        }

        public int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.uniqueDisplayId.hashCode() * 31, 31, this.tasks);
            Integer num = this.topTaskId;
            return iM + (num == null ? 0 : num.hashCode());
        }

        public final void setTopTaskId(Integer num) {
            this.topTaskId = num;
        }

        public String toString() {
            return "PreservedDisplay(uniqueDisplayId=" + this.uniqueDisplayId + ", tasks=" + this.tasks + ", topTaskId=" + this.topTaskId + ")";
        }

        public /* synthetic */ PreservedDisplay(String str, List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i & 4) != 0 ? null : num);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class PreservedDisplayRepository {
        private final Map<String, PreservedDisplay> preservedDisplaysByUniqueId;

        public /* synthetic */ PreservedDisplayRepository(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashMap() : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PreservedDisplayRepository copy$default(PreservedDisplayRepository preservedDisplayRepository, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = preservedDisplayRepository.preservedDisplaysByUniqueId;
            }
            return preservedDisplayRepository.copy(map);
        }

        public final Map<String, PreservedDisplay> component1() {
            return this.preservedDisplaysByUniqueId;
        }

        public final PreservedDisplayRepository copy(Map<String, PreservedDisplay> map) {
            return new PreservedDisplayRepository(map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PreservedDisplayRepository) && Intrinsics.areEqual(this.preservedDisplaysByUniqueId, ((PreservedDisplayRepository) obj).preservedDisplaysByUniqueId);
        }

        public final Map<String, PreservedDisplay> getPreservedDisplaysByUniqueId() {
            return this.preservedDisplaysByUniqueId;
        }

        public int hashCode() {
            return this.preservedDisplaysByUniqueId.hashCode();
        }

        public String toString() {
            return "PreservedDisplayRepository(preservedDisplaysByUniqueId=" + this.preservedDisplaysByUniqueId + ")";
        }

        public PreservedDisplayRepository(Map<String, PreservedDisplay> map) {
            this.preservedDisplaysByUniqueId = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PreservedDisplayRepository() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }
}
