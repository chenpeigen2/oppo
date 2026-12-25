package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BouncerToGoneFlows$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ KeyguardTransitionAnimationFlow.FlowBuilder f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ Ref$ObjectRef f$2;
    public /* synthetic */ BouncerToGoneFlows f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.f$0;
        long j = this.f$1;
        Ref$ObjectRef ref$ObjectRef = this.f$2;
        BouncerToGoneFlows bouncerToGoneFlows = this.f$3;
        Function0 function0 = this.f$4;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Interpolator interpolator = Interpolators.EMPHASIZED_ACCELERATE;
        BouncerToGoneFlows$$ExternalSyntheticLambda3 bouncerToGoneFlows$$ExternalSyntheticLambda3 = new BouncerToGoneFlows$$ExternalSyntheticLambda3();
        BouncerToGoneFlows$$ExternalSyntheticLambda4 bouncerToGoneFlows$$ExternalSyntheticLambda4 = new BouncerToGoneFlows$$ExternalSyntheticLambda4();
        bouncerToGoneFlows$$ExternalSyntheticLambda4.f$0 = ref$ObjectRef;
        bouncerToGoneFlows$$ExternalSyntheticLambda4.f$1 = bouncerToGoneFlows;
        bouncerToGoneFlows$$ExternalSyntheticLambda4.f$2 = function0;
        bouncerToGoneFlows$$ExternalSyntheticLambda4.f$3 = zBooleanValue;
        VarHandle.storeStoreFence();
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, j, bouncerToGoneFlows$$ExternalSyntheticLambda3, 0L, bouncerToGoneFlows$$ExternalSyntheticLambda4, null, null, interpolator, null, 180);
        BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1 bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1 = new BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1();
        bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1.$this_unsafeTransform$inlined = flowM6021sharedFlow74qcysc$default;
        bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1.this$0 = bouncerToGoneFlows;
        bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1.$startState$inlined = ref$ObjectRef;
        VarHandle.storeStoreFence();
        return bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1;
    }
}
