package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.State;
import com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PatternBouncerKt$PatternBouncer$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $currentDot$delegate;
    final /* synthetic */ Map<PatternDotViewModel, Animatable> $dotScalingAnimatables;
    final /* synthetic */ State $isAnimationEnabled$delegate;
    final /* synthetic */ Map<PatternDotViewModel, Animatable> $lineFadeOutAnimatables;
    final /* synthetic */ int $lineFadeOutAnimationDelayMs;
    final /* synthetic */ int $lineFadeOutAnimationDurationMs;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ State $selectedDots$delegate;
    final /* synthetic */ PatternBouncerViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternBouncerKt$PatternBouncer$2$1(PatternBouncerViewModel patternBouncerViewModel, Map map, State state, State state2, CoroutineScope coroutineScope, State state3, Map map2, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = patternBouncerViewModel;
        this.$dotScalingAnimatables = map;
        this.$currentDot$delegate = state;
        this.$isAnimationEnabled$delegate = state2;
        this.$scope = coroutineScope;
        this.$selectedDots$delegate = state3;
        this.$lineFadeOutAnimatables = map2;
        this.$lineFadeOutAnimationDurationMs = i;
        this.$lineFadeOutAnimationDelayMs = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PatternBouncerKt$PatternBouncer$2$1(this.$viewModel, this.$dotScalingAnimatables, this.$currentDot$delegate, this.$isAnimationEnabled$delegate, this.$scope, this.$selectedDots$delegate, this.$lineFadeOutAnimatables, this.$lineFadeOutAnimationDurationMs, this.$lineFadeOutAnimationDelayMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PatternBouncerKt$PatternBouncer$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (((PatternDotViewModel) this.$currentDot$delegate.getValue()) != null) {
            this.$viewModel.getBouncerHapticPlayer().playPatternDotFeedback();
        }
        if (!PatternBouncerKt.PatternBouncer$lambda$6(this.$isAnimationEnabled$delegate)) {
            return Unit.INSTANCE;
        }
        Set<Map.Entry<PatternDotViewModel, Animatable>> setEntrySet = this.$dotScalingAnimatables.entrySet();
        CoroutineScope coroutineScope = this.$scope;
        State state = this.$currentDot$delegate;
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            BuildersKt.launch$default(coroutineScope, null, null, new PatternBouncerKt$PatternBouncer$2$1$1$1((Animatable) entry.getValue(), null, Intrinsics.areEqual((PatternDotViewModel) entry.getKey(), (PatternDotViewModel) state.getValue())), 3);
        }
        List<PatternDotViewModel> list = (List) this.$selectedDots$delegate.getValue();
        Map<PatternDotViewModel, Animatable> map = this.$lineFadeOutAnimatables;
        CoroutineScope coroutineScope2 = this.$scope;
        int i = this.$lineFadeOutAnimationDurationMs;
        int i2 = this.$lineFadeOutAnimationDelayMs;
        State state2 = this.$currentDot$delegate;
        for (PatternDotViewModel patternDotViewModel : list) {
            Animatable animatable = map.get(patternDotViewModel);
            if (animatable != null && !animatable.isRunning()) {
                BuildersKt.launch$default(coroutineScope2, null, null, new PatternBouncerKt$PatternBouncer$2$1$2$1$1(patternDotViewModel, animatable, i, i2, state2, null), 3);
            }
        }
        return Unit.INSTANCE;
    }
}
