package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AlternateBouncerInteractor$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Lazy f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Lazy lazy = this.f$0;
        Flow flowTransitionValue = ((KeyguardTransitionInteractor) lazy.get()).transitionValue(KeyguardState.DOZING);
        AlternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$1 alternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$1 = new AlternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$1(0);
        alternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$1.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        Flow flowTransitionValue2 = ((KeyguardTransitionInteractor) lazy.get()).transitionValue(KeyguardState.AOD);
        AlternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$1 alternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$12 = new AlternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$1(1);
        alternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$12.$this_unsafeTransform$inlined = flowTransitionValue2;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(BooleanFlowOperators.anyOf(alternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$1, alternateBouncerInteractor$isDozingOrAod_delegate$lambda$4$$inlined$map$12));
    }
}
