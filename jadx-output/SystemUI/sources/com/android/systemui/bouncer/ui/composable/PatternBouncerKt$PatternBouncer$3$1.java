package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.State;
import com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PatternBouncerKt$PatternBouncer$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $animateFailure$delegate;
    final /* synthetic */ Map<PatternDotViewModel, Animatable> $dotScalingAnimatables;
    final /* synthetic */ State $dots$delegate;
    final /* synthetic */ PatternBouncerViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternBouncerKt$PatternBouncer$3$1(Map map, PatternBouncerViewModel patternBouncerViewModel, State state, State state2, Continuation continuation) {
        super(2, continuation);
        this.$dotScalingAnimatables = map;
        this.$viewModel = patternBouncerViewModel;
        this.$animateFailure$delegate = state;
        this.$dots$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PatternBouncerKt$PatternBouncer$3$1(this.$dotScalingAnimatables, this.$viewModel, this.$animateFailure$delegate, this.$dots$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PatternBouncerKt$PatternBouncer$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) this.$animateFailure$delegate.getValue()).booleanValue()) {
                List<PatternDotViewModel> list = (List) this.$dots$delegate.getValue();
                Map<PatternDotViewModel, Animatable> map = this.$dotScalingAnimatables;
                this.label = 1;
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                for (PatternDotViewModel patternDotViewModel : list) {
                    int y = patternDotViewModel.getY();
                    while (listCreateListBuilder.size() <= y) {
                        listCreateListBuilder.add(new ArrayList());
                    }
                    ((List) listCreateListBuilder.get(y)).add(patternDotViewModel);
                }
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new PatternBouncerKt$showFailureAnimation$2(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), map, null), this);
                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope = Unit.INSTANCE;
                }
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.$viewModel.onFailureAnimationShown();
        return Unit.INSTANCE;
    }
}
