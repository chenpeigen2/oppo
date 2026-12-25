package androidx.compose.foundation.gestures;

import androidx.compose.foundation.GestureConnection;
import androidx.compose.foundation.GestureNodeKt;
import androidx.compose.foundation.gestures.DragDetectionState;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.VelocityKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DragGestureNode extends DelegatingNode implements PointerInputModifierNode, IndirectPointerInputModifierNode, CompositionLocalConsumerModifierNode, GestureConnection {
    private DragDetectionState.AwaitDown _awaitDownState;
    private DragDetectionState.AwaitGesturePickup _awaitGesturePickupState;
    private DragDetectionState.AwaitTouchSlop _awaitTouchSlopState;
    private final Function1 _canDrag;
    private DragDetectionState.Dragging _draggingState;
    private Function1 canDrag;
    private Channel channel;
    private DragDetectionState currentDragState;
    private DragInteraction.Start dragInteraction;
    public boolean enabled;
    private DelegatableNode gestureNode;
    private IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector;
    private MutableInteractionSource interactionSource;
    public boolean isListeningForEvents;
    public boolean isListeningForPointerInputEvents;
    public long nodeOffset;
    private Orientation orientationLock;
    public long previousPositionOnScreen;
    private TouchSlopDetector touchSlopDetector;
    private VelocityTracker velocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DragDetectionState.AwaitDown.AwaitTouchSlop.values().length];
            try {
                DragDetectionState.AwaitDown.AwaitTouchSlop awaitTouchSlop = DragDetectionState.AwaitDown.AwaitTouchSlop.Yes;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1, reason: invalid class name and collision with other inner class name */
        final class C00041 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$ObjectRef<DragEvent> $event;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ DragGestureNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00041(Ref$ObjectRef ref$ObjectRef, DragGestureNode dragGestureNode, Continuation continuation) {
                super(2, continuation);
                this.$event = ref$ObjectRef;
                this.this$0 = dragGestureNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00041 c00041 = new C00041(this.$event, this.this$0, continuation);
                c00041.L$0 = obj;
                return c00041;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00041) create((Function1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0053 -> B:24:0x0056). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0059 -> B:26:0x005a). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 0
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 != r3) goto L18
                    java.lang.Object r1 = r5.L$1
                    kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
                    java.lang.Object r4 = r5.L$0
                    kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L56
                L18:
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                    return r2
                L1e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    java.lang.Object r6 = r5.L$0
                    kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
                    r4 = r6
                L26:
                    kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r6 = r5.$event
                    T r6 = r6.element
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragStopped
                    if (r1 != 0) goto L5d
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragCancelled
                    if (r1 != 0) goto L5d
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragDelta
                    if (r1 == 0) goto L39
                    androidx.compose.foundation.gestures.DragEvent$DragDelta r6 = (androidx.compose.foundation.gestures.DragEvent.DragDelta) r6
                    goto L3a
                L39:
                    r6 = r2
                L3a:
                    if (r6 == 0) goto L3f
                    r4.invoke(r6)
                L3f:
                    kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r1 = r5.$event
                    androidx.compose.foundation.gestures.DragGestureNode r6 = r5.this$0
                    kotlinx.coroutines.channels.Channel r6 = androidx.compose.foundation.gestures.DragGestureNode.access$getChannel$p(r6)
                    if (r6 == 0) goto L59
                    r5.L$0 = r4
                    r5.L$1 = r1
                    r5.label = r3
                    java.lang.Object r6 = r6.receive(r5)
                    if (r6 != r0) goto L56
                    return r0
                L56:
                    androidx.compose.foundation.gestures.DragEvent r6 = (androidx.compose.foundation.gestures.DragEvent) r6
                    goto L5a
                L59:
                    r6 = r2
                L5a:
                    r1.element = r6
                    goto L26
                L5d:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.AnonymousClass1.C00041.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DragGestureNode.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x00f4, code lost:
        
            if (androidx.compose.foundation.gestures.DragGestureNode.access$processDragCancel(r7, r6) != r0) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:44:0x00d3, B:40:0x00bf], limit reached: 56 */
        /* JADX WARN: Path cross not found for [B:46:0x00d7, B:19:0x005c], limit reached: 56 */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[PHI: r1 r3
  0x0032: PHI (r1v14 kotlin.jvm.internal.Ref$ObjectRef) = (r1v6 kotlin.jvm.internal.Ref$ObjectRef), (r1v19 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x002f, B:36:0x00b6] A[DONT_GENERATE, DONT_INLINE]
  0x0032: PHI (r3v8 kotlinx.coroutines.CoroutineScope) = (r3v5 kotlinx.coroutines.CoroutineScope), (r3v10 kotlinx.coroutines.CoroutineScope) binds: [B:13:0x002f, B:36:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[PHI: r4
  0x005c: PHI (r4v7 kotlinx.coroutines.CoroutineScope) = 
  (r4v0 kotlinx.coroutines.CoroutineScope)
  (r4v3 kotlinx.coroutines.CoroutineScope)
  (r4v3 kotlinx.coroutines.CoroutineScope)
  (r4v3 kotlinx.coroutines.CoroutineScope)
  (r4v5 kotlinx.coroutines.CoroutineScope)
  (r4v8 kotlinx.coroutines.CoroutineScope)
 binds: [B:18:0x0054, B:45:0x00d5, B:47:0x00e4, B:41:0x00ce, B:30:0x008c, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00bf A[Catch: CancellationException -> 0x00d1, TryCatch #0 {CancellationException -> 0x00d1, blocks: (B:38:0x00b9, B:40:0x00bf, B:44:0x00d3, B:46:0x00d7), top: B:55:0x00b9 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00d3 A[Catch: CancellationException -> 0x00d1, TryCatch #0 {CancellationException -> 0x00d1, blocks: (B:38:0x00b9, B:40:0x00bf, B:44:0x00d3, B:46:0x00d7), top: B:55:0x00b9 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00f7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008c -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ce -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00d5 -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00e4 -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f4 -> B:11:0x0025). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instructions count: 268
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public DragGestureNode(Function1 function1, boolean z, MutableInteractionSource mutableInteractionSource, Orientation orientation) {
        this.orientationLock = orientation;
        this.canDrag = function1;
        this.enabled = z;
        this.interactionSource = mutableInteractionSource;
        DragGestureNode$$ExternalSyntheticLambda0 dragGestureNode$$ExternalSyntheticLambda0 = new DragGestureNode$$ExternalSyntheticLambda0();
        dragGestureNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this._canDrag = dragGestureNode$$ExternalSyntheticLambda0;
        Offset.Companion companion = Offset.Companion;
        this.previousPositionOnScreen = companion.m2842getUnspecifiedF1C5BW0();
        this.nodeOffset = companion.m2843getZeroF1C5BW0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$processDragCancel(androidx.compose.foundation.gestures.DragGestureNode r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1
            if (r0 == 0) goto L16
            r0 = r7
            androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.interaction.DragInteraction$Start r7 = r6.dragInteraction
            if (r7 == 0) goto L50
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r6.interactionSource
            if (r2 == 0) goto L4e
            androidx.compose.foundation.interaction.DragInteraction$Cancel r5 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r5.<init>(r7)
            r0.label = r4
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r2
            java.lang.Object r7 = r2.emit(r5, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r6.dragInteraction = r3
        L50:
            androidx.compose.foundation.gestures.DragEvent$DragStopped r7 = new androidx.compose.foundation.gestures.DragEvent$DragStopped
            androidx.compose.ui.unit.Velocity$Companion r0 = androidx.compose.ui.unit.Velocity.Companion
            long r0 = r0.m4609getZero9UxMQ8M()
            r2 = 0
            r7.<init>(r0, r2)
            r6.onDragStopped(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.access$processDragCancel(androidx.compose.foundation.gestures.DragGestureNode, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$processDragStart(androidx.compose.foundation.gestures.DragGestureNode r6, androidx.compose.foundation.gestures.DragEvent.DragStarted r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1
            if (r0 == 0) goto L16
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L37
            java.lang.Object r7 = r0.L$1
            androidx.compose.foundation.interaction.DragInteraction$Start r7 = (androidx.compose.foundation.interaction.DragInteraction.Start) r7
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.gestures.DragEvent$DragStarted r0 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7d
        L37:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L3e:
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.gestures.DragEvent$DragStarted r7 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L63
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = r6.dragInteraction
            if (r8 == 0) goto L63
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r6.interactionSource
            if (r2 == 0) goto L63
            androidx.compose.foundation.interaction.DragInteraction$Cancel r5 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r5.<init>(r8)
            r0.L$0 = r7
            r0.label = r4
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r2
            java.lang.Object r8 = r2.emit(r5, r0)
            if (r8 != r1) goto L63
            goto L7a
        L63:
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = new androidx.compose.foundation.interaction.DragInteraction$Start
            r8.<init>()
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r6.interactionSource
            if (r2 == 0) goto L7f
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r3
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r2
            java.lang.Object r0 = r2.emit(r8, r0)
            if (r0 != r1) goto L7b
        L7a:
            return r1
        L7b:
            r0 = r7
            r7 = r8
        L7d:
            r8 = r7
            r7 = r0
        L7f:
            r6.dragInteraction = r8
            long r7 = r7.m268getStartPointF1C5BW0()
            r6.mo247onDragStartedk4lQ0M(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.access$processDragStart(androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.foundation.gestures.DragEvent$DragStarted, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$processDragStop(androidx.compose.foundation.gestures.DragGestureNode r6, androidx.compose.foundation.gestures.DragEvent.DragStopped r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1
            if (r0 == 0) goto L16
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.gestures.DragEvent$DragStopped r7 = (androidx.compose.foundation.gestures.DragEvent.DragStopped) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L54
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = r6.dragInteraction
            if (r8 == 0) goto L56
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r6.interactionSource
            if (r2 == 0) goto L54
            androidx.compose.foundation.interaction.DragInteraction$Stop r5 = new androidx.compose.foundation.interaction.DragInteraction$Stop
            r5.<init>(r8)
            r0.L$0 = r7
            r0.label = r4
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r2
            java.lang.Object r8 = r2.emit(r5, r0)
            if (r8 != r1) goto L54
            return r1
        L54:
            r6.dragInteraction = r3
        L56:
            r6.onDragStopped(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.access$processDragStop(androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.foundation.gestures.DragEvent$DragStopped, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private final DragDetectionState.AwaitDown getAwaitDownState() {
        DragDetectionState.AwaitDown awaitDown = this._awaitDownState;
        if (awaitDown != null) {
            return awaitDown;
        }
        DragDetectionState.AwaitDown awaitDown2 = new DragDetectionState.AwaitDown(DragDetectionState.AwaitDown.AwaitTouchSlop.NotInitialized, false);
        this._awaitDownState = awaitDown2;
        return awaitDown2;
    }

    private final DragDetectionState.AwaitGesturePickup getAwaitGesturePickupState() {
        DragDetectionState.AwaitGesturePickup awaitGesturePickup = this._awaitGesturePickupState;
        if (awaitGesturePickup != null) {
            return awaitGesturePickup;
        }
        DragDetectionState.AwaitGesturePickup awaitGesturePickup2 = new DragDetectionState.AwaitGesturePickup();
        this._awaitGesturePickupState = awaitGesturePickup2;
        return awaitGesturePickup2;
    }

    private final DragDetectionState.AwaitTouchSlop getAwaitTouchSlopState() {
        DragDetectionState.AwaitTouchSlop awaitTouchSlop = this._awaitTouchSlopState;
        if (awaitTouchSlop != null) {
            return awaitTouchSlop;
        }
        DragDetectionState.AwaitTouchSlop awaitTouchSlop2 = new DragDetectionState.AwaitTouchSlop();
        this._awaitTouchSlopState = awaitTouchSlop2;
        return awaitTouchSlop2;
    }

    private final DragDetectionState.Dragging getDraggingState() {
        DragDetectionState.Dragging dragging = this._draggingState;
        if (dragging != null) {
            return dragging;
        }
        DragDetectionState.Dragging dragging2 = new DragDetectionState.Dragging();
        dragging2.pointerId = Long.MAX_VALUE;
        this._draggingState = dragging2;
        return dragging2;
    }

    /* renamed from: moveToAwaitTouchSlopState-aWI9W7U$default, reason: not valid java name */
    public static void m287moveToAwaitTouchSlopStateaWI9W7U$default(DragGestureNode dragGestureNode, PointerInputChange pointerInputChange, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = Offset.Companion.m2843getZeroF1C5BW0();
        }
        DragDetectionState.AwaitTouchSlop awaitTouchSlopState = dragGestureNode.getAwaitTouchSlopState();
        awaitTouchSlopState.setInitialDown(pointerInputChange);
        awaitTouchSlopState.m264setPointerId0FcD4WY(j);
        TouchSlopDetector touchSlopDetector = dragGestureNode.touchSlopDetector;
        Orientation orientation = dragGestureNode.orientationLock;
        if (touchSlopDetector == null) {
            dragGestureNode.touchSlopDetector = new TouchSlopDetector(orientation, 2);
        } else {
            touchSlopDetector.setOrientation(orientation);
            TouchSlopDetector touchSlopDetector2 = dragGestureNode.touchSlopDetector;
            if (touchSlopDetector2 != null) {
                touchSlopDetector2.totalPositionChange = j2;
            }
        }
        awaitTouchSlopState.setVerifyConsumptionInFinalPass(false);
        dragGestureNode.currentDragState = awaitTouchSlopState;
    }

    public final void disposeInteractionSource$1() {
        DragInteraction.Start start = this.dragInteraction;
        if (start != null) {
            MutableInteractionSource mutableInteractionSource = this.interactionSource;
            if (mutableInteractionSource != null) {
                ((MutableInteractionSourceImpl) mutableInteractionSource).tryEmit(new DragInteraction.Cancel(start));
            }
            this.dragInteraction = null;
        }
    }

    public abstract Object drag(Function2 function2, Continuation continuation);

    public final Function1 getCanDrag() {
        return this.canDrag;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final MutableInteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    public final Orientation getOrientationLock() {
        return this.orientationLock;
    }

    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    public final void initializeGestureCoordination$1() {
        if (this.gestureNode == null) {
            this.gestureNode = delegate(GestureNodeKt.gestureNode(this));
        }
    }

    @Override // androidx.compose.foundation.GestureConnection
    public boolean isInterested(PointerInputChange pointerInputChange) {
        if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange)) {
            return this.enabled;
        }
        if (!PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
            if (this.touchSlopDetector == null) {
                this.touchSlopDetector = new TouchSlopDetector(this.orientationLock, 2);
            }
            float touchSlop = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration())).getTouchSlop();
            long jPositionChange = PointerEventKt.positionChange(pointerInputChange);
            TouchSlopDetector touchSlopDetector = this.touchSlopDetector;
            if (touchSlopDetector == null) {
                Path$$ExternalSyntheticBUOutline0.m("Touch slop detector not initialized.");
                return false;
            }
            if (!Offset.m2831equalsimpl0(touchSlopDetector.m330getPostSlopOffsetqto3Fdw(jPositionChange, touchSlop, false), Offset.Companion.m2842getUnspecifiedF1C5BW0()) && touchSlopDetector.m331isDeltaAtAngleOfInterestk4lQ0M(jPositionChange)) {
                return true;
            }
        }
        return false;
    }

    public final void moveToAwaitDownState() {
        DragDetectionState.AwaitDown awaitDownState = getAwaitDownState();
        awaitDownState.setAwaitTouchSlop(DragDetectionState.AwaitDown.AwaitTouchSlop.NotInitialized);
        awaitDownState.setConsumedOnInitial(false);
        this.currentDragState = awaitDownState;
    }

    @Override // androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public final void onCancelIndirectPointerInput() {
        IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector = this.indirectPointerInputDragCycleDetector;
        if (indirectPointerInputDragCycleDetector != null) {
            indirectPointerInputDragCycleDetector.resetDragDetectionState();
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        if (this.isListeningForPointerInputEvents) {
            moveToAwaitDownState();
            if (this.isListeningForEvents) {
                requireChannel().mo11133trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE);
            }
            this.velocityTracker = null;
        }
        this.isListeningForPointerInputEvents = false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.isListeningForEvents = false;
        disposeInteractionSource$1();
        this.nodeOffset = Offset.Companion.m2843getZeroF1C5BW0();
        DelegatableNode delegatableNode = this.gestureNode;
        if (delegatableNode != null) {
            undelegate(delegatableNode);
        }
        this.gestureNode = null;
    }

    public final void onDragEvent(DragEvent dragEvent) {
        if ((dragEvent instanceof DragEvent.DragStarted) && !this.isListeningForEvents) {
            this.isListeningForEvents = true;
            startListeningForEvents();
        }
        requireChannel().mo11133trySendJP2dKIU(dragEvent);
    }

    /* renamed from: onDragStarted-k-4lQ0M */
    public abstract void mo247onDragStartedk4lQ0M(long j);

    public abstract void onDragStopped(DragEvent.DragStopped dragStopped);

    @Override // androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public void onIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent, PointerEventPass pointerEventPass) {
        initializeGestureCoordination$1();
        if (this.enabled) {
            if (this.indirectPointerInputDragCycleDetector == null) {
                this.indirectPointerInputDragCycleDetector = new IndirectPointerInputDragCycleDetector(this);
            }
            IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector = this.indirectPointerInputDragCycleDetector;
            if (indirectPointerInputDragCycleDetector != null) {
                indirectPointerInputDragCycleDetector.processIndirectPointerInputEvent(indirectPointerEvent, pointerEventPass);
            }
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo119onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        PointerInputChange pointerInputChange3;
        boolean z = true;
        this.isListeningForPointerInputEvents = true;
        initializeGestureCoordination$1();
        if (this.enabled) {
            if (this.currentDragState == null) {
                this.currentDragState = getAwaitDownState();
            }
            DragDetectionState dragDetectionState = this.currentDragState;
            if (dragDetectionState == null) {
                Path$$ExternalSyntheticBUOutline0.m("currentDragState should not be null");
                return;
            }
            int i = 0;
            if (dragDetectionState instanceof DragDetectionState.AwaitDown) {
                DragDetectionState.AwaitDown awaitDown = (DragDetectionState.AwaitDown) dragDetectionState;
                if (!pointerEvent.getChanges().isEmpty() && TapGestureDetectorKt.isChangedToDown(pointerEvent, false, false)) {
                    PointerInputChange pointerInputChange4 = (PointerInputChange) CollectionsKt___CollectionsKt.first((List) pointerEvent.getChanges());
                    DragDetectionState.AwaitDown.AwaitTouchSlop awaitTouchSlop = WhenMappings.$EnumSwitchMapping$0[awaitDown.getAwaitTouchSlop().ordinal()] == 1 ? !startDragImmediately() ? DragDetectionState.AwaitDown.AwaitTouchSlop.Yes : DragDetectionState.AwaitDown.AwaitTouchSlop.No : awaitDown.getAwaitTouchSlop();
                    awaitDown.setAwaitTouchSlop(awaitTouchSlop);
                    if (pointerEventPass == PointerEventPass.Initial && awaitTouchSlop == DragDetectionState.AwaitDown.AwaitTouchSlop.No) {
                        pointerInputChange4.consume();
                        awaitDown.setConsumedOnInitial(true);
                    }
                    if (pointerEventPass == PointerEventPass.Main) {
                        if (awaitTouchSlop == DragDetectionState.AwaitDown.AwaitTouchSlop.Yes) {
                            m287moveToAwaitTouchSlopStateaWI9W7U$default(this, pointerInputChange4, pointerInputChange4.m3773getIdJ3iCeTQ(), 0L, 12);
                            return;
                        }
                        if (awaitDown.getConsumedOnInitial()) {
                            Offset.Companion companion = Offset.Companion;
                            m289sendDragStart0AR0LA0(pointerInputChange4, pointerInputChange4, companion.m2843getZeroF1C5BW0());
                            m288sendDragEventUv8p0NA(pointerInputChange4, companion.m2843getZeroF1C5BW0());
                            long jM3773getIdJ3iCeTQ = pointerInputChange4.m3773getIdJ3iCeTQ();
                            DragDetectionState.Dragging draggingState = getDraggingState();
                            draggingState.m266setPointerId0FcD4WY(jM3773getIdJ3iCeTQ);
                            this.currentDragState = draggingState;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            PointerInputChange pointerInputChange5 = null;
            if (!(dragDetectionState instanceof DragDetectionState.AwaitTouchSlop)) {
                if (dragDetectionState instanceof DragDetectionState.AwaitGesturePickup) {
                    DragDetectionState.AwaitGesturePickup awaitGesturePickup = (DragDetectionState.AwaitGesturePickup) dragDetectionState;
                    if (pointerEventPass != PointerEventPass.Final) {
                        return;
                    }
                    List<PointerInputChange> changes = pointerEvent.getChanges();
                    int size = changes.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        if (changes.get(i2).isConsumed()) {
                            z = false;
                            break;
                        }
                        i2++;
                    }
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i >= size2) {
                            break;
                        }
                        if (!changes2.get(i).getPressed()) {
                            i++;
                        } else if (!pointerEvent.getChanges().isEmpty()) {
                            if (z) {
                                long jM3776getPositionF1C5BW0 = ((PointerInputChange) CollectionsKt___CollectionsKt.first((List) pointerEvent.getChanges())).m3776getPositionF1C5BW0();
                                PointerInputChange initialDown = awaitGesturePickup.getInitialDown();
                                initialDown.getClass();
                                long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(jM3776getPositionF1C5BW0, initialDown.m3776getPositionF1C5BW0());
                                PointerInputChange initialDown2 = awaitGesturePickup.getInitialDown();
                                if (initialDown2 != null) {
                                    m287moveToAwaitTouchSlopStateaWI9W7U$default(this, initialDown2, awaitGesturePickup.m261getPointerIdJ3iCeTQ(), jM2834minusMKHz9U, 8);
                                    return;
                                } else {
                                    Path$$ExternalSyntheticBUOutline0.m("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    moveToAwaitDownState();
                    return;
                }
                if (!(dragDetectionState instanceof DragDetectionState.Dragging)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                DragDetectionState.Dragging dragging = (DragDetectionState.Dragging) dragDetectionState;
                if (pointerEventPass != PointerEventPass.Main) {
                    return;
                }
                long jM265getPointerIdJ3iCeTQ = dragging.m265getPointerIdJ3iCeTQ();
                List<PointerInputChange> changes3 = pointerEvent.getChanges();
                int size3 = changes3.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        pointerInputChange = null;
                        break;
                    }
                    pointerInputChange = changes3.get(i3);
                    if (PointerId.m3765equalsimpl0(pointerInputChange.m3773getIdJ3iCeTQ(), jM265getPointerIdJ3iCeTQ)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                PointerInputChange pointerInputChange6 = pointerInputChange;
                if (pointerInputChange6 == null) {
                    return;
                }
                if (!PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange6)) {
                    if (pointerInputChange6.isConsumed()) {
                        requireChannel().mo11133trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE);
                        return;
                    } else {
                        if (Offset.m2832getDistanceimpl(PointerEventKt.positionChangeIgnoreConsumed(pointerInputChange6)) == 0.0f) {
                            return;
                        }
                        m288sendDragEventUv8p0NA(pointerInputChange6, PointerEventKt.positionChange(pointerInputChange6));
                        pointerInputChange6.consume();
                        return;
                    }
                }
                List<PointerInputChange> changes4 = pointerEvent.getChanges();
                int size4 = changes4.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        break;
                    }
                    PointerInputChange pointerInputChange7 = changes4.get(i4);
                    if (pointerInputChange7.getPressed()) {
                        pointerInputChange5 = pointerInputChange7;
                        break;
                    }
                    i4++;
                }
                PointerInputChange pointerInputChange8 = pointerInputChange5;
                if (pointerInputChange8 != null) {
                    dragging.m266setPointerId0FcD4WY(pointerInputChange8.m3773getIdJ3iCeTQ());
                    return;
                }
                if (pointerInputChange6.isConsumed() || !PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange6)) {
                    requireChannel().mo11133trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE);
                } else {
                    VelocityTrackerKt.addPointerInputChange(requireVelocityTracker(), pointerInputChange6);
                    float maximumFlingVelocity = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration())).getMaximumFlingVelocity();
                    long jM3811calculateVelocityAH228Gc = requireVelocityTracker().m3811calculateVelocityAH228Gc(VelocityKt.Velocity(maximumFlingVelocity, maximumFlingVelocity));
                    requireVelocityTracker().resetTracking();
                    requireChannel().mo11133trySendJP2dKIU(new DragEvent.DragStopped(DraggableKt.m291toValidVelocityTH1AsA0(jM3811calculateVelocityAH228Gc), false));
                    this.isListeningForPointerInputEvents = false;
                }
                moveToAwaitDownState();
                return;
            }
            DragDetectionState.AwaitTouchSlop awaitTouchSlop2 = (DragDetectionState.AwaitTouchSlop) dragDetectionState;
            if (pointerEventPass == PointerEventPass.Initial) {
                return;
            }
            List<PointerInputChange> changes5 = pointerEvent.getChanges();
            int size5 = changes5.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    pointerInputChange2 = null;
                    break;
                }
                pointerInputChange2 = changes5.get(i5);
                if (PointerId.m3765equalsimpl0(pointerInputChange2.m3773getIdJ3iCeTQ(), awaitTouchSlop2.m263getPointerIdJ3iCeTQ())) {
                    break;
                } else {
                    i5++;
                }
            }
            PointerInputChange pointerInputChange9 = pointerInputChange2;
            if (pointerInputChange9 == null) {
                List<PointerInputChange> changes6 = pointerEvent.getChanges();
                int size6 = changes6.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size6) {
                        pointerInputChange3 = null;
                        break;
                    }
                    pointerInputChange3 = changes6.get(i6);
                    if (pointerInputChange3.getPressed()) {
                        break;
                    } else {
                        i6++;
                    }
                }
                pointerInputChange9 = pointerInputChange3;
                if (pointerInputChange9 == null) {
                    moveToAwaitDownState();
                    return;
                }
                awaitTouchSlop2.m264setPointerId0FcD4WY(pointerInputChange9.m3773getIdJ3iCeTQ());
            }
            if (pointerEventPass == PointerEventPass.Main) {
                if (pointerInputChange9.isConsumed()) {
                    PointerInputChange initialDown3 = awaitTouchSlop2.getInitialDown();
                    if (initialDown3 == null) {
                        Path$$ExternalSyntheticBUOutline0.m("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long jM263getPointerIdJ3iCeTQ = awaitTouchSlop2.m263getPointerIdJ3iCeTQ();
                    TouchSlopDetector touchSlopDetector = this.touchSlopDetector;
                    if (touchSlopDetector == null) {
                        Path$$ExternalSyntheticBUOutline0.m("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    DragDetectionState.AwaitGesturePickup awaitGesturePickupState = getAwaitGesturePickupState();
                    awaitGesturePickupState.setInitialDown(initialDown3);
                    awaitGesturePickupState.m262setPointerId0FcD4WY(jM263getPointerIdJ3iCeTQ);
                    touchSlopDetector.totalPositionChange = Offset.Companion.m2843getZeroF1C5BW0();
                    awaitGesturePickupState.setTouchSlopDetector(touchSlopDetector);
                    this.currentDragState = awaitGesturePickupState;
                } else if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange9)) {
                    List<PointerInputChange> changes7 = pointerEvent.getChanges();
                    int size7 = changes7.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size7) {
                            break;
                        }
                        PointerInputChange pointerInputChange10 = changes7.get(i7);
                        if (pointerInputChange10.getPressed()) {
                            pointerInputChange5 = pointerInputChange10;
                            break;
                        }
                        i7++;
                    }
                    PointerInputChange pointerInputChange11 = pointerInputChange5;
                    if (pointerInputChange11 == null) {
                        moveToAwaitDownState();
                    } else {
                        awaitTouchSlop2.m264setPointerId0FcD4WY(pointerInputChange11.m3773getIdJ3iCeTQ());
                    }
                } else {
                    float fM284pointerSlopE8SPZFQ = DragGestureDetectorKt.m284pointerSlopE8SPZFQ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration()), pointerInputChange9.m3779getTypeT8wyACA());
                    TouchSlopDetector touchSlopDetector2 = this.touchSlopDetector;
                    if (touchSlopDetector2 == null) {
                        Path$$ExternalSyntheticBUOutline0.m("Touch slop detector not initialized.");
                        return;
                    }
                    long jM330getPostSlopOffsetqto3Fdw = touchSlopDetector2.m330getPostSlopOffsetqto3Fdw(PointerEventKt.positionChangeIgnoreConsumed(pointerInputChange9), fM284pointerSlopE8SPZFQ, true);
                    if ((9223372034707292159L & jM330getPostSlopOffsetqto3Fdw) != 9205357640488583168L) {
                        boolean zIsInterested = isInterested(pointerInputChange9);
                        GestureConnection parentGestureConnection = GestureNodeKt.getParentGestureConnection(this);
                        boolean z2 = parentGestureConnection != null && parentGestureConnection.isInterested(pointerInputChange9);
                        if (zIsInterested || !z2) {
                            pointerInputChange9.consume();
                            PointerInputChange initialDown4 = awaitTouchSlop2.getInitialDown();
                            initialDown4.getClass();
                            m289sendDragStart0AR0LA0(initialDown4, pointerInputChange9, jM330getPostSlopOffsetqto3Fdw);
                            m288sendDragEventUv8p0NA(pointerInputChange9, jM330getPostSlopOffsetqto3Fdw);
                            long jM3773getIdJ3iCeTQ2 = pointerInputChange9.m3773getIdJ3iCeTQ();
                            DragDetectionState.Dragging draggingState2 = getDraggingState();
                            draggingState2.m266setPointerId0FcD4WY(jM3773getIdJ3iCeTQ2);
                            this.currentDragState = draggingState2;
                        } else {
                            awaitTouchSlop2.setVerifyConsumptionInFinalPass(true);
                        }
                    } else {
                        awaitTouchSlop2.setVerifyConsumptionInFinalPass(true);
                    }
                }
            }
            if (pointerEventPass == PointerEventPass.Final && awaitTouchSlop2.getVerifyConsumptionInFinalPass()) {
                if (!pointerInputChange9.isConsumed()) {
                    awaitTouchSlop2.setVerifyConsumptionInFinalPass(false);
                    return;
                }
                PointerInputChange initialDown5 = awaitTouchSlop2.getInitialDown();
                if (initialDown5 == null) {
                    Path$$ExternalSyntheticBUOutline0.m("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long jM263getPointerIdJ3iCeTQ2 = awaitTouchSlop2.m263getPointerIdJ3iCeTQ();
                TouchSlopDetector touchSlopDetector3 = this.touchSlopDetector;
                if (touchSlopDetector3 == null) {
                    Path$$ExternalSyntheticBUOutline0.m("AwaitTouchSlop.touchSlopDetector was not initialized");
                    return;
                }
                DragDetectionState.AwaitGesturePickup awaitGesturePickupState2 = getAwaitGesturePickupState();
                awaitGesturePickupState2.setInitialDown(initialDown5);
                awaitGesturePickupState2.m262setPointerId0FcD4WY(jM263getPointerIdJ3iCeTQ2);
                touchSlopDetector3.totalPositionChange = Offset.Companion.m2843getZeroF1C5BW0();
                awaitGesturePickupState2.setTouchSlopDetector(touchSlopDetector3);
                this.currentDragState = awaitGesturePickupState2;
            }
        }
    }

    public final Channel requireChannel() {
        Channel channel = this.channel;
        if (channel != null) {
            return channel;
        }
        Path$$ExternalSyntheticBUOutline0.m("Events channel not initialized.");
        return null;
    }

    public final VelocityTracker requireVelocityTracker() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            return velocityTracker;
        }
        Path$$ExternalSyntheticBUOutline0.m("Velocity Tracker not initialized.");
        return null;
    }

    /* renamed from: sendDragEvent-Uv8p0NA, reason: not valid java name */
    public final void m288sendDragEventUv8p0NA(PointerInputChange pointerInputChange, long j) {
        long jPositionOnScreen = LayoutCoordinatesKt.positionOnScreen(DelegatableNodeKt.requireLayoutCoordinates(getNode()));
        if (!Offset.m2831equalsimpl0(this.previousPositionOnScreen, Offset.Companion.m2842getUnspecifiedF1C5BW0()) && !Offset.m2831equalsimpl0(jPositionOnScreen, this.previousPositionOnScreen)) {
            this.nodeOffset = Offset.m2835plusMKHz9U(this.nodeOffset, Offset.m2834minusMKHz9U(jPositionOnScreen, this.previousPositionOnScreen));
        }
        this.previousPositionOnScreen = jPositionOnScreen;
        VelocityTrackerKt.m3812addPointerInputChange0AR0LA0(requireVelocityTracker(), pointerInputChange, this.nodeOffset);
        requireChannel().mo11133trySendJP2dKIU(new DragEvent.DragDelta(j, false));
    }

    /* renamed from: sendDragStart-0AR0LA0, reason: not valid java name */
    public final void m289sendDragStart0AR0LA0(PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, long j) {
        if (this.velocityTracker == null) {
            this.velocityTracker = new VelocityTracker();
        }
        VelocityTrackerKt.addPointerInputChange(requireVelocityTracker(), pointerInputChange);
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(pointerInputChange2.m3776getPositionF1C5BW0(), j);
        this.nodeOffset = Offset.Companion.m2843getZeroF1C5BW0();
        if (((Boolean) this.canDrag.invoke(PointerType.m3796boximpl(pointerInputChange.m3779getTypeT8wyACA()))).booleanValue()) {
            if (!this.isListeningForEvents) {
                if (this.channel == null) {
                    this.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
                }
                startListeningForEvents();
            }
            this.previousPositionOnScreen = LayoutCoordinatesKt.positionOnScreen(DelegatableNodeKt.requireLayoutCoordinates(this));
            requireChannel().mo11133trySendJP2dKIU(new DragEvent.DragStarted(jM2834minusMKHz9U));
        }
    }

    public final void setListeningForEvents$foundation(boolean z) {
        this.isListeningForEvents = z;
    }

    public final void setListeningForPointerInputEvents$foundation(boolean z) {
        this.isListeningForPointerInputEvents = z;
    }

    public final void setOrientationLock(Orientation orientation) {
        this.orientationLock = orientation;
    }

    public abstract boolean startDragImmediately();

    public final void startListeningForEvents() {
        this.isListeningForEvents = true;
        if (this.channel == null) {
            this.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
        }
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
    }

    public final void update(Function1 function1, boolean z, MutableInteractionSource mutableInteractionSource, Orientation orientation, boolean z2) {
        this.canDrag = function1;
        boolean z3 = true;
        if (this.enabled != z) {
            this.enabled = z;
            if (!z) {
                disposeInteractionSource$1();
                this.indirectPointerInputDragCycleDetector = null;
            }
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.interactionSource, mutableInteractionSource)) {
            disposeInteractionSource$1();
            this.interactionSource = mutableInteractionSource;
        }
        if (this.orientationLock != orientation) {
            this.orientationLock = orientation;
        } else {
            z3 = z2;
        }
        if (z3) {
            if (this.isListeningForPointerInputEvents) {
                moveToAwaitDownState();
                if (this.isListeningForEvents) {
                    requireChannel().mo11133trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE);
                }
                this.velocityTracker = null;
            }
            IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector = this.indirectPointerInputDragCycleDetector;
            if (indirectPointerInputDragCycleDetector != null) {
                indirectPointerInputDragCycleDetector.resetDragDetectionState();
            }
        }
    }

    @Override // androidx.compose.foundation.GestureConnection
    public boolean isInterested(IndirectPointerInputChange indirectPointerInputChange) {
        return IndirectPointerInputDragCycleDetectorKt.changedToDownIgnoreConsumed(indirectPointerInputChange) && this.enabled;
    }
}
