package com.android.wm.shell.desktopmode.multidesks;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.TaskInfo;
import android.app.WindowConfiguration;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.TaskAppearedInfo;
import android.window.TaskCreationParams;
import android.window.TaskPropertiesRequest;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.core.util.SparseArrayKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.Deprecated;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RootTaskDesksOrganizer implements DesksOrganizer, ShellTaskOrganizer.TaskListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "RootTaskDesksOrganizer";
    private Function1 backPressedOnDeskListener;
    private final LaunchAdjacentController launchAdjacentController;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final List<CreateDeskRequest> createDeskRootRequests = new ArrayList();
    private final SparseArray<DeskRoot> deskRootsByDeskId = new SparseArray<>();
    private final List<CreateDeskMinimizationRootRequest> createDeskMinimizationRootRequests = new ArrayList();
    private final Map<Integer, DeskMinimizationRoot> deskMinimizationRootsByDeskId = new LinkedHashMap();
    private final Set<Integer> removeDeskRootRequests = new LinkedHashSet();
    private final SparseArray<SurfaceControl> childLeashes = new SparseArray<>();
    private final List<Function1> onTaskInfoChangedListeners = new ArrayList();
    private final List<Function1> onTaskVanishedListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class CreateDeskMinimizationRootRequest {
        private final DesksOrganizer.OnCreateCallback callback;
        private final int deskId;
        private final int displayId;
        private final int rootId;

        public CreateDeskMinimizationRootRequest(int i, int i2, int i3, DesksOrganizer.OnCreateCallback onCreateCallback) {
            this.rootId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.callback = onCreateCallback;
        }

        public static /* synthetic */ CreateDeskMinimizationRootRequest copy$default(CreateDeskMinimizationRootRequest createDeskMinimizationRootRequest, int i, int i2, int i3, DesksOrganizer.OnCreateCallback onCreateCallback, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = createDeskMinimizationRootRequest.rootId;
            }
            if ((i4 & 2) != 0) {
                i2 = createDeskMinimizationRootRequest.displayId;
            }
            if ((i4 & 4) != 0) {
                i3 = createDeskMinimizationRootRequest.deskId;
            }
            if ((i4 & 8) != 0) {
                onCreateCallback = createDeskMinimizationRootRequest.callback;
            }
            return createDeskMinimizationRootRequest.copy(i, i2, i3, onCreateCallback);
        }

        public final int component1() {
            return this.rootId;
        }

        public final int component2() {
            return this.displayId;
        }

        public final int component3() {
            return this.deskId;
        }

        public final DesksOrganizer.OnCreateCallback component4() {
            return this.callback;
        }

        public final CreateDeskMinimizationRootRequest copy(int i, int i2, int i3, DesksOrganizer.OnCreateCallback onCreateCallback) {
            return new CreateDeskMinimizationRootRequest(i, i2, i3, onCreateCallback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateDeskMinimizationRootRequest)) {
                return false;
            }
            CreateDeskMinimizationRootRequest createDeskMinimizationRootRequest = (CreateDeskMinimizationRootRequest) obj;
            return this.rootId == createDeskMinimizationRootRequest.rootId && this.displayId == createDeskMinimizationRootRequest.displayId && this.deskId == createDeskMinimizationRootRequest.deskId && Intrinsics.areEqual(this.callback, createDeskMinimizationRootRequest.callback);
        }

        public final DesksOrganizer.OnCreateCallback getCallback() {
            return this.callback;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int getRootId() {
            return this.rootId;
        }

        public int hashCode() {
            return this.callback.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.rootId) * 31, 31), 31);
        }

        public String toString() {
            int i = this.rootId;
            int i2 = this.displayId;
            int i3 = this.deskId;
            DesksOrganizer.OnCreateCallback onCreateCallback = this.callback;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("CreateDeskMinimizationRootRequest(rootId=", i, i2, ", displayId=", ", deskId=");
            sbM.append(i3);
            sbM.append(", callback=");
            sbM.append(onCreateCallback);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class CreateDeskRequest {
        private final int deskId;
        private final int displayId;
        private final DesksOrganizer.OnCreateCallback onCreateCallback;
        private final Integer userId;

        public CreateDeskRequest(int i, int i2, Integer num, DesksOrganizer.OnCreateCallback onCreateCallback) {
            this.deskId = i;
            this.displayId = i2;
            this.userId = num;
            this.onCreateCallback = onCreateCallback;
        }

        public static /* synthetic */ CreateDeskRequest copy$default(CreateDeskRequest createDeskRequest, int i, int i2, Integer num, DesksOrganizer.OnCreateCallback onCreateCallback, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = createDeskRequest.deskId;
            }
            if ((i3 & 2) != 0) {
                i2 = createDeskRequest.displayId;
            }
            if ((i3 & 4) != 0) {
                num = createDeskRequest.userId;
            }
            if ((i3 & 8) != 0) {
                onCreateCallback = createDeskRequest.onCreateCallback;
            }
            return createDeskRequest.copy(i, i2, num, onCreateCallback);
        }

        public final int component1() {
            return this.deskId;
        }

        public final int component2() {
            return this.displayId;
        }

        public final Integer component3() {
            return this.userId;
        }

        public final DesksOrganizer.OnCreateCallback component4() {
            return this.onCreateCallback;
        }

        public final CreateDeskRequest copy(int i, int i2, Integer num, DesksOrganizer.OnCreateCallback onCreateCallback) {
            return new CreateDeskRequest(i, i2, num, onCreateCallback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateDeskRequest)) {
                return false;
            }
            CreateDeskRequest createDeskRequest = (CreateDeskRequest) obj;
            return this.deskId == createDeskRequest.deskId && this.displayId == createDeskRequest.displayId && Intrinsics.areEqual(this.userId, createDeskRequest.userId) && Intrinsics.areEqual(this.onCreateCallback, createDeskRequest.onCreateCallback);
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final DesksOrganizer.OnCreateCallback getOnCreateCallback() {
            return this.onCreateCallback;
        }

        public final Integer getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.deskId) * 31, 31);
            Integer num = this.userId;
            return this.onCreateCallback.hashCode() + ((iM + (num == null ? 0 : num.hashCode())) * 31);
        }

        public String toString() {
            int i = this.deskId;
            int i2 = this.displayId;
            Integer num = this.userId;
            DesksOrganizer.OnCreateCallback onCreateCallback = this.onCreateCallback;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("CreateDeskRequest(deskId=", i, i2, ", displayId=", ", userId=");
            sbM.append(num);
            sbM.append(", onCreateCallback=");
            sbM.append(onCreateCallback);
            sbM.append(")");
            return sbM.toString();
        }
    }

    public RootTaskDesksOrganizer(ShellInit shellInit, final ShellCommandHandler shellCommandHandler, ShellTaskOrganizer shellTaskOrganizer, LaunchAdjacentController launchAdjacentController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.launchAdjacentController = launchAdjacentController;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.1
            @Override // java.lang.Runnable
            public final void run() {
                ShellCommandHandler shellCommandHandler2 = shellCommandHandler;
                final RootTaskDesksOrganizer rootTaskDesksOrganizer = this;
                shellCommandHandler2.addDumpCallback(new BiConsumer() { // from class: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.1.1
                    @Override // java.util.function.BiConsumer
                    public final void accept(PrintWriter printWriter, String str) {
                        rootTaskDesksOrganizer.dump(printWriter, str);
                    }
                }, this);
            }
        }, this);
    }

    private final void addChildToDesk(int i, int i2) {
        SparseArray<DeskRoot> sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.keyAt(i3);
            DeskRoot deskRootValueAt = sparseArray.valueAt(i3);
            if (deskRootValueAt.getDeskId() == i2) {
                deskRootValueAt.getChildren().add(Integer.valueOf(i));
            } else {
                deskRootValueAt.getChildren().remove(Integer.valueOf(i));
            }
        }
        Iterator<T> it = this.deskMinimizationRootsByDeskId.values().iterator();
        while (it.hasNext()) {
            ((DeskMinimizationRoot) it.next()).getChildren().remove(Integer.valueOf(i));
        }
    }

    private final void addChildToMinimizationRoot(final int i, final int i2) {
        this.deskMinimizationRootsByDeskId.forEach(new BiConsumer() { // from class: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.addChildToMinimizationRoot.1
            @Override // java.util.function.BiConsumer
            public final void accept(Integer num, DeskMinimizationRoot deskMinimizationRoot) {
                if (deskMinimizationRoot.getDeskId() == i2) {
                    deskMinimizationRoot.getChildren().add(Integer.valueOf(i));
                } else {
                    deskMinimizationRoot.getChildren().remove(Integer.valueOf(i));
                }
            }
        });
        SparseArray<DeskRoot> sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.keyAt(i3);
            sparseArray.valueAt(i3).getChildren().remove(Integer.valueOf(i));
        }
    }

    private final void cleanUpChildTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.childLeashes.remove(runningTaskInfo.taskId);
    }

    private final void createDeskMinimizationRoot(int i, int i2, DesksOrganizer.OnCreateCallback onCreateCallback) {
        TaskAppearedInfo taskAppearedInfoCreateTask = this.shellTaskOrganizer.createTask(new TaskCreationParams.Builder().setName("MinimizedDesk_" + i2).setDisplayId(i).setWindowingMode(5).setTaskPropertiesRequest(new TaskPropertiesRequest().setReparentOnDisplayRemoval(DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue())).build(), this);
        if (taskAppearedInfoCreateTask == null) {
            logE("Failed to create minimization root for desk #%d", Integer.valueOf(i2));
        } else {
            this.createDeskMinimizationRootRequests.add(new CreateDeskMinimizationRootRequest(taskAppearedInfoCreateTask.getTaskInfo().taskId, i, i2, onCreateCallback));
        }
    }

    private final void createDeskRoot(int i, Integer num, DesksOrganizer.OnCreateCallback onCreateCallback) {
        logV("createDeskRoot in display: %d for user: %d", Integer.valueOf(i), num);
        TaskAppearedInfo taskAppearedInfoCreateTask = this.shellTaskOrganizer.createTask(new TaskCreationParams.Builder().setName("Desk").setDisplayId(i).setWindowingMode(5).setTaskPropertiesRequest(new TaskPropertiesRequest().setReparentOnDisplayRemoval(DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue())).build(), this);
        if (taskAppearedInfoCreateTask == null) {
            logE("createDeskRoot failed to create task for displayId=%d userId=%d", Integer.valueOf(i), num);
            return;
        }
        int i2 = taskAppearedInfoCreateTask.getTaskInfo().taskId;
        logV("createDeskRoot created desk root using taskId=%d", Integer.valueOf(i2));
        this.createDeskRootRequests.add(new CreateDeskRequest(i2, i, num, onCreateCallback));
        WindowContainerToken windowContainerToken = taskAppearedInfoCreateTask.getTaskInfo().token;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setInterceptBackPressedOnTaskRoot(windowContainerToken, true);
        windowContainerTransaction.setFullscreenRequestAllowMode(windowContainerToken, 2);
        windowContainerTransaction.setHandlePackageUpdateForRootContainer(windowContainerToken, true);
        if (windowContainerTransaction.isEmpty()) {
            return;
        }
        this.shellTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    private final DeskRoot firstUnassignedDesk(int i, int i2) {
        Object next;
        Sequence sequenceAsSequence = SequencesKt__SequencesKt.asSequence(SparseArrayKt.valueIterator(this.deskRootsByDeskId));
        RootTaskDesksOrganizer$$ExternalSyntheticLambda0 rootTaskDesksOrganizer$$ExternalSyntheticLambda0 = new RootTaskDesksOrganizer$$ExternalSyntheticLambda0();
        rootTaskDesksOrganizer$$ExternalSyntheticLambda0.f$0 = i2;
        VarHandle.storeStoreFence();
        Sequence sequenceFilterNot = SequencesKt___SequencesKt.filterNot(sequenceAsSequence, rootTaskDesksOrganizer$$ExternalSyntheticLambda0);
        RootTaskDesksOrganizer$$ExternalSyntheticLambda1 rootTaskDesksOrganizer$$ExternalSyntheticLambda1 = new RootTaskDesksOrganizer$$ExternalSyntheticLambda1();
        rootTaskDesksOrganizer$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Iterator<Object> it = SequencesKt___SequencesKt.filterNot(sequenceFilterNot, rootTaskDesksOrganizer$$ExternalSyntheticLambda1).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DeskRoot) next).getTaskInfo().displayId == i) {
                break;
            }
        }
        return (DeskRoot) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean firstUnassignedDesk$lambda$3(int i, DeskRoot deskRoot) {
        return deskRoot.getUsers().contains(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean firstUnassignedDesk$lambda$4(RootTaskDesksOrganizer rootTaskDesksOrganizer, DeskRoot deskRoot) {
        return rootTaskDesksOrganizer.removeDeskRootRequests.contains(Integer.valueOf(deskRoot.getDeskId()));
    }

    @VisibleForTesting
    public static /* synthetic */ void getChildLeashes$annotations() {
    }

    private final DeskMinimizationRoot getDeskMinimizationRootInChange(TransitionInfo.Change change) {
        Object next;
        Iterator<T> it = this.deskMinimizationRootsByDeskId.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DeskMinimizationRoot) next).getRootId() == getTaskId(change)) {
                break;
            }
        }
        return (DeskMinimizationRoot) next;
    }

    @VisibleForTesting
    public static /* synthetic */ void getDeskMinimizationRootsByDeskId$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getDeskRootsByDeskId$annotations() {
    }

    private final int getTaskId(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            return taskInfo.taskId;
        }
        return -1;
    }

    private final void handleTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        Object next;
        if (this.deskRootsByDeskId.contains(runningTaskInfo.parentTaskId)) {
            int i = runningTaskInfo.parentTaskId;
            int i2 = runningTaskInfo.taskId;
            logV("Task #%d appeared in desk #%d", Integer.valueOf(i2), Integer.valueOf(i));
            this.childLeashes.put(i2, surfaceControl);
            addChildToDesk(i2, i);
            return;
        }
        Iterator<T> it = this.deskMinimizationRootsByDeskId.values().iterator();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
            } else {
                Object next2 = it.next();
                if (((DeskMinimizationRoot) next2).getRootId() == runningTaskInfo.parentTaskId) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next2;
                }
            }
        }
        obj2 = null;
        DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj2;
        if (deskMinimizationRoot != null) {
            int deskId = deskMinimizationRoot.getDeskId();
            int i3 = runningTaskInfo.taskId;
            logV("Task #%d was minimized in desk #%d", Integer.valueOf(i3), Integer.valueOf(deskId));
            this.childLeashes.put(i3, surfaceControl);
            addChildToMinimizationRoot(i3, deskId);
            return;
        }
        if (this.deskRootsByDeskId.contains(runningTaskInfo.taskId)) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, "A root already exists for desk: "));
            return;
        }
        Collection<DeskMinimizationRoot> collectionValues = this.deskMinimizationRootsByDeskId.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                int rootId = ((DeskMinimizationRoot) it2.next()).getRootId();
                int i4 = runningTaskInfo.taskId;
                if (rootId == i4) {
                    Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i4, "A minimization root already exists with rootId: "));
                    return;
                }
            }
        }
        int i5 = runningTaskInfo.displayId;
        logV("Task #%d appeared in display #%d, deskRootRequests=%s minimizationRootRequests=%s", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i5), this.createDeskRootRequests, this.createDeskMinimizationRootRequests);
        Iterator<T> it3 = this.createDeskRootRequests.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            CreateDeskRequest createDeskRequest = (CreateDeskRequest) next;
            if (createDeskRequest.getDeskId() == runningTaskInfo.taskId && createDeskRequest.getDisplayId() == i5) {
                break;
            }
        }
        CreateDeskRequest createDeskRequest2 = (CreateDeskRequest) next;
        if (createDeskRequest2 != null) {
            int i6 = runningTaskInfo.taskId;
            logV("Desk #%d appeared", Integer.valueOf(i6));
            if (runningTaskInfo.getWindowingMode() != 5) {
                logWtf("Desk is not in FREEFORM mode: %s. This is illegal state. Please file a bug.", WindowConfiguration.windowingModeToString(runningTaskInfo.getWindowingMode()));
            }
            this.deskRootsByDeskId.set(i6, new DeskRoot(i6, runningTaskInfo, surfaceControl, null, createDeskRequest2.getUserId() != null ? SetsKt__SetsKt.mutableSetOf(createDeskRequest2.getUserId()) : new LinkedHashSet(), false, false, 104, null));
            this.createDeskRootRequests.remove(createDeskRequest2);
            createDeskMinimizationRoot(i5, i6, createDeskRequest2.getOnCreateCallback());
            return;
        }
        Iterator<T> it4 = this.createDeskMinimizationRootRequests.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next3 = it4.next();
            CreateDeskMinimizationRootRequest createDeskMinimizationRootRequest = (CreateDeskMinimizationRootRequest) next3;
            if (createDeskMinimizationRootRequest.getRootId() == runningTaskInfo.taskId && createDeskMinimizationRootRequest.getDisplayId() == i5) {
                obj = next3;
                break;
            }
        }
        CreateDeskMinimizationRootRequest createDeskMinimizationRootRequest2 = (CreateDeskMinimizationRootRequest) obj;
        if (createDeskMinimizationRootRequest2 == null) {
            logE("Did not find a matching desk minimization root request for task#%d in display#%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
            return;
        }
        int deskId2 = createDeskMinimizationRootRequest2.getDeskId();
        logV("Minimization container for desk #%d appeared with id=%d", Integer.valueOf(deskId2), Integer.valueOf(runningTaskInfo.taskId));
        DeskMinimizationRoot deskMinimizationRoot2 = new DeskMinimizationRoot(deskId2, runningTaskInfo, surfaceControl, null, 8, null);
        this.deskMinimizationRootsByDeskId.put(Integer.valueOf(deskId2), deskMinimizationRoot2);
        this.createDeskMinimizationRootRequests.remove(createDeskMinimizationRootRequest2);
        createDeskMinimizationRootRequest2.getCallback().onCreated(deskId2);
        hideMinimizationRoot(deskMinimizationRoot2);
    }

    private final void handleTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Object obj;
        Object next;
        if (this.deskRootsByDeskId.contains(runningTaskInfo.taskId)) {
            int i = runningTaskInfo.taskId;
            int i2 = this.deskRootsByDeskId.get(i).getTaskInfo().displayId;
            SparseArray<DeskRoot> sparseArray = this.deskRootsByDeskId;
            sparseArray.set(i, DeskRoot.copy$default(sparseArray.get(i), 0, runningTaskInfo, null, null, null, false, false, 125, null));
            logV("Desk #%d's task info changed in display#%d visible=%b children=%s", Integer.valueOf(i), Integer.valueOf(runningTaskInfo.displayId), Boolean.valueOf(runningTaskInfo.isVisible), this.deskRootsByDeskId.get(i).getChildren());
            if (runningTaskInfo.getWindowingMode() != 5) {
                logWtf("Desk is not in FREEFORM mode: %s. This is illegal state. Please file a bug.", WindowConfiguration.windowingModeToString(runningTaskInfo.getWindowingMode()));
            }
            if (i2 != runningTaskInfo.displayId) {
                logD("Desk moved from display #%d to display #%d.", Integer.valueOf(i2), Integer.valueOf(runningTaskInfo.displayId));
                return;
            }
            return;
        }
        Iterator<T> it = this.deskMinimizationRootsByDeskId.values().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((DeskMinimizationRoot) next).getRootId() == runningTaskInfo.taskId) {
                    break;
                }
            }
        }
        DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) next;
        if (deskMinimizationRoot != null) {
            this.deskMinimizationRootsByDeskId.remove(Integer.valueOf(deskMinimizationRoot.getDeskId()));
            this.deskMinimizationRootsByDeskId.put(Integer.valueOf(deskMinimizationRoot.getDeskId()), DeskMinimizationRoot.copy$default(deskMinimizationRoot, 0, runningTaskInfo, null, null, 13, null));
            logV("Minimization root for desk#%d task info changed", Integer.valueOf(deskMinimizationRoot.getDeskId()));
            return;
        }
        int i3 = runningTaskInfo.parentTaskId;
        if (this.deskRootsByDeskId.contains(i3)) {
            int i4 = runningTaskInfo.parentTaskId;
            int i5 = runningTaskInfo.taskId;
            logV("onTaskInfoChanged: Task #%d (visible=%b) appeared in desk #%d", Integer.valueOf(i5), Boolean.valueOf(runningTaskInfo.isVisible), Integer.valueOf(i4));
            addChildToDesk(i5, i4);
            return;
        }
        Iterator<T> it2 = this.deskMinimizationRootsByDeskId.values().iterator();
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (it2.hasNext()) {
                Object next2 = it2.next();
                if (((DeskMinimizationRoot) next2).getRootId() == i3) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next2;
                }
            } else if (z) {
                obj = obj2;
            }
        }
        DeskMinimizationRoot deskMinimizationRoot2 = (DeskMinimizationRoot) obj;
        if (deskMinimizationRoot2 == null) {
            logE("onTaskInfoChanged: unknown task: %d", Integer.valueOf(runningTaskInfo.taskId));
            return;
        }
        int deskId = deskMinimizationRoot2.getDeskId();
        int i6 = runningTaskInfo.taskId;
        logV("onTaskInfoChanged: Task #%d was minimized in desk #%d", Integer.valueOf(i6), Integer.valueOf(deskId));
        addChildToMinimizationRoot(i6, deskId);
    }

    private final void handleTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.deskRootsByDeskId.contains(runningTaskInfo.taskId)) {
            int i = runningTaskInfo.taskId;
            logV("Desk #%d vanished from display #%d", Integer.valueOf(i), Integer.valueOf(this.deskRootsByDeskId.get(i).getTaskInfo().displayId));
            this.deskRootsByDeskId.remove(i);
            this.removeDeskRootRequests.remove(Integer.valueOf(i));
            return;
        }
        Iterator<T> it = this.deskMinimizationRootsByDeskId.values().iterator();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (((DeskMinimizationRoot) next).getRootId() == runningTaskInfo.taskId) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            } else if (z) {
                obj = obj2;
            }
        }
        DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj;
        if (deskMinimizationRoot != null) {
            logV("Minimization root for desk %d vanished", Integer.valueOf(deskMinimizationRoot.getDeskId()));
            this.deskMinimizationRootsByDeskId.remove(Integer.valueOf(deskMinimizationRoot.getDeskId()));
            return;
        }
        SparseArray<DeskRoot> sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            if (sparseArray.valueAt(i2).getChildren().remove(Integer.valueOf(runningTaskInfo.taskId))) {
                logV("Task #%d vanished from desk #%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(iKeyAt));
                cleanUpChildTask(runningTaskInfo);
                return;
            }
        }
        for (DeskMinimizationRoot deskMinimizationRoot2 : this.deskMinimizationRootsByDeskId.values()) {
            int i3 = runningTaskInfo.taskId;
            if (deskMinimizationRoot2.getChildren().remove(Integer.valueOf(i3))) {
                logV("Task #%d vanished from minimization root of desk #%d", Integer.valueOf(i3), Integer.valueOf(deskMinimizationRoot2.getDeskId()));
                cleanUpChildTask(runningTaskInfo);
                return;
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private final void hideMinimizationRoot(DeskMinimizationRoot deskMinimizationRoot) {
        ShellTaskOrganizer shellTaskOrganizer = this.shellTaskOrganizer;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setHidden(deskMinimizationRoot.getToken(), true);
        shellTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    private final boolean isDeskRootChange(TransitionInfo.Change change) {
        return this.deskRootsByDeskId.contains(getTaskId(change));
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logWtf(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.wtf(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void minimizeTaskInner(WindowContainerTransaction windowContainerTransaction, int i, TaskInfo taskInfo, boolean z) {
        logV("minimizeTaskInner task=%d desk=%d enforceTaskInDesk=%b", Integer.valueOf(taskInfo.taskId), Integer.valueOf(i), Boolean.valueOf(z));
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Root not found for desk: "));
            return;
        }
        DeskRoot deskRoot2 = deskRoot;
        DeskMinimizationRoot deskMinimizationRoot = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
        if (deskMinimizationRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Minimization root not found for desk: "));
            return;
        }
        DeskMinimizationRoot deskMinimizationRoot2 = deskMinimizationRoot;
        int i2 = taskInfo.taskId;
        if (deskMinimizationRoot2.getChildren().contains(Integer.valueOf(i2))) {
            logV("Task #%d is already minimized in desk #%d", Integer.valueOf(i2), Integer.valueOf(i));
        } else if (!z || deskRoot2.getChildren().contains(Integer.valueOf(i2))) {
            windowContainerTransaction.reparent(taskInfo.token, deskMinimizationRoot2.getToken(), true);
        } else {
            logE("Attempted to minimize task=%d in desk=%d but it was not a child", Integer.valueOf(taskInfo.taskId), Integer.valueOf(i));
        }
    }

    public static /* synthetic */ void minimizeTaskInner$default(RootTaskDesksOrganizer rootTaskDesksOrganizer, WindowContainerTransaction windowContainerTransaction, int i, TaskInfo taskInfo, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        rootTaskDesksOrganizer.minimizeTaskInner(windowContainerTransaction, i, taskInfo, z);
    }

    private final void updateLaunchAdjacentController() {
        SparseArray<DeskRoot> sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            sparseArray.keyAt(i);
            if (sparseArray.valueAt(i).getTaskInfo().isVisible) {
                this.launchAdjacentController.setLaunchAdjacentEnabled(false);
                return;
            }
        }
        this.launchAdjacentController.setLaunchAdjacentEnabled(true);
    }

    private final void updateLaunchRoot(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Root not found for desk: "));
            return;
        }
        DeskRoot deskRoot2 = deskRoot;
        if (deskRoot2.isLaunchRootRequested() == z) {
            logD("updateLaunchRoot desk=%d launch root already set to enabled=%b", Integer.valueOf(i), Boolean.valueOf(z));
            return;
        }
        deskRoot2.setLaunchRootRequested(z);
        logD("updateLaunchRoot changing desk=%d launch root to enabled=%b", Integer.valueOf(i), Boolean.valueOf(z));
        if (z) {
            windowContainerTransaction.setLaunchRoot(deskRoot2.getTaskInfo().token, new int[]{5, 0}, new int[]{0, 1});
        } else {
            windowContainerTransaction.setLaunchRoot(deskRoot2.getTaskInfo().token, (int[]) null, (int[]) null);
        }
    }

    private final void updateTaskMoveAllowed(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        if (DesktopFirstUtilsKt.isDisplayDesktopFirst(this.rootTaskDisplayAreaOrganizer, i)) {
            return;
        }
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        if (displayAreaInfo != null) {
            windowContainerTransaction.setIsTaskMoveAllowed(displayAreaInfo.token, z);
        } else {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "DisplayAreaInfo not found for displayId="));
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void activateDesk(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        Trace.instant(32L, "RootTaskDesksOrganizer#activateDesk: " + i);
        logV("activateDesk %d", Integer.valueOf(i));
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Root not found for desk: "));
            return;
        }
        DeskRoot deskRoot2 = deskRoot;
        if (!z) {
            windowContainerTransaction.reorder(deskRoot2.getToken(), true);
        }
        updateLaunchRoot(windowContainerTransaction, i, true);
        updateTaskMoveAllowed(windowContainerTransaction, deskRoot2.getTaskInfo().displayId, true);
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(deskRoot2.getToken(), false);
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void addLaunchDeskToActivityOptions(ActivityOptions activityOptions, int i) {
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot != null) {
            activityOptions.setLaunchRootTask(deskRoot.getToken());
        } else {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Root not found for desk: "));
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void addOnDesktopTaskInfoChangedListener(Function1 function1) {
        if (this.onTaskInfoChangedListeners.contains(function1)) {
            return;
        }
        this.onTaskInfoChangedListeners.add(function1);
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void addOnDesktopTaskVanishedListener(Function1 function1) {
        if (this.onTaskVanishedListeners.contains(function1)) {
            return;
        }
        this.onTaskVanishedListeners.add(function1);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        SurfaceControl surfaceControl = this.childLeashes.get(i);
        if (surfaceControl != null) {
            builder.setParent(surfaceControl);
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void createDesk(int i, int i2, final DesksOrganizer.OnCreateCallback onCreateCallback) {
        Object next;
        logV("createDesk in displayId=%d userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        DeskRoot deskRootFirstUnassignedDesk = firstUnassignedDesk(i, i2);
        if (deskRootFirstUnassignedDesk != null) {
            deskRootFirstUnassignedDesk.getUsers().add(Integer.valueOf(i2));
            onCreateCallback.onCreated(deskRootFirstUnassignedDesk.getDeskId());
            return;
        }
        Iterator<T> it = this.createDeskRootRequests.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((CreateDeskRequest) next).getUserId() == null) {
                    break;
                }
            }
        }
        final CreateDeskRequest createDeskRequest = (CreateDeskRequest) next;
        if (createDeskRequest == null) {
            createDeskRoot(i, Integer.valueOf(i2), onCreateCallback);
        } else {
            this.createDeskRootRequests.remove(createDeskRequest);
            this.createDeskRootRequests.add(CreateDeskRequest.copy$default(createDeskRequest, 0, 0, Integer.valueOf(i2), new DesksOrganizer.OnCreateCallback() { // from class: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.createDesk.1
                @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer.OnCreateCallback
                public final void onCreated(int i3) {
                    createDeskRequest.getOnCreateCallback().onCreated(i3);
                    onCreateCallback.onCreated(i3);
                }
            }, 3, null));
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    @Deprecated
    public Integer createDeskImmediate(int i, int i2) {
        logV("createDeskImmediate in displayId=%d userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        DeskRoot deskRootFirstUnassignedDesk = firstUnassignedDesk(i, i2);
        if (deskRootFirstUnassignedDesk == null) {
            return null;
        }
        deskRootFirstUnassignedDesk.getUsers().add(Integer.valueOf(i2));
        return Integer.valueOf(deskRootFirstUnassignedDesk.getDeskId());
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void deactivateDesk(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        Trace.instant(32L, "RootTaskDesksOrganizer#deactivateDesk: " + i);
        logV("deactivateDesk %d", Integer.valueOf(i));
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            logW("Attempted to deactivate non-existent desk=%d", Integer.valueOf(i));
            return;
        }
        if (!z) {
            windowContainerTransaction.reorder(deskRoot.getTaskInfo().token, false);
        }
        updateLaunchRoot(windowContainerTransaction, i, false);
        updateTaskMoveAllowed(windowContainerTransaction, deskRoot.getTaskInfo().displayId, false);
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(deskRoot.getToken(), true);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        printWriter.println(strM + "launchAdjacentEnabled=" + this.launchAdjacentController.getLaunchAdjacentEnabled());
        printWriter.println(strM + "createDeskRootRequests=" + this.createDeskRootRequests);
        printWriter.println(strM + "removeDeskRootRequests=" + this.removeDeskRootRequests);
        printWriter.println(strM + "numOfDeskRoots=" + this.deskRootsByDeskId.size());
        printWriter.println(strM.concat("Desk Roots:"));
        SparseArray<DeskRoot> sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            DeskRoot deskRootValueAt = sparseArray.valueAt(i);
            DeskMinimizationRoot deskMinimizationRoot = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(iKeyAt));
            printWriter.println(strM + "  #" + iKeyAt + " visible=" + deskRootValueAt.getTaskInfo().isVisible);
            int i2 = deskRootValueAt.getTaskInfo().displayId;
            StringBuilder sb = new StringBuilder();
            sb.append(strM);
            sb.append("    displayId=");
            sb.append(i2);
            printWriter.println(sb.toString());
            printWriter.println(strM + "    winMode=" + WindowConfiguration.windowingModeToString(deskRootValueAt.getTaskInfo().getWindowingMode()));
            printWriter.println(strM + "    isLaunchRootRequested=" + deskRootValueAt.isLaunchRootRequested());
            printWriter.println(strM + "    children=" + deskRootValueAt.getChildren());
            printWriter.println(strM + "    users=" + deskRootValueAt.getUsers());
            if (deskMinimizationRoot != null) {
                printWriter.println(strM.concat("    minimization root:"));
                printWriter.println(strM + "      rootId=" + deskMinimizationRoot.getRootId());
                printWriter.println(strM + "      winMode=" + WindowConfiguration.windowingModeToString(deskMinimizationRoot.getTaskInfo().getWindowingMode()));
                printWriter.println(strM + "      children=" + deskMinimizationRoot.getChildren());
            } else {
                printWriter.println(strM.concat("    minimization root=null"));
            }
        }
    }

    public final SparseArray<SurfaceControl> getChildLeashes() {
        return this.childLeashes;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public Integer getDeskAtEnd(TransitionInfo.Change change) {
        Object next;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            return null;
        }
        int i = taskInfo.parentTaskId;
        if (this.deskRootsByDeskId.contains(i)) {
            return Integer.valueOf(i);
        }
        Iterator<T> it = this.deskMinimizationRootsByDeskId.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DeskMinimizationRoot) next).getRootId() == i) {
                break;
            }
        }
        DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) next;
        if (deskMinimizationRoot == null) {
            return null;
        }
        return Integer.valueOf(deskMinimizationRoot.getDeskId());
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public Integer getDeskIdFromChange(TransitionInfo.Change change) {
        if (!isDeskRootChange(change)) {
            change = null;
        }
        if (change != null) {
            return Integer.valueOf(getTaskId(change));
        }
        return null;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public Integer getDeskIdFromTaskInfo(TaskInfo taskInfo) {
        int i = taskInfo.parentTaskId;
        if (i != -1 && this.deskRootsByDeskId.contains(i)) {
            return Integer.valueOf(i);
        }
        return null;
    }

    public final Map<Integer, DeskMinimizationRoot> getDeskMinimizationRootsByDeskId() {
        return this.deskMinimizationRootsByDeskId;
    }

    public final SparseArray<DeskRoot> getDeskRootsByDeskId() {
        return this.deskRootsByDeskId;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public boolean isDeskActiveAtEnd(TransitionInfo.Change change, int i) {
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
        return taskInfo2 != null && taskInfo2.taskId == i && (taskInfo = change.getTaskInfo()) != null && taskInfo.isVisibleRequested && change.getMode() == 3;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public boolean isDeskChange(TransitionInfo.Change change, int i) {
        if (isDeskRootChange(change) && getTaskId(change) == i) {
            return true;
        }
        DeskMinimizationRoot deskMinimizationRootInChange = getDeskMinimizationRootInChange(change);
        return deskMinimizationRootInChange != null && deskMinimizationRootInChange.getDeskId() == i;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public boolean isMinimizedInDeskAtEnd(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            int i = taskInfo.parentTaskId;
            Collection<DeskMinimizationRoot> collectionValues = this.deskMinimizationRootsByDeskId.values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                return false;
            }
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((DeskMinimizationRoot) it.next()).getRootId() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public boolean isTaskInDesk(int i, int i2) {
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i2);
        if (deskRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Root not found for desk: "));
            return false;
        }
        DeskRoot deskRoot2 = deskRoot;
        DeskMinimizationRoot deskMinimizationRoot = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i2));
        if (deskMinimizationRoot != null) {
            return deskRoot2.getChildren().contains(Integer.valueOf(i)) || deskMinimizationRoot.getChildren().contains(Integer.valueOf(i));
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Minimization root not found for desk: "));
        return false;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void minimizeTask(WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo) {
        logV("minimizeTask task=%d desk=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i));
        minimizeTaskInner(windowContainerTransaction, i, runningTaskInfo, true);
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void moveDeskToDisplay(WindowContainerTransaction windowContainerTransaction, int i, int i2, boolean z) {
        logV("moveDeskToDisplay deskId=%d, displayId=%d, toTop=%b", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i2);
        if (displayAreaInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "DisplayAreaInfo not found for displayId="));
            return;
        }
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Root not found for desk: "));
            return;
        }
        DeskRoot deskRoot2 = deskRoot;
        windowContainerTransaction.reparent(deskRoot2.getToken(), displayAreaInfo.token, z);
        DeskMinimizationRoot deskMinimizationRoot = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
        if (deskMinimizationRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "Minimization root not found for desk: "));
            return;
        }
        windowContainerTransaction.reparent(deskMinimizationRoot.getToken(), displayAreaInfo.token, false);
        windowContainerTransaction.setWindowingMode(deskRoot2.getToken(), 5);
        windowContainerTransaction.setWindowingMode(deskMinimizationRoot.getToken(), 5);
        windowContainerTransaction.setDensityDpi(deskRoot2.getToken(), 0);
        windowContainerTransaction.setDensityDpi(deskMinimizationRoot.getToken(), 0);
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void moveTaskToDesk(WindowContainerTransaction windowContainerTransaction, int i, TaskInfo taskInfo, boolean z) {
        logV("moveTaskToDesk task=%d desk=%d minimized=%b", Integer.valueOf(taskInfo.taskId), Integer.valueOf(i), Boolean.valueOf(z));
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "Root not found for desk: "));
            return;
        }
        if (taskInfo instanceof ActivityManager.RecentTaskInfo) {
            windowContainerTransaction.startTask(taskInfo.taskId, DesktopModeUtils.createActivityOptionsForStartTask(i, this).toBundle());
        }
        windowContainerTransaction.setWindowingMode(taskInfo.token, 0);
        if (z) {
            minimizeTaskInner(windowContainerTransaction, i, taskInfo, false);
        } else {
            windowContainerTransaction.reparent(taskInfo.token, deskRoot.getTaskInfo().token, true).getClass();
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void onBackOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
        Function1 function1;
        if (z2 || (function1 = this.backPressedOnDeskListener) == null) {
            return;
        }
        function1.invoke(runningTaskInfo);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        handleTaskAppeared(runningTaskInfo, surfaceControl);
        updateLaunchAdjacentController();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[LOOP:0: B:16:0x0044->B:18:0x004a, LOOP_END] */
    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTaskInfoChanged(android.app.ActivityManager.RunningTaskInfo r4) {
        /*
            r3 = this;
            r3.handleTaskInfoChanged(r4)
            android.util.SparseArray<com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$DeskRoot> r0 = r3.deskRootsByDeskId
            int r1 = r4.taskId
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L54
            java.util.Map<java.lang.Integer, com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$DeskMinimizationRoot> r0 = r3.deskMinimizationRootsByDeskId
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L23
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L23
            goto L3c
        L23:
            java.util.Iterator r0 = r0.iterator()
        L27:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r0.next()
            com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$DeskMinimizationRoot r1 = (com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.DeskMinimizationRoot) r1
            int r1 = r1.getRootId()
            int r2 = r4.taskId
            if (r1 != r2) goto L27
            goto L54
        L3c:
            java.util.List<kotlin.jvm.functions.Function1> r0 = r3.onTaskInfoChangedListeners
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L44:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L54
            java.lang.Object r1 = r0.next()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r1.invoke(r4)
            goto L44
        L54:
            r3.updateLaunchAdjacentController()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.onTaskInfoChanged(android.app.ActivityManager$RunningTaskInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[LOOP:0: B:16:0x0044->B:18:0x004a, LOOP_END] */
    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTaskVanished(android.app.ActivityManager.RunningTaskInfo r4) {
        /*
            r3 = this;
            r3.handleTaskVanished(r4)
            android.util.SparseArray<com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$DeskRoot> r0 = r3.deskRootsByDeskId
            int r1 = r4.taskId
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L54
            java.util.Map<java.lang.Integer, com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$DeskMinimizationRoot> r0 = r3.deskMinimizationRootsByDeskId
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L23
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L23
            goto L3c
        L23:
            java.util.Iterator r0 = r0.iterator()
        L27:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r0.next()
            com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$DeskMinimizationRoot r1 = (com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.DeskMinimizationRoot) r1
            int r1 = r1.getRootId()
            int r2 = r4.taskId
            if (r1 != r2) goto L27
            goto L54
        L3c:
            java.util.List<kotlin.jvm.functions.Function1> r0 = r3.onTaskVanishedListeners
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L44:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L54
            java.lang.Object r1 = r0.next()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r1.invoke(r4)
            goto L44
        L54:
            r3.updateLaunchAdjacentController()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.onTaskVanished(android.app.ActivityManager$RunningTaskInfo):void");
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void removeDesk(WindowContainerTransaction windowContainerTransaction, int i, int i2) {
        logV("removeDesk %d for userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            logW("removeDesk attempted to remove non-existent desk=%d", Integer.valueOf(i));
            return;
        }
        updateLaunchRoot(windowContainerTransaction, i, false);
        deskRoot.getUsers().remove(Integer.valueOf(i2));
        if (deskRoot.getUsers().isEmpty()) {
            logD("removeDesk %d is no longer used by any users, removing it completely", Integer.valueOf(i));
            this.removeDeskRootRequests.add(Integer.valueOf(i));
            windowContainerTransaction.removeRootTask(deskRoot.getToken());
            DeskMinimizationRoot deskMinimizationRoot = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
            if (deskMinimizationRoot != null) {
                windowContainerTransaction.removeRootTask(deskMinimizationRoot.getToken());
            }
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void reorderTaskToFront(WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo) {
        logV("reorderTaskToFront task=%d desk=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i));
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "Root not found for desk: "));
            return;
        }
        if (deskRoot.getChildren().contains(Integer.valueOf(runningTaskInfo.taskId))) {
            windowContainerTransaction.reorder(runningTaskInfo.token, true, true);
            return;
        }
        DeskMinimizationRoot deskMinimizationRoot = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
        if (deskMinimizationRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Minimization root not found for desk: "));
        } else if (!deskMinimizationRoot.getChildren().contains(Integer.valueOf(runningTaskInfo.taskId))) {
            logE("Attempted to reorder task=%d in desk=%d but it was not a child", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i));
        } else {
            unminimizeTask(windowContainerTransaction, i, runningTaskInfo);
            windowContainerTransaction.reorder(runningTaskInfo.token, true, true);
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void setBackPressOnDeskListener(Function1 function1) {
        this.backPressedOnDeskListener = function1;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void unminimizeTask(WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i2 = runningTaskInfo.taskId;
        logV("unminimizeTask task=%d desk=%d", Integer.valueOf(i2), Integer.valueOf(i));
        DeskRoot deskRoot = this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Root not found for desk: "));
            return;
        }
        DeskRoot deskRoot2 = deskRoot;
        DeskMinimizationRoot deskMinimizationRoot = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
        if (deskMinimizationRoot == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Minimization root not found for desk: "));
            return;
        }
        DeskMinimizationRoot deskMinimizationRoot2 = deskMinimizationRoot;
        if (deskRoot2.getChildren().contains(Integer.valueOf(i2))) {
            logV("Task #%d is already unminimized in desk=%d", Integer.valueOf(i2), Integer.valueOf(i));
        } else if (deskMinimizationRoot2.getChildren().contains(Integer.valueOf(i2))) {
            windowContainerTransaction.reparent(runningTaskInfo.token, deskRoot2.getToken(), true);
        } else {
            logE("Attempted to unminimize task=%d in desk=%d but it was not a child", Integer.valueOf(i2), Integer.valueOf(i));
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public void warmUpDefaultDesk(int i, int i2) {
        logV("warmUpDefaultDesk in displayId=%d userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        SparseArray<DeskRoot> sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            if (sparseArray.valueAt(i3).getTaskInfo().displayId == i && !this.removeDeskRootRequests.contains(Integer.valueOf(iKeyAt))) {
                logV("warmUpDefaultDesk found existing desk root: %d, ignoring", Integer.valueOf(iKeyAt));
                return;
            }
        }
        List<CreateDeskRequest> list = this.createDeskRootRequests;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((CreateDeskRequest) it.next()).getDisplayId() == i) {
                    logV("warmUpDefaultDesk found existing request in progress, ignoring", new Object[0]);
                    return;
                }
            }
        }
        createDeskRoot(i, null, new DesksOrganizer.OnCreateCallback() { // from class: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.warmUpDefaultDesk.2
            @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer.OnCreateCallback
            public final void onCreated(int i4) {
                RootTaskDesksOrganizer.this.logV("warmUpDefaultDesk created new desk root: %d", Integer.valueOf(i4));
            }
        });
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    public final class DeskMinimizationRoot {
        private final Set<Integer> children;
        private final int deskId;
        private final SurfaceControl leash;
        private final ActivityManager.RunningTaskInfo taskInfo;
        private final WindowContainerToken token;

        public DeskMinimizationRoot(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set<Integer> set) {
            this.deskId = i;
            this.taskInfo = runningTaskInfo;
            this.leash = surfaceControl;
            this.children = set;
            this.token = runningTaskInfo.token;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DeskMinimizationRoot copy$default(DeskMinimizationRoot deskMinimizationRoot, int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = deskMinimizationRoot.deskId;
            }
            if ((i2 & 2) != 0) {
                runningTaskInfo = deskMinimizationRoot.taskInfo;
            }
            if ((i2 & 4) != 0) {
                surfaceControl = deskMinimizationRoot.leash;
            }
            if ((i2 & 8) != 0) {
                set = deskMinimizationRoot.children;
            }
            return deskMinimizationRoot.copy(i, runningTaskInfo, surfaceControl, set);
        }

        public final int component1() {
            return this.deskId;
        }

        public final ActivityManager.RunningTaskInfo component2() {
            return this.taskInfo;
        }

        public final SurfaceControl component3() {
            return this.leash;
        }

        public final Set<Integer> component4() {
            return this.children;
        }

        public final DeskMinimizationRoot copy(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set<Integer> set) {
            return new DeskMinimizationRoot(i, runningTaskInfo, surfaceControl, set);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeskMinimizationRoot)) {
                return false;
            }
            DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj;
            return this.deskId == deskMinimizationRoot.deskId && Intrinsics.areEqual(this.taskInfo, deskMinimizationRoot.taskInfo) && Intrinsics.areEqual(this.leash, deskMinimizationRoot.leash) && Intrinsics.areEqual(this.children, deskMinimizationRoot.children);
        }

        public final Set<Integer> getChildren() {
            return this.children;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final SurfaceControl getLeash() {
            return this.leash;
        }

        public final int getRootId() {
            return this.taskInfo.taskId;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public final WindowContainerToken getToken() {
            return this.token;
        }

        public int hashCode() {
            return this.children.hashCode() + ((this.leash.hashCode() + ((this.taskInfo.hashCode() + (Integer.hashCode(this.deskId) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "DeskMinimizationRoot(deskId=" + this.deskId + ", taskInfo=" + this.taskInfo + ", leash=" + this.leash + ", children=" + this.children + ")";
        }

        public /* synthetic */ DeskMinimizationRoot(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, runningTaskInfo, surfaceControl, (i2 & 8) != 0 ? new LinkedHashSet() : set);
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer
    public boolean isDeskChange(TransitionInfo.Change change) {
        return isDeskRootChange(change) || getDeskMinimizationRootInChange(change) != null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    public final class DeskRoot {
        private final Set<Integer> children;
        private final int deskId;
        private boolean isLaunchRootRequested;
        private boolean isTaskMoveAllowed;
        private final SurfaceControl leash;
        private final ActivityManager.RunningTaskInfo taskInfo;
        private final WindowContainerToken token;
        private final Set<Integer> users;

        public /* synthetic */ DeskRoot(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set set, Set set2, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, runningTaskInfo, surfaceControl, (i2 & 8) != 0 ? new LinkedHashSet() : set, (i2 & 16) != 0 ? new LinkedHashSet() : set2, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? false : z2);
        }

        public static /* synthetic */ DeskRoot copy$default(DeskRoot deskRoot, int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set set, Set set2, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = deskRoot.deskId;
            }
            if ((i2 & 2) != 0) {
                runningTaskInfo = deskRoot.taskInfo;
            }
            if ((i2 & 4) != 0) {
                surfaceControl = deskRoot.leash;
            }
            if ((i2 & 8) != 0) {
                set = deskRoot.children;
            }
            if ((i2 & 16) != 0) {
                set2 = deskRoot.users;
            }
            if ((i2 & 32) != 0) {
                z = deskRoot.isLaunchRootRequested;
            }
            if ((i2 & 64) != 0) {
                z2 = deskRoot.isTaskMoveAllowed;
            }
            boolean z3 = z;
            boolean z4 = z2;
            Set set3 = set2;
            SurfaceControl surfaceControl2 = surfaceControl;
            return deskRoot.copy(i, runningTaskInfo, surfaceControl2, set, set3, z3, z4);
        }

        public final int component1() {
            return this.deskId;
        }

        public final ActivityManager.RunningTaskInfo component2() {
            return this.taskInfo;
        }

        public final SurfaceControl component3() {
            return this.leash;
        }

        public final Set<Integer> component4() {
            return this.children;
        }

        public final Set<Integer> component5() {
            return this.users;
        }

        public final boolean component6() {
            return this.isLaunchRootRequested;
        }

        public final boolean component7() {
            return this.isTaskMoveAllowed;
        }

        public final DeskRoot copy(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set<Integer> set, Set<Integer> set2, boolean z, boolean z2) {
            return new DeskRoot(i, runningTaskInfo, surfaceControl, set, set2, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeskRoot)) {
                return false;
            }
            DeskRoot deskRoot = (DeskRoot) obj;
            return this.deskId == deskRoot.deskId && Intrinsics.areEqual(this.taskInfo, deskRoot.taskInfo) && Intrinsics.areEqual(this.leash, deskRoot.leash) && Intrinsics.areEqual(this.children, deskRoot.children) && Intrinsics.areEqual(this.users, deskRoot.users) && this.isLaunchRootRequested == deskRoot.isLaunchRootRequested && this.isTaskMoveAllowed == deskRoot.isTaskMoveAllowed;
        }

        public final Set<Integer> getChildren() {
            return this.children;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final SurfaceControl getLeash() {
            return this.leash;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public final WindowContainerToken getToken() {
            return this.token;
        }

        public final Set<Integer> getUsers() {
            return this.users;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isTaskMoveAllowed) + ChangeSize$$ExternalSyntheticOutline0.m((this.users.hashCode() + ((this.children.hashCode() + ((this.leash.hashCode() + ((this.taskInfo.hashCode() + (Integer.hashCode(this.deskId) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.isLaunchRootRequested);
        }

        public final boolean isLaunchRootRequested() {
            return this.isLaunchRootRequested;
        }

        public final boolean isTaskMoveAllowed() {
            return this.isTaskMoveAllowed;
        }

        public final void setLaunchRootRequested(boolean z) {
            this.isLaunchRootRequested = z;
        }

        public final void setTaskMoveAllowed(boolean z) {
            this.isTaskMoveAllowed = z;
        }

        public String toString() {
            int i = this.deskId;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            SurfaceControl surfaceControl = this.leash;
            Set<Integer> set = this.children;
            Set<Integer> set2 = this.users;
            boolean z = this.isLaunchRootRequested;
            boolean z2 = this.isTaskMoveAllowed;
            StringBuilder sb = new StringBuilder("DeskRoot(deskId=");
            sb.append(i);
            sb.append(", taskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", leash=");
            sb.append(surfaceControl);
            sb.append(", children=");
            sb.append(set);
            sb.append(", users=");
            sb.append(set2);
            sb.append(", isLaunchRootRequested=");
            sb.append(z);
            sb.append(", isTaskMoveAllowed=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z2);
        }

        public DeskRoot(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set<Integer> set, Set<Integer> set2, boolean z, boolean z2) {
            this.deskId = i;
            this.taskInfo = runningTaskInfo;
            this.leash = surfaceControl;
            this.children = set;
            this.users = set2;
            this.isLaunchRootRequested = z;
            this.isTaskMoveAllowed = z2;
            this.token = runningTaskInfo.token;
        }
    }
}
