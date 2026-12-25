package com.android.wm.shell.windowdecor;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.IBinder;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.windowdecor.DragPositioningCallback;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DragSession {
    private final int ctrlType;
    private DesktopRepository desktopRepository;
    private IBinder dragResizeEndTransition;
    private boolean hasFirstMoveEventConsumed;
    private boolean hasMovedTaskSurfaceOffScreen;
    private final DesktopModeEventLogger.Companion.InputMethod inputMethod;
    private boolean isResizingOrAnimatingResize;
    private IBinder pendingBoundsRestoreTransition;
    private final PointF repositionStartPoint;
    private final Rect repositionTaskBounds;
    private final List<DragPositioningCallbackUtility.DragEventListener> resizeEventListeners;
    private final DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger;
    private final int rotation;
    private boolean shouldRestoreBoundsOnMove;
    private final Rect stableBounds;
    private final Rect taskBoundsAtDragStart;
    private final WindowDecorationWrapper windowDecoration;

    public /* synthetic */ DragSession(WindowDecorationWrapper windowDecorationWrapper, int i, Rect rect, PointF pointF, Rect rect2, Rect rect3, int i2, boolean z, boolean z2, IBinder iBinder, boolean z3, IBinder iBinder2, boolean z4, DesktopRepository desktopRepository, DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, DesktopModeEventLogger.Companion.InputMethod inputMethod, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(windowDecorationWrapper, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? new Rect() : rect, (i3 & 8) != 0 ? new PointF() : pointF, (i3 & 16) != 0 ? new Rect() : rect2, (i3 & 32) != 0 ? new Rect() : rect3, (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? false : z, (i3 & 256) != 0 ? false : z2, (i3 & 512) != 0 ? null : iBinder, (i3 & 1024) != 0 ? false : z3, (i3 & 2048) != 0 ? null : iBinder2, (i3 & 4096) == 0 ? z4 : false, (i3 & 8192) == 0 ? desktopRepository : null, (i3 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? DesktopModeEventLogger.Companion.ResizeTrigger.UNKNOWN_RESIZE_TRIGGER : resizeTrigger, (32768 & i3) != 0 ? DesktopModeEventLogger.Companion.InputMethod.UNKNOWN_INPUT_METHOD : inputMethod, (i3 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    public static /* synthetic */ DragSession copy$default(DragSession dragSession, WindowDecorationWrapper windowDecorationWrapper, int i, Rect rect, PointF pointF, Rect rect2, Rect rect3, int i2, boolean z, boolean z2, IBinder iBinder, boolean z3, IBinder iBinder2, boolean z4, DesktopRepository desktopRepository, DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, DesktopModeEventLogger.Companion.InputMethod inputMethod, List list, int i3, Object obj) {
        List list2;
        DesktopModeEventLogger.Companion.InputMethod inputMethod2;
        WindowDecorationWrapper windowDecorationWrapper2;
        DragSession dragSession2;
        DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger2;
        int i4;
        Rect rect4;
        PointF pointF2;
        Rect rect5;
        Rect rect6;
        int i5;
        boolean z5;
        boolean z6;
        IBinder iBinder3;
        boolean z7;
        IBinder iBinder4;
        boolean z8;
        DesktopRepository desktopRepository2;
        WindowDecorationWrapper windowDecorationWrapper3 = (i3 & 1) != 0 ? dragSession.windowDecoration : windowDecorationWrapper;
        int i6 = (i3 & 2) != 0 ? dragSession.ctrlType : i;
        Rect rect7 = (i3 & 4) != 0 ? dragSession.taskBoundsAtDragStart : rect;
        PointF pointF3 = (i3 & 8) != 0 ? dragSession.repositionStartPoint : pointF;
        Rect rect8 = (i3 & 16) != 0 ? dragSession.repositionTaskBounds : rect2;
        Rect rect9 = (i3 & 32) != 0 ? dragSession.stableBounds : rect3;
        int i7 = (i3 & 64) != 0 ? dragSession.rotation : i2;
        boolean z9 = (i3 & 128) != 0 ? dragSession.isResizingOrAnimatingResize : z;
        boolean z10 = (i3 & 256) != 0 ? dragSession.hasMovedTaskSurfaceOffScreen : z2;
        IBinder iBinder5 = (i3 & 512) != 0 ? dragSession.dragResizeEndTransition : iBinder;
        boolean z11 = (i3 & 1024) != 0 ? dragSession.hasFirstMoveEventConsumed : z3;
        IBinder iBinder6 = (i3 & 2048) != 0 ? dragSession.pendingBoundsRestoreTransition : iBinder2;
        boolean z12 = (i3 & 4096) != 0 ? dragSession.shouldRestoreBoundsOnMove : z4;
        DesktopRepository desktopRepository3 = (i3 & 8192) != 0 ? dragSession.desktopRepository : desktopRepository;
        WindowDecorationWrapper windowDecorationWrapper4 = windowDecorationWrapper3;
        DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger3 = (i3 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? dragSession.resizeTrigger : resizeTrigger;
        DesktopModeEventLogger.Companion.InputMethod inputMethod3 = (i3 & 32768) != 0 ? dragSession.inputMethod : inputMethod;
        if ((i3 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0) {
            inputMethod2 = inputMethod3;
            list2 = dragSession.resizeEventListeners;
            resizeTrigger2 = resizeTrigger3;
            i4 = i6;
            rect4 = rect7;
            pointF2 = pointF3;
            rect5 = rect8;
            rect6 = rect9;
            i5 = i7;
            z5 = z9;
            z6 = z10;
            iBinder3 = iBinder5;
            z7 = z11;
            iBinder4 = iBinder6;
            z8 = z12;
            desktopRepository2 = desktopRepository3;
            windowDecorationWrapper2 = windowDecorationWrapper4;
            dragSession2 = dragSession;
        } else {
            list2 = list;
            inputMethod2 = inputMethod3;
            windowDecorationWrapper2 = windowDecorationWrapper4;
            dragSession2 = dragSession;
            resizeTrigger2 = resizeTrigger3;
            i4 = i6;
            rect4 = rect7;
            pointF2 = pointF3;
            rect5 = rect8;
            rect6 = rect9;
            i5 = i7;
            z5 = z9;
            z6 = z10;
            iBinder3 = iBinder5;
            z7 = z11;
            iBinder4 = iBinder6;
            z8 = z12;
            desktopRepository2 = desktopRepository3;
        }
        return dragSession2.copy(windowDecorationWrapper2, i4, rect4, pointF2, rect5, rect6, i5, z5, z6, iBinder3, z7, iBinder4, z8, desktopRepository2, resizeTrigger2, inputMethod2, list2);
    }

    public final WindowDecorationWrapper component1() {
        return this.windowDecoration;
    }

    public final IBinder component10() {
        return this.dragResizeEndTransition;
    }

    public final boolean component11() {
        return this.hasFirstMoveEventConsumed;
    }

    public final IBinder component12() {
        return this.pendingBoundsRestoreTransition;
    }

    public final boolean component13() {
        return this.shouldRestoreBoundsOnMove;
    }

    public final DesktopRepository component14() {
        return this.desktopRepository;
    }

    public final DesktopModeEventLogger.Companion.ResizeTrigger component15() {
        return this.resizeTrigger;
    }

    public final DesktopModeEventLogger.Companion.InputMethod component16() {
        return this.inputMethod;
    }

    public final List<DragPositioningCallbackUtility.DragEventListener> component17() {
        return this.resizeEventListeners;
    }

    public final int component2() {
        return this.ctrlType;
    }

    public final Rect component3() {
        return this.taskBoundsAtDragStart;
    }

    public final PointF component4() {
        return this.repositionStartPoint;
    }

    public final Rect component5() {
        return this.repositionTaskBounds;
    }

    public final Rect component6() {
        return this.stableBounds;
    }

    public final int component7() {
        return this.rotation;
    }

    public final boolean component8() {
        return this.isResizingOrAnimatingResize;
    }

    public final boolean component9() {
        return this.hasMovedTaskSurfaceOffScreen;
    }

    public final DragSession copy(WindowDecorationWrapper windowDecorationWrapper, @DragPositioningCallback.CtrlType int i, Rect rect, PointF pointF, Rect rect2, Rect rect3, int i2, boolean z, boolean z2, IBinder iBinder, boolean z3, IBinder iBinder2, boolean z4, DesktopRepository desktopRepository, DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, DesktopModeEventLogger.Companion.InputMethod inputMethod, List<? extends DragPositioningCallbackUtility.DragEventListener> list) {
        return new DragSession(windowDecorationWrapper, i, rect, pointF, rect2, rect3, i2, z, z2, iBinder, z3, iBinder2, z4, desktopRepository, resizeTrigger, inputMethod, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DragSession)) {
            return false;
        }
        DragSession dragSession = (DragSession) obj;
        return Intrinsics.areEqual(this.windowDecoration, dragSession.windowDecoration) && this.ctrlType == dragSession.ctrlType && Intrinsics.areEqual(this.taskBoundsAtDragStart, dragSession.taskBoundsAtDragStart) && Intrinsics.areEqual(this.repositionStartPoint, dragSession.repositionStartPoint) && Intrinsics.areEqual(this.repositionTaskBounds, dragSession.repositionTaskBounds) && Intrinsics.areEqual(this.stableBounds, dragSession.stableBounds) && this.rotation == dragSession.rotation && this.isResizingOrAnimatingResize == dragSession.isResizingOrAnimatingResize && this.hasMovedTaskSurfaceOffScreen == dragSession.hasMovedTaskSurfaceOffScreen && Intrinsics.areEqual(this.dragResizeEndTransition, dragSession.dragResizeEndTransition) && this.hasFirstMoveEventConsumed == dragSession.hasFirstMoveEventConsumed && Intrinsics.areEqual(this.pendingBoundsRestoreTransition, dragSession.pendingBoundsRestoreTransition) && this.shouldRestoreBoundsOnMove == dragSession.shouldRestoreBoundsOnMove && Intrinsics.areEqual(this.desktopRepository, dragSession.desktopRepository) && this.resizeTrigger == dragSession.resizeTrigger && this.inputMethod == dragSession.inputMethod && Intrinsics.areEqual(this.resizeEventListeners, dragSession.resizeEventListeners);
    }

    public final int getCtrlType() {
        return this.ctrlType;
    }

    public final DesktopRepository getDesktopRepository() {
        return this.desktopRepository;
    }

    public final IBinder getDragResizeEndTransition() {
        return this.dragResizeEndTransition;
    }

    public final boolean getHasFirstMoveEventConsumed() {
        return this.hasFirstMoveEventConsumed;
    }

    public final boolean getHasMovedTaskSurfaceOffScreen() {
        return this.hasMovedTaskSurfaceOffScreen;
    }

    public final DesktopModeEventLogger.Companion.InputMethod getInputMethod() {
        return this.inputMethod;
    }

    public final IBinder getPendingBoundsRestoreTransition() {
        return this.pendingBoundsRestoreTransition;
    }

    public final PointF getRepositionStartPoint() {
        return this.repositionStartPoint;
    }

    public final Rect getRepositionTaskBounds() {
        return this.repositionTaskBounds;
    }

    public final List<DragPositioningCallbackUtility.DragEventListener> getResizeEventListeners() {
        return this.resizeEventListeners;
    }

    public final DesktopModeEventLogger.Companion.ResizeTrigger getResizeTrigger() {
        return this.resizeTrigger;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final boolean getShouldRestoreBoundsOnMove() {
        return this.shouldRestoreBoundsOnMove;
    }

    public final Rect getStableBounds() {
        return this.stableBounds;
    }

    public final Rect getTaskBoundsAtDragStart() {
        return this.taskBoundsAtDragStart;
    }

    public final WindowDecorationWrapper getWindowDecoration() {
        return this.windowDecoration;
    }

    public int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.rotation, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.stableBounds, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.repositionTaskBounds, (this.repositionStartPoint.hashCode() + EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.taskBoundsAtDragStart, MonoSpline$$ExternalSyntheticOutline0.m(this.ctrlType, this.windowDecoration.hashCode() * 31, 31), 31)) * 31, 31), 31), 31), 31, this.isResizingOrAnimatingResize), 31, this.hasMovedTaskSurfaceOffScreen);
        IBinder iBinder = this.dragResizeEndTransition;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (iBinder == null ? 0 : iBinder.hashCode())) * 31, 31, this.hasFirstMoveEventConsumed);
        IBinder iBinder2 = this.pendingBoundsRestoreTransition;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iM2 + (iBinder2 == null ? 0 : iBinder2.hashCode())) * 31, 31, this.shouldRestoreBoundsOnMove);
        DesktopRepository desktopRepository = this.desktopRepository;
        return this.resizeEventListeners.hashCode() + ((this.inputMethod.hashCode() + ((this.resizeTrigger.hashCode() + ((iM3 + (desktopRepository != null ? desktopRepository.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final boolean isResizingOrAnimatingResize() {
        return this.isResizingOrAnimatingResize;
    }

    public final void setDesktopRepository(DesktopRepository desktopRepository) {
        this.desktopRepository = desktopRepository;
    }

    public final void setDragResizeEndTransition(IBinder iBinder) {
        this.dragResizeEndTransition = iBinder;
    }

    public final void setHasFirstMoveEventConsumed(boolean z) {
        this.hasFirstMoveEventConsumed = z;
    }

    public final void setHasMovedTaskSurfaceOffScreen(boolean z) {
        this.hasMovedTaskSurfaceOffScreen = z;
    }

    public final void setPendingBoundsRestoreTransition(IBinder iBinder) {
        this.pendingBoundsRestoreTransition = iBinder;
    }

    public final void setResizingOrAnimatingResize(boolean z) {
        this.isResizingOrAnimatingResize = z;
    }

    public final void setShouldRestoreBoundsOnMove(boolean z) {
        this.shouldRestoreBoundsOnMove = z;
    }

    public String toString() {
        WindowDecorationWrapper windowDecorationWrapper = this.windowDecoration;
        int i = this.ctrlType;
        Rect rect = this.taskBoundsAtDragStart;
        PointF pointF = this.repositionStartPoint;
        Rect rect2 = this.repositionTaskBounds;
        Rect rect3 = this.stableBounds;
        int i2 = this.rotation;
        boolean z = this.isResizingOrAnimatingResize;
        boolean z2 = this.hasMovedTaskSurfaceOffScreen;
        IBinder iBinder = this.dragResizeEndTransition;
        boolean z3 = this.hasFirstMoveEventConsumed;
        IBinder iBinder2 = this.pendingBoundsRestoreTransition;
        boolean z4 = this.shouldRestoreBoundsOnMove;
        DesktopRepository desktopRepository = this.desktopRepository;
        DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger = this.resizeTrigger;
        DesktopModeEventLogger.Companion.InputMethod inputMethod = this.inputMethod;
        List<DragPositioningCallbackUtility.DragEventListener> list = this.resizeEventListeners;
        StringBuilder sb = new StringBuilder("DragSession(windowDecoration=");
        sb.append(windowDecorationWrapper);
        sb.append(", ctrlType=");
        sb.append(i);
        sb.append(", taskBoundsAtDragStart=");
        sb.append(rect);
        sb.append(", repositionStartPoint=");
        sb.append(pointF);
        sb.append(", repositionTaskBounds=");
        sb.append(rect2);
        sb.append(", stableBounds=");
        sb.append(rect3);
        sb.append(", rotation=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i2, ", isResizingOrAnimatingResize=", ", hasMovedTaskSurfaceOffScreen=", sb, z);
        sb.append(z2);
        sb.append(", dragResizeEndTransition=");
        sb.append(iBinder);
        sb.append(", hasFirstMoveEventConsumed=");
        sb.append(z3);
        sb.append(", pendingBoundsRestoreTransition=");
        sb.append(iBinder2);
        sb.append(", shouldRestoreBoundsOnMove=");
        sb.append(z4);
        sb.append(", desktopRepository=");
        sb.append(desktopRepository);
        sb.append(", resizeTrigger=");
        sb.append(resizeTrigger);
        sb.append(", inputMethod=");
        sb.append(inputMethod);
        sb.append(", resizeEventListeners=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DragSession(WindowDecorationWrapper windowDecorationWrapper, @DragPositioningCallback.CtrlType int i, Rect rect, PointF pointF, Rect rect2, Rect rect3, int i2, boolean z, boolean z2, IBinder iBinder, boolean z3, IBinder iBinder2, boolean z4, DesktopRepository desktopRepository, DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, DesktopModeEventLogger.Companion.InputMethod inputMethod, List<? extends DragPositioningCallbackUtility.DragEventListener> list) {
        this.windowDecoration = windowDecorationWrapper;
        this.ctrlType = i;
        this.taskBoundsAtDragStart = rect;
        this.repositionStartPoint = pointF;
        this.repositionTaskBounds = rect2;
        this.stableBounds = rect3;
        this.rotation = i2;
        this.isResizingOrAnimatingResize = z;
        this.hasMovedTaskSurfaceOffScreen = z2;
        this.dragResizeEndTransition = iBinder;
        this.hasFirstMoveEventConsumed = z3;
        this.pendingBoundsRestoreTransition = iBinder2;
        this.shouldRestoreBoundsOnMove = z4;
        this.desktopRepository = desktopRepository;
        this.resizeTrigger = resizeTrigger;
        this.inputMethod = inputMethod;
        this.resizeEventListeners = list;
    }
}
