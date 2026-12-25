package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.core.animation.Interpolator;
import androidx.core.animation.LinearInterpolator;
import androidx.core.animation.PathInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.AuthRippleInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.surfaceeffects.core.dwellrippleeffect.DwellEffectConfig;
import com.android.systemui.surfaceeffects.core.ripple.RippleAnimationConfig;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AuthRippleScrimViewModel extends HydratedActivatable {
    public static final String TAG = "AuthRippleScrimViewModel";
    private static final RippleShader.FadeParams baseRingFadeParams;
    private static final RippleShader.FadeParams centerFillFadeParams;
    private static final Interpolator dwellPulseExpandInterpolator;
    private final AuthRippleInteractor authRippleInteractor;
    private final Flow color;
    private final ReadOnlyProperty dwellEffectConfig$delegate;
    private final ReadOnlyProperty dwellRipplePhase$delegate;
    private final ReadOnlyProperty isDwellExpanding$delegate;
    private final MutableState showUnlockRipple$delegate;
    private final Context sysuiContext;
    private final ReadOnlyProperty unlockRippleConfig$delegate;
    private final StateFlow unlockRippleOrigin;
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(AuthRippleScrimViewModel.class, "unlockRippleConfig", "getUnlockRippleConfig()Lcom/android/systemui/surfaceeffects/core/ripple/RippleAnimationConfig;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, AuthRippleScrimViewModel.class, "dwellEffectConfig", "getDwellEffectConfig()Lcom/android/systemui/surfaceeffects/core/dwellrippleeffect/DwellEffectConfig;", 0), new PropertyReference1Impl(AuthRippleScrimViewModel.class, "dwellRipplePhase", "getDwellRipplePhase()Lcom/android/systemui/deviceentry/domain/interactor/AuthRippleInteractor$DwellRipplePhase;", 0), new PropertyReference1Impl(AuthRippleScrimViewModel.class, "isDwellExpanding", "isDwellExpanding()Z", 0)};
    public static final Companion Companion = new Companion();
    private static final PathInterpolator dwellRetractInterpolator = new PathInterpolator(0.05f, 0.93f, 0.1f, 1.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final RippleShader.FadeParams getBaseRingFadeParams() {
            return AuthRippleScrimViewModel.baseRingFadeParams;
        }

        public final RippleShader.FadeParams getCenterFillFadeParams() {
            return AuthRippleScrimViewModel.centerFillFadeParams;
        }

        public final Interpolator getDwellPulseExpandInterpolator() {
            return AuthRippleScrimViewModel.dwellPulseExpandInterpolator;
        }

        public final PathInterpolator getDwellRetractInterpolator() {
            return AuthRippleScrimViewModel.dwellRetractInterpolator;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        AuthRippleScrimViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthRippleScrimViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onActivated$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ AuthRippleScrimViewModel this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.this$0.setShowUnlockRipple(true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onDeactivated$1, reason: invalid class name and case insensitive filesystem */
    final class C14181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C14181(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthRippleScrimViewModel.this.onDeactivated(this);
        }
    }

    static {
        AuthRippleScrimViewModel$Companion$dwellPulseExpandInterpolator$1 authRippleScrimViewModel$Companion$dwellPulseExpandInterpolator$1 = new AuthRippleScrimViewModel$Companion$dwellPulseExpandInterpolator$1();
        authRippleScrimViewModel$Companion$dwellPulseExpandInterpolator$1.linearInterpolator = new LinearInterpolator();
        authRippleScrimViewModel$Companion$dwellPulseExpandInterpolator$1.easeOutInterpolator = new LinearOutSlowInInterpolator();
        VarHandle.storeStoreFence();
        dwellPulseExpandInterpolator = authRippleScrimViewModel$Companion$dwellPulseExpandInterpolator$1;
        baseRingFadeParams = new RippleShader.FadeParams(0.0f, 0.2f, 0.2f, 1.0f);
        centerFillFadeParams = new RippleShader.FadeParams(0.0f, 0.15f, 0.15f, 0.56f);
    }

    public AuthRippleScrimViewModel(Context context, AuthRippleInteractor authRippleInteractor, KeyguardInteractor keyguardInteractor) {
        super(3, null, false);
        this.sysuiContext = context;
        this.authRippleInteractor = authRippleInteractor;
        StateFlow stateFlowIsDozing = keyguardInteractor.isDozing();
        AuthRippleScrimViewModel$special$$inlined$map$1 authRippleScrimViewModel$special$$inlined$map$1 = new AuthRippleScrimViewModel$special$$inlined$map$1();
        authRippleScrimViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsDozing;
        authRippleScrimViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.color = authRippleScrimViewModel$special$$inlined$map$1;
        StateFlow sensorOrigin = authRippleInteractor.getSensorOrigin();
        this.unlockRippleOrigin = sensorOrigin;
        Boolean bool = Boolean.FALSE;
        this.showUnlockRipple$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(FlowKt.combine(sensorOrigin, authRippleScrimViewModel$special$$inlined$map$1, new AuthRippleScrimViewModel$unlockRippleConfig$2(3, null)), (Flow) null);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.unlockRippleConfig$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        StateFlow udfpsLocation = authRippleInteractor.getUdfpsLocation();
        StateFlow udfpsRadius = authRippleInteractor.getUdfpsRadius();
        AuthRippleScrimViewModel$special$$inlined$map$2 authRippleScrimViewModel$special$$inlined$map$2 = new AuthRippleScrimViewModel$special$$inlined$map$2(0);
        authRippleScrimViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = udfpsRadius;
        VarHandle.storeStoreFence();
        this.dwellEffectConfig$delegate = hydratedStateOf(FlowKt.combine(udfpsLocation, authRippleScrimViewModel$special$$inlined$map$2, authRippleScrimViewModel$special$$inlined$map$1, new AuthRippleScrimViewModel$dwellEffectConfig$3(4, null)), (Flow) null).provideDelegate(this, kPropertyArr[1]);
        this.dwellRipplePhase$delegate = hydratedStateOf(authRippleInteractor.getDwellRipplePhase(), (Flow) AuthRippleInteractor.DwellRipplePhase.IDLE).provideDelegate(this, kPropertyArr[2]);
        StateFlow dwellRipplePhase = authRippleInteractor.getDwellRipplePhase();
        AuthRippleScrimViewModel$special$$inlined$map$2 authRippleScrimViewModel$special$$inlined$map$22 = new AuthRippleScrimViewModel$special$$inlined$map$2(1);
        authRippleScrimViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = dwellRipplePhase;
        VarHandle.storeStoreFence();
        AuthRippleScrimViewModel$special$$inlined$map$2 authRippleScrimViewModel$special$$inlined$map$23 = new AuthRippleScrimViewModel$special$$inlined$map$2(2);
        authRippleScrimViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = authRippleScrimViewModel$special$$inlined$map$22;
        VarHandle.storeStoreFence();
        this.isDwellExpanding$delegate = hydratedStateOf((Flow) authRippleScrimViewModel$special$$inlined$map$23, (AuthRippleScrimViewModel$special$$inlined$map$2) bool).provideDelegate(this, kPropertyArr[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowUnlockRipple(boolean z) {
        this.showUnlockRipple$delegate.setValue(Boolean.valueOf(z));
    }

    public final DwellEffectConfig getDwellEffectConfig() {
        return (DwellEffectConfig) this.dwellEffectConfig$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final AuthRippleInteractor.DwellRipplePhase getDwellRipplePhase() {
        return (AuthRippleInteractor.DwellRipplePhase) this.dwellRipplePhase$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final boolean getShowUnlockRipple() {
        return ((Boolean) this.showUnlockRipple$delegate.getValue()).booleanValue();
    }

    public final RippleAnimationConfig getUnlockRippleConfig() {
        return (RippleAnimationConfig) this.unlockRippleConfig$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r6.collect(r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onActivated$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onActivated$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5c
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = super.onActivated(r0)
            if (r6 != r1) goto L43
            goto L5b
        L43:
            com.android.systemui.deviceentry.domain.interactor.AuthRippleInteractor r6 = r5.authRippleInteractor
            kotlinx.coroutines.flow.Flow r6 = r6.getShowUnlockRipple()
            com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onActivated$2 r2 = new com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onActivated$2
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r3
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L5c
        L5b:
            return r1
        L5c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onDeactivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel.C14181
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onDeactivated$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel.C14181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onDeactivated$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel$onDeactivated$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3c
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            java.lang.Object r5 = super.onDeactivated(r0)
            if (r5 != r1) goto L3c
            return r1
        L3c:
            r5 = 0
            r4.setShowUnlockRipple(r5)
            com.android.systemui.deviceentry.domain.interactor.AuthRippleInteractor r4 = r4.authRippleInteractor
            r4.resetAdbTriggeredRipple()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel.onDeactivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
