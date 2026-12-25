package com.android.keyguard;

import android.content.res.ColorStateList;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSecureLockDeviceBiometricAuthViewController extends KeyguardInputViewController {
    private final SecureLockDeviceInteractor secureLockDeviceInteractor;
    private final SecureLockDeviceBiometricAuthContentViewModel.Factory secureLockDeviceViewModelFactory;
    private final KeyguardSecureLockDeviceBiometricAuthView view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController$onInit$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ComposeView $composeView;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController$onInit$1$1, reason: invalid class name and collision with other inner class name */
        final class C00671 extends SuspendLambda implements Function2 {
            final /* synthetic */ ComposeView $composeView;
            int label;
            final /* synthetic */ KeyguardSecureLockDeviceBiometricAuthViewController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00671(KeyguardSecureLockDeviceBiometricAuthViewController keyguardSecureLockDeviceBiometricAuthViewController, ComposeView composeView, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardSecureLockDeviceBiometricAuthViewController;
                this.$composeView = composeView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00671(this.this$0, this.$composeView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00671) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.view.addView(this.$composeView);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComposeView composeView, Continuation continuation) {
            super(3, continuation);
            this.$composeView = composeView;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = KeyguardSecureLockDeviceBiometricAuthViewController.this.new AnonymousClass1(this.$composeView, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C00671(KeyguardSecureLockDeviceBiometricAuthViewController.this, this.$composeView, null), 3);
            return Unit.INSTANCE;
        }
    }

    public KeyguardSecureLockDeviceBiometricAuthViewController(KeyguardSecureLockDeviceBiometricAuthView keyguardSecureLockDeviceBiometricAuthView, SecureLockDeviceBiometricAuthContentViewModel.Factory factory, SecureLockDeviceInteractor secureLockDeviceInteractor, SelectedUserInteractor selectedUserInteractor, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory2, FeatureFlags featureFlags, BouncerHapticPlayer bouncerHapticPlayer) {
        super(keyguardSecureLockDeviceBiometricAuthView, securityMode, keyguardSecurityCallback, emergencyButtonController, factory2, selectedUserInteractor, bouncerHapticPlayer);
        this.view = keyguardSecureLockDeviceBiometricAuthView;
        this.secureLockDeviceViewModelFactory = factory;
        this.secureLockDeviceInteractor = secureLockDeviceInteractor;
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return 0;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final boolean needsInput() {
        return false;
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        ComposeView composeView = new ComposeView(getContext(), null, 0, 6, null);
        composeView.setId(R.id.secure_lock_device_biometric_auth_content);
        KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0 keyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0 = new KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0();
        keyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1013548265, true, keyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0));
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.view, null, new AnonymousClass1(composeView, null), 3);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void showMessage(CharSequence charSequence, ColorStateList colorStateList, boolean z) {
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public boolean startDisappearAnimation(Runnable runnable) {
        this.secureLockDeviceInteractor.setDisappearAnimationFinishedRunnable(runnable);
        return true;
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void updateMessageAreaVisibility() {
    }
}
