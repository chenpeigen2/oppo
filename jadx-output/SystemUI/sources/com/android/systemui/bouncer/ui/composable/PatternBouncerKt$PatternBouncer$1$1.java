package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableState;
import com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PatternBouncerKt$PatternBouncer$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Map<PatternDotViewModel, Animatable> $dotAppearFadeInAnimatables;
    final /* synthetic */ Map<PatternDotViewModel, Animatable> $dotAppearMoveUpAnimatables;
    final /* synthetic */ MutableState $entryAnimationCompleted$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternBouncerKt$PatternBouncer$1$1(Map map, Map map2, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$dotAppearFadeInAnimatables = map;
        this.$dotAppearMoveUpAnimatables = map2;
        this.$entryAnimationCompleted$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PatternBouncerKt$PatternBouncer$1$1(this.$dotAppearFadeInAnimatables, this.$dotAppearMoveUpAnimatables, this.$entryAnimationCompleted$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PatternBouncerKt$PatternBouncer$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Map<PatternDotViewModel, Animatable> map = this.$dotAppearFadeInAnimatables;
            Map<PatternDotViewModel, Animatable> map2 = this.$dotAppearMoveUpAnimatables;
            this.label = 1;
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new PatternBouncerKt$showEntryAnimation$2(map, map2, null), this);
            if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCoroutineScope = Unit.INSTANCE;
            }
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$entryAnimationCompleted$delegate.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }
}
