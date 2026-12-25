package com.android.compose.gesture;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.unit.Velocity;
import com.android.compose.gesture.NestedDraggable;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedDraggableNode extends DelegatingNode implements PointerInputModifierNode, NestedScrollConnection, CompositionLocalConsumerModifierNode, OrientationAware {
    private final SuspendingPointerInputModifierNode detectDragsDelegate;
    private NestedDraggable draggable;
    public boolean ignoreNextDrag;
    public boolean lastEventWasScrollWheel;
    private Offset lastFirstDown;
    public boolean nestedDragsEnabled;
    private NestedScrollController nestedScrollController;
    private final NestedScrollDispatcher nestedScrollDispatcher;
    private Orientation orientation;
    private OverscrollEffect overscrollEffect;
    private final LinkedHashMap<PointerId, PointerType> pointersDown;
    private final SuspendingPointerInputModifierNode trackDownPositionDelegate;
    private final SuspendingPointerInputModifierNode trackWheelScroll;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NestedScrollController {
        private final NestedDraggable.Controller controller;
        private final OverscrollEffect overscrollEffect;

        public NestedScrollController(OverscrollEffect overscrollEffect, NestedDraggable.Controller controller) {
            this.overscrollEffect = overscrollEffect;
            this.controller = controller;
        }

        public static /* synthetic */ void ensureOnDragStoppedIsCalled$default(NestedScrollController nestedScrollController) {
            nestedScrollController.ensureOnDragStoppedIsCalled(CoroutineStart.DEFAULT);
        }

        public final void ensureOnDragStoppedIsCalled(CoroutineStart coroutineStart) {
            BuildersKt.launch$default(NestedDraggableNode.this.nestedScrollDispatcher.getCoroutineScope(), null, coroutineStart, new NestedDraggableNode$NestedScrollController$ensureOnDragStoppedIsCalled$1(this, null), 1);
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /* renamed from: flingWithOverscroll-QWom1Mo, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object m4945flingWithOverscrollQWom1Mo(long r9, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
            /*
                r8 = this;
                boolean r0 = r11 instanceof com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1
                if (r0 == 0) goto L14
                r0 = r11
                com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1 r0 = (com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L14
                int r1 = r1 - r2
                r0.label = r1
            L12:
                r6 = r0
                goto L1a
            L14:
                com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1 r0 = new com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1
                r0.<init>(r8, r11)
                goto L12
            L1a:
                java.lang.Object r11 = r6.result
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L39
                if (r1 != r3) goto L33
                java.lang.Object r8 = r6.L$0
                kotlinx.coroutines.CompletableDeferred r8 = (kotlinx.coroutines.CompletableDeferred) r8
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L30
                goto L5b
            L30:
                r0 = move-exception
                r9 = r0
                goto L6e
            L33:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r2
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.CompletableDeferred r11 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(r2)
                com.android.compose.gesture.NestedDraggableNode r1 = com.android.compose.gesture.NestedDraggableNode.this     // Catch: java.lang.Throwable -> L6b
                r4 = r2
                androidx.compose.foundation.OverscrollEffect r2 = r8.overscrollEffect     // Catch: java.lang.Throwable -> L6b
                com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$2 r5 = new com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$2     // Catch: java.lang.Throwable -> L6b
                r5.<init>(r1, r8, r11, r4)     // Catch: java.lang.Throwable -> L6b
                r6.L$0 = r11     // Catch: java.lang.Throwable -> L6b
                r6.J$0 = r9     // Catch: java.lang.Throwable -> L6b
                r6.label = r3     // Catch: java.lang.Throwable -> L6b
                r3 = r9
                java.lang.Object r8 = r1.m4943flingWithOverscrollxgHb9do(r2, r3, r5, r6)     // Catch: java.lang.Throwable -> L6b
                if (r8 != r0) goto L58
                return r0
            L58:
                r7 = r11
                r11 = r8
                r8 = r7
            L5b:
                androidx.compose.ui.unit.Velocity r11 = (androidx.compose.ui.unit.Velocity) r11     // Catch: java.lang.Throwable -> L30
                long r9 = r11.packedValue     // Catch: java.lang.Throwable -> L30
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                kotlinx.coroutines.CompletableDeferredImpl r8 = (kotlinx.coroutines.CompletableDeferredImpl) r8
                r8.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r11)
                androidx.compose.ui.unit.Velocity r8 = androidx.compose.ui.unit.Velocity.m4600boximpl(r9)
                return r8
            L6b:
                r0 = move-exception
                r9 = r0
                r8 = r11
            L6e:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                kotlinx.coroutines.CompletableDeferredImpl r8 = (kotlinx.coroutines.CompletableDeferredImpl) r8
                r8.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r10)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.NestedDraggableNode.NestedScrollController.m4945flingWithOverscrollQWom1Mo(long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final NestedDraggable.Controller getController() {
            return this.controller;
        }
    }

    public static Offset $r8$lambda$BDjJ4UCfqwGRjy6ZVNiOIjGWA94(NestedDraggableNode nestedDraggableNode, NestedScrollController nestedScrollController, Offset offset) {
        float fM4947toFloatk4lQ0M$1 = nestedDraggableNode.m4947toFloatk4lQ0M$1(offset.packedValue);
        float fOnDrag = nestedScrollController.getController().onDrag(fM4947toFloatk4lQ0M$1);
        if (nestedScrollController.getController().getAutoStopNestedDrags() && fOnDrag != fM4947toFloatk4lQ0M$1) {
            nestedScrollController.ensureOnDragStoppedIsCalled(CoroutineStart.UNDISPATCHED);
            nestedDraggableNode.nestedScrollController = null;
        }
        return Offset.m2828boximpl(nestedDraggableNode.m4948toOffsettuRUvjQ$1(fOnDrag));
    }

    /* renamed from: $r8$lambda$ED--0-ppHpuVtZoQJFiraJ4uRQI, reason: not valid java name */
    public static boolean m4937$r8$lambda$ED0ppHpuVtZoQJFiraJ4uRQI(int i, NestedDraggableNode nestedDraggableNode, float f) {
        return i == NestedScrollSource.Companion.m3729getUserInputWNlRxjI() && nestedDraggableNode.draggable.shouldConsumeNestedPreScroll(f);
    }

    /* renamed from: $r8$lambda$n-8n5D0t31FgO7objc8_E_mxme4, reason: not valid java name */
    public static Offset m4939$r8$lambda$n8n5D0t31FgO7objc8_E_mxme4(NestedDraggableNode nestedDraggableNode, NestedDraggable.Controller controller, Offset offset) {
        long j = offset.packedValue;
        NestedScrollDispatcher nestedScrollDispatcher = nestedDraggableNode.nestedScrollDispatcher;
        NestedScrollSource.Companion companion = NestedScrollSource.Companion;
        long jM3719dispatchPreScrollOzD1aCk = nestedScrollDispatcher.m3719dispatchPreScrollOzD1aCk(companion.m3729getUserInputWNlRxjI(), j);
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(j, jM3719dispatchPreScrollOzD1aCk);
        long j2 = Offset.m2828boximpl(nestedDraggableNode.m4948toOffsettuRUvjQ$1(controller.onDrag(nestedDraggableNode.m4947toFloatk4lQ0M$1(Offset.m2828boximpl(jM2834minusMKHz9U).packedValue)))).packedValue;
        return Offset.m2828boximpl(Offset.m2835plusMKHz9U(Offset.m2835plusMKHz9U(j2, jM3719dispatchPreScrollOzD1aCk), nestedDraggableNode.nestedScrollDispatcher.m3717dispatchPostScrollDzOQY0M(companion.m3729getUserInputWNlRxjI(), j2, Offset.m2834minusMKHz9U(jM2834minusMKHz9U, j2))));
    }

    public NestedDraggableNode(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z) {
        this.draggable = nestedDraggable;
        this.orientation = orientation;
        this.overscrollEffect = overscrollEffect;
        this.nestedDragsEnabled = z;
        NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        NestedDraggableNode$trackWheelScroll$1 nestedDraggableNode$trackWheelScroll$1 = new NestedDraggableNode$trackWheelScroll$1(0);
        nestedDraggableNode$trackWheelScroll$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.trackWheelScroll = (SuspendingPointerInputModifierNode) delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(nestedDraggableNode$trackWheelScroll$1));
        NestedDraggableNode$trackWheelScroll$1 nestedDraggableNode$trackWheelScroll$12 = new NestedDraggableNode$trackWheelScroll$1(2);
        nestedDraggableNode$trackWheelScroll$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.trackDownPositionDelegate = (SuspendingPointerInputModifierNode) delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(nestedDraggableNode$trackWheelScroll$12));
        NestedDraggableNode$trackWheelScroll$1 nestedDraggableNode$trackWheelScroll$13 = new NestedDraggableNode$trackWheelScroll$1(1);
        nestedDraggableNode$trackWheelScroll$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.detectDragsDelegate = (SuspendingPointerInputModifierNode) delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(nestedDraggableNode$trackWheelScroll$13));
        this.pointersDown = new LinkedHashMap<>();
        delegate(NestedScrollNodeKt.nestedScrollModifierNode(this, nestedScrollDispatcher));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* renamed from: access$flingWithNestedScroll-TK7Wm2c, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m4940access$flingWithNestedScrollTK7Wm2c(com.android.compose.gesture.NestedDraggableNode r17, long r18, kotlin.jvm.functions.Function2 r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.NestedDraggableNode.m4940access$flingWithNestedScrollTK7Wm2c(com.android.compose.gesture.NestedDraggableNode, long, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$onDrag(NestedDraggableNode nestedDraggableNode, NestedDraggable.Controller controller, PointerInputChange pointerInputChange, float f, VelocityTracker velocityTracker) {
        nestedDraggableNode.getClass();
        VelocityTrackerKt.addPointerInputChange(velocityTracker, pointerInputChange);
        int i = 1;
        if (!controller.isReadyToDrag()) {
            nestedDraggableNode.ignoreNextDrag = true;
            return;
        }
        if (nestedDraggableNode.ignoreNextDrag) {
            nestedDraggableNode.ignoreNextDrag = false;
            return;
        }
        long jM4948toOffsettuRUvjQ$1 = nestedDraggableNode.m4948toOffsettuRUvjQ$1(f);
        NestedDraggableNode$$ExternalSyntheticLambda2 nestedDraggableNode$$ExternalSyntheticLambda2 = new NestedDraggableNode$$ExternalSyntheticLambda2(i);
        nestedDraggableNode$$ExternalSyntheticLambda2.f$0 = nestedDraggableNode;
        nestedDraggableNode$$ExternalSyntheticLambda2.f$1 = controller;
        VarHandle.storeStoreFence();
        nestedDraggableNode.m4944scrollWithOverscroll8S9VItk(jM4948toOffsettuRUvjQ$1, nestedDraggableNode$$ExternalSyntheticLambda2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        if (r9.mo122applyToFlingBMRW4eQ(r6, r8, r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: flingWithOverscroll-xgHb9do, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4943flingWithOverscrollxgHb9do(androidx.compose.foundation.OverscrollEffect r9, long r10, kotlin.jvm.functions.Function2 r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2
            if (r0 == 0) goto L13
            r0 = r13
            com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2 r0 = (com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2 r0 = new com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2
            r0.<init>(r8, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r8 = r0.L$0
            androidx.compose.foundation.OverscrollEffect r8 = (androidx.compose.foundation.OverscrollEffect) r8
            kotlin.ResultKt.throwOnFailure(r13)
            return r13
        L35:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L3b:
            long r10 = r0.J$0
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r8 = r0.L$0
            androidx.compose.foundation.OverscrollEffect r8 = (androidx.compose.foundation.OverscrollEffect) r8
            kotlin.ResultKt.throwOnFailure(r13)
            goto L74
        L49:
            kotlin.ResultKt.throwOnFailure(r13)
            float r13 = r8.m4946toFloatTH1AsA0$1(r10)
            long r6 = r8.m4949toVelocityadjELrA$1(r13)
            if (r9 == 0) goto L79
            com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$3 r8 = new com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$3
            r8.<init>(r12, r3)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r13
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$1 = r12
            r0.J$0 = r10
            r0.J$1 = r6
            r0.label = r5
            java.lang.Object r8 = r9.mo122applyToFlingBMRW4eQ(r6, r8, r0)
            if (r8 != r1) goto L74
            goto L95
        L74:
            androidx.compose.ui.unit.Velocity r8 = androidx.compose.ui.unit.Velocity.m4600boximpl(r10)
            return r8
        L79:
            androidx.compose.ui.unit.Velocity r8 = androidx.compose.ui.unit.Velocity.m4600boximpl(r6)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$1 = r9
            r0.J$0 = r10
            r0.J$1 = r6
            r0.label = r4
            java.lang.Object r8 = r12.invoke(r8, r0)
            if (r8 != r1) goto L96
        L95:
            return r1
        L96:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.NestedDraggableNode.m4943flingWithOverscrollxgHb9do(androidx.compose.foundation.OverscrollEffect, long, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.compose.gesture.OrientationAware
    public Orientation getOrientation() {
        return this.orientation;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    public final void maybeCreateNewController(float f, Function0 function0) {
        if (this.nestedDragsEnabled && this.nestedScrollController == null && !this.lastEventWasScrollWheel && this.lastFirstDown != null && ((Boolean) function0.invoke()).booleanValue()) {
            int size = this.pointersDown.size();
            int i = size < 1 ? 1 : size;
            Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(this.pointersDown.entrySet());
            PointerType pointerType = entry != null ? (PointerType) entry.getValue() : null;
            Offset offset = this.lastFirstDown;
            if (offset != null) {
                this.nestedScrollController = new NestedScrollController(this.overscrollEffect, this.draggable.mo4871onDragStartedw4f02Oo(offset.packedValue, f, i, pointerType));
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            }
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        ((SuspendingPointerInputModifierNodeImpl) this.trackWheelScroll).onCancelPointerInput();
        ((SuspendingPointerInputModifierNodeImpl) this.trackDownPositionDelegate).onCancelPointerInput();
        ((SuspendingPointerInputModifierNodeImpl) this.detectDragsDelegate).onCancelPointerInput();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController != null) {
            NestedScrollController.ensureOnDragStoppedIsCalled$default(nestedScrollController);
        }
        this.nestedScrollController = null;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo119onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        this.trackWheelScroll.mo119onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        this.trackDownPositionDelegate.mo119onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        this.detectDragsDelegate.mo119onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public /* bridge */ /* synthetic */ Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        return super.mo314onPostFlingRZ2iAVY(j, j2, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        if (i == NestedScrollSource.Companion.m3728getSideEffectWNlRxjI()) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        float fM4947toFloatk4lQ0M$1 = m4947toFloatk4lQ0M$1(j2);
        if (fM4947toFloatk4lQ0M$1 == 0.0f) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        float fSignum = Math.signum(fM4947toFloatk4lQ0M$1);
        NestedDraggableNode$$ExternalSyntheticLambda0 nestedDraggableNode$$ExternalSyntheticLambda0 = new NestedDraggableNode$$ExternalSyntheticLambda0();
        nestedDraggableNode$$ExternalSyntheticLambda0.f$0 = this;
        nestedDraggableNode$$ExternalSyntheticLambda0.f$1 = fSignum;
        VarHandle.storeStoreFence();
        maybeCreateNewController(fSignum, nestedDraggableNode$$ExternalSyntheticLambda0);
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController == null) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        if (!nestedScrollController.getController().isReadyToDrag()) {
            this.ignoreNextDrag = true;
            return j2;
        }
        int i2 = 0;
        if (this.ignoreNextDrag) {
            this.ignoreNextDrag = false;
            return j2;
        }
        NestedDraggableNode$$ExternalSyntheticLambda2 nestedDraggableNode$$ExternalSyntheticLambda2 = new NestedDraggableNode$$ExternalSyntheticLambda2(i2);
        nestedDraggableNode$$ExternalSyntheticLambda2.f$0 = this;
        nestedDraggableNode$$ExternalSyntheticLambda2.f$1 = nestedScrollController;
        VarHandle.storeStoreFence();
        return m4944scrollWithOverscroll8S9VItk(j2, nestedDraggableNode$$ExternalSyntheticLambda2);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController == null) {
            return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
        }
        this.nestedScrollController = null;
        return BuildersKt.async$default(this.nestedScrollDispatcher.getCoroutineScope(), null, 3, new NestedDraggableNode$onPreFling$2(nestedScrollController, j, null)).await(continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        float fSignum = Math.signum(m4947toFloatk4lQ0M$1(j));
        NestedDraggableNode$$ExternalSyntheticLambda1 nestedDraggableNode$$ExternalSyntheticLambda1 = new NestedDraggableNode$$ExternalSyntheticLambda1();
        nestedDraggableNode$$ExternalSyntheticLambda1.f$0 = i;
        nestedDraggableNode$$ExternalSyntheticLambda1.f$1 = this;
        nestedDraggableNode$$ExternalSyntheticLambda1.f$2 = fSignum;
        VarHandle.storeStoreFence();
        maybeCreateNewController(fSignum, nestedDraggableNode$$ExternalSyntheticLambda1);
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController == null) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        if (!nestedScrollController.getController().isReadyToDrag()) {
            this.ignoreNextDrag = true;
            return j;
        }
        int i2 = 0;
        if (this.ignoreNextDrag) {
            this.ignoreNextDrag = false;
            return j;
        }
        NestedDraggableNode$$ExternalSyntheticLambda2 nestedDraggableNode$$ExternalSyntheticLambda2 = new NestedDraggableNode$$ExternalSyntheticLambda2(i2);
        nestedDraggableNode$$ExternalSyntheticLambda2.f$0 = this;
        nestedDraggableNode$$ExternalSyntheticLambda2.f$1 = nestedScrollController;
        VarHandle.storeStoreFence();
        return m4944scrollWithOverscroll8S9VItk(j, nestedDraggableNode$$ExternalSyntheticLambda2);
    }

    /* renamed from: scrollWithOverscroll-8S9VItk, reason: not valid java name */
    public final long m4944scrollWithOverscroll8S9VItk(long j, Function1 function1) {
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        if (overscrollEffect == null) {
            return ((Offset) function1.invoke(Offset.m2828boximpl(j))).packedValue;
        }
        int iM3729getUserInputWNlRxjI = NestedScrollSource.Companion.m3729getUserInputWNlRxjI();
        NestedDraggableNode$$ExternalSyntheticLambda4 nestedDraggableNode$$ExternalSyntheticLambda4 = new NestedDraggableNode$$ExternalSyntheticLambda4();
        nestedDraggableNode$$ExternalSyntheticLambda4.f$0 = function1;
        VarHandle.storeStoreFence();
        return overscrollEffect.mo123applyToScrollRhakbz0(j, iM3729getUserInputWNlRxjI, nestedDraggableNode$$ExternalSyntheticLambda4);
    }

    public void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public final void update(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z) {
        this.draggable = nestedDraggable;
        setOrientation(orientation);
        this.overscrollEffect = overscrollEffect;
        this.nestedDragsEnabled = z;
        ((SuspendingPointerInputModifierNodeImpl) this.trackWheelScroll).resetPointerInputHandler();
        ((SuspendingPointerInputModifierNodeImpl) this.trackDownPositionDelegate).resetPointerInputHandler();
        ((SuspendingPointerInputModifierNodeImpl) this.detectDragsDelegate).resetPointerInputHandler();
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController != null) {
            NestedScrollController.ensureOnDragStoppedIsCalled$default(nestedScrollController);
        }
        this.nestedScrollController = null;
    }
}
