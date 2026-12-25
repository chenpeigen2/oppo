package com.android.systemui.notifications.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import com.android.compose.gesture.NestedDraggable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadsUpSnoozeDragController implements NestedDraggable, NestedDraggable.Controller {
    private final Function0 isEnabled;
    private final Function0 minOffset;
    private final Animatable offsetAnimatable = AnimatableKt.Animatable(0.0f, 0.01f);
    private final Function1 onSnoozeProgressChanged;
    private final Function0 onSnoozed;
    private final CoroutineScope scope;
    public final float velocityThresholdPx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.ui.composable.HeadsUpSnoozeDragController$onDragStopped$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeadsUpSnoozeDragController.this.onDragStopped(0.0f, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.ui.composable.HeadsUpSnoozeDragController$snapTo$1, reason: invalid class name and case insensitive filesystem */
    final class C14861 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $clampedValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14861(float f, Continuation continuation) {
            super(2, continuation);
            this.$clampedValue = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HeadsUpSnoozeDragController.this.new C14861(this.$clampedValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14861) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = HeadsUpSnoozeDragController.this.offsetAnimatable;
                Float fBoxFloat = Boxing.boxFloat(this.$clampedValue);
                this.label = 1;
                if (animatable.snapTo(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public HeadsUpSnoozeDragController(Function0 function0, Function0 function02, Function0 function03, Function1 function1, CoroutineScope coroutineScope, float f) {
        this.minOffset = function0;
        this.isEnabled = function02;
        this.onSnoozed = function03;
        this.onSnoozeProgressChanged = function1;
        this.scope = coroutineScope;
        this.velocityThresholdPx = f;
    }

    public final float calculateHeadsUpPlaceholderYOffset(float f, float f2) {
        float fFloatValue = ((Number) this.minOffset.invoke()).floatValue();
        if (fFloatValue >= 0.0f) {
            return f;
        }
        return (((f2 + f) * getOffset()) / (-fFloatValue)) + f;
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public /* bridge */ /* synthetic */ boolean getAutoStopNestedDrags() {
        return super.getAutoStopNestedDrags();
    }

    public final float getOffset() {
        return ((Number) this.offsetAnimatable.getValue()).floatValue();
    }

    public final Function1 getOnSnoozeProgressChanged() {
        return this.onSnoozeProgressChanged;
    }

    public final Function0 getOnSnoozed() {
        return this.onSnoozed;
    }

    public final Function0 isEnabled() {
        return this.isEnabled;
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final float onDrag(float f) {
        float offset = getOffset();
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f + offset, ((Number) this.minOffset.invoke()).floatValue(), 0.0f);
        snapTo(fCoerceIn);
        return fCoerceIn - offset;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    /* renamed from: onDragStarted-w4f02Oo */
    public NestedDraggable.Controller mo4871onDragStartedw4f02Oo(long j, float f, int i, PointerType pointerType) {
        this.onSnoozeProgressChanged.invoke(Boolean.TRUE);
        return this;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:62:0x00af
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public java.lang.Object onDragStopped(float r11, kotlin.jvm.functions.Function1 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.HeadsUpSnoozeDragController.onDragStopped(float, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPostScroll(float f) {
        return false;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPreScroll(float f) {
        if (!((Boolean) this.isEnabled.invoke()).booleanValue()) {
            return false;
        }
        float offset = getOffset();
        return (offset == 0.0f && f < 0.0f) || offset < 0.0f;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public boolean shouldStartDrag(PointerInputChange pointerInputChange) {
        return ((Boolean) this.isEnabled.invoke()).booleanValue();
    }

    public final void snapTo(float f) {
        BuildersKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new C14861(RangesKt___RangesKt.coerceIn(f, ((Number) this.minOffset.invoke()).floatValue(), 0.0f), null), 1);
    }
}
