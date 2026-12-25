package com.android.compose.gesture.effect;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Velocity;
import com.android.compose.ui.util.HorizontalSpaceVectorConverter;
import com.android.compose.ui.util.SpaceVectorConverter;
import com.android.compose.ui.util.VerticalSpaceVectorConverter;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class BaseContentOverscrollEffect implements ContentOverscrollEffect {
    private final CoroutineScope animationScope;
    private final AnimationSpec animationSpec;
    private final State isInProgress$delegate;
    private SpaceVectorConverter lastConverter;
    private final Animatable animatable = AnimatableKt.Animatable(0.0f, 0.01f);
    private final MutableState animationState$delegate = SnapshotStateKt.mutableStateOf(AnimationStateKt.AnimationState$default(0.0f, 0.0f, 30), SnapshotStateKt.structuralEqualityPolicy());

    public static boolean $r8$lambda$KYpuyV7u7drFX1AJ70dWXccrF1Q(BaseContentOverscrollEffect baseContentOverscrollEffect) {
        return baseContentOverscrollEffect.getOverscrollDistance() != 0.0f || baseContentOverscrollEffect.animatable.isRunning();
    }

    public BaseContentOverscrollEffect(CoroutineScope coroutineScope, AnimationSpec animationSpec) {
        this.animationScope = coroutineScope;
        this.animationSpec = animationSpec;
        BaseContentOverscrollEffect$$ExternalSyntheticLambda0 baseContentOverscrollEffect$$ExternalSyntheticLambda0 = new BaseContentOverscrollEffect$$ExternalSyntheticLambda0();
        baseContentOverscrollEffect$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isInProgress$delegate = SnapshotStateKt.derivedStateOf(baseContentOverscrollEffect$$ExternalSyntheticLambda0);
    }

    private final AnimationState getAnimationState() {
        return (AnimationState) this.animationState$delegate.getValue();
    }

    private final void setAnimationState(AnimationState animationState) {
        this.animationState$delegate.setValue(animationState);
    }

    @Override // com.android.compose.gesture.effect.ContentOverscrollEffect, androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToFling-BMRW4eQ */
    public Object mo122applyToFlingBMRW4eQ(long j, Function2 function2, Continuation continuation) {
        SpaceVectorConverter spaceVectorConverterConverterOrNull = converterOrNull(Velocity.m4602getXimpl(j), Velocity.m4603getYimpl(j));
        if (spaceVectorConverterConverterOrNull == null) {
            return Unit.INSTANCE;
        }
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new BaseContentOverscrollEffect$applyToFling$4(function2, j, this, spaceVectorConverterConverterOrNull, null), continuation);
        if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCoroutineScope = Unit.INSTANCE;
        }
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.compose.gesture.effect.ContentOverscrollEffect, androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToScroll-Rhakbz0 */
    public long mo123applyToScrollRhakbz0(long j, int i, Function1 function1) {
        long jM2843getZeroF1C5BW0;
        SpaceVectorConverter spaceVectorConverterConverterOrNull = converterOrNull(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (4294967295L & j)));
        if (spaceVectorConverterConverterOrNull == null) {
            return ((Offset) function1.invoke(Offset.m2828boximpl(j))).packedValue;
        }
        float fMo4867toFloatk4lQ0M$1 = spaceVectorConverterConverterOrNull.mo4867toFloatk4lQ0M$1(j);
        float overscrollDistance = getOverscrollDistance();
        boolean z = Math.signum(fMo4867toFloatk4lQ0M$1) == Math.signum(overscrollDistance);
        if (Math.abs(overscrollDistance) <= 0.0f || z) {
            fMo4867toFloatk4lQ0M$1 = 0.0f;
        } else {
            float f = overscrollDistance + fMo4867toFloatk4lQ0M$1;
            float fSignum = Math.signum(overscrollDistance);
            float fSignum2 = Math.signum(f);
            CoroutineScope coroutineScope = this.animationScope;
            if (fSignum == fSignum2) {
                BuildersKt.launch$default(coroutineScope, null, null, new BaseContentOverscrollEffect$applyToScroll$consumedByPreScroll$2(this, f, null), 3);
            } else {
                BuildersKt.launch$default(coroutineScope, null, null, new BaseContentOverscrollEffect$applyToScroll$consumedByPreScroll$1(this, null), 3);
                fMo4867toFloatk4lQ0M$1 = -overscrollDistance;
            }
        }
        long jMo4869toOffsettuRUvjQ$1 = spaceVectorConverterConverterOrNull.mo4869toOffsettuRUvjQ$1(fMo4867toFloatk4lQ0M$1);
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(j, jMo4869toOffsettuRUvjQ$1);
        long j2 = ((Offset) function1.invoke(Offset.m2828boximpl(jM2834minusMKHz9U))).packedValue;
        float fMo4867toFloatk4lQ0M$12 = spaceVectorConverterConverterOrNull.mo4867toFloatk4lQ0M$1(Offset.m2834minusMKHz9U(jM2834minusMKHz9U, j2));
        if (Math.abs(fMo4867toFloatk4lQ0M$12) <= 0.0f || i != NestedScrollSource.Companion.m3729getUserInputWNlRxjI()) {
            jM2843getZeroF1C5BW0 = Offset.Companion.m2843getZeroF1C5BW0();
        } else {
            BuildersKt.launch$default(this.animationScope, null, null, new BaseContentOverscrollEffect$applyToScroll$consumedByPostScroll$1(this, overscrollDistance, fMo4867toFloatk4lQ0M$12, null), 3);
            jM2843getZeroF1C5BW0 = spaceVectorConverterConverterOrNull.mo4869toOffsettuRUvjQ$1(fMo4867toFloatk4lQ0M$12);
        }
        return Offset.m2835plusMKHz9U(Offset.m2835plusMKHz9U(jMo4869toOffsettuRUvjQ$1, j2), jM2843getZeroF1C5BW0);
    }

    public final SpaceVectorConverter converterOrNull(float f, float f2) {
        SpaceVectorConverter spaceVectorConverter;
        if (f != 0.0f && f2 != 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m$1("BaseContentOverscrollEffect only supports single orientation scrolls and velocities");
            return null;
        }
        if (f == 0.0f && f2 == 0.0f) {
            spaceVectorConverter = this.lastConverter;
            if (spaceVectorConverter == null) {
                return null;
            }
        } else {
            spaceVectorConverter = f == 0.0f ? VerticalSpaceVectorConverter.INSTANCE : HorizontalSpaceVectorConverter.INSTANCE;
        }
        SpaceVectorConverter spaceVectorConverter2 = this.lastConverter;
        if (spaceVectorConverter2 == null) {
            this.lastConverter = spaceVectorConverter;
            return spaceVectorConverter;
        }
        if (Intrinsics.areEqual(spaceVectorConverter2, spaceVectorConverter)) {
            return spaceVectorConverter;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("BaseContentOverscrollEffect should always be used in the same orientation");
        return null;
    }

    @Override // com.android.compose.gesture.effect.ContentOverscrollEffect, androidx.compose.foundation.OverscrollEffect
    public /* bridge */ /* synthetic */ Modifier getEffectModifier() {
        return super.getEffectModifier();
    }

    @Override // com.android.compose.gesture.effect.ContentOverscrollEffect, androidx.compose.foundation.OverscrollEffect
    public /* bridge */ /* synthetic */ DelegatableNode getNode() {
        return super.getNode();
    }

    @Override // com.android.compose.gesture.effect.ContentOverscrollEffect
    public float getOverscrollDistance() {
        return ((Number) this.animatable.getValue()).floatValue();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean isInProgress() {
        return ((Boolean) this.isInProgress$delegate.getValue()).booleanValue();
    }

    public final SpaceVectorConverter requireConverter() {
        SpaceVectorConverter spaceVectorConverter = this.lastConverter;
        if (spaceVectorConverter != null) {
            return spaceVectorConverter;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("lastConverter is null, make sure to call requireConverter() only when overscrollDistance != 0f");
        return null;
    }
}
