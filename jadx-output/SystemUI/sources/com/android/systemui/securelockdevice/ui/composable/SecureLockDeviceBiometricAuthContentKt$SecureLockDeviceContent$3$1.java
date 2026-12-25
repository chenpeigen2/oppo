package com.android.systemui.securelockdevice.ui.composable;

import android.view.View;
import androidx.compose.animation.core.MutableTransitionState;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InteractionJankMonitor $interactionJankMonitor;
    final /* synthetic */ boolean $isReadyToDismissBiometricAuth;
    final /* synthetic */ View $view;
    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel $viewModel;
    final /* synthetic */ MutableTransitionState $visibleState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1(MutableTransitionState mutableTransitionState, boolean z, InteractionJankMonitor interactionJankMonitor, View view, SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
        super(2, continuation);
        this.$visibleState = mutableTransitionState;
        this.$isReadyToDismissBiometricAuth = z;
        this.$interactionJankMonitor = interactionJankMonitor;
        this.$view = view;
        this.$viewModel = secureLockDeviceBiometricAuthContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1(this.$visibleState, this.$isReadyToDismissBiometricAuth, this.$interactionJankMonitor, this.$view, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) this.$visibleState.getCurrentState()).booleanValue();
        boolean zIsIdle = this.$visibleState.isIdle();
        boolean zBooleanValue2 = ((Boolean) this.$visibleState.getTargetState()).booleanValue();
        boolean z = this.$isReadyToDismissBiometricAuth;
        InteractionJankMonitor interactionJankMonitor = this.$interactionJankMonitor;
        View view = this.$view;
        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.$viewModel;
        SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda15 secureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda15 = new SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda15(1);
        secureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda15.f$0 = secureLockDeviceBiometricAuthContentViewModel;
        VarHandle.storeStoreFence();
        SecureLockDeviceBiometricAuthContentKt.handleJankMonitoring(zBooleanValue, zIsIdle, zBooleanValue2, z, interactionJankMonitor, view, secureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda15);
        return Unit.INSTANCE;
    }
}
