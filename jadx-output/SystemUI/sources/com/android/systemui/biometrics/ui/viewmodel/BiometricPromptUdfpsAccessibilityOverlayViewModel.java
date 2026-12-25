package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.UdfpsUtils;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricPromptUdfpsAccessibilityOverlayViewModel extends UdfpsAccessibilityOverlayViewModel {
    private final Context applicationContext;
    private final StateFlow isListeningForUdfps;
    private final PromptViewModel promptViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.BiometricPromptUdfpsAccessibilityOverlayViewModel$isVisibleWhenTouchExplorationEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (BiometricModalities) obj;
            anonymousClass1.L$1 = (PromptAuthState) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BiometricModalities biometricModalities = (BiometricModalities) this.L$0;
            PromptAuthState promptAuthState = (PromptAuthState) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(biometricModalities.getHasUdfps() && !promptAuthState.isAuthenticated);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public BiometricPromptUdfpsAccessibilityOverlayViewModel(Context context, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsUtils udfpsUtils, AccessibilityInteractor accessibilityInteractor, PromptViewModel promptViewModel) {
        super(context, udfpsOverlayInteractor, deviceEntryUdfpsInteractor, udfpsUtils, accessibilityInteractor);
        this.applicationContext = context;
        this.promptViewModel = promptViewModel;
        Flow modalities = promptViewModel.getModalities();
        BiometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1 biometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1 = new BiometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1();
        biometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = modalities;
        VarHandle.storeStoreFence();
        this.isListeningForUdfps = FlowKt.stateIn(biometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1, ViewModelKt.getViewModelScope(this), SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    @Override // com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel
    public StateFlow isListeningForUdfps() {
        return this.isListeningForUdfps;
    }

    @Override // com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel
    public Flow isVisibleWhenTouchExplorationEnabled() {
        return FlowKt.combine(this.promptViewModel.getModalities(), this.promptViewModel.isAuthenticated(), new AnonymousClass1(3, null));
    }
}
