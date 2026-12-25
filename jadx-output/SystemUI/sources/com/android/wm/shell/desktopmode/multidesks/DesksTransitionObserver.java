package com.android.wm.shell.desktopmode.multidesks;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesksTransitionObserver {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "DesksTransitionObserver";
    private final DesksOrganizer desksOrganizer;
    private final DesktopHomeScreenPeekController desktopHomeScreenPeekController;
    private final DesktopModeEventLogger desktopModeEventLogger;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    private final DisplayController displayController;
    private final CoroutineScope mainScope;
    private final ShellController shellController;
    private final Transitions transitions;
    private final Map<IBinder, Set<DeskTransition>> deskTransitions = new LinkedHashMap();
    private final Map<IBinder, Set<DeskTransition>> runningDesksTransitions = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeskToDeskTransition {
        private final int displayId;
        private final int fromDeskId;
        private final int toDeskId;
        private final int userId;

        public DeskToDeskTransition(int i, int i2, int i3, int i4) {
            this.displayId = i;
            this.userId = i2;
            this.fromDeskId = i3;
            this.toDeskId = i4;
        }

        public static /* synthetic */ DeskToDeskTransition copy$default(DeskToDeskTransition deskToDeskTransition, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = deskToDeskTransition.displayId;
            }
            if ((i5 & 2) != 0) {
                i2 = deskToDeskTransition.userId;
            }
            if ((i5 & 4) != 0) {
                i3 = deskToDeskTransition.fromDeskId;
            }
            if ((i5 & 8) != 0) {
                i4 = deskToDeskTransition.toDeskId;
            }
            return deskToDeskTransition.copy(i, i2, i3, i4);
        }

        public final int component1() {
            return this.displayId;
        }

        public final int component2() {
            return this.userId;
        }

        public final int component3() {
            return this.fromDeskId;
        }

        public final int component4() {
            return this.toDeskId;
        }

        public final DeskToDeskTransition copy(int i, int i2, int i3, int i4) {
            return new DeskToDeskTransition(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeskToDeskTransition)) {
                return false;
            }
            DeskToDeskTransition deskToDeskTransition = (DeskToDeskTransition) obj;
            return this.displayId == deskToDeskTransition.displayId && this.userId == deskToDeskTransition.userId && this.fromDeskId == deskToDeskTransition.fromDeskId && this.toDeskId == deskToDeskTransition.toDeskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int getFromDeskId() {
            return this.fromDeskId;
        }

        public final int getToDeskId() {
            return this.toDeskId;
        }

        public final int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return Integer.hashCode(this.toDeskId) + MonoSpline$$ExternalSyntheticOutline0.m(this.fromDeskId, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, Integer.hashCode(this.displayId) * 31, 31), 31);
        }

        public String toString() {
            return TimerSpan$$ExternalSyntheticOutline0.m(this.fromDeskId, this.toDeskId, ", toDeskId=", ")", FloatList$$ExternalSyntheticOutline0.m("DeskToDeskTransition(displayId=", this.displayId, this.userId, ", userId=", ", fromDeskId="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver$handleIndependentDeskTransitionIfNeeded$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ WindowContainerTransaction $wct;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(WindowContainerTransaction windowContainerTransaction, Continuation continuation) {
            super(2, continuation);
            this.$wct = windowContainerTransaction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesksTransitionObserver.this.new AnonymousClass2(this.$wct, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DesksTransitionObserver.this.transitions.startTransition(6, this.$wct, null);
            return Unit.INSTANCE;
        }
    }

    public DesksTransitionObserver(DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, Transitions transitions, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, @ShellMainThread CoroutineScope coroutineScope, DesktopModeEventLogger desktopModeEventLogger, ShellController shellController, DisplayController displayController, DesktopHomeScreenPeekController desktopHomeScreenPeekController) {
        this.desktopUserRepositories = desktopUserRepositories;
        this.desksOrganizer = desksOrganizer;
        this.transitions = transitions;
        this.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
        this.mainScope = coroutineScope;
        this.desktopModeEventLogger = desktopModeEventLogger;
        this.shellController = shellController;
        this.displayController = displayController;
        this.desktopHomeScreenPeekController = desktopHomeScreenPeekController;
    }

    private final List<TransitionInfo.Change> deskChanges(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            DesksOrganizer desksOrganizer = this.desksOrganizer;
            change.getClass();
            if (desksOrganizer.isDeskChange(change)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<TransitionInfo.Change> desktopTaskInFullImmersiveChanges(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            if (((TransitionInfo.Change) obj).getTaskInfo() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            TransitionInfo.Change change = (TransitionInfo.Change) obj2;
            DesksOrganizer desksOrganizer = this.desksOrganizer;
            change.getClass();
            if (desksOrganizer.getDeskAtEnd(change) != null) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            if (((TransitionInfo.Change) obj3).getMode() == 6) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj4;
            DisplayLayout displayLayout = this.displayController.getDisplayLayout(change2.getEndDisplayId());
            Rect rect = displayLayout != null ? new Rect(0, 0, displayLayout.width(), displayLayout.height()) : null;
            if (rect != null && Intrinsics.areEqual(change2.getEndAbsBounds(), rect)) {
                arrayList4.add(obj4);
            }
        }
        return arrayList4;
    }

    private final List<TransitionInfo.Change> desktopWallpaperChanges(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            WindowContainerToken token = this.desktopWallpaperActivityTokenProvider.getToken(change.getEndDisplayId());
            if (token != null && Intrinsics.areEqual(change.getContainer(), token)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void handleAddTaskToDesk(DeskTransition.AddTaskToDesk addTaskToDesk) {
        logD("handleAddTaskToDesk: %s", addTaskToDesk);
        DesktopRepository profile = this.desktopUserRepositories.getProfile(addTaskToDesk.getUserId());
        profile.addTaskToDesk(addTaskToDesk.getDisplayId(), addTaskToDesk.getDeskId(), addTaskToDesk.getTaskId(), !addTaskToDesk.getMinimized(), addTaskToDesk.getTaskBounds());
        if (addTaskToDesk.getMinimized()) {
            profile.minimizeTaskInDesk(addTaskToDesk.getDisplayId(), addTaskToDesk.getDeskId(), addTaskToDesk.getTaskId());
        }
    }

    private final void handleChangeDeskDisplay(DeskTransition.ChangeDeskDisplay changeDeskDisplay) {
        logD("handleChangeDeskDisplay: %s", changeDeskDisplay);
        int deskId = changeDeskDisplay.getDeskId();
        Iterator<T> it = this.desktopUserRepositories.getRepositoriesWithDeskId(deskId).iterator();
        while (it.hasNext()) {
            ((DesktopRepository) it.next()).onDeskDisplayChanged(deskId, changeDeskDisplay.getDisplayId(), changeDeskDisplay.getUniqueDisplayId());
        }
    }

    private final void handleDeactivateDeskTransition(TransitionInfo transitionInfo, DeskTransition.DeactivateDesk deactivateDesk) {
        List<TransitionInfo.Change> listEmptyList;
        logD("handleDeactivateDeskTransition: %s", deactivateDesk);
        DesktopRepository profile = this.desktopUserRepositories.getProfile(deactivateDesk.getUserId());
        Function0 runOnTransitEnd = deactivateDesk.getRunOnTransitEnd();
        if (runOnTransitEnd != null) {
            runOnTransitEnd.invoke();
        }
        if (transitionInfo == null || (listEmptyList = transitionInfo.getChanges()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = false;
        for (TransitionInfo.Change change : listEmptyList) {
            DesksOrganizer desksOrganizer = this.desksOrganizer;
            change.getClass();
            if (desksOrganizer.isDeskChange(change, deactivateDesk.getDeskId())) {
                z = true;
            }
        }
        if (!z) {
            logD("Deactivating desk without transition change", new Object[0]);
        }
        if (deactivateDesk.getSwitchingUser()) {
            logD("Skipping repository deactivation because this is a user-switch", new Object[0]);
        } else {
            profile.setDeskInactive(deactivateDesk.getDeskId());
            this.desktopModeEventLogger.logPendingSessionExit(deactivateDesk.getDeskId(), deactivateDesk.getExitReason());
        }
    }

    private final void handleDeskTransition(TransitionInfo transitionInfo, DeskTransition deskTransition) {
        Object next;
        Object next2;
        Configuration configuration;
        WindowConfiguration windowConfiguration;
        ActivityManager.RunningTaskInfo taskInfo;
        logD("Desk transition ready: %s", deskTransition);
        DesktopRepository profile = this.desktopUserRepositories.getProfile(deskTransition.getUserId());
        Object obj = null;
        if (deskTransition instanceof DeskTransition.RemoveDesk) {
            DeskTransition.RemoveDesk removeDesk = (DeskTransition.RemoveDesk) deskTransition;
            int deskId = removeDesk.getDeskId();
            int displayId = removeDesk.getDisplayId();
            Function0 runOnTransitEnd = removeDesk.getRunOnTransitEnd();
            if (runOnTransitEnd != null) {
                runOnTransitEnd.invoke();
            }
            if (profile.isDeskActive(removeDesk.getDeskId())) {
                this.desktopModeEventLogger.logPendingSessionExit(deskId, removeDesk.getExitReason());
            }
            DesktopRepository.removeDesk$default(profile, removeDesk.getDeskId(), false, 2, null);
            boolean z = profile.getNumberOfDesks(displayId) == 0;
            OnDeskRemovedListener onDeskRemovedListener = removeDesk.getOnDeskRemovedListener();
            if (onDeskRemovedListener != null) {
                onDeskRemovedListener.onDeskRemoved(displayId, deskId, removeDesk.getUserId(), z);
                return;
            }
            return;
        }
        if (deskTransition instanceof DeskTransition.ActivateDesk) {
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next3 = it.next();
                TransitionInfo.Change change = (TransitionInfo.Change) next3;
                DesksOrganizer desksOrganizer = this.desksOrganizer;
                change.getClass();
                if (desksOrganizer.isDeskActiveAtEnd(change, ((DeskTransition.ActivateDesk) deskTransition).getDeskId())) {
                    obj = next3;
                    break;
                }
            }
            if (((TransitionInfo.Change) obj) == null) {
                logD("Activating desk without transition change", new Object[0]);
            }
            DeskTransition.ActivateDesk activateDesk = (DeskTransition.ActivateDesk) deskTransition;
            profile.setActiveDesk(activateDesk.getDisplayId(), activateDesk.getDeskId());
            this.desktopModeEventLogger.logSessionEnter(activateDesk.getDeskId(), activateDesk.getEnterReason());
            Function0 runOnTransitEnd2 = activateDesk.getRunOnTransitEnd();
            if (runOnTransitEnd2 != null) {
                runOnTransitEnd2.invoke();
                return;
            }
            return;
        }
        if (!(deskTransition instanceof DeskTransition.ActivateDeskWithTask)) {
            if (deskTransition instanceof DeskTransition.DeactivateDesk) {
                handleDeactivateDeskTransition(transitionInfo, (DeskTransition.DeactivateDesk) deskTransition);
                return;
            }
            if (deskTransition instanceof DeskTransition.ChangeDeskDisplay) {
                handleChangeDeskDisplay((DeskTransition.ChangeDeskDisplay) deskTransition);
                return;
            }
            if (deskTransition instanceof DeskTransition.RemoveDisplay) {
                handleRemoveDisplay((DeskTransition.RemoveDisplay) deskTransition);
                return;
            } else if (deskTransition instanceof DeskTransition.AddTaskToDesk) {
                handleAddTaskToDesk((DeskTransition.AddTaskToDesk) deskTransition);
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        DeskTransition.ActivateDeskWithTask activateDeskWithTask = (DeskTransition.ActivateDeskWithTask) deskTransition;
        int deskId2 = activateDeskWithTask.getDeskId();
        Iterator it2 = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            TransitionInfo.Change change2 = (TransitionInfo.Change) next;
            DesksOrganizer desksOrganizer2 = this.desksOrganizer;
            change2.getClass();
            if (desksOrganizer2.isDeskChange(change2, deskId2)) {
                break;
            }
        }
        TransitionInfo.Change change3 = (TransitionInfo.Change) next;
        if (change3 != null) {
            ActivityManager.RunningTaskInfo taskInfo2 = change3.getTaskInfo();
            int i = taskInfo2 != null ? taskInfo2.displayId : -1;
            if (i != activateDeskWithTask.getDisplayId()) {
                logW("ActivateDeskWithTask: expected displayId=%d but got displayId=%d", Integer.valueOf(activateDeskWithTask.getDisplayId()), Integer.valueOf(i));
            }
            profile.setActiveDesk(activateDeskWithTask.getDisplayId(), activateDeskWithTask.getDeskId());
            this.desktopModeEventLogger.logSessionEnter(activateDeskWithTask.getDeskId(), activateDeskWithTask.getEnterReason());
        } else {
            logW("ActivateDeskWithTask: did not find desk change", new Object[0]);
        }
        Iterator it3 = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            TransitionInfo.Change change4 = (TransitionInfo.Change) next2;
            ActivityManager.RunningTaskInfo taskInfo3 = change4.getTaskInfo();
            if (taskInfo3 != null && taskInfo3.taskId == activateDeskWithTask.getEnterTaskId() && (taskInfo = change4.getTaskInfo()) != null && taskInfo.isVisibleRequested) {
                Integer deskAtEnd = this.desksOrganizer.getDeskAtEnd(change4);
                int deskId3 = activateDeskWithTask.getDeskId();
                if (deskAtEnd != null && deskAtEnd.intValue() == deskId3) {
                    break;
                }
            }
        }
        TransitionInfo.Change change5 = (TransitionInfo.Change) next2;
        if (change5 != null) {
            int displayId2 = activateDeskWithTask.getDisplayId();
            int deskId4 = activateDeskWithTask.getDeskId();
            int enterTaskId = activateDeskWithTask.getEnterTaskId();
            ActivityManager.RunningTaskInfo taskInfo4 = change5.getTaskInfo();
            profile.addTaskToDesk(displayId2, deskId4, enterTaskId, true, (taskInfo4 == null || (configuration = taskInfo4.configuration) == null || (windowConfiguration = configuration.windowConfiguration) == null) ? null : windowConfiguration.getBounds());
        } else {
            logW("ActivateDeskWithTask: did not find task change", new Object[0]);
        }
        Function0 runOnTransitEnd3 = activateDeskWithTask.getRunOnTransitEnd();
        if (runOnTransitEnd3 != null) {
            runOnTransitEnd3.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleIndependentDeskTransitionIfNeeded(android.window.TransitionInfo r19) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver.handleIndependentDeskTransitionIfNeeded(android.window.TransitionInfo):void");
    }

    private final void handleRemoveDisplay(DeskTransition.RemoveDisplay removeDisplay) {
        logD("handleRemoveDisplay: %s", removeDisplay);
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        DesksTransitionObserver$$ExternalSyntheticLambda0 desksTransitionObserver$$ExternalSyntheticLambda0 = new DesksTransitionObserver$$ExternalSyntheticLambda0();
        desksTransitionObserver$$ExternalSyntheticLambda0.f$0 = removeDisplay;
        VarHandle.storeStoreFence();
        desktopUserRepositories.forAllRepositories(desksTransitionObserver$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleRemoveDisplay$lambda$12(DeskTransition.RemoveDisplay removeDisplay, DesktopRepository desktopRepository) {
        desktopRepository.removeDisplay(removeDisplay.getDisplayId());
        return Unit.INSTANCE;
    }

    private final boolean isOpeningOrToTop(TransitionInfo.Change change) {
        return TransitionUtil.isOpeningMode(change.getMode()) || isToTop(change);
    }

    private final boolean isRecentsType(TransitionInfo transitionInfo) {
        return transitionInfo.getType() == 1021 || transitionInfo.getType() == 1022;
    }

    private final boolean isToBack(TransitionInfo.Change change) {
        return change.getMode() == 4;
    }

    private final boolean isToTop(TransitionInfo.Change change) {
        return change.getMode() == 3 || change.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final List<TransitionInfo.Change> taskChanges(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) obj).getTaskInfo();
            Integer numValueOf = taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null;
            if (numValueOf != null && numValueOf.intValue() != -1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void addPendingTransition(DeskTransition deskTransition) {
        Set<DeskTransition> linkedHashSet = this.deskTransitions.get(deskTransition.getToken());
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        linkedHashSet.add(deskTransition);
        this.deskTransitions.put(deskTransition.getToken(), linkedHashSet);
        logD("Added pending desk transition: %s", deskTransition);
    }

    public final DeskToDeskTransition findDeskToDeskTransition(IBinder iBinder) {
        Object next;
        Object next2;
        int deskId;
        int displayId;
        Set<DeskTransition> set = this.runningDesksTransitions.get(iBinder);
        if (set == null) {
            return null;
        }
        Set<DeskTransition> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((DeskTransition) it.next()).getUserId()));
        }
        if (CollectionsKt___CollectionsKt.distinct(arrayList).size() > 1) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : set2) {
            DeskTransition deskTransition = (DeskTransition) obj;
            if ((deskTransition instanceof DeskTransition.ActivateDesk) || (deskTransition instanceof DeskTransition.ActivateDeskWithTask) || (deskTransition instanceof DeskTransition.DeactivateDesk)) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            DeskTransition deskTransition2 = (DeskTransition) obj2;
            if (deskTransition2 instanceof DeskTransition.ActivateDesk) {
                displayId = ((DeskTransition.ActivateDesk) deskTransition2).getDisplayId();
            } else if (deskTransition2 instanceof DeskTransition.ActivateDeskWithTask) {
                displayId = ((DeskTransition.ActivateDeskWithTask) deskTransition2).getDisplayId();
            } else {
                if (!(deskTransition2 instanceof DeskTransition.DeactivateDesk)) {
                    JobSupport$$ExternalSyntheticBUOutline0.m(deskTransition2, "Unexpected transition type: ");
                    return null;
                }
                displayId = ((DeskTransition.DeactivateDesk) deskTransition2).getDisplayId();
            }
            Integer numValueOf = Integer.valueOf(displayId);
            Object arrayList3 = linkedHashMap.get(numValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList3);
            }
            ((List) arrayList3).add(deskTransition2);
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (((DeskTransition) next) instanceof DeskTransition.DeactivateDesk) {
                    break;
                }
            }
            DeskTransition.DeactivateDesk deactivateDesk = next instanceof DeskTransition.DeactivateDesk ? (DeskTransition.DeactivateDesk) next : null;
            if (deactivateDesk != null) {
                Iterator it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                    DeskTransition deskTransition3 = (DeskTransition) next2;
                    if ((deskTransition3 instanceof DeskTransition.ActivateDeskWithTask) || (deskTransition3 instanceof DeskTransition.ActivateDesk)) {
                        break;
                    }
                }
                DeskTransition deskTransition4 = (DeskTransition) next2;
                if (deskTransition4 == null) {
                    continue;
                } else {
                    int deskId2 = deactivateDesk.getDeskId();
                    if (!(deskTransition4 instanceof DeskTransition.ActivateDesk)) {
                        if (!(deskTransition4 instanceof DeskTransition.ActivateDeskWithTask)) {
                            JobSupport$$ExternalSyntheticBUOutline0.m(deskTransition4, "Unexpected transition type: ");
                            break;
                        }
                        deskId = ((DeskTransition.ActivateDeskWithTask) deskTransition4).getDeskId();
                    } else {
                        deskId = ((DeskTransition.ActivateDesk) deskTransition4).getDeskId();
                    }
                    if (deskId2 != deskId) {
                        return new DeskToDeskTransition(iIntValue, deactivateDesk.getUserId(), deskId2, deskId);
                    }
                }
            }
        }
        return null;
    }

    public final void onTransitionFinished(IBinder iBinder) {
        this.runningDesksTransitions.remove(iBinder);
        Set<DeskTransition> setRemove = this.deskTransitions.remove(iBinder);
        if (setRemove != null) {
            for (DeskTransition deskTransition : setRemove) {
                if (deskTransition instanceof DeskTransition.DeactivateDesk) {
                    handleDeactivateDeskTransition(null, (DeskTransition.DeactivateDesk) deskTransition);
                } else {
                    logW("Unexpected desk transition finished without being handled: %s", deskTransition);
                }
            }
        }
    }

    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        Set<DeskTransition> setRemove = this.deskTransitions.remove(iBinder);
        if (setRemove != null) {
            Set<DeskTransition> linkedHashSet = this.deskTransitions.get(iBinder2);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            Set<DeskTransition> set = setRemove;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((DeskTransition) it.next()).copyWithToken(iBinder2));
            }
            linkedHashSet.addAll(arrayList);
            this.deskTransitions.put(iBinder2, linkedHashSet);
        }
        Set<DeskTransition> setRemove2 = this.runningDesksTransitions.remove(iBinder);
        if (setRemove2 != null) {
            Set<DeskTransition> linkedHashSet2 = this.runningDesksTransitions.get(iBinder2);
            if (linkedHashSet2 == null) {
                linkedHashSet2 = new LinkedHashSet<>();
            }
            Set<DeskTransition> set2 = setRemove2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
            Iterator<T> it2 = set2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((DeskTransition) it2.next()).copyWithToken(iBinder2));
            }
            linkedHashSet2.addAll(arrayList2);
            this.runningDesksTransitions.put(iBinder2, linkedHashSet2);
        }
    }

    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo) {
        String str = Trace.isTagEnabled(32L) ? "DesksTransitionObserver#onTransitionReady" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            Set<DeskTransition> setRemove = this.deskTransitions.remove(iBinder);
            if (setRemove != null) {
                Iterator<T> it = setRemove.iterator();
                while (it.hasNext()) {
                    handleDeskTransition(transitionInfo, (DeskTransition) it.next());
                }
            }
            Set<DeskTransition> set = setRemove;
            if (set == null || set.isEmpty()) {
                handleIndependentDeskTransitionIfNeeded(transitionInfo);
            } else {
                this.runningDesksTransitions.put(iBinder, setRemove);
            }
            if (z) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
