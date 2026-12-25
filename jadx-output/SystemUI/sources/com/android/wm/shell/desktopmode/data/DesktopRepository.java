package com.android.wm.shell.desktopmode.data;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Slog;
import android.util.SparseArray;
import android.window.DesktopModeFlags;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.core.util.SparseArrayKt;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import androidx.navigationevent.NavigationEventProcessor$$ExternalSyntheticBUOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.wm.shell.common.WorkSerializer;
import com.android.wm.shell.desktopmode.DisplayDeskState;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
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
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopRepository {
    public static final Companion Companion = new Companion(null);
    public static final int INVALID_DESK_ID = -1;
    private static final String TAG = "DesktopRepository";
    private final CoroutineScope bgCoroutineScope;
    private final DesktopConfig desktopConfig;
    private Executor desktopGestureExclusionExecutor;
    private Consumer<Region> desktopGestureExclusionListener;
    private final CoroutineScope mainCoroutineScope;
    private final DesktopPersistentRepository persistentRepository;
    private final WorkSerializer persistentUpdateQueue;
    private final int userId;
    private final ArrayMap<DeskChangeListener, Executor> deskChangeListeners = new ArrayMap<>();
    private final ArraySet<ActiveTasksListener> activeTasksListeners = new ArraySet<>();
    private final ArrayMap<VisibleTasksListener, Executor> visibleTasksListeners = new ArrayMap<>();
    private final SparseArray<Region> desktopExclusionRegions = new SparseArray<>();
    private final SparseArray<Rect> boundsBeforeSnapOrMaximizeByTaskId = new SparseArray<>();
    private final SparseArray<Rect> boundsBeforeMinimizeByTaskId = new SparseArray<>();
    private final SparseArray<Rect> boundsBeforeFullImmersiveByTaskId = new SparseArray<>();
    private final ArrayMap<String, RectF> rememberedBoundsRatioByPackageName = new ArrayMap<>();
    private final ArrayMap<String, DesktopDisplay> preservedDisplaysByUniqueId = new ArrayMap<>();
    private final DesktopData desktopData = new MultiDesktopData();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ActiveTasksListener {
        default void onActiveTasksChanged(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface DeskChangeListener {
        void onActiveDeskChanged(int i, int i2, int i3);

        void onCanCreateDesksChanged(boolean z);

        void onDeskAdded(int i, int i2);

        void onDeskRemoved(int i, int i2);

        void onTaskAppearingInDesk(int i, int i2, int i3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface DesktopData {
        void addDesk(int i, Desk desk);

        void createDesk(int i, int i2, String str, boolean z);

        Sequence desksSequence();

        Sequence desksSequence(int i);

        void forAllDesks(int i, Function1 function1);

        void forAllDesks(Function1 function1);

        void forAllDesks(Function2 function2);

        Desk getActiveDesk(int i);

        Set<Desk> getAllActiveDesks();

        Desk getDefaultDesk(int i);

        Desk getDesk(int i);

        int getDisplayForDesk(int i);

        int getNumberOfDesks();

        int getNumberOfDesks(int i);

        List<Desk> getOrderedDesks(int i);

        void remove(int i);

        void removeDisplay(int i);

        void setActiveDesk(int i, int i2);

        void setDeskInactive(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PreservedTiledAppData {
        private final Integer leftTiledTask;
        private final Integer rightTiledTask;

        public PreservedTiledAppData(Integer num, Integer num2) {
            this.leftTiledTask = num;
            this.rightTiledTask = num2;
        }

        public static /* synthetic */ PreservedTiledAppData copy$default(PreservedTiledAppData preservedTiledAppData, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = preservedTiledAppData.leftTiledTask;
            }
            if ((i & 2) != 0) {
                num2 = preservedTiledAppData.rightTiledTask;
            }
            return preservedTiledAppData.copy(num, num2);
        }

        public final Integer component1() {
            return this.leftTiledTask;
        }

        public final Integer component2() {
            return this.rightTiledTask;
        }

        public final PreservedTiledAppData copy(Integer num, Integer num2) {
            return new PreservedTiledAppData(num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreservedTiledAppData)) {
                return false;
            }
            PreservedTiledAppData preservedTiledAppData = (PreservedTiledAppData) obj;
            return Intrinsics.areEqual(this.leftTiledTask, preservedTiledAppData.leftTiledTask) && Intrinsics.areEqual(this.rightTiledTask, preservedTiledAppData.rightTiledTask);
        }

        public final Integer getLeftTiledTask() {
            return this.leftTiledTask;
        }

        public final Integer getRightTiledTask() {
            return this.rightTiledTask;
        }

        public int hashCode() {
            Integer num = this.leftTiledTask;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.rightTiledTask;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            return "PreservedTiledAppData(leftTiledTask=" + this.leftTiledTask + ", rightTiledTask=" + this.rightTiledTask + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface VisibleTasksListener {
        default void onTasksVisibilityChanged(int i, int i2) {
        }
    }

    public DesktopRepository(DesktopPersistentRepository desktopPersistentRepository, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, int i, DesktopConfig desktopConfig) {
        this.persistentRepository = desktopPersistentRepository;
        this.mainCoroutineScope = coroutineScope;
        this.bgCoroutineScope = coroutineScope2;
        this.userId = i;
        this.desktopConfig = desktopConfig;
        this.persistentUpdateQueue = new WorkSerializer(coroutineScope, 0, null, 6, null);
    }

    private final void addActiveTaskToDesk(int i, int i2, int i3) {
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Did not find desk: "));
            return;
        }
        removeActiveTask(i3, Integer.valueOf(i2));
        if (!desk.getActiveTasks().add(Integer.valueOf(i3))) {
            logD("Active task=%d already added, displayId=%d, deskId=%d", Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            if (desk.getTransientDesk()) {
                return;
            }
            updateActiveTasksListeners(i);
            updateTaskAppearedInDeskListeners(i3, i, i2);
        }
    }

    public static /* synthetic */ void addDesk$default(DesktopRepository desktopRepository, int i, int i2, String str, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str = null;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        desktopRepository.addDesk(i, i2, str, z);
    }

    private final void addOrMoveTaskToTopOfDesk(int i, int i2, int i3) {
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i2, "Could not find desk: "));
            return;
        }
        Rect rect = new Rect();
        if (!desk.getTransientDesk()) {
            DesktopData desktopData = this.desktopData;
            DesktopRepository$$ExternalSyntheticLambda6 desktopRepository$$ExternalSyntheticLambda6 = new DesktopRepository$$ExternalSyntheticLambda6(1);
            desktopRepository$$ExternalSyntheticLambda6.f$0 = i3;
            desktopRepository$$ExternalSyntheticLambda6.f$1 = rect;
            VarHandle.storeStoreFence();
            desktopData.forAllDesks(desktopRepository$$ExternalSyntheticLambda6);
        }
        desk.getFreeformTasksInZOrder().add(0, Integer.valueOf(i3));
        if (!rect.isEmpty()) {
            desk.getBoundsByTaskId().put(Integer.valueOf(i3), rect);
        }
        if (!desk.getTransientDesk() && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            updatePersistentRepository(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addOrMoveTaskToTopOfDesk$lambda$57(int i, Rect rect, int i2, Desk desk) {
        desk.getFreeformTasksInZOrder().remove(Integer.valueOf(i));
        Rect rect2 = desk.getBoundsByTaskId().get(Integer.valueOf(i));
        if (rect2 != null) {
            rect.set(rect2);
        }
        return Unit.INSTANCE;
    }

    private final Region calculateDesktopExclusionRegion() {
        logD("calculateDesktopExclusionRegion: desktopExclusionRegions=%s", this.desktopExclusionRegions);
        Region region = new Region();
        Iterator<Object> it = SequencesKt___SequencesKt.filter(SequencesKt__SequencesKt.asSequence(SparseArrayKt.valueIterator(this.desktopExclusionRegions)), new Function1() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$calculateDesktopExclusionRegion$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof Region);
            }
        }).iterator();
        while (it.hasNext()) {
            region.op((Region) it.next(), Region.Op.UNION);
        }
        return region;
    }

    private final boolean canCreateDesks() {
        int maxDeskLimit = this.desktopConfig.getMaxDeskLimit();
        return maxDeskLimit == 0 || maxDeskLimit > this.desktopData.getNumberOfDesks();
    }

    private final Sequence desksSequence() {
        return this.desktopData.desksSequence();
    }

    private final void dumpDesktopTaskData(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        Sequence sequenceDesksSequence = this.desktopData.desksSequence();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceDesksSequence) {
            Integer numValueOf = Integer.valueOf(((Desk) obj).getDisplayId());
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            Integer numValueOf2 = Integer.valueOf(iIntValue);
            Desk activeDesk = this.desktopData.getActiveDesk(iIntValue);
            arrayList2.add(new Triple(numValueOf2, activeDesk != null ? Integer.valueOf(activeDesk.getDeskId()) : null, list));
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            Triple triple = (Triple) obj2;
            int iIntValue2 = ((Number) triple.component1()).intValue();
            Integer num = (Integer) triple.component2();
            List<Desk> list2 = (List) triple.component3();
            printWriter.println(str + "Display #" + iIntValue2 + UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            printWriter.println(strM + "numOfDesks=" + list2.size());
            printWriter.println(strM + "activeDesk=" + num);
            printWriter.println(strM.concat("desks:"));
            String strConcat = strM.concat("  ");
            for (Desk desk : list2) {
                printWriter.println(strConcat + "Desk #" + desk.getDeskId() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                printWriter.print(strConcat.concat("  activeTasks="));
                printWriter.println(DesktopRepositoryKt.toDumpString(desk.getActiveTasks()));
                printWriter.print(strConcat.concat("  visibleTasks="));
                printWriter.println(DesktopRepositoryKt.toDumpString(desk.getVisibleTasks()));
                printWriter.print(strConcat.concat("  freeformTasksInZOrder="));
                printWriter.println(DesktopRepositoryKt.toDumpString(desk.getFreeformTasksInZOrder()));
                printWriter.print(strConcat.concat("  minimizedTasks="));
                printWriter.println(DesktopRepositoryKt.toDumpString(desk.getMinimizedTasks()));
                printWriter.print(strConcat.concat("  fullImmersiveTaskId="));
                printWriter.println(desk.getFullImmersiveTaskId());
                printWriter.print(strConcat.concat("  topTransparentFullscreenTaskData="));
                printWriter.println(desk.getTopTransparentFullscreenTaskData());
            }
        }
    }

    private final Desk getDefaultDesk(int i) {
        return this.desktopData.getDefaultDesk(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Integer getDisplayIdForTask(int i) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        DesktopData desktopData = this.desktopData;
        DesktopRepository$$ExternalSyntheticLambda6 desktopRepository$$ExternalSyntheticLambda6 = new DesktopRepository$$ExternalSyntheticLambda6(0);
        desktopRepository$$ExternalSyntheticLambda6.f$0 = i;
        desktopRepository$$ExternalSyntheticLambda6.f$1 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        desktopData.forAllDesks(desktopRepository$$ExternalSyntheticLambda6);
        if (ref$ObjectRef.element == 0) {
            logW("No display id found for task: taskId=%d", Integer.valueOf(i));
        }
        return (Integer) ref$ObjectRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Integer] */
    public static final Unit getDisplayIdForTask$lambda$60(int i, Ref$ObjectRef ref$ObjectRef, int i2, Desk desk) {
        if (desk.getActiveTasks().contains(Integer.valueOf(i))) {
            ref$ObjectRef.element = Integer.valueOf(i2);
        }
        return Unit.INSTANCE;
    }

    private final int getVisibleTaskCountInDesk(int i) {
        ArraySet<Integer> visibleTasks;
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || (visibleTasks = desk.getVisibleTasks()) == null) {
            return 0;
        }
        return visibleTasks.size();
    }

    public static /* synthetic */ boolean isOnlyVisibleNonClosingTask$default(DesktopRepository desktopRepository, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        return desktopRepository.isOnlyVisibleNonClosingTask(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s(%d): ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.add(TAG);
        spreadBuilder.add(Integer.valueOf(this.userId));
        spreadBuilder.addSpread(objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s(%d): ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.add(TAG);
        spreadBuilder.add(Integer.valueOf(this.userId));
        spreadBuilder.addSpread(objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s(%d): ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.add(TAG);
        spreadBuilder.add(Integer.valueOf(this.userId));
        spreadBuilder.addSpread(objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    private final void notifyDesktopGestureExclusionListener() {
        Executor executor = this.desktopGestureExclusionExecutor;
        final Consumer<Region> consumer = this.desktopGestureExclusionListener;
        if (executor == null || consumer == null) {
            return;
        }
        final Region regionCalculateDesktopExclusionRegion = calculateDesktopExclusionRegion();
        executor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository.notifyDesktopGestureExclusionListener.1
            @Override // java.lang.Runnable
            public final void run() {
                consumer.accept(regionCalculateDesktopExclusionRegion);
            }
        });
    }

    public static /* synthetic */ void removeActiveTask$default(DesktopRepository desktopRepository, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        desktopRepository.removeActiveTask(i, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeActiveTask$lambda$31(Integer num, Desk desk) {
        return num == null || desk.getDeskId() != num.intValue();
    }

    private final boolean removeActiveTaskFromDesk(int i, int i2, boolean z) {
        logD("removeActiveTaskFromDesk for deskId=%d, taskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || !desk.getActiveTasks().remove(Integer.valueOf(i2))) {
            return false;
        }
        logD("Removed active task=%d from deskId=%d", Integer.valueOf(i2), Integer.valueOf(desk.getDeskId()));
        if (!z) {
            return true;
        }
        updateActiveTasksListeners(desk.getDisplayId());
        return true;
    }

    public static /* synthetic */ boolean removeActiveTaskFromDesk$default(DesktopRepository desktopRepository, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        return desktopRepository.removeActiveTaskFromDesk(i, i2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeClosingTask$lambda$36(int i, DesktopRepository desktopRepository, Desk desk) {
        if (desk.getClosingTasks().remove(Integer.valueOf(i))) {
            desktopRepository.logD("Removed closing task=%d deskId=%d", Integer.valueOf(i), Integer.valueOf(desk.getDeskId()));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Set removeDesk$default(DesktopRepository desktopRepository, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        return desktopRepository.removeDesk(i, z);
    }

    private final void removeTaskFromDisplay(int i, int i2) {
        logD("Removes freeform task: taskId=%d, displayId=%d", Integer.valueOf(i2), Integer.valueOf(i));
        DesktopData desktopData = this.desktopData;
        DesktopRepository$$ExternalSyntheticLambda1 desktopRepository$$ExternalSyntheticLambda1 = new DesktopRepository$$ExternalSyntheticLambda1(1);
        desktopRepository$$ExternalSyntheticLambda1.f$0 = this;
        desktopRepository$$ExternalSyntheticLambda1.f$1 = i2;
        VarHandle.storeStoreFence();
        desktopData.forAllDesks(i, desktopRepository$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeTaskFromDisplay$lambda$62(DesktopRepository desktopRepository, int i, Desk desk) {
        desktopRepository.removeTaskFromDesk(desk.getDeskId(), i);
        return Unit.INSTANCE;
    }

    private final void removeVisibleTask(int i, Integer num) {
        DesktopData desktopData = this.desktopData;
        DesktopRepository$$ExternalSyntheticLambda2 desktopRepository$$ExternalSyntheticLambda2 = new DesktopRepository$$ExternalSyntheticLambda2();
        desktopRepository$$ExternalSyntheticLambda2.f$0 = num;
        desktopRepository$$ExternalSyntheticLambda2.f$1 = this;
        desktopRepository$$ExternalSyntheticLambda2.f$2 = i;
        VarHandle.storeStoreFence();
        desktopData.forAllDesks(desktopRepository$$ExternalSyntheticLambda2);
    }

    public static /* synthetic */ void removeVisibleTask$default(DesktopRepository desktopRepository, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        desktopRepository.removeVisibleTask(i, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeVisibleTask$lambda$47(Integer num, DesktopRepository desktopRepository, int i, int i2, Desk desk) {
        int deskId = desk.getDeskId();
        if (num == null || deskId != num.intValue()) {
            desktopRepository.removeVisibleTaskFromDesk(desk.getDeskId(), i);
        }
        return Unit.INSTANCE;
    }

    private final void removeVisibleTaskFromDesk(int i, int i2) {
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null && desk.getVisibleTasks().remove(Integer.valueOf(i2))) {
            notifyVisibleTaskListeners(desk.getDisplayId(), desk.getVisibleTasks().size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unminimizeTask$lambda$59(DesktopRepository desktopRepository, int i, Desk desk) {
        desktopRepository.unminimizeTaskFromDesk(desk.getDeskId(), i);
        return Unit.INSTANCE;
    }

    private final void unminimizeTaskFromDesk(int i, int i2) {
        ArraySet<Integer> minimizedTasks;
        logD("Unminimize Task from desk: deskId=%d, taskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || (minimizedTasks = desk.getMinimizedTasks()) == null || !minimizedTasks.remove(Integer.valueOf(i2))) {
            logW("Unminimize Task: deskId=%d, taskId=%d, no task data", Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    private final void updateActiveTasksListeners(int i) {
        Iterator<T> it = this.activeTasksListeners.iterator();
        while (it.hasNext()) {
            ((ActiveTasksListener) it.next()).onActiveTasksChanged(i);
        }
    }

    private final void updatePersistentRepository(int i) {
        String str = Trace.isTagEnabled(4096L) ? "DesktopRepository#updatePersistentRepository" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            logD("updatePersistentRepository: displayId=%d", Integer.valueOf(i));
            if (i == -1) {
                if (z) {
                    return;
                } else {
                    return;
                }
            }
            this.persistentUpdateQueue.m7415postJP2dKIU(new DesktopRepository$updatePersistentRepository$1$1(this, SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(this.desktopData.desksSequence(), new DesktopRepository$$ExternalSyntheticLambda3(6))), null));
            if (z) {
                Trace.traceEnd(4096L);
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    private final void updateTaskAppearedInDeskListeners(final int i, final int i2, final int i3) {
        for (Map.Entry<DeskChangeListener, Executor> entry : this.deskChangeListeners.entrySet()) {
            final DeskChangeListener key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$updateTaskAppearedInDeskListeners$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    key.onTaskAppearingInDesk(i, i2, i3);
                }
            });
        }
    }

    private final void updateTaskInDesk(int i, int i2, int i3, boolean z, Rect rect) {
        int visibleTaskCountInDesk;
        if (i == -1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Display must be valid");
            return;
        }
        logD("updateTaskInDesk taskId=%d, deskId=%d, displayId=%d, isVisible=%b, taskBounds=%s", Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(i), Boolean.valueOf(z), rect);
        if (z) {
            removeVisibleTask(i3, Integer.valueOf(i2));
        }
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Did not find desk: "));
            return;
        }
        int visibleTaskCountInDesk2 = getVisibleTaskCountInDesk(i2);
        if (z) {
            desk.getVisibleTasks().add(Integer.valueOf(i3));
            unminimizeTask(i, i3);
        } else {
            desk.getVisibleTasks().remove(Integer.valueOf(i3));
        }
        if (rect != null) {
            desk.getBoundsByTaskId().put(Integer.valueOf(i3), rect);
        }
        Rect rect2 = this.boundsBeforeSnapOrMaximizeByTaskId.get(i3);
        if (rect2 != null) {
            desk.getBoundsBeforeSnapOrMaximizeByTaskId().put(Integer.valueOf(i3), rect2);
        }
        if (desk.getTransientDesk() || visibleTaskCountInDesk2 == (visibleTaskCountInDesk = getVisibleTaskCountInDesk(i2))) {
            return;
        }
        logD("VisibleTaskCount in deskId=%d has changed from %d to %d, visible tasks=%s", Integer.valueOf(i2), Integer.valueOf(visibleTaskCountInDesk2), Integer.valueOf(visibleTaskCountInDesk), desk.getVisibleTasks());
        notifyVisibleTaskListeners(i, visibleTaskCountInDesk);
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            updatePersistentRepository(i);
        }
    }

    public final void addActiveTaskListener(ActiveTasksListener activeTasksListener) {
        this.activeTasksListeners.add(activeTasksListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addClosingTask(int r3, java.lang.Integer r4, int r5) {
        /*
            r2 = this;
            if (r4 == 0) goto Le
            int r4 = r4.intValue()
            com.android.wm.shell.desktopmode.data.DesktopRepository$DesktopData r0 = r2.desktopData
            com.android.wm.shell.desktopmode.data.Desk r4 = r0.getDesk(r4)
            if (r4 != 0) goto L16
        Le:
            com.android.wm.shell.desktopmode.data.DesktopRepository$DesktopData r4 = r2.desktopData
            com.android.wm.shell.desktopmode.data.Desk r4 = r4.getActiveDesk(r3)
            if (r4 == 0) goto L58
        L16:
            android.util.ArraySet r0 = r4.getClosingTasks()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            boolean r0 = r0.add(r1)
            if (r0 == 0) goto L3e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r4.getDeskId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r5, r3, r4}
            java.lang.String r4 = "Added closing task=%d displayId=%d deskId=%d"
            r2.logD(r4, r3)
            return
        L3e:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r4.getDeskId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r5, r3, r4}
            java.lang.String r4 = "Task with taskId=%d displayId=%d deskId=%d is already closing"
            r2.logW(r4, r3)
            return
        L58:
            java.lang.String r2 = "Expected active desk in display: "
            java.lang.String r2 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r3, r2)
            okio.Path$$ExternalSyntheticBUOutline0.m(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepository.addClosingTask(int, java.lang.Integer, int):void");
    }

    public final void addDesk(final int i, final int i2, String str, boolean z) {
        logD("addDesk for displayId=%d and deskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        final boolean zCanCreateDesks = canCreateDesks();
        this.desktopData.createDesk(i, i2, str, z);
        if (z) {
            return;
        }
        final boolean zCanCreateDesks2 = canCreateDesks();
        for (Map.Entry<DeskChangeListener, Executor> entry : this.deskChangeListeners.entrySet()) {
            final DeskChangeListener key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$addDesk$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    key.onDeskAdded(i, i2);
                    boolean z2 = zCanCreateDesks;
                    boolean z3 = zCanCreateDesks2;
                    if (z2 != z3) {
                        key.onCanCreateDesksChanged(z3);
                    }
                }
            });
        }
    }

    public final void addDeskChangeListener(DeskChangeListener deskChangeListener, Executor executor) {
        this.deskChangeListeners.put(deskChangeListener, executor);
    }

    public final void addLeftTiledTaskToDesk(int i, int i2, int i3) {
        logD("addLeftTiledTaskToDesk for displayId=%d, taskId=%d, deskId=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        Desk desk = this.desktopData.getDesk(i3);
        if (desk == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i3, "Did not find desk: "));
            return;
        }
        desk.setLeftTiledTaskId(Integer.valueOf(i2));
        if (desk.getTransientDesk() || !DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            return;
        }
        updatePersistentRepository(i);
    }

    public final void addRightTiledTaskToDesk(int i, int i2, int i3) {
        logD("addRightTiledTaskToDesk for displayId=%d, taskId=%d, deskId=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        Desk desk = this.desktopData.getDesk(i3);
        if (desk == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i3, "Did not find desk: "));
            return;
        }
        desk.setRightTiledTaskId(Integer.valueOf(i2));
        if (desk.getTransientDesk() || !DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            return;
        }
        updatePersistentRepository(i);
    }

    @Deprecated
    public final void addTask(int i, int i2, boolean z, Rect rect) {
        logD("addTask for displayId=%d, taskId=%d, isVisible=%b,taskBounds=%s", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), rect);
        Desk defaultDesk = this.desktopData.getDefaultDesk(i);
        if (defaultDesk != null) {
            addTaskToDesk(i, defaultDesk.getDeskId(), i2, z, rect);
        } else {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Expected desk in display: "));
        }
    }

    public final void addTaskToDesk(int i, int i2, int i3, boolean z, Rect rect) {
        logD("addTaskToDesk for displayId=%d, deskId=%d, taskId=%d, isVisible=%b, taskBounds=%s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z), rect);
        if (i2 == i3) {
            Slog.e(TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Adding desk to itself: deskId="), new Exception());
        }
        addOrMoveTaskToTopOfDesk(i, i2, i3);
        addActiveTaskToDesk(i, i2, i3);
        updateTaskInDesk(i, i2, i3, z, rect);
    }

    public final void addVisibleTasksListener(final VisibleTasksListener visibleTasksListener, Executor executor) {
        this.visibleTasksListeners.put(visibleTasksListener, executor);
        Sequence sequenceDesksSequence = this.desktopData.desksSequence();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceDesksSequence) {
            Integer numValueOf = Integer.valueOf(((Desk) obj).getDisplayId());
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            final int iIntValue = ((Number) it.next()).intValue();
            final int visibleTaskCount = getVisibleTaskCount(iIntValue);
            executor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$addVisibleTasksListener$2$1
                @Override // java.lang.Runnable
                public final void run() {
                    visibleTasksListener.onTasksVisibilityChanged(iIntValue, visibleTaskCount);
                }
            });
        }
    }

    public final void clearAllRememberedBoundsRatio() {
        this.rememberedBoundsRatioByPackageName.clear();
        updatePersistentRepository(0);
    }

    public final void clearRememberedBoundsRatio(String str) {
        if (this.rememberedBoundsRatioByPackageName.remove(str) != null) {
            updatePersistentRepository(0);
        }
    }

    public final void clearTopTransparentFullscreenTaskData(int i) {
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData;
        Desk desk = this.desktopData.getDesk(i);
        logD("Top transparent fullscreen task cleared for desk: taskId=%d, deskId=%d", (desk == null || (topTransparentFullscreenTaskData = desk.getTopTransparentFullscreenTaskData()) == null) ? null : Integer.valueOf(topTransparentFullscreenTaskData.getTaskId()), Integer.valueOf(i));
        Desk desk2 = this.desktopData.getDesk(i);
        if (desk2 != null) {
            desk2.setTopTransparentFullscreenTaskData(null);
        }
    }

    public final boolean containsAllDeskTasks(Set<Integer> set, int i) {
        ArraySet<Integer> activeTasks;
        Desk desk = this.desktopData.getDesk(i);
        return (desk == null || (activeTasks = desk.getActiveTasks()) == null || !set.containsAll(activeTasks)) ? false : true;
    }

    public final void dump$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        printWriter.println(strM + "userId=" + this.userId);
        dumpDesktopTaskData(printWriter, strM);
        printWriter.println(strM + "activeTasksListeners=" + this.activeTasksListeners.size());
        printWriter.println(strM + "visibleTasksListeners=" + this.visibleTasksListeners.size());
        printWriter.println(strM.concat("rememberedBoundsRatioByPackageName:"));
        for (Map.Entry<String, RectF> entry : this.rememberedBoundsRatioByPackageName.entrySet()) {
            printWriter.println(strM + "  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public final Integer getActiveDeskId(int i) {
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        if (activeDesk != null) {
            return Integer.valueOf(activeDesk.getDeskId());
        }
        return null;
    }

    public final Set<Integer> getActiveTaskIdsInDesk(int i) {
        ArraySet<Integer> activeTasks;
        Set<Integer> set;
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null && (activeTasks = desk.getActiveTasks()) != null && (set = CollectionsKt___CollectionsKt.toSet(activeTasks)) != null) {
            return set;
        }
        logW("getTasksInDesk: could not find desk: deskId=%d", Integer.valueOf(i));
        return SetsKt__SetsKt.emptySet();
    }

    public final ArraySet<Integer> getActiveTasks(int i) {
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        return new ArraySet<>((ArraySet) (activeDesk != null ? activeDesk.getActiveTasks() : null));
    }

    public final Set<Integer> getAllDeskIds() {
        return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(this.desktopData.desksSequence(), new DesktopRepository$$ExternalSyntheticLambda3(0)));
    }

    @VisibleForTesting
    public final List<Desk> getAllDesks() {
        return SequencesKt___SequencesKt.toList(this.desktopData.desksSequence());
    }

    public final Rect getBoundsBeforeSnapOrMaximize(int i) {
        return this.boundsBeforeSnapOrMaximizeByTaskId.get(i);
    }

    public final Integer getDefaultDeskId(int i) {
        Desk defaultDesk = getDefaultDesk(i);
        if (defaultDesk != null) {
            return Integer.valueOf(defaultDesk.getDeskId());
        }
        return null;
    }

    public final DisplayDeskState[] getDeskDisplayStateForRemote() {
        Sequence sequenceDesksSequence = this.desktopData.desksSequence();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceDesksSequence) {
            Integer numValueOf = Integer.valueOf(((Desk) obj).getDisplayId());
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            Desk activeDesk = this.desktopData.getActiveDesk(iIntValue);
            Integer numValueOf2 = activeDesk != null ? Integer.valueOf(activeDesk.getDeskId()) : null;
            DisplayDeskState displayDeskState = new DisplayDeskState();
            displayDeskState.displayId = iIntValue;
            displayDeskState.activeDeskId = numValueOf2 != null ? numValueOf2.intValue() : -1;
            List list2 = list;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(Integer.valueOf(((Desk) it.next()).getDeskId()));
            }
            displayDeskState.deskIds = CollectionsKt___CollectionsKt.toIntArray(arrayList3);
            arrayList2.add(displayDeskState);
        }
        return (DisplayDeskState[]) arrayList2.toArray(new DisplayDeskState[0]);
    }

    public final Integer getDeskIdForTask(int i) {
        Object next;
        Iterator<Object> it = this.desktopData.desksSequence().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Desk) next).getActiveTasks().contains(Integer.valueOf(i))) {
                break;
            }
        }
        Desk desk = (Desk) next;
        if (desk != null) {
            return Integer.valueOf(desk.getDeskId());
        }
        return null;
    }

    public final Set<Integer> getDeskIds(int i) {
        return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(this.desktopData.desksSequence(i), new DesktopRepository$$ExternalSyntheticLambda3(5)));
    }

    public final Integer getDeskPosition(int i) {
        Iterator<Desk> it = this.desktopData.getOrderedDesks(getDisplayForDesk(i)).iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (it.next().getDeskId() == i) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return null;
        }
        return Integer.valueOf(i2);
    }

    public final DesktopConfig getDesktopConfig() {
        return this.desktopConfig;
    }

    public final int getDisplayForDesk(int i) {
        return this.desktopData.getDisplayForDesk(i);
    }

    public final int getExpandedTaskCount(int i) {
        ArraySet<Integer> activeTasks = getActiveTasks(i);
        int i2 = 0;
        if (activeTasks != null && activeTasks.isEmpty()) {
            return 0;
        }
        for (Integer num : activeTasks) {
            num.getClass();
            if (!isMinimizedTask(num.intValue()) && (i2 = i2 + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        return i2;
    }

    public final List<Integer> getExpandedTasksIdsInDeskOrdered(int i) {
        ArrayList<Integer> freeformTasksIdsInDeskInZOrder = getFreeformTasksIdsInDeskInZOrder(i);
        ArrayList arrayList = new ArrayList();
        int size = freeformTasksIdsInDeskInZOrder.size();
        int i2 = 0;
        while (i2 < size) {
            Integer num = freeformTasksIdsInDeskInZOrder.get(i2);
            i2++;
            if (!isMinimizedTask(num.intValue())) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }

    public final List<Integer> getExpandedTasksOrdered(int i) {
        ArrayList<Integer> freeformTasksInZOrder = getFreeformTasksInZOrder(i);
        ArrayList arrayList = new ArrayList();
        int size = freeformTasksInZOrder.size();
        int i2 = 0;
        while (i2 < size) {
            Integer num = freeformTasksInZOrder.get(i2);
            i2++;
            if (!isMinimizedTask(num.intValue())) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }

    @VisibleForTesting
    public final ArrayList<Integer> getFreeformTasksIdsInDeskInZOrder(int i) {
        List listEmptyList;
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || (listEmptyList = desk.getFreeformTasksInZOrder()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new ArrayList<>(listEmptyList);
    }

    @VisibleForTesting
    public final ArrayList<Integer> getFreeformTasksInZOrder(int i) {
        List listEmptyList;
        Desk defaultDesk = this.desktopData.getDefaultDesk(i);
        if (defaultDesk == null || (listEmptyList = defaultDesk.getFreeformTasksInZOrder()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new ArrayList<>(listEmptyList);
    }

    public final Integer getLeftTiledTask(int i) {
        logD("getLeftTiledTask for deskId=%d", Integer.valueOf(i));
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null) {
            return desk.getLeftTiledTaskId();
        }
        return null;
    }

    @VisibleForTesting
    public final ArraySet<Integer> getMinimizedTaskIdsInDesk(int i) {
        Desk desk = this.desktopData.getDesk(i);
        return new ArraySet<>((ArraySet) (desk != null ? desk.getMinimizedTasks() : null));
    }

    public final ArraySet<Integer> getMinimizedTasks(int i) {
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        return new ArraySet<>((ArraySet) (activeDesk != null ? activeDesk.getMinimizedTasks() : null));
    }

    public final Integer getNextDeskId(int i) {
        List<Desk> orderedDesks = this.desktopData.getOrderedDesks(getDisplayForDesk(i));
        Iterator<Desk> it = orderedDesks.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (it.next().getDeskId() == i) {
                break;
            }
            i2++;
        }
        if (i2 < 0 || i2 >= orderedDesks.size() - 1) {
            return null;
        }
        return Integer.valueOf(orderedDesks.get(i2 + 1).getDeskId());
    }

    public final int getNumberOfDesks() {
        return this.desktopData.getNumberOfDesks();
    }

    @VisibleForTesting
    public final List<Integer> getPreservedDeskIds(DesktopDisplay desktopDisplay) {
        Set<Desk> orderedDesks = desktopDisplay.getOrderedDesks();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(orderedDesks, 10));
        Iterator<T> it = orderedDesks.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Desk) it.next()).getDeskId()));
        }
        return arrayList;
    }

    public final Map<Integer, Rect> getPreservedTaskBounds(DesktopDisplay desktopDisplay) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Desk> it = desktopDisplay.getOrderedDesks().iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(it.next().getBoundsByTaskId());
        }
        return linkedHashMap;
    }

    public final List<Integer> getPreservedTasks(DesktopDisplay desktopDisplay) {
        ArrayList arrayList = new ArrayList();
        Iterator<Desk> it = desktopDisplay.getOrderedDesks().iterator();
        while (it.hasNext()) {
            ArrayList<Integer> freeformTasksInZOrder = it.next().getFreeformTasksInZOrder();
            int size = freeformTasksInZOrder.size();
            int i = 0;
            while (i < size) {
                Integer num = freeformTasksInZOrder.get(i);
                i++;
                arrayList.add(Integer.valueOf(num.intValue()));
            }
        }
        return arrayList;
    }

    public final Map<Integer, List<Integer>> getPreservedTasksByDeskIdInZOrder(DesktopDisplay desktopDisplay) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Desk desk : desktopDisplay.getOrderedDesks()) {
            linkedHashMap.put(Integer.valueOf(desk.getDeskId()), desk.getFreeformTasksInZOrder());
        }
        return linkedHashMap;
    }

    public final PreservedTiledAppData getPreservedTilingData(DesktopDisplay desktopDisplay, Integer num) {
        Object next;
        Iterator<T> it = desktopDisplay.getOrderedDesks().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int deskId = ((Desk) next).getDeskId();
            if (num != null && deskId == num.intValue()) {
                break;
            }
        }
        Desk desk = (Desk) next;
        if (desk == null) {
            return null;
        }
        PreservedTiledAppData preservedTiledAppData = new PreservedTiledAppData(desk.getLeftTiledTaskId(), desk.getRightTiledTaskId());
        if (preservedTiledAppData.getLeftTiledTask() == null && preservedTiledAppData.getRightTiledTask() == null) {
            return null;
        }
        return preservedTiledAppData;
    }

    public final Integer getPreviousDeskId(int i) {
        List<Desk> orderedDesks = this.desktopData.getOrderedDesks(getDisplayForDesk(i));
        Iterator<Desk> it = orderedDesks.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (it.next().getDeskId() == i) {
                break;
            }
            i2++;
        }
        if (i2 <= 0) {
            return null;
        }
        return Integer.valueOf(orderedDesks.get(i2 - 1).getDeskId());
    }

    public final RectF getRememberedBoundsRatio(String str) {
        return this.rememberedBoundsRatioByPackageName.get(str);
    }

    public final Integer getRightTiledTask(int i) {
        logD("getRightTiledTask for deskId=%d", Integer.valueOf(i));
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null) {
            return desk.getRightTiledTaskId();
        }
        return null;
    }

    public final Integer getTaskInFullImmersiveState(int i) {
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        if (activeDesk != null) {
            return activeDesk.getFullImmersiveTaskId();
        }
        return null;
    }

    public final TopTransparentFullscreenTaskData getTopTransparentFullscreenTaskData(int i) {
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null) {
            return desk.getTopTransparentFullscreenTaskData();
        }
        return null;
    }

    public final int getUserId() {
        return this.userId;
    }

    @Deprecated
    @VisibleForTesting
    public final int getVisibleTaskCount(int i) {
        ArraySet<Integer> visibleTasks;
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        int size = (activeDesk == null || (visibleTasks = activeDesk.getVisibleTasks()) == null) ? 0 : visibleTasks.size();
        logD("getVisibleTaskCount=%d", Integer.valueOf(size));
        return size;
    }

    public final boolean hasBoundsBeforeSnapOrMaximize(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.boundsBeforeSnapOrMaximizeByTaskId.contains(runningTaskInfo.taskId);
    }

    public final boolean hasOnlyOneVisibleTask(int i) {
        return getVisibleTaskCount(i) == 1;
    }

    public final boolean isActiveTask(int i) {
        Iterator<Object> it = desksSequence().iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).getActiveTasks().contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isActiveTaskInDesk(int i, int i2) {
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            return false;
        }
        return desk.getActiveTasks().contains(Integer.valueOf(i));
    }

    public final boolean isAnyDeskActive(int i) {
        return this.desktopData.getActiveDesk(i) != null;
    }

    public final boolean isClosingTask(int i) {
        Iterator<Object> it = desksSequence().iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).getClosingTasks().contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isClosingTaskInDesk(int i, int i2) {
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            return false;
        }
        return desk.getClosingTasks().contains(Integer.valueOf(i));
    }

    public final boolean isDeskActive(int i) {
        Set<Desk> allActiveDesks = this.desktopData.getAllActiveDesks();
        if ((allActiveDesks instanceof Collection) && allActiveDesks.isEmpty()) {
            return false;
        }
        Iterator<T> it = allActiveDesks.iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).getDeskId() == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean isMinimizedTask(int i) {
        Iterator<Object> it = desksSequence().iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).getMinimizedTasks().contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isMinimizedTaskInDesk(int i, int i2) {
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            return false;
        }
        return desk.getMinimizedTasks().contains(Integer.valueOf(i));
    }

    public final boolean isOnlyTaskInDesk(int i, int i2) {
        Integer num;
        Desk desk = this.desktopData.getDesk(i2);
        return desk != null && desk.getActiveTasks().size() == 1 && (num = (Integer) CollectionsKt___CollectionsKt.single(desk.getActiveTasks())) != null && num.intValue() == i;
    }

    public final boolean isOnlyVisibleNonClosingTask(int i, int i2) {
        DesktopData desktopData = this.desktopData;
        Set<Desk> ofNotNull = i2 != -1 ? SetsKt__SetsKt.setOfNotNull(desktopData.getActiveDesk(i2)) : desktopData.getAllActiveDesks();
        if ((ofNotNull instanceof Collection) && ofNotNull.isEmpty()) {
            return false;
        }
        for (Desk desk : ofNotNull) {
            if (isOnlyVisibleNonClosingTaskInDesk(i, desk.getDeskId(), desk.getDisplayId())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isOnlyVisibleNonClosingTaskInDesk(int i, int i2, int i3) {
        Integer num;
        Desk desk = this.desktopData.getDesk(i2);
        return (desk == null || (num = (Integer) CollectionsKt___CollectionsKt.singleOrNull(CollectionsKt___CollectionsKt.subtract(CollectionsKt___CollectionsKt.subtract(desk.getVisibleTasks(), desk.getClosingTasks()), desk.getMinimizedTasks()))) == null || num.intValue() != i) ? false : true;
    }

    public final boolean isOnlyVisibleTask(int i, int i2) {
        Desk activeDesk = this.desktopData.getActiveDesk(i2);
        if (activeDesk == null) {
            return false;
        }
        return isOnlyVisibleTaskInDesk(i, activeDesk.getDeskId());
    }

    public final boolean isOnlyVisibleTaskInDesk(int i, int i2) {
        Integer num;
        Desk desk = this.desktopData.getDesk(i2);
        return desk != null && desk.getVisibleTasks().size() == 1 && (num = (Integer) CollectionsKt___CollectionsKt.single(desk.getVisibleTasks())) != null && num.intValue() == i;
    }

    public final boolean isPreservedTaskMinimized(String str, int i) {
        Set<Desk> orderedDesks;
        DesktopDisplay desktopDisplay = this.preservedDisplaysByUniqueId.get(str);
        if (desktopDisplay != null && (orderedDesks = desktopDisplay.getOrderedDesks()) != null) {
            Set<Desk> set = orderedDesks;
            if ((set instanceof Collection) && set.isEmpty()) {
                return false;
            }
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((Desk) it.next()).getMinimizedTasks().contains(Integer.valueOf(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isTaskInFullImmersiveState(int i) {
        Iterator<Object> it = desksSequence().iterator();
        while (it.hasNext()) {
            Integer fullImmersiveTaskId = ((Desk) it.next()).getFullImmersiveTaskId();
            if (fullImmersiveTaskId != null && i == fullImmersiveTaskId.intValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isVisibleTask(int i) {
        Iterator<Object> it = desksSequence().iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).getVisibleTasks().contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isVisibleTaskInDesk(int i, int i2) {
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            return false;
        }
        return desk.getVisibleTasks().contains(Integer.valueOf(i));
    }

    public final void minimizeTask(int i, int i2) {
        if (i == -1) {
            Integer displayIdForTask = getDisplayIdForTask(i2);
            if (displayIdForTask != null) {
                minimizeTask(displayIdForTask.intValue(), i2);
                return;
            } else {
                logW("Minimize task: No display id found for task: taskId=%d", Integer.valueOf(i2));
                return;
            }
        }
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        Integer numValueOf = activeDesk != null ? Integer.valueOf(activeDesk.getDeskId()) : null;
        if (numValueOf == null) {
            logD("Minimize task: No active desk found for task: taskId=%d", Integer.valueOf(i2));
        } else {
            minimizeTaskInDesk(i, numValueOf.intValue(), i2);
        }
    }

    public final void minimizeTaskInDesk(int i, int i2, int i3) {
        ArraySet<Integer> minimizedTasks;
        logD("MinimizeTaskInDesk: displayId=%d deskId=%d, task=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null || (minimizedTasks = desk.getMinimizedTasks()) == null) {
            logD("Minimize task: No active desk found for task: taskId=%d", Integer.valueOf(i3));
        } else {
            minimizedTasks.add(Integer.valueOf(i3));
        }
        updateTaskInDesk(i, i2, i3, false, null);
        if ((desk == null || !desk.getTransientDesk()) && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            updatePersistentRepository(i);
        }
    }

    @VisibleForTesting
    public final void notifyVisibleTaskListeners(final int i, final int i2) {
        for (Map.Entry<VisibleTasksListener, Executor> entry : this.visibleTasksListeners.entrySet()) {
            final VisibleTasksListener key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$notifyVisibleTaskListeners$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    key.onTasksVisibilityChanged(i, i2);
                }
            });
        }
    }

    public final void onDeskDisplayChanged(final int i, final int i2, String str) {
        Desk deskDeepCopy;
        logD("onDeskDisplayChanged for deskId=%d, newDisplayId=%d, and newUniqueDisplayId=%s", Integer.valueOf(i), Integer.valueOf(i2), str);
        boolean zCanCreateDesks = canCreateDesks();
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || (deskDeepCopy = desk.deepCopy()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "Expected to find desk with id: "));
            return;
        }
        deskDeepCopy.setDisplayId(i2);
        deskDeepCopy.setUniqueDisplayId(str);
        removeDesk(i, false);
        this.desktopData.addDesk(i2, deskDeepCopy);
        boolean zCanCreateDesks2 = canCreateDesks();
        for (Map.Entry<DeskChangeListener, Executor> entry : this.deskChangeListeners.entrySet()) {
            final DeskChangeListener key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$onDeskDisplayChanged$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    key.onDeskAdded(i2, i);
                }
            });
            if (zCanCreateDesks != zCanCreateDesks2) {
                key.onCanCreateDesksChanged(zCanCreateDesks2);
            }
        }
    }

    public final void preserveDesk(int i, String str, boolean z) {
        logD("preserveDesk for deskId=%d, uniqueDisplayId=%s, preserveAsActive=%b", Integer.valueOf(i), str, Boolean.valueOf(z));
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || desk.getActiveTasks().isEmpty()) {
            return;
        }
        DesktopDisplay desktopDisplay = this.preservedDisplaysByUniqueId.get(str);
        if (desktopDisplay == null) {
            desktopDisplay = new DesktopDisplay(-1);
            this.preservedDisplaysByUniqueId.put(str, desktopDisplay);
        }
        desktopDisplay.getOrderedDesks().add(desk);
        if (z) {
            desktopDisplay.setActiveDeskId(Integer.valueOf(i));
        }
    }

    public final void preserveDisplay(int i, String str) {
        logD("preserveDisplay for displayId=%d, uniqueId=%s", Integer.valueOf(i), str);
        if (this.preservedDisplaysByUniqueId.containsKey(str)) {
            logD("Display already preserved; aborting.", new Object[0]);
            return;
        }
        List<Desk> orderedDesks = this.desktopData.getOrderedDesks(i);
        if (!(orderedDesks instanceof Collection) || !orderedDesks.isEmpty()) {
            Iterator<T> it = orderedDesks.iterator();
            while (it.hasNext()) {
                if (!((Desk) it.next()).getActiveTasks().isEmpty()) {
                    DesktopDisplay desktopDisplay = new DesktopDisplay(-1);
                    Set<Desk> orderedDesks2 = desktopDisplay.getOrderedDesks();
                    Iterator<T> it2 = orderedDesks.iterator();
                    while (it2.hasNext()) {
                        orderedDesks2.add(((Desk) it2.next()).deepCopy());
                    }
                    Desk activeDesk = this.desktopData.getActiveDesk(i);
                    desktopDisplay.setActiveDeskId(activeDesk != null ? Integer.valueOf(activeDesk.getDeskId()) : null);
                    this.preservedDisplaysByUniqueId.put(str, desktopDisplay);
                    return;
                }
            }
        }
        logD("No active tasks on display; aborting.", new Object[0]);
    }

    @VisibleForTesting
    public final void removeActiveTask(int i, Integer num) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Sequence sequenceDesksSequence = this.desktopData.desksSequence();
        DesktopRepository$$ExternalSyntheticLambda0 desktopRepository$$ExternalSyntheticLambda0 = new DesktopRepository$$ExternalSyntheticLambda0();
        desktopRepository$$ExternalSyntheticLambda0.f$0 = num;
        VarHandle.storeStoreFence();
        for (Desk desk : SequencesKt___SequencesKt.filter(sequenceDesksSequence, desktopRepository$$ExternalSyntheticLambda0)) {
            if (removeActiveTaskFromDesk(desk.getDeskId(), i, false)) {
                logD("Removed active task=%d displayId=%d deskId=%d", Integer.valueOf(i), Integer.valueOf(desk.getDisplayId()), Integer.valueOf(desk.getDeskId()));
                if (!desk.getTransientDesk()) {
                    linkedHashSet.add(Integer.valueOf(desk.getDisplayId()));
                }
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            updateActiveTasksListeners(((Number) it.next()).intValue());
        }
    }

    public final void removeActiveTasksListener(ActiveTasksListener activeTasksListener) {
        this.activeTasksListeners.remove(activeTasksListener);
    }

    public final Rect removeBoundsBeforeFullImmersive(int i) {
        return (Rect) this.boundsBeforeFullImmersiveByTaskId.removeReturnOld(i);
    }

    public final Rect removeBoundsBeforeMinimize(int i) {
        return (Rect) this.boundsBeforeMinimizeByTaskId.removeReturnOld(i);
    }

    public final Rect removeBoundsBeforeSnapOrMaximize(int i) {
        return (Rect) this.boundsBeforeSnapOrMaximizeByTaskId.removeReturnOld(i);
    }

    public final void removeClosingTask(int i) {
        DesktopData desktopData = this.desktopData;
        DesktopRepository$$ExternalSyntheticLambda1 desktopRepository$$ExternalSyntheticLambda1 = new DesktopRepository$$ExternalSyntheticLambda1(2);
        desktopRepository$$ExternalSyntheticLambda1.f$1 = i;
        desktopRepository$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        desktopData.forAllDesks(desktopRepository$$ExternalSyntheticLambda1);
    }

    public final Set<Integer> removeDesk(int i, final boolean z) {
        logD("removeDesk %d", Integer.valueOf(i));
        final boolean zCanCreateDesks = canCreateDesks();
        final Desk desk = this.desktopData.getDesk(i);
        if (desk == null) {
            Set<Integer> setEmptySet = SetsKt__SetsKt.emptySet();
            logW("Could not find desk to remove: deskId=%d", Integer.valueOf(i));
            return setEmptySet;
        }
        Desk activeDesk = this.desktopData.getActiveDesk(desk.getDisplayId());
        boolean z2 = false;
        if (activeDesk != null && activeDesk.getDeskId() == desk.getDeskId()) {
            z2 = true;
        }
        final boolean z3 = z2;
        ArraySet arraySet = new ArraySet((ArraySet) desk.getActiveTasks());
        this.desktopData.remove(desk.getDeskId());
        if (!desk.getTransientDesk()) {
            final boolean zCanCreateDesks2 = canCreateDesks();
            notifyVisibleTaskListeners(desk.getDisplayId(), getVisibleTaskCount(desk.getDisplayId()));
            for (Map.Entry<DeskChangeListener, Executor> entry : this.deskChangeListeners.entrySet()) {
                final DeskChangeListener key = entry.getKey();
                entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$removeDesk$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z3) {
                            key.onActiveDeskChanged(desk.getDisplayId(), -1, desk.getDeskId());
                        }
                        key.onDeskRemoved(desk.getDisplayId(), desk.getDeskId());
                        if (z) {
                            boolean z4 = zCanCreateDesks;
                            boolean z5 = zCanCreateDesks2;
                            if (z4 != z5) {
                                key.onCanCreateDesksChanged(z5);
                            }
                        }
                    }
                });
            }
            if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
                updatePersistentRepository(desk.getDisplayId());
            }
        }
        return arraySet;
    }

    public final void removeDeskChangeListener(DeskChangeListener deskChangeListener) {
        this.deskChangeListeners.remove(deskChangeListener);
    }

    public final void removeDisplay(int i) {
        Set<Integer> allDeskIds = getAllDeskIds();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allDeskIds) {
            if (getDisplayForDesk(((Number) obj).intValue()) == i) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            removeDesk$default(this, ((Number) obj2).intValue(), false, 2, null);
        }
        this.desktopData.removeDisplay(i);
    }

    public final void removeExclusionRegion(int i) {
        this.desktopExclusionRegions.delete(i);
        notifyDesktopGestureExclusionListener();
    }

    public final void removeLeftTiledTaskFromDesk(int i, int i2) {
        logD("removeLeftTiledTaskFromDesk for displayId=%d", Integer.valueOf(i));
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            return;
        }
        desk.setLeftTiledTaskId(null);
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            updatePersistentRepository(i);
        }
    }

    public final DesktopDisplay removePreservedDisplay(String str) {
        return this.preservedDisplaysByUniqueId.remove(str);
    }

    public final void removeRightTiledTaskFromDesk(int i, int i2) {
        logD("removeRightTiledTaskFromDesk for displayId=%d", Integer.valueOf(i));
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            return;
        }
        desk.setRightTiledTaskId(null);
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            updatePersistentRepository(i);
        }
    }

    public final void removeTask(int i) {
        logD("Removes freeform task: taskId=%d", Integer.valueOf(i));
        Integer displayIdForTask = getDisplayIdForTask(i);
        if (displayIdForTask != null) {
            removeTaskFromDisplay(displayIdForTask.intValue(), i);
        }
    }

    public final void removeTaskFromDesk(int i, int i2) {
        logD("removeTaskFromDesk: deskId=%d, taskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        this.boundsBeforeSnapOrMaximizeByTaskId.remove(i2);
        this.boundsBeforeFullImmersiveByTaskId.remove(i2);
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null) {
            return;
        }
        if (desk.getFreeformTasksInZOrder().remove(Integer.valueOf(i2))) {
            desk.getBoundsByTaskId().remove(Integer.valueOf(i2));
            desk.getBoundsBeforeSnapOrMaximizeByTaskId().remove(Integer.valueOf(i2));
            logD("Remaining freeform tasks in desk: %d, tasks: %s", Integer.valueOf(desk.getDeskId()), DesktopRepositoryKt.toDumpString(desk.getFreeformTasksInZOrder()));
        }
        unminimizeTaskFromDesk(i, i2);
        setTaskInFullImmersiveStateInDesk(i, i2, false);
        removeActiveTaskFromDesk$default(this, i, i2, false, 4, null);
        removeVisibleTaskFromDesk(i, i2);
        if (desk.getTransientDesk() || !DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            return;
        }
        updatePersistentRepository(desk.getDisplayId());
    }

    public final void removeVisibleTasksListener(VisibleTasksListener visibleTasksListener) {
        this.visibleTasksListeners.remove(visibleTasksListener);
    }

    public final void restoreRememberedBoundsRatioByPackageName(ArrayMap<String, RectF> arrayMap) {
        ArrayMap<String, RectF> arrayMap2 = this.rememberedBoundsRatioByPackageName;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, RectF> entry : arrayMap.entrySet()) {
            if (!this.rememberedBoundsRatioByPackageName.containsKey(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        arrayMap2.putAll(linkedHashMap);
    }

    public final void saveBoundsBeforeFullImmersive(int i, Rect rect) {
        this.boundsBeforeFullImmersiveByTaskId.set(i, new Rect(rect));
    }

    public final void saveBoundsBeforeMinimize(int i, Rect rect) {
        this.boundsBeforeMinimizeByTaskId.set(i, new Rect(rect));
    }

    public final void saveBoundsBeforeSnapOrMaximize(int i, Rect rect) {
        if (this.boundsBeforeSnapOrMaximizeByTaskId.contains(i)) {
            return;
        }
        this.boundsBeforeSnapOrMaximizeByTaskId.set(i, new Rect(rect));
    }

    public final void setActiveDesk(final int i, final int i2) {
        logD("setActiveDesk for displayId=%d and deskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        final int deskId = activeDesk != null ? activeDesk.getDeskId() : -1;
        if (i2 == -1 || i2 == deskId) {
            return;
        }
        this.desktopData.setActiveDesk(i, i2);
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null || !desk.getTransientDesk()) {
            for (Map.Entry<DeskChangeListener, Executor> entry : this.deskChangeListeners.entrySet()) {
                final DeskChangeListener key = entry.getKey();
                entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$setActiveDesk$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        key.onActiveDeskChanged(i, i2, deskId);
                    }
                });
            }
        }
    }

    public final void setDeskInactive(final int i) {
        final int displayForDesk = this.desktopData.getDisplayForDesk(i);
        Desk activeDesk = this.desktopData.getActiveDesk(displayForDesk);
        int deskId = activeDesk != null ? activeDesk.getDeskId() : -1;
        if (deskId == -1 || deskId != i) {
            return;
        }
        this.desktopData.setDeskInactive(i);
        for (Map.Entry<DeskChangeListener, Executor> entry : this.deskChangeListeners.entrySet()) {
            final DeskChangeListener key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$setDeskInactive$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    key.onActiveDeskChanged(displayForDesk, -1, i);
                }
            });
        }
    }

    public final void setExclusionRegionListener(Consumer<Region> consumer, Executor executor) {
        this.desktopGestureExclusionListener = consumer;
        this.desktopGestureExclusionExecutor = executor;
        notifyDesktopGestureExclusionListener();
    }

    public final void setRememberedBoundsRatio(String str, RectF rectF) {
        this.rememberedBoundsRatioByPackageName.put(str, rectF);
    }

    public final void setTaskInFullImmersiveState(int i, int i2, boolean z) {
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        if (activeDesk == null) {
            return;
        }
        setTaskInFullImmersiveStateInDesk(activeDesk.getDeskId(), i2, z);
    }

    public final void setTaskInFullImmersiveStateInDesk(int i, int i2, boolean z) {
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null) {
            return;
        }
        if (z) {
            desk.setFullImmersiveTaskId(Integer.valueOf(i2));
            return;
        }
        Integer fullImmersiveTaskId = desk.getFullImmersiveTaskId();
        if (fullImmersiveTaskId != null && fullImmersiveTaskId.intValue() == i2) {
            desk.setFullImmersiveTaskId(null);
        }
    }

    public final void setTopTransparentFullscreenTaskData(int i, ActivityManager.RunningTaskInfo runningTaskInfo) {
        logD("Top transparent fullscreen task set for desk: taskId=%d, deskId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i));
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null) {
            desk.setTopTransparentFullscreenTaskData(new TopTransparentFullscreenTaskData(runningTaskInfo.taskId, runningTaskInfo.token));
        }
    }

    public final void unminimizeTask(int i, int i2) {
        DesktopData desktopData = this.desktopData;
        DesktopRepository$$ExternalSyntheticLambda1 desktopRepository$$ExternalSyntheticLambda1 = new DesktopRepository$$ExternalSyntheticLambda1(0);
        desktopRepository$$ExternalSyntheticLambda1.f$0 = this;
        desktopRepository$$ExternalSyntheticLambda1.f$1 = i2;
        VarHandle.storeStoreFence();
        desktopData.forAllDesks(i, desktopRepository$$ExternalSyntheticLambda1);
    }

    public final void updateTask(int i, int i2, boolean z, Rect rect) {
        Integer displayIdForTask = i == -1 ? getDisplayIdForTask(i2) : Integer.valueOf(i);
        if (displayIdForTask == null) {
            logW("No display id found for task: taskId=%d", Integer.valueOf(i2));
            return;
        }
        Desk defaultDesk = this.desktopData.getDefaultDesk(displayIdForTask.intValue());
        if (defaultDesk != null) {
            updateTaskInDesk(displayIdForTask.intValue(), defaultDesk.getDeskId(), i2, z, rect);
        } else {
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) displayIdForTask, "Expected a desk in display: ");
        }
    }

    public final void updateTaskExclusionRegions(int i, Region region) {
        this.desktopExclusionRegions.put(i, Region.obtain(region));
        notifyDesktopGestureExclusionListener();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final int getNumberOfDesks(int i) {
        return this.desktopData.getNumberOfDesks(i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class MultiDesktopData implements DesktopData {
        private final SparseArray<DesktopDisplay> desktopDisplays = new SparseArray<>();

        /* JADX INFO: Access modifiers changed from: private */
        public static final Sequence desksSequence$lambda$23(DesktopDisplay desktopDisplay) {
            return CollectionsKt___CollectionsKt.asSequence(desktopDisplay.getOrderedDesks());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean forAllDesks$lambda$20(int i, DesktopDisplay desktopDisplay) {
            return desktopDisplay.getDisplayId() == i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Sequence forAllDesks$lambda$21(DesktopDisplay desktopDisplay) {
            return CollectionsKt___CollectionsKt.asSequence(desktopDisplay.getOrderedDesks());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getAllActiveDesks$lambda$12(DesktopDisplay desktopDisplay) {
            return desktopDisplay.getActiveDeskId() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Desk getAllActiveDesks$lambda$14(DesktopDisplay desktopDisplay) {
            boolean z = false;
            Object obj = null;
            for (Object obj2 : desktopDisplay.getOrderedDesks()) {
                int deskId = ((Desk) obj2).getDeskId();
                Integer activeDeskId = desktopDisplay.getActiveDeskId();
                if (activeDeskId != null && deskId == activeDeskId.intValue()) {
                    if (z) {
                        Path$$ExternalSyntheticBUOutline0.m("Collection contains more than one matching element.");
                        return null;
                    }
                    z = true;
                    obj = obj2;
                }
            }
            if (z) {
                return (Desk) obj;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
            return null;
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void addDesk(int i, Desk desk) {
            DesktopDisplay desktopDisplay = this.desktopDisplays.get(i);
            if (desktopDisplay == null) {
                desktopDisplay = new DesktopDisplay(i);
                this.desktopDisplays.set(i, desktopDisplay);
            }
            Set<Desk> orderedDesks = desktopDisplay.getOrderedDesks();
            if (!(orderedDesks instanceof Collection) || !orderedDesks.isEmpty()) {
                Iterator<T> it = orderedDesks.iterator();
                while (it.hasNext()) {
                    if (desk.getDeskId() == ((Desk) it.next()).getDeskId()) {
                        Path$$ExternalSyntheticBUOutline0.m((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(desk.getDeskId(), i, "Attempting to add desk#", " that already exists in display#"));
                        return;
                    }
                }
            }
            desktopDisplay.getOrderedDesks().add(desk);
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void createDesk(int i, int i2, String str, boolean z) {
            DesktopDisplay desktopDisplay = this.desktopDisplays.get(i);
            if (desktopDisplay == null) {
                desktopDisplay = new DesktopDisplay(i);
                this.desktopDisplays.set(i, desktopDisplay);
            }
            Set<Desk> orderedDesks = desktopDisplay.getOrderedDesks();
            if (!(orderedDesks instanceof Collection) || !orderedDesks.isEmpty()) {
                Iterator<T> it = orderedDesks.iterator();
                while (it.hasNext()) {
                    if (((Desk) it.next()).getDeskId() == i2) {
                        Path$$ExternalSyntheticBUOutline0.m((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i, "Attempting to create desk#", " that already exists in display#"));
                        return;
                    }
                }
            }
            desktopDisplay.getOrderedDesks().add(new Desk(i2, i, null, null, null, null, null, null, null, null, null, str, z, 2044, null));
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public Sequence desksSequence(int i) {
            Set<Desk> orderedDesks;
            Sequence sequenceAsSequence;
            DesktopDisplay desktopDisplay = this.desktopDisplays.get(i);
            return (desktopDisplay == null || (orderedDesks = desktopDisplay.getOrderedDesks()) == null || (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(orderedDesks)) == null) ? SequencesKt__SequencesKt.emptySequence() : sequenceAsSequence;
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void forAllDesks(Function2 function2) {
            SparseArray<DesktopDisplay> sparseArray = this.desktopDisplays;
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                sparseArray.keyAt(i);
                DesktopDisplay desktopDisplayValueAt = sparseArray.valueAt(i);
                Iterator<T> it = desktopDisplayValueAt.getOrderedDesks().iterator();
                while (it.hasNext()) {
                    function2.invoke(Integer.valueOf(desktopDisplayValueAt.getDisplayId()), (Desk) it.next());
                }
            }
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public Desk getActiveDesk(int i) {
            DesktopDisplay desktopDisplay = this.desktopDisplays.get(i);
            Object obj = null;
            if (desktopDisplay == null || desktopDisplay.getActiveDeskId() == null) {
                return null;
            }
            Iterator<T> it = desktopDisplay.getOrderedDesks().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int deskId = ((Desk) next).getDeskId();
                Integer activeDeskId = desktopDisplay.getActiveDeskId();
                if (activeDeskId != null && deskId == activeDeskId.intValue()) {
                    obj = next;
                    break;
                }
            }
            return (Desk) obj;
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public Set<Desk> getAllActiveDesks() {
            return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(SequencesKt__SequencesKt.asSequence(SparseArrayKt.valueIterator(this.desktopDisplays)), new DesktopRepository$$ExternalSyntheticLambda3(1)), new DesktopRepository$$ExternalSyntheticLambda3(2)));
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public Desk getDefaultDesk(int i) {
            DesktopDisplay desktopDisplay = this.desktopDisplays.get(i);
            Object obj = null;
            if (desktopDisplay == null) {
                return null;
            }
            Iterator<T> it = desktopDisplay.getOrderedDesks().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int deskId = ((Desk) next).getDeskId();
                Integer activeDeskId = desktopDisplay.getActiveDeskId();
                if (activeDeskId != null && deskId == activeDeskId.intValue()) {
                    obj = next;
                    break;
                }
            }
            Desk desk = (Desk) obj;
            return desk == null ? (Desk) CollectionsKt___CollectionsKt.firstOrNull(desktopDisplay.getOrderedDesks()) : desk;
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public Desk getDesk(int i) {
            SparseArray<DesktopDisplay> sparseArray = this.desktopDisplays;
            int size = sparseArray.size();
            int i2 = 0;
            while (true) {
                Object obj = null;
                if (i2 >= size) {
                    return null;
                }
                sparseArray.keyAt(i2);
                Iterator<T> it = sparseArray.valueAt(i2).getOrderedDesks().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((Desk) next).getDeskId() == i) {
                        obj = next;
                        break;
                    }
                }
                Desk desk = (Desk) obj;
                if (desk != null) {
                    return desk;
                }
                i2++;
            }
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public int getDisplayForDesk(int i) {
            Object next;
            Iterator<Object> it = desksSequence().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Desk) next).getDeskId() == i) {
                    break;
                }
            }
            Desk desk = (Desk) next;
            if (desk != null) {
                return desk.getDisplayId();
            }
            NavigationEventProcessor$$ExternalSyntheticBUOutline0.m("Display for desk=", i, " not found");
            return 0;
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public int getNumberOfDesks() {
            Iterator<Object> it = SequencesKt__SequencesKt.asSequence(SparseArrayKt.valueIterator(this.desktopDisplays)).iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((DesktopDisplay) it.next()).getOrderedDesks().size();
            }
            return size;
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public List<Desk> getOrderedDesks(int i) {
            Set<Desk> orderedDesks;
            List<Desk> list;
            DesktopDisplay desktopDisplay = this.desktopDisplays.get(i);
            return (desktopDisplay == null || (orderedDesks = desktopDisplay.getOrderedDesks()) == null || (list = CollectionsKt___CollectionsKt.toList(orderedDesks)) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void remove(final int i) {
            setDeskInactive(i);
            SparseArray<DesktopDisplay> sparseArray = this.desktopDisplays;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                sparseArray.keyAt(i2);
                sparseArray.valueAt(i2).getOrderedDesks().removeIf(new Predicate() { // from class: com.android.wm.shell.desktopmode.data.DesktopRepository$MultiDesktopData$remove$1$1
                    @Override // java.util.function.Predicate
                    public final boolean test(Desk desk) {
                        return desk.getDeskId() == i;
                    }
                });
            }
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void removeDisplay(int i) {
            this.desktopDisplays.remove(i);
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void setActiveDesk(int i, int i2) {
            DesktopDisplay desktopDisplay = this.desktopDisplays.get(i);
            if (desktopDisplay == null) {
                NavigationEventProcessor$$ExternalSyntheticBUOutline0.m("Expected display#", i, " to exist");
                return;
            }
            Object obj = null;
            boolean z = false;
            for (Object obj2 : desktopDisplay.getOrderedDesks()) {
                if (((Desk) obj2).getDeskId() == i2) {
                    if (z) {
                        Path$$ExternalSyntheticBUOutline0.m("Collection contains more than one matching element.");
                        return;
                    } else {
                        z = true;
                        obj = obj2;
                    }
                }
            }
            if (z) {
                desktopDisplay.setActiveDeskId(Integer.valueOf(((Desk) obj).getDeskId()));
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
            }
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void setDeskInactive(int i) {
            SparseArray<DesktopDisplay> sparseArray = this.desktopDisplays;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                sparseArray.keyAt(i2);
                DesktopDisplay desktopDisplayValueAt = sparseArray.valueAt(i2);
                Integer activeDeskId = desktopDisplayValueAt.getActiveDeskId();
                if (activeDeskId != null && activeDeskId.intValue() == i) {
                    desktopDisplayValueAt.setActiveDeskId(null);
                }
            }
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public Sequence desksSequence() {
            return SequencesKt___SequencesKt.flatMap(SequencesKt__SequencesKt.asSequence(SparseArrayKt.valueIterator(this.desktopDisplays)), new DesktopRepository$$ExternalSyntheticLambda3(4));
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public int getNumberOfDesks(int i) {
            Set<Desk> orderedDesks;
            DesktopDisplay desktopDisplay = this.desktopDisplays.get(i);
            if (desktopDisplay == null || (orderedDesks = desktopDisplay.getOrderedDesks()) == null) {
                return 0;
            }
            return orderedDesks.size();
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void forAllDesks(Function1 function1) {
            SparseArray<DesktopDisplay> sparseArray = this.desktopDisplays;
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                sparseArray.keyAt(i);
                Iterator<T> it = sparseArray.valueAt(i).getOrderedDesks().iterator();
                while (it.hasNext()) {
                    function1.invoke((Desk) it.next());
                }
            }
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DesktopData
        public void forAllDesks(int i, Function1 function1) {
            Sequence sequenceAsSequence = SequencesKt__SequencesKt.asSequence(SparseArrayKt.valueIterator(this.desktopDisplays));
            DesktopRepository$MultiDesktopData$$ExternalSyntheticLambda2 desktopRepository$MultiDesktopData$$ExternalSyntheticLambda2 = new DesktopRepository$MultiDesktopData$$ExternalSyntheticLambda2();
            desktopRepository$MultiDesktopData$$ExternalSyntheticLambda2.f$0 = i;
            VarHandle.storeStoreFence();
            Iterator<Object> it = SequencesKt___SequencesKt.flatMap(SequencesKt___SequencesKt.filter(sequenceAsSequence, desktopRepository$MultiDesktopData$$ExternalSyntheticLambda2), new DesktopRepository$$ExternalSyntheticLambda3(3)).iterator();
            while (it.hasNext()) {
                function1.invoke((Desk) it.next());
            }
        }
    }
}
