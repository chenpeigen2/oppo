package com.android.wm.shell.desktopmode.multidesks;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeTransitionTypes;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.SnapController;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeskSwitchTransitionHandler implements Transitions.TransitionHandler {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "DeskSwitchTransitionHandler";
    private final Context context;
    private final DesktopState desktopState;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private final InteractionJankMonitor interactionJankMonitor;
    private final Map<IBinder, PendingSwitch> pendingTransitions;
    private final Handler shellMainHandler;
    private final SnapController snapController;
    private final Function0 transactionProvider;
    private final Transitions transitions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class DeskSwitchChanges {
        private final Direction direction;
        private final int displayId;
        private final TransitionInfo.Change fromDesk;
        private final int fromDeskId;
        private final int fromDeskPosition;
        private final List<TransitionInfo.Change> fromDeskTasks;
        private final TransitionInfo.Change toDesk;
        private final int toDeskId;
        private final int toDeskPosition;
        private final List<TransitionInfo.Change> toDeskTasks;
        private final int totalDesks;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Direction {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Direction[] $VALUES;
            public static final Direction LEFT = new Direction("LEFT", 0);
            public static final Direction RIGHT = new Direction("RIGHT", 1);

            private static final /* synthetic */ Direction[] $values() {
                return new Direction[]{LEFT, RIGHT};
            }

            static {
                Direction[] directionArr$values = $values();
                $VALUES = directionArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(directionArr$values);
            }

            private Direction(String str, int i) {
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static Direction valueOf(String str) {
                return (Direction) Enum.valueOf(Direction.class, str);
            }

            public static Direction[] values() {
                return (Direction[]) $VALUES.clone();
            }
        }

        public DeskSwitchChanges(int i, TransitionInfo.Change change, List<TransitionInfo.Change> list, TransitionInfo.Change change2, List<TransitionInfo.Change> list2, Direction direction, int i2, int i3, int i4, int i5, int i6) {
            this.displayId = i;
            this.fromDesk = change;
            this.fromDeskTasks = list;
            this.toDesk = change2;
            this.toDeskTasks = list2;
            this.direction = direction;
            this.fromDeskPosition = i2;
            this.toDeskPosition = i3;
            this.totalDesks = i4;
            this.fromDeskId = i5;
            this.toDeskId = i6;
        }

        public static /* synthetic */ DeskSwitchChanges copy$default(DeskSwitchChanges deskSwitchChanges, int i, TransitionInfo.Change change, List list, TransitionInfo.Change change2, List list2, Direction direction, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i = deskSwitchChanges.displayId;
            }
            if ((i7 & 2) != 0) {
                change = deskSwitchChanges.fromDesk;
            }
            if ((i7 & 4) != 0) {
                list = deskSwitchChanges.fromDeskTasks;
            }
            if ((i7 & 8) != 0) {
                change2 = deskSwitchChanges.toDesk;
            }
            if ((i7 & 16) != 0) {
                list2 = deskSwitchChanges.toDeskTasks;
            }
            if ((i7 & 32) != 0) {
                direction = deskSwitchChanges.direction;
            }
            if ((i7 & 64) != 0) {
                i2 = deskSwitchChanges.fromDeskPosition;
            }
            if ((i7 & 128) != 0) {
                i3 = deskSwitchChanges.toDeskPosition;
            }
            if ((i7 & 256) != 0) {
                i4 = deskSwitchChanges.totalDesks;
            }
            if ((i7 & 512) != 0) {
                i5 = deskSwitchChanges.fromDeskId;
            }
            if ((i7 & 1024) != 0) {
                i6 = deskSwitchChanges.toDeskId;
            }
            int i8 = i5;
            int i9 = i6;
            int i10 = i3;
            int i11 = i4;
            Direction direction2 = direction;
            int i12 = i2;
            List list3 = list2;
            List list4 = list;
            return deskSwitchChanges.copy(i, change, list4, change2, list3, direction2, i12, i10, i11, i8, i9);
        }

        public final int component1() {
            return this.displayId;
        }

        public final int component10() {
            return this.fromDeskId;
        }

        public final int component11() {
            return this.toDeskId;
        }

        public final TransitionInfo.Change component2() {
            return this.fromDesk;
        }

        public final List<TransitionInfo.Change> component3() {
            return this.fromDeskTasks;
        }

        public final TransitionInfo.Change component4() {
            return this.toDesk;
        }

        public final List<TransitionInfo.Change> component5() {
            return this.toDeskTasks;
        }

        public final Direction component6() {
            return this.direction;
        }

        public final int component7() {
            return this.fromDeskPosition;
        }

        public final int component8() {
            return this.toDeskPosition;
        }

        public final int component9() {
            return this.totalDesks;
        }

        public final DeskSwitchChanges copy(int i, TransitionInfo.Change change, List<TransitionInfo.Change> list, TransitionInfo.Change change2, List<TransitionInfo.Change> list2, Direction direction, int i2, int i3, int i4, int i5, int i6) {
            return new DeskSwitchChanges(i, change, list, change2, list2, direction, i2, i3, i4, i5, i6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeskSwitchChanges)) {
                return false;
            }
            DeskSwitchChanges deskSwitchChanges = (DeskSwitchChanges) obj;
            return this.displayId == deskSwitchChanges.displayId && Intrinsics.areEqual(this.fromDesk, deskSwitchChanges.fromDesk) && Intrinsics.areEqual(this.fromDeskTasks, deskSwitchChanges.fromDeskTasks) && Intrinsics.areEqual(this.toDesk, deskSwitchChanges.toDesk) && Intrinsics.areEqual(this.toDeskTasks, deskSwitchChanges.toDeskTasks) && this.direction == deskSwitchChanges.direction && this.fromDeskPosition == deskSwitchChanges.fromDeskPosition && this.toDeskPosition == deskSwitchChanges.toDeskPosition && this.totalDesks == deskSwitchChanges.totalDesks && this.fromDeskId == deskSwitchChanges.fromDeskId && this.toDeskId == deskSwitchChanges.toDeskId;
        }

        public final Direction getDirection() {
            return this.direction;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final TransitionInfo.Change getFromDesk() {
            return this.fromDesk;
        }

        public final int getFromDeskId() {
            return this.fromDeskId;
        }

        public final int getFromDeskPosition() {
            return this.fromDeskPosition;
        }

        public final List<TransitionInfo.Change> getFromDeskTasks() {
            return this.fromDeskTasks;
        }

        public final TransitionInfo.Change getToDesk() {
            return this.toDesk;
        }

        public final int getToDeskId() {
            return this.toDeskId;
        }

        public final int getToDeskPosition() {
            return this.toDeskPosition;
        }

        public final List<TransitionInfo.Change> getToDeskTasks() {
            return this.toDeskTasks;
        }

        public final int getTotalDesks() {
            return this.totalDesks;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.displayId) * 31;
            TransitionInfo.Change change = this.fromDesk;
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (change == null ? 0 : change.hashCode())) * 31, 31, this.fromDeskTasks);
            TransitionInfo.Change change2 = this.toDesk;
            return Integer.hashCode(this.toDeskId) + MonoSpline$$ExternalSyntheticOutline0.m(this.fromDeskId, MonoSpline$$ExternalSyntheticOutline0.m(this.totalDesks, MonoSpline$$ExternalSyntheticOutline0.m(this.toDeskPosition, MonoSpline$$ExternalSyntheticOutline0.m(this.fromDeskPosition, (this.direction.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (change2 != null ? change2.hashCode() : 0)) * 31, 31, this.toDeskTasks)) * 31, 31), 31), 31), 31);
        }

        public String toString() {
            List<TransitionInfo.Change> list = this.fromDeskTasks;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) it.next()).getTaskInfo();
                Integer numValueOf = taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null;
                if (numValueOf != null) {
                    arrayList.add(numValueOf);
                }
            }
            List<TransitionInfo.Change> list2 = this.toDeskTasks;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                ActivityManager.RunningTaskInfo taskInfo2 = ((TransitionInfo.Change) it2.next()).getTaskInfo();
                Integer numValueOf2 = taskInfo2 != null ? Integer.valueOf(taskInfo2.taskId) : null;
                if (numValueOf2 != null) {
                    arrayList2.add(numValueOf2);
                }
            }
            int i = this.displayId;
            int i2 = this.fromDeskId;
            int i3 = this.toDeskId;
            Direction direction = this.direction;
            int i4 = this.fromDeskPosition;
            int i5 = this.toDeskPosition;
            int i6 = this.totalDesks;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DeskSwitchChanges(displayId=", i, i2, ", fromDesk=", " with tasks=");
            sbM.append(arrayList);
            sbM.append(", toDesk=");
            sbM.append(i3);
            sbM.append(" with tasks=");
            sbM.append(arrayList2);
            sbM.append(", direction=");
            sbM.append(direction);
            sbM.append(", fromDeskPosition=");
            RectList$$ExternalSyntheticOutline0.m(i4, i5, ", toDeskPosition=", ", totalDesks=", sbM);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(i6, ")", sbM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class PendingSwitch {
        private final int displayId;
        private final int fromDeskId;
        private final int toDeskId;
        private final int userId;

        public PendingSwitch(int i, int i2, int i3, int i4) {
            this.displayId = i;
            this.userId = i2;
            this.fromDeskId = i3;
            this.toDeskId = i4;
        }

        public static /* synthetic */ PendingSwitch copy$default(PendingSwitch pendingSwitch, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = pendingSwitch.displayId;
            }
            if ((i5 & 2) != 0) {
                i2 = pendingSwitch.userId;
            }
            if ((i5 & 4) != 0) {
                i3 = pendingSwitch.fromDeskId;
            }
            if ((i5 & 8) != 0) {
                i4 = pendingSwitch.toDeskId;
            }
            return pendingSwitch.copy(i, i2, i3, i4);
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

        public final PendingSwitch copy(int i, int i2, int i3, int i4) {
            return new PendingSwitch(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingSwitch)) {
                return false;
            }
            PendingSwitch pendingSwitch = (PendingSwitch) obj;
            return this.displayId == pendingSwitch.displayId && this.userId == pendingSwitch.userId && this.fromDeskId == pendingSwitch.fromDeskId && this.toDeskId == pendingSwitch.toDeskId;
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
            return TimerSpan$$ExternalSyntheticOutline0.m(this.fromDeskId, this.toDeskId, ", toDeskId=", ")", FloatList$$ExternalSyntheticOutline0.m("PendingSwitch(displayId=", this.displayId, this.userId, ", userId=", ", fromDeskId="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeskSwitchChanges.Direction.values().length];
            try {
                iArr[DeskSwitchChanges.Direction.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeskSwitchChanges.Direction.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DeskSwitchTransitionHandler(Context context, DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, Transitions transitions, DisplayController displayController, Function0 function0, Handler handler, InteractionJankMonitor interactionJankMonitor, SnapController snapController) {
        this.context = context;
        this.desktopUserRepositories = desktopUserRepositories;
        this.desktopState = desktopState;
        this.transitions = transitions;
        this.displayController = displayController;
        this.transactionProvider = function0;
        this.shellMainHandler = handler;
        this.interactionJankMonitor = interactionJankMonitor;
        this.snapController = snapController;
        this.pendingTransitions = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Transaction _init_$lambda$0() {
        return new SurfaceControl.Transaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getAnimationFraction(Rect rect, Rect rect2, Rect rect3) {
        float f = rect2.left - rect.left;
        if (f == 0.0f) {
            return 0.0f;
        }
        return Math.abs((rect3.left - r2) / f);
    }

    private final DeskSwitchChanges getDeskSwitchChanges(TransitionInfo transitionInfo, int i, int i2, int i3, int i4) {
        Object next;
        Object next2;
        int iIntValue;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
            if (taskInfo != null && taskInfo.taskId == i3) {
                break;
            }
        }
        TransitionInfo.Change change = (TransitionInfo.Change) next;
        Iterator it2 = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            ActivityManager.RunningTaskInfo taskInfo2 = ((TransitionInfo.Change) next2).getTaskInfo();
            if (taskInfo2 != null && taskInfo2.taskId == i4) {
                break;
            }
        }
        TransitionInfo.Change change2 = (TransitionInfo.Change) next2;
        DesktopRepository profile = this.desktopUserRepositories.getProfile(i2);
        Integer deskPosition = profile.getDeskPosition(i3);
        if (deskPosition != null) {
            int iIntValue2 = deskPosition.intValue();
            Integer deskPosition2 = profile.getDeskPosition(i4);
            if (deskPosition2 == null || iIntValue2 == (iIntValue = deskPosition2.intValue())) {
                return null;
            }
            DeskSwitchChanges.Direction direction = iIntValue2 < iIntValue ? DeskSwitchChanges.Direction.RIGHT : DeskSwitchChanges.Direction.LEFT;
            List changes = transitionInfo.getChanges();
            ArrayList arrayList = new ArrayList();
            for (Object obj : changes) {
                ActivityManager.RunningTaskInfo taskInfo3 = ((TransitionInfo.Change) obj).getTaskInfo();
                if (taskInfo3 != null && taskInfo3.parentTaskId == i3) {
                    arrayList.add(obj);
                }
            }
            List changes2 = transitionInfo.getChanges();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : changes2) {
                ActivityManager.RunningTaskInfo taskInfo4 = ((TransitionInfo.Change) obj2).getTaskInfo();
                if (taskInfo4 != null && taskInfo4.parentTaskId == i4) {
                    arrayList2.add(obj2);
                }
            }
            return new DeskSwitchChanges(i, change, arrayList, change2, arrayList2, direction, iIntValue2, iIntValue, profile.getNumberOfDesks(i), i3, i4);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimation$lambda$14(Ref$IntRef ref$IntRef, DeskSwitchTransitionHandler deskSwitchTransitionHandler, DeskSwitchChanges deskSwitchChanges, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i = ref$IntRef.element - 1;
        ref$IntRef.element = i;
        if (i <= 0) {
            deskSwitchTransitionHandler.logD("All animations finished, finishing transition", new Object[0]);
            deskSwitchTransitionHandler.snapController.onDeskSwitchAnimationEnded(deskSwitchChanges.getDisplayId(), deskSwitchChanges.getToDeskId());
            Iterator<T> it = deskSwitchChanges.getFromDeskTasks().iterator();
            while (it.hasNext()) {
                transaction.setAlpha(((TransitionInfo.Change) it.next()).getLeash(), 0.0f);
            }
            Iterator<T> it2 = deskSwitchChanges.getToDeskTasks().iterator();
            while (it2.hasNext()) {
                transaction.setAlpha(((TransitionInfo.Change) it2.next()).getLeash(), 1.0f);
            }
            transitionFinishCallback.onTransitionFinished(null);
            deskSwitchTransitionHandler.interactionJankMonitor.end(ThemeUtilsKt.OPACITY_60);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimation$lambda$15(DeskSwitchTransitionHandler deskSwitchTransitionHandler, Function0 function0) {
        deskSwitchTransitionHandler.logD("lateral animation finished", new Object[0]);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void addPendingTransition(IBinder iBinder, int i, int i2, int i3, int i4) {
        this.pendingTransitions.put(iBinder, new PendingSwitch(i2, i, i3, i4));
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        DeskSwitchChanges deskSwitchChanges;
        DisplayLayout displayLayout;
        Rect rect;
        Rect rect2;
        SurfaceControl leash;
        SurfaceControl leash2;
        PendingSwitch pendingSwitch = this.pendingTransitions.get(iBinder);
        int i = 0;
        if (pendingSwitch == null || (deskSwitchChanges = getDeskSwitchChanges(pendingSwitch, transitionInfo)) == null || (displayLayout = this.displayController.getDisplayLayout(deskSwitchChanges.getDisplayId())) == null) {
            return false;
        }
        Rect rect3 = new Rect(0, 0, displayLayout.width(), displayLayout.height());
        int iWidth = (int) (rect3.width() * 0.25f);
        Rect rect4 = new Rect(rect3);
        DeskSwitchChanges.Direction direction = deskSwitchChanges.getDirection();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i2 = iArr[direction.ordinal()];
        if (i2 == 1) {
            rect = new Rect(rect4);
            rect.offset(iWidth, 0);
        } else {
            if (i2 != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            rect = new Rect(rect4);
            rect.offset(-iWidth, 0);
        }
        int i3 = iArr[deskSwitchChanges.getDirection().ordinal()];
        if (i3 == 1) {
            rect2 = new Rect(rect3);
            rect2.offset(-iWidth, 0);
        } else {
            if (i3 != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            rect2 = new Rect(rect3);
            rect2.offset(iWidth, 0);
        }
        Rect rect5 = new Rect(rect3);
        TransitionInfo.Change fromDesk = deskSwitchChanges.getFromDesk();
        if (fromDesk == null) {
            fromDesk = deskSwitchChanges.getToDesk();
        }
        SurfaceControl leash3 = fromDesk != null ? fromDesk.getLeash() : null;
        if (leash3 != null) {
            this.interactionJankMonitor.begin(leash3, this.context, this.shellMainHandler, ThemeUtilsKt.OPACITY_60);
        }
        Iterator<T> it = deskSwitchChanges.getFromDeskTasks().iterator();
        while (it.hasNext()) {
            transaction.setAlpha(((TransitionInfo.Change) it.next()).getLeash(), 1.0f);
        }
        TransitionInfo.Change fromDesk2 = deskSwitchChanges.getFromDesk();
        if (fromDesk2 != null && (leash2 = fromDesk2.getLeash()) != null) {
            transaction.setPosition(leash2, rect4.left, rect4.top);
        }
        Iterator<T> it2 = deskSwitchChanges.getToDeskTasks().iterator();
        while (it2.hasNext()) {
            transaction.setAlpha(((TransitionInfo.Change) it2.next()).getLeash(), 0.0f);
        }
        TransitionInfo.Change toDesk = deskSwitchChanges.getToDesk();
        if (toDesk != null && (leash = toDesk.getLeash()) != null) {
            transaction.setPosition(leash, rect2.left, rect2.top);
        }
        transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId());
        transaction.apply();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        DeskSwitchTransitionHandler$$ExternalSyntheticLambda0 deskSwitchTransitionHandler$$ExternalSyntheticLambda0 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda0();
        deskSwitchTransitionHandler$$ExternalSyntheticLambda0.f$0 = ref$IntRef;
        deskSwitchTransitionHandler$$ExternalSyntheticLambda0.f$1 = this;
        deskSwitchTransitionHandler$$ExternalSyntheticLambda0.f$2 = deskSwitchChanges;
        deskSwitchTransitionHandler$$ExternalSyntheticLambda0.f$3 = transaction2;
        deskSwitchTransitionHandler$$ExternalSyntheticLambda0.f$4 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        logD("startAnimation: changes=%s", deskSwitchChanges);
        this.snapController.onDeskSwitchAnimationStarting(deskSwitchChanges.getDisplayId(), deskSwitchChanges.getFromDeskId(), deskSwitchChanges.getToDeskId());
        SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) this.transactionProvider.invoke();
        PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(new DeskSwitchAnimationUtils.DeskBoundsChange(new Rect(rect4), new Rect(rect2)));
        DeskSwitchAnimationUtils deskSwitchAnimationUtils = DeskSwitchAnimationUtils.INSTANCE;
        PhysicsAnimator physicsAnimatorAddUpdateListener = companion.spring(deskSwitchAnimationUtils.getDESK_BOUNDS_FROM_X(), rect.left, deskSwitchAnimationUtils.getLATERAL_MOVEMENT_SPRING_CONFIG()).spring(deskSwitchAnimationUtils.getDESK_BOUNDS_TO_X(), rect5.left, deskSwitchAnimationUtils.getLATERAL_MOVEMENT_SPRING_CONFIG()).addUpdateListener(new AnonymousClass2(rect4, rect, ref$BooleanRef, deskSwitchChanges, ref$BooleanRef2, transaction3, deskSwitchTransitionHandler$$ExternalSyntheticLambda0, ref$IntRef));
        DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 deskSwitchTransitionHandler$$ExternalSyntheticLambda1 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda1(i);
        deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$0 = this;
        deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$1 = deskSwitchTransitionHandler$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        PhysicsAnimator physicsAnimatorWithEndActions = physicsAnimatorAddUpdateListener.withEndActions(deskSwitchTransitionHandler$$ExternalSyntheticLambda1);
        ref$IntRef.element++;
        physicsAnimatorWithEndActions.start();
        return true;
    }

    public final IBinder startTransition(WindowContainerTransaction windowContainerTransaction, int i, int i2, int i3, int i4) {
        IBinder iBinderStartTransition = this.transitions.startTransition(DesktopModeTransitionTypes.TRANSIT_DESKTOP_MODE_DESK_TO_DESK_SWITCH, windowContainerTransaction, this);
        this.pendingTransitions.put(iBinderStartTransition, new PendingSwitch(i2, i, i3, i4));
        iBinderStartTransition.getClass();
        return iBinderStartTransition;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DeskSwitchTransitionHandler(Context context, DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, Transitions transitions, DisplayController displayController, Handler handler, InteractionJankMonitor interactionJankMonitor, SnapController snapController) {
        this(context, desktopUserRepositories, desktopState, transitions, displayController, new DeskSwitchTransitionHandler$$ExternalSyntheticLambda2(), handler, interactionJankMonitor, snapController);
    }

    private final DeskSwitchChanges getDeskSwitchChanges(PendingSwitch pendingSwitch, TransitionInfo transitionInfo) {
        return getDeskSwitchChanges(transitionInfo, pendingSwitch.getDisplayId(), pendingSwitch.getUserId(), pendingSwitch.getFromDeskId(), pendingSwitch.getToDeskId());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler$startAnimation$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2<T> implements PhysicsAnimator.UpdateListener {
        final /* synthetic */ DeskSwitchChanges $changes;
        final /* synthetic */ Rect $fromDeskEndBounds;
        final /* synthetic */ Rect $fromDeskStartBounds;
        final /* synthetic */ Ref$BooleanRef $isFadeInStarted;
        final /* synthetic */ Ref$BooleanRef $isFadeOutStarted;
        final /* synthetic */ Function0 $onAnimationEnd;
        final /* synthetic */ Ref$IntRef $runningAnimationCount;
        final /* synthetic */ SurfaceControl.Transaction $tx;

        public AnonymousClass2(Rect rect, Rect rect2, Ref$BooleanRef ref$BooleanRef, DeskSwitchChanges deskSwitchChanges, Ref$BooleanRef ref$BooleanRef2, SurfaceControl.Transaction transaction, Function0 function0, Ref$IntRef ref$IntRef) {
            this.$fromDeskStartBounds = rect;
            this.$fromDeskEndBounds = rect2;
            this.$isFadeOutStarted = ref$BooleanRef;
            this.$changes = deskSwitchChanges;
            this.$isFadeInStarted = ref$BooleanRef2;
            this.$tx = transaction;
            this.$onAnimationEnd = function0;
            this.$runningAnimationCount = ref$IntRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onAnimationUpdateForProperty$lambda$1(DeskSwitchTransitionHandler deskSwitchTransitionHandler, Function0 function0) {
            deskSwitchTransitionHandler.logD("fade out animation finished", new Object[0]);
            function0.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onAnimationUpdateForProperty$lambda$6(DeskSwitchTransitionHandler deskSwitchTransitionHandler, Function0 function0) {
            deskSwitchTransitionHandler.logD("fade in animation finished", new Object[0]);
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void onAnimationUpdateForProperty(DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange, ArrayMap<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate> arrayMap) {
            SurfaceControl leash;
            SurfaceControl leash2;
            SurfaceControl leash3;
            Rect fromDeskBounds = deskBoundsChange.getFromDeskBounds();
            Rect toDeskBounds = deskBoundsChange.getToDeskBounds();
            float animationFraction = DeskSwitchTransitionHandler.this.getAnimationFraction(this.$fromDeskStartBounds, this.$fromDeskEndBounds, fromDeskBounds);
            DeskSwitchAnimationUtils deskSwitchAnimationUtils = DeskSwitchAnimationUtils.INSTANCE;
            float fCoerceIn = RangesKt___RangesKt.coerceIn((animationFraction - deskSwitchAnimationUtils.getFADE_OUT_START_FRACTION()) / (1.0f - deskSwitchAnimationUtils.getFADE_OUT_START_FRACTION()), 0.0f, 1.0f);
            float fCoerceIn2 = RangesKt___RangesKt.coerceIn((animationFraction - deskSwitchAnimationUtils.getFADE_IN_START_FRACTION()) / (1.0f - deskSwitchAnimationUtils.getFADE_IN_START_FRACTION()), 0.0f, 1.0f);
            int i = 1;
            if (animationFraction >= deskSwitchAnimationUtils.getFADE_OUT_START_FRACTION()) {
                Ref$BooleanRef ref$BooleanRef = this.$isFadeOutStarted;
                if (!ref$BooleanRef.element) {
                    ref$BooleanRef.element = true;
                    SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) DeskSwitchTransitionHandler.this.transactionProvider.invoke();
                    PhysicsAnimator.Companion companion = PhysicsAnimator.Companion;
                    List<TransitionInfo.Change> fromDeskTasks = this.$changes.getFromDeskTasks();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(fromDeskTasks, 10));
                    Iterator<T> it = fromDeskTasks.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((TransitionInfo.Change) it.next()).getLeash());
                    }
                    PhysicsAnimator<T> physicsAnimatorSpring = companion.getInstance(new DeskSwitchAnimationUtils.DeskOpacityChange(arrayList, 1.0f)).spring(new DeskSwitchAnimationUtils.DeskAlphaProperty(transaction), 0.0f, DeskSwitchAnimationUtils.INSTANCE.getFADE_OUT_SPRING_CONFIG());
                    DeskSwitchTransitionHandler deskSwitchTransitionHandler = DeskSwitchTransitionHandler.this;
                    Function0 function0 = this.$onAnimationEnd;
                    DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 deskSwitchTransitionHandler$$ExternalSyntheticLambda1 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda1(i);
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$0 = deskSwitchTransitionHandler;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$1 = function0;
                    VarHandle.storeStoreFence();
                    PhysicsAnimator<T> physicsAnimatorWithEndActions = physicsAnimatorSpring.withEndActions(deskSwitchTransitionHandler$$ExternalSyntheticLambda1);
                    Ref$IntRef ref$IntRef = this.$runningAnimationCount;
                    DeskSwitchTransitionHandler deskSwitchTransitionHandler2 = DeskSwitchTransitionHandler.this;
                    ref$IntRef.element++;
                    deskSwitchTransitionHandler2.logD("fade out animation starting", new Object[0]);
                    physicsAnimatorWithEndActions.start();
                }
            }
            if (animationFraction >= DeskSwitchAnimationUtils.INSTANCE.getFADE_IN_START_FRACTION()) {
                Ref$BooleanRef ref$BooleanRef2 = this.$isFadeInStarted;
                if (!ref$BooleanRef2.element) {
                    ref$BooleanRef2.element = true;
                    SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) DeskSwitchTransitionHandler.this.transactionProvider.invoke();
                    TransitionInfo.Change toDesk = this.$changes.getToDesk();
                    if (toDesk != null && (leash3 = toDesk.getLeash()) != null) {
                        transaction2.setAlpha(leash3, 1.0f);
                    }
                    transaction2.apply();
                    PhysicsAnimator.Companion companion2 = PhysicsAnimator.Companion;
                    List<TransitionInfo.Change> toDeskTasks = this.$changes.getToDeskTasks();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(toDeskTasks, 10));
                    Iterator<T> it2 = toDeskTasks.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((TransitionInfo.Change) it2.next()).getLeash());
                    }
                    PhysicsAnimator<T> physicsAnimatorSpring2 = companion2.getInstance(new DeskSwitchAnimationUtils.DeskOpacityChange(arrayList2, 0.0f)).spring(new DeskSwitchAnimationUtils.DeskAlphaProperty(transaction2), 1.0f, DeskSwitchAnimationUtils.INSTANCE.getFADE_IN_SPRING_CONFIG());
                    DeskSwitchTransitionHandler deskSwitchTransitionHandler3 = DeskSwitchTransitionHandler.this;
                    Function0 function02 = this.$onAnimationEnd;
                    DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 deskSwitchTransitionHandler$$ExternalSyntheticLambda12 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda1(2);
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda12.f$0 = deskSwitchTransitionHandler3;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda12.f$1 = function02;
                    VarHandle.storeStoreFence();
                    PhysicsAnimator<T> physicsAnimatorWithEndActions2 = physicsAnimatorSpring2.withEndActions(deskSwitchTransitionHandler$$ExternalSyntheticLambda12);
                    Ref$IntRef ref$IntRef2 = this.$runningAnimationCount;
                    DeskSwitchTransitionHandler deskSwitchTransitionHandler4 = DeskSwitchTransitionHandler.this;
                    ref$IntRef2.element++;
                    deskSwitchTransitionHandler4.logD("fade in animation starting", new Object[0]);
                    physicsAnimatorWithEndActions2.start();
                }
            }
            if (DeskSwitchAnimationUtils.INSTANCE.getDEBUG_ANIMATION()) {
                DeskSwitchTransitionHandler.this.logD("tick(%f): fromAnimBounds=%s toAnimBounds=%s fadeOut=%f fadeIn=%f", Float.valueOf(animationFraction), fromDeskBounds, toDeskBounds, Float.valueOf(fCoerceIn), Float.valueOf(fCoerceIn2));
            }
            SurfaceControl.Transaction transaction3 = this.$tx;
            DeskSwitchChanges deskSwitchChanges = this.$changes;
            TransitionInfo.Change fromDesk = deskSwitchChanges.getFromDesk();
            if (fromDesk != null && (leash2 = fromDesk.getLeash()) != null) {
                transaction3.setPosition(leash2, fromDeskBounds.left, fromDeskBounds.top);
            }
            TransitionInfo.Change toDesk2 = deskSwitchChanges.getToDesk();
            if (toDesk2 != null && (leash = toDesk2.getLeash()) != null) {
                transaction3.setPosition(leash, toDeskBounds.left, toDeskBounds.top);
            }
            transaction3.setFrameTimeline(Choreographer.getInstance().getVsyncId());
            transaction3.apply();
        }

        @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
        public /* bridge */ /* synthetic */ void onAnimationUpdateForProperty(Object obj, ArrayMap arrayMap) {
            onAnimationUpdateForProperty((DeskSwitchAnimationUtils.DeskBoundsChange) obj, (ArrayMap<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate>) arrayMap);
        }
    }
}
