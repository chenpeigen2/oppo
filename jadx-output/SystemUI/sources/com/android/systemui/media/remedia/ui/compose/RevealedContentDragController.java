package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.gesture.NestedDraggable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RevealedContentDragController implements NestedDraggable.Controller {
    public float lastTarget;
    private final Function0 maxBound;
    private final CoroutineScope scope;
    private final Animatable offsetAnimatable = AnimatableKt.Animatable(0.0f, 0.01f);
    private ClosedFloatingPointRange range = RangesKt__RangesKt.rangeTo(0.0f, 1.0f);
    private final MutableState shouldConsumePreScrolls$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.ui.compose.RevealedContentDragController$onDrag$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $newTarget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(float f, Continuation continuation) {
            super(2, continuation);
            this.$newTarget = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RevealedContentDragController.this.new AnonymousClass1(this.$newTarget, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = RevealedContentDragController.this.offsetAnimatable;
                Float fBoxFloat = Boxing.boxFloat(this.$newTarget);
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.ui.compose.RevealedContentDragController$onDragStopped$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $newTarget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, Continuation continuation) {
            super(2, continuation);
            this.$newTarget = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RevealedContentDragController.this.new AnonymousClass2(this.$newTarget, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = RevealedContentDragController.this.offsetAnimatable;
                Float fBoxFloat = Boxing.boxFloat(this.$newTarget);
                this.label = 1;
                if (Animatable.animateTo$default(animatable, fBoxFloat, null, null, null, this, 14) == coroutine_suspended) {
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

    public RevealedContentDragController(CoroutineScope coroutineScope, Function0 function0) {
        this.scope = coroutineScope;
        this.maxBound = function0;
    }

    private final boolean getShouldConsumePreScrolls() {
        return ((Boolean) this.shouldConsumePreScrolls$delegate.getValue()).booleanValue();
    }

    private final void setShouldConsumePreScrolls(boolean z) {
        this.shouldConsumePreScrolls$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public boolean getAutoStopNestedDrags() {
        return true;
    }

    public final float getOffset() {
        return ((Number) this.offsetAnimatable.getValue()).floatValue();
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final float onDrag(float f) {
        float f2 = this.lastTarget;
        float f3 = f + f2;
        float fFloatValue = ((Number) this.range.getStart()).floatValue();
        float fFloatValue2 = ((Number) this.range.getEndInclusive()).floatValue();
        if (f3 < fFloatValue) {
            f3 = fFloatValue;
        }
        if (f3 <= fFloatValue2) {
            fFloatValue2 = f3;
        }
        this.lastTarget = fFloatValue2;
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(fFloatValue2, null), 3);
        return this.lastTarget - f2;
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public Object onDragStopped(float f, Function1 function1, Continuation continuation) {
        float fFloatValue = ((((Number) this.range.getEndInclusive()).floatValue() - ((Number) this.range.getStart()).floatValue()) / 2.0f) + ((Number) this.range.getStart()).floatValue();
        float f2 = this.lastTarget;
        ClosedFloatingPointRange closedFloatingPointRange = this.range;
        float fFloatValue2 = f2 >= fFloatValue ? ((Number) closedFloatingPointRange.getEndInclusive()).floatValue() : ((Number) closedFloatingPointRange.getStart()).floatValue();
        this.lastTarget = fFloatValue2;
        setShouldConsumePreScrolls(!(fFloatValue2 == 0.0f));
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(this.lastTarget, null), 3);
        return Boxing.boxFloat(f);
    }

    public final boolean shouldConsumePostScrolls(float f) {
        float fFloatValue = ((Number) this.maxBound.invoke()).floatValue();
        if (f > 0.0f && this.lastTarget < fFloatValue) {
            this.range = RangesKt__RangesKt.rangeTo(0.0f, ((Number) this.maxBound.invoke()).floatValue());
            return true;
        }
        if (f >= 0.0f || this.lastTarget <= (-fFloatValue)) {
            return false;
        }
        this.range = RangesKt__RangesKt.rangeTo(-((Number) this.maxBound.invoke()).floatValue(), 0.0f);
        return true;
    }

    public final boolean shouldConsumePreScrolls(float f) {
        if (!getShouldConsumePreScrolls()) {
            return false;
        }
        float f2 = this.lastTarget;
        if (f2 > 0.0f && f < 0.0f) {
            this.range = RangesKt__RangesKt.rangeTo(0.0f, ((Number) this.maxBound.invoke()).floatValue());
            return true;
        }
        if (f2 >= 0.0f || f <= 0.0f) {
            return false;
        }
        this.range = RangesKt__RangesKt.rangeTo(-((Number) this.maxBound.invoke()).floatValue(), 0.0f);
        return true;
    }
}
