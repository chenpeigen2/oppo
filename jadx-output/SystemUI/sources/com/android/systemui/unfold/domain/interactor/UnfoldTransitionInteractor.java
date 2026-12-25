package com.android.systemui.unfold.domain.interactor;

import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.unfold.data.repository.UnfoldTransitionRepository;
import com.android.systemui.unfold.data.repository.UnfoldTransitionRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldTransitionInteractor {
    private final ConfigurationInteractor configurationInteractor;
    private final UnfoldTransitionRepository repository;
    private final Flow unfoldProgress;
    private final Flow unfoldTransitionStatus;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor$unfoldTranslationX$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        final /* synthetic */ boolean $isOnStartSide;
        /* synthetic */ float F$0;
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(4, continuation);
            this.$isOnStartSide = z;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            float fFloatValue = ((Number) obj).floatValue();
            int iIntValue = ((Number) obj2).intValue();
            int iIntValue2 = ((Number) obj3).intValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$isOnStartSide, (Continuation) obj4);
            anonymousClass2.F$0 = fFloatValue;
            anonymousClass2.I$0 = iIntValue;
            anonymousClass2.I$1 = iIntValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f = this.F$0;
            int i = this.I$0;
            int i2 = this.I$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxFloat((1.0f - f) * i * (this.$isOnStartSide ? 1 : -1) * i2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public UnfoldTransitionInteractor(UnfoldTransitionRepository unfoldTransitionRepository, ConfigurationInteractor configurationInteractor) {
        this.repository = unfoldTransitionRepository;
        this.configurationInteractor = configurationInteractor;
        this.unfoldTransitionStatus = unfoldTransitionRepository.getTransitionStatus();
        Flow transitionStatus = unfoldTransitionRepository.getTransitionStatus();
        UnfoldTransitionInteractor$special$$inlined$map$1 unfoldTransitionInteractor$special$$inlined$map$1 = new UnfoldTransitionInteractor$special$$inlined$map$1(0);
        unfoldTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionStatus;
        VarHandle.storeStoreFence();
        this.unfoldProgress = FlowKt.distinctUntilChanged(FlowKt.onStart(unfoldTransitionInteractor$special$$inlined$map$1, new UnfoldTransitionInteractor$unfoldProgress$2(2, null)));
    }

    public final Flow getUnfoldTransitionStatus() {
        return this.unfoldTransitionStatus;
    }

    public final boolean isAvailable() {
        return ((UnfoldTransitionRepositoryImpl) this.repository).isAvailable();
    }

    public final Flow unfoldTranslationX(boolean z) {
        Flow flow = this.unfoldProgress;
        Flow flowDimensionPixelSize = this.configurationInteractor.dimensionPixelSize(R.dimen.notification_side_paddings_single);
        Flow layoutDirection = this.configurationInteractor.getLayoutDirection();
        UnfoldTransitionInteractor$special$$inlined$map$1 unfoldTransitionInteractor$special$$inlined$map$1 = new UnfoldTransitionInteractor$special$$inlined$map$1(1);
        unfoldTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = layoutDirection;
        VarHandle.storeStoreFence();
        return FlowKt.combine(flow, flowDimensionPixelSize, unfoldTransitionInteractor$special$$inlined$map$1, new AnonymousClass2(z, null));
    }

    public final Object waitForTransitionFinish(Continuation continuation) {
        Flow transitionStatus = this.repository.getTransitionStatus();
        UnfoldTransitionInteractor$special$$inlined$map$1 unfoldTransitionInteractor$special$$inlined$map$1 = new UnfoldTransitionInteractor$special$$inlined$map$1(2);
        unfoldTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionStatus;
        VarHandle.storeStoreFence();
        Object objFirst = FlowKt.first(unfoldTransitionInteractor$special$$inlined$map$1, continuation);
        return objFirst == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }

    public final Object waitForTransitionStart(Continuation continuation) {
        Flow transitionStatus = this.repository.getTransitionStatus();
        UnfoldTransitionInteractor$special$$inlined$map$1 unfoldTransitionInteractor$special$$inlined$map$1 = new UnfoldTransitionInteractor$special$$inlined$map$1(3);
        unfoldTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionStatus;
        VarHandle.storeStoreFence();
        Object objFirst = FlowKt.first(unfoldTransitionInteractor$special$$inlined$map$1, continuation);
        return objFirst == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }
}
