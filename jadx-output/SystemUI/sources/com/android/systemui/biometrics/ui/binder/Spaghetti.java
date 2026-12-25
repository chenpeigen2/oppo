package com.android.systemui.biometrics.ui.binder;

import android.content.Context;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintManager;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.BiometricModality;
import com.android.systemui.biometrics.shared.model.BiometricModalityKt;
import com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Spaghetti {
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private Callback legacyCallback;
    private CoroutineScope lifecycleScope;
    private final List<String> lockoutErrorStrings;
    private final List<String> lockoutErrorStringsForFp;
    private BiometricModalities modalities = new BiometricModalities(null, null);
    private final View view;
    private final PromptViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onAuthenticated();

        void onAuthenticatedAndConfirmed();

        void onButtonNegative();

        void onButtonTryAgain();

        void onContentViewMoreOptionsButtonPressed();

        void onError();

        void onFallbackOptionPressed(int i);

        void onPauseAuthentication();

        void onResumeAuthentication();

        void onStartDelayedFingerprintSensor();

        void onUseDeviceCredential();

        void onUserCanceled();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$attach$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements DefaultLifecycleObserver {
        public /* synthetic */ Spaghetti this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onCreate(LifecycleOwner lifecycleOwner) {
            this.this$0.lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onDestroy(LifecycleOwner lifecycleOwner) {
            this.this$0.lifecycleScope = null;
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
            super.onPause(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
            super.onResume(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            super.onStart(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            super.onStop(lifecycleOwner);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$onAuthenticationFailed$1, reason: invalid class name and case insensitive filesystem */
    final class C12121 extends SuspendLambda implements Function2 {
        final /* synthetic */ BiometricModality $failedModality;
        final /* synthetic */ String $failureReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12121(String str, BiometricModality biometricModality, Continuation continuation) {
            super(2, continuation);
            this.$failureReason = str;
            this.$failedModality = biometricModality;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Spaghetti.this.new C12121(this.$failureReason, this.$failedModality, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12121) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PromptViewModel promptViewModel = Spaghetti.this.viewModel;
                String str = this.$failureReason;
                String strAccess$asDefaultHelpMessage = BiometricViewBinderKt.access$asDefaultHelpMessage(Spaghetti.this.modalities, Spaghetti.this.applicationContext);
                boolean hasFingerprint = Spaghetti.this.modalities.getHasFingerprint();
                Spaghetti spaghetti = Spaghetti.this;
                BiometricModality biometricModality = this.$failedModality;
                Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0 spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0 = new Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0();
                spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0.f$0 = spaghetti;
                spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0.f$1 = biometricModality;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (PromptViewModel.showTemporaryError$default(promptViewModel, str, strAccess$asDefaultHelpMessage, hasFingerprint, spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0, biometricModality, this, 16) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$onAuthenticationSucceeded$1, reason: invalid class name and case insensitive filesystem */
    final class C12131 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $modality;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ Spaghetti this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12131(int i, Spaghetti spaghetti, Continuation continuation) {
            super(2, continuation);
            this.$modality = i;
            this.this$0 = spaghetti;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12131(this.$modality, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12131) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BiometricModality biometricModalityAsBiometricModality = BiometricModalityKt.asBiometricModality(this.$modality);
                Integer numAccess$getHelpForSuccessfulAuthentication = Spaghetti.access$getHelpForSuccessfulAuthentication(this.this$0, biometricModalityAsBiometricModality);
                PromptViewModel promptViewModel = this.this$0.viewModel;
                String string = numAccess$getHelpForSuccessfulAuthentication != null ? this.this$0.applicationContext.getString(numAccess$getHelpForSuccessfulAuthentication.intValue()) : "";
                string.getClass();
                this.L$0 = SpillingKt.nullOutSpilledVariable(biometricModalityAsBiometricModality);
                this.L$1 = SpillingKt.nullOutSpilledVariable(numAccess$getHelpForSuccessfulAuthentication);
                this.label = 1;
                if (promptViewModel.showAuthenticated(biometricModalityAsBiometricModality, 100L, string, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$onError$1, reason: invalid class name and case insensitive filesystem */
    final class C12141 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $error;
        final /* synthetic */ BiometricModality $errorModality;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12141(String str, BiometricModality biometricModality, Continuation continuation) {
            super(2, continuation);
            this.$error = str;
            this.$errorModality = biometricModality;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Spaghetti.this.new C12141(this.$error, this.$errorModality, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12141) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0094, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(2000, r10) == r0) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L20
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r13)
                r10 = r12
                goto L97
            L14:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                r12 = 0
                return r12
            L1b:
                kotlin.ResultKt.throwOnFailure(r13)
                r10 = r12
                goto L73
            L20:
                kotlin.ResultKt.throwOnFailure(r13)
                com.android.systemui.biometrics.ui.binder.Spaghetti r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r4 = com.android.systemui.biometrics.ui.binder.Spaghetti.access$getViewModel$p(r13)
                java.lang.String r5 = r12.$error
                com.android.systemui.biometrics.ui.binder.Spaghetti r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                com.android.systemui.biometrics.shared.model.BiometricModalities r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.access$getModalities$p(r13)
                boolean r13 = r13.getHasFingerprintOnly()
                if (r13 == 0) goto L49
                com.android.systemui.biometrics.ui.binder.Spaghetti r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                java.util.List r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.access$getLockoutErrorStringsForFp$p(r13)
                java.lang.String r1 = r12.$error
                boolean r13 = r13.contains(r1)
                if (r13 == 0) goto L49
                java.lang.String r13 = ""
            L47:
                r6 = r13
                goto L5a
            L49:
                com.android.systemui.biometrics.ui.binder.Spaghetti r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                com.android.systemui.biometrics.shared.model.BiometricModalities r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.access$getModalities$p(r13)
                com.android.systemui.biometrics.ui.binder.Spaghetti r1 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                android.content.Context r1 = com.android.systemui.biometrics.ui.binder.Spaghetti.access$getApplicationContext$p(r1)
                java.lang.String r13 = com.android.systemui.biometrics.ui.binder.BiometricViewBinderKt.access$asDefaultHelpMessage(r13, r1)
                goto L47
            L5a:
                com.android.systemui.biometrics.ui.binder.Spaghetti r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                com.android.systemui.biometrics.shared.model.BiometricModalities r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.access$getModalities$p(r13)
                boolean r7 = r13.getHasFingerprint()
                com.android.systemui.biometrics.shared.model.BiometricModality r9 = r12.$errorModality
                r12.label = r2
                r8 = 0
                r11 = 24
                r10 = r12
                java.lang.Object r12 = com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.showTemporaryError$default(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r12 != r0) goto L73
                goto L96
            L73:
                com.android.systemui.biometrics.shared.model.BiometricModality r12 = r10.$errorModality
                com.android.systemui.biometrics.shared.model.BiometricModality r13 = com.android.systemui.biometrics.shared.model.BiometricModality.Face
                if (r12 != r13) goto L8c
                com.android.systemui.biometrics.ui.binder.Spaghetti r12 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                android.content.Context r12 = com.android.systemui.biometrics.ui.binder.Spaghetti.access$getApplicationContext$p(r12)
                r13 = 0
                java.lang.String r12 = android.hardware.face.FaceManager.getErrorString(r12, r3, r13)
                java.lang.String r13 = r10.$error
                boolean r12 = r12.equals(r13)
                if (r12 != 0) goto La2
            L8c:
                r10.label = r3
                r12 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r12, r10)
                if (r12 != r0) goto L97
            L96:
                return r0
            L97:
                com.android.systemui.biometrics.ui.binder.Spaghetti r12 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                com.android.systemui.biometrics.ui.binder.Spaghetti$Callback r12 = com.android.systemui.biometrics.ui.binder.Spaghetti.access$getLegacyCallback$p(r12)
                if (r12 == 0) goto La2
                r12.onError()
            La2:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.Spaghetti.C12141.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$onHelp$1, reason: invalid class name and case insensitive filesystem */
    final class C12151 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $help;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12151(String str, Continuation continuation) {
            super(2, continuation);
            this.$help = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Spaghetti.this.new C12151(this.$help, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12151) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PromptViewModel promptViewModel = Spaghetti.this.viewModel;
                String str = this.$help;
                String strAccess$asDefaultHelpMessage = BiometricViewBinderKt.access$asDefaultHelpMessage(Spaghetti.this.modalities, Spaghetti.this.applicationContext);
                boolean hasFingerprint = Spaghetti.this.modalities.getHasFingerprint();
                this.label = 1;
                if (PromptViewModel.showTemporaryError$default(promptViewModel, str, strAccess$asDefaultHelpMessage, hasFingerprint, null, null, this, 40) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public Spaghetti(View view, PromptViewModel promptViewModel, Context context, CoroutineScope coroutineScope) {
        this.view = view;
        this.viewModel = promptViewModel;
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 9});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(FaceManager.getErrorString(this.applicationContext, ((Number) it.next()).intValue(), 0));
        }
        this.lockoutErrorStrings = arrayList;
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 9});
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf2, 10));
        Iterator it2 = listListOf2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(FingerprintManager.getErrorString(this.applicationContext, ((Number) it2.next()).intValue(), 0));
        }
        this.lockoutErrorStringsForFp = arrayList2;
    }

    public static final Integer access$getHelpForSuccessfulAuthentication(Spaghetti spaghetti, BiometricModality biometricModality) {
        spaghetti.getClass();
        if (biometricModality != BiometricModality.Face) {
            return null;
        }
        if (spaghetti.modalities.getHasUdfps()) {
            return Integer.valueOf(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder().getHelpForSuccessfulAuthentication());
        }
        if (spaghetti.modalities.getHasSfps()) {
            return Integer.valueOf(R.string.biometric_dialog_tap_confirm_with_face_sfps);
        }
        return null;
    }

    public final View asView() {
        return this.view;
    }

    public final void attach(LifecycleOwner lifecycleOwner, BiometricModalities biometricModalities, Callback callback) {
        this.modalities = biometricModalities;
        this.legacyCallback = callback;
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(anonymousClass1);
    }

    public final void cancelAnimation() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.view.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
    }

    public final boolean ignoreUnsuccessfulEventsFrom(BiometricModality biometricModality, String str) {
        return this.modalities.getHasFaceAndFingerprint() && biometricModality == BiometricModality.Face && !(this.modalities.isFaceStrong() && this.lockoutErrorStrings.contains(str));
    }

    public final boolean isCoex() {
        return this.modalities.getHasFaceAndFingerprint();
    }

    public final boolean isFingerprintPending() {
        return this.viewModel.getFingerprintStartMode().getValue() == FingerprintStartMode.Pending;
    }

    public final void onAuthenticationFailed(int i, String str) {
        BiometricModality biometricModalityAsBiometricModality = BiometricModalityKt.asBiometricModality(i);
        this.viewModel.ensureFingerprintHasStarted(true);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C12121(str, biometricModalityAsBiometricModality, null), 7);
    }

    public final void onAuthenticationSucceeded(int i) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C12131(i, this, null), 7);
    }

    public final void onDialogAnimatedIn(boolean z) {
        PromptViewModel promptViewModel = this.viewModel;
        if (!z) {
            PromptViewModel.showAuthenticating$default(promptViewModel, null, 3);
        } else {
            promptViewModel.ensureFingerprintHasStarted(false);
            PromptViewModel.showAuthenticating$default(this.viewModel, BiometricViewBinderKt.access$asDefaultHelpMessage(this.modalities, this.applicationContext), 2);
        }
    }

    public final void onError(int i, String str) {
        BiometricModality biometricModalityAsBiometricModality = BiometricModalityKt.asBiometricModality(i);
        if (ignoreUnsuccessfulEventsFrom(biometricModalityAsBiometricModality, str)) {
            return;
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C12141(str, biometricModalityAsBiometricModality, null), 7);
    }

    public final void onHelp(int i, String str) {
        if (ignoreUnsuccessfulEventsFrom(BiometricModalityKt.asBiometricModality(i), "")) {
            return;
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C12151(str, null), 7);
    }

    public final void startTransitionToCredentialUI() {
        this.viewModel.onSwitchToCredential();
        Callback callback = this.legacyCallback;
        if (callback != null) {
            callback.onUseDeviceCredential();
        }
    }
}
