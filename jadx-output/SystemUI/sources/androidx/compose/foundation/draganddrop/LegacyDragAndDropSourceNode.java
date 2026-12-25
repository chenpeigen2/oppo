package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.MeasuredSizeAwareModifierNode;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LegacyDragAndDropSourceNode extends DelegatingNode implements MeasuredSizeAwareModifierNode {
    private Function2 dragAndDropSourceHandler;
    private Function1 drawDragDecoration;

    public LegacyDragAndDropSourceNode(Function1 function1, Function2 function2) {
        this.drawDragDecoration = function1;
        this.dragAndDropSourceHandler = function2;
        IntSize.Companion.m4577getZeroYbymL2g();
        DragAndDropModifierNode dragAndDropModifierNode = (DragAndDropModifierNode) delegate(DragAndDropNodeKt.DragAndDropModifierNode());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$dragAndDropModifierNode = dragAndDropModifierNode;
        VarHandle.storeStoreFence();
        delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(anonymousClass1));
    }

    public final Function2 getDragAndDropSourceHandler() {
        return this.dragAndDropSourceHandler;
    }

    public final Function1 getDrawDragDecoration() {
        return this.drawDragDecoration;
    }

    @Override // androidx.compose.ui.node.MeasuredSizeAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI, reason: not valid java name */
    public final void mo231onRemeasuredozmzZPI(long j) {
    }

    public final void setDragAndDropSourceHandler(Function2 function2) {
        this.dragAndDropSourceHandler = function2;
    }

    public final void setDrawDragDecoration(Function1 function1) {
        this.drawDragDecoration = function1;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.draganddrop.LegacyDragAndDropSourceNode$1, reason: invalid class name */
    public final class AnonymousClass1 implements PointerInputEventHandler {
        public /* synthetic */ DragAndDropModifierNode $dragAndDropModifierNode;
        public /* synthetic */ LegacyDragAndDropSourceNode this$0;

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            LegacyDragAndDropSourceNode legacyDragAndDropSourceNode = this.this$0;
            Function2 dragAndDropSourceHandler = legacyDragAndDropSourceNode.getDragAndDropSourceHandler();
            DragAndDropModifierNode dragAndDropModifierNode = this.$dragAndDropModifierNode;
            C00011 c00011 = new C00011();
            c00011.$dragAndDropModifierNode = dragAndDropModifierNode;
            c00011.this$0 = legacyDragAndDropSourceNode;
            c00011.$$delegate_0 = pointerInputScope;
            VarHandle.storeStoreFence();
            Object objInvoke = dragAndDropSourceHandler.invoke(c00011, continuation);
            return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.draganddrop.LegacyDragAndDropSourceNode$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00011 implements DragAndDropSourceScope, PointerInputScope {
            public /* synthetic */ PointerInputScope $$delegate_0;
            public /* synthetic */ DragAndDropModifierNode $dragAndDropModifierNode;
            public /* synthetic */ LegacyDragAndDropSourceNode this$0;

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope
            public final Object awaitPointerEventScope(Function2 function2, Continuation continuation) {
                return this.$$delegate_0.awaitPointerEventScope(function2, continuation);
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope, androidx.compose.ui.unit.Density
            public float getDensity() {
                return this.$$delegate_0.getDensity();
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope
            /* renamed from: getExtendedTouchPadding-NH-jbRc */
            public long mo229getExtendedTouchPaddingNHjbRc() {
                return this.$$delegate_0.mo229getExtendedTouchPaddingNHjbRc();
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
            public float getFontScale() {
                return this.$$delegate_0.getFontScale();
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope
            public boolean getInterceptOutOfBoundsChildEvents() {
                return this.$$delegate_0.getInterceptOutOfBoundsChildEvents();
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope
            /* renamed from: getSize-YbymL2g */
            public long mo230getSizeYbymL2g() {
                return this.$$delegate_0.mo230getSizeYbymL2g();
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope
            public ViewConfiguration getViewConfiguration() {
                return this.$$delegate_0.getViewConfiguration();
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: roundToPx--R2X_6o, reason: not valid java name */
            public final int mo232roundToPxR2X_6o(long j) {
                return this.$$delegate_0.mo232roundToPxR2X_6o(j);
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: roundToPx-0680j_4, reason: not valid java name */
            public final int mo233roundToPx0680j_4(float f) {
                return this.$$delegate_0.mo233roundToPx0680j_4(f);
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope
            public void setInterceptOutOfBoundsChildEvents(boolean z) {
                this.$$delegate_0.setInterceptOutOfBoundsChildEvents(z);
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope
            public final void startTransfer(DragAndDropTransferData dragAndDropTransferData) {
                this.$dragAndDropModifierNode.mo2724drag12SF9DM(dragAndDropTransferData, IntSizeKt.m4581toSizeozmzZPI(mo230getSizeYbymL2g()), this.this$0.getDrawDragDecoration());
            }

            @Override // androidx.compose.ui.unit.FontScaling
            /* renamed from: toDp-GaN1DYA, reason: not valid java name */
            public final float mo234toDpGaN1DYA(long j) {
                return this.$$delegate_0.mo234toDpGaN1DYA(j);
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toDp-u2uoSUM, reason: not valid java name */
            public final float mo235toDpu2uoSUM(float f) {
                return this.$$delegate_0.mo235toDpu2uoSUM(f);
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toDpSize-k-rfVVM, reason: not valid java name */
            public final long mo237toDpSizekrfVVM(long j) {
                return this.$$delegate_0.mo237toDpSizekrfVVM(j);
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toPx--R2X_6o, reason: not valid java name */
            public final float mo238toPxR2X_6o(long j) {
                return this.$$delegate_0.mo238toPxR2X_6o(j);
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toPx-0680j_4, reason: not valid java name */
            public final float mo239toPx0680j_4(float f) {
                return this.$$delegate_0.mo239toPx0680j_4(f);
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope, androidx.compose.ui.unit.Density
            public final Rect toRect(DpRect dpRect) {
                return this.$$delegate_0.toRect(null);
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toSize-XkaWNTQ, reason: not valid java name */
            public final long mo240toSizeXkaWNTQ(long j) {
                return this.$$delegate_0.mo240toSizeXkaWNTQ(j);
            }

            @Override // androidx.compose.ui.unit.FontScaling
            /* renamed from: toSp-0xMU5do, reason: not valid java name */
            public final long mo241toSp0xMU5do(float f) {
                return this.$$delegate_0.mo241toSp0xMU5do(f);
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toSp-kPz2Gy4, reason: not valid java name */
            public final long mo242toSpkPz2Gy4(float f) {
                return this.$$delegate_0.mo242toSpkPz2Gy4(f);
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toDp-u2uoSUM, reason: not valid java name */
            public final float mo236toDpu2uoSUM(int i) {
                return this.$$delegate_0.mo236toDpu2uoSUM(i);
            }
        }
    }
}
