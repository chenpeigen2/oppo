package com.android.systemui.biometrics.domain.interactor;

import com.android.internal.widget.LockPatternView;
import com.android.internal.widget.LockscreenCredential;
import com.android.systemui.biometrics.data.repository.PromptRepository;
import com.android.systemui.biometrics.domain.interactor.CredentialStatus;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptCredentialInteractor {
    private final MutableStateFlow _verificationError;
    private final CoroutineDispatcher bgDispatcher;
    private final PromptRepository biometricPromptRepository;
    private final CredentialInteractor credentialInteractor;
    private final Flow credentialKind;
    private final Flow fallbackOptions;
    private final Flow isCredentialOnly;
    private final Flow isShowing;
    private final Flow prompt;
    private final Flow showTitleOnly;
    private final Flow verificationError;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$checkCredential$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<LockPatternView.Cell> $pattern;
        final /* synthetic */ BiometricPromptRequest.Credential $request;
        final /* synthetic */ CharSequence $text;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ PromptCredentialInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BiometricPromptRequest.Credential credential, CharSequence charSequence, List list, PromptCredentialInteractor promptCredentialInteractor, Continuation continuation) {
            super(2, continuation);
            this.$request = credential;
            this.$text = charSequence;
            this.$pattern = list;
            this.this$0 = promptCredentialInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$request, this.$text, this.$pattern, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.CharSequence] */
        /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.CharSequence] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AutoCloseable autoCloseableCreatePattern;
            AutoCloseable autoCloseable;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BiometricPromptRequest.Credential credential = this.$request;
                if (credential instanceof BiometricPromptRequest.Credential.Pin) {
                    ?? r7 = this.$text;
                    autoCloseableCreatePattern = LockscreenCredential.createPinOrNone(r7 != 0 ? r7 : "");
                } else if (credential instanceof BiometricPromptRequest.Credential.Password) {
                    ?? r72 = this.$text;
                    autoCloseableCreatePattern = LockscreenCredential.createPasswordOrNone(r72 != 0 ? r72 : "");
                } else {
                    if (!(credential instanceof BiometricPromptRequest.Credential.Pattern)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    List<LockPatternView.Cell> listEmptyList = this.$pattern;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    autoCloseableCreatePattern = LockscreenCredential.createPattern(listEmptyList);
                }
                PromptCredentialInteractor promptCredentialInteractor = this.this$0;
                BiometricPromptRequest.Credential credential2 = this.$request;
                try {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(autoCloseableCreatePattern);
                    this.L$1 = autoCloseableCreatePattern;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(autoCloseableCreatePattern);
                    this.I$0 = 0;
                    this.label = 1;
                    Object objAccess$verifyCredential = PromptCredentialInteractor.access$verifyCredential(promptCredentialInteractor, credential2, autoCloseableCreatePattern, this);
                    if (objAccess$verifyCredential == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    autoCloseable = autoCloseableCreatePattern;
                    obj = objAccess$verifyCredential;
                } catch (Throwable th) {
                    th = th;
                    autoCloseable = autoCloseableCreatePattern;
                    throw th;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                autoCloseable = (AutoCloseable) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        AutoCloseableKt.closeFinally(autoCloseable, th);
                        throw th3;
                    }
                }
            }
            CredentialStatus credentialStatus = (CredentialStatus) obj;
            AutoCloseableKt.closeFinally(autoCloseable, null);
            return credentialStatus;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$checkTimeOut$2, reason: invalid class name and case insensitive filesystem */
    final class C12112 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public C12112(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12112 c12112 = PromptCredentialInteractor.this.new C12112(continuation);
            c12112.L$0 = obj;
            return c12112;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12112) create((CredentialStatus) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CredentialStatus credentialStatus = (CredentialStatus) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (credentialStatus instanceof CredentialStatus$Success$Verified) {
                PromptCredentialInteractor.this._verificationError.setValue(null);
            } else {
                if (!(credentialStatus instanceof CredentialStatus.Fail)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                PromptCredentialInteractor.this._verificationError.setValue(credentialStatus);
            }
            return Unit.INSTANCE;
        }
    }

    public PromptCredentialInteractor(CoroutineDispatcher coroutineDispatcher, PromptRepository promptRepository, CredentialInteractor credentialInteractor) {
        this.bgDispatcher = coroutineDispatcher;
        this.biometricPromptRepository = promptRepository;
        this.credentialInteractor = credentialInteractor;
        StateFlow modalities = promptRepository.getModalities();
        PromptCredentialInteractor$special$$inlined$map$1 promptCredentialInteractor$special$$inlined$map$1 = new PromptCredentialInteractor$special$$inlined$map$1(0);
        promptCredentialInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = modalities;
        VarHandle.storeStoreFence();
        this.isCredentialOnly = promptCredentialInteractor$special$$inlined$map$1;
        this.isShowing = promptRepository.isShowing();
        StateFlow promptInfo = promptRepository.getPromptInfo();
        PromptCredentialInteractor$special$$inlined$map$1 promptCredentialInteractor$special$$inlined$map$12 = new PromptCredentialInteractor$special$$inlined$map$1(1);
        promptCredentialInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = promptInfo;
        VarHandle.storeStoreFence();
        this.showTitleOnly = promptCredentialInteractor$special$$inlined$map$12;
        this.fallbackOptions = promptRepository.getFallbackOptions();
        this.credentialKind = promptRepository.getPromptKind();
        this.prompt = FlowKt.distinctUntilChanged(FlowKt.combine(promptRepository.getPromptInfo(), promptRepository.getChallenge(), promptRepository.getUserId(), promptRepository.getPromptKind(), promptRepository.getOpPackageName(), new PromptCredentialInteractor$prompt$1(this, null)));
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._verificationError = MutableStateFlow;
        this.verificationError = FlowKt.asStateFlow(MutableStateFlow);
    }

    public static final BiometricUserInfo access$userInfo(PromptCredentialInteractor promptCredentialInteractor, int i, boolean z) {
        int credentialOwnerOrSelfId = ((CredentialInteractorImpl) promptCredentialInteractor.credentialInteractor).getCredentialOwnerOrSelfId(i);
        CredentialInteractor credentialInteractor = promptCredentialInteractor.credentialInteractor;
        return new BiometricUserInfo(i, credentialOwnerOrSelfId, z ? ((CredentialInteractorImpl) credentialInteractor).getParentProfileIdOrSelfId(i) : ((CredentialInteractorImpl) credentialInteractor).getCredentialOwnerOrSelfId(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$verifyCredential(com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor r6, com.android.systemui.biometrics.domain.model.BiometricPromptRequest.Credential r7, com.android.internal.widget.LockscreenCredential r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1 r0 = (com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1 r0 = new com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1
            r0.<init>(r6, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 7
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 != r5) goto L36
            java.lang.Object r6 = r0.L$1
            com.android.internal.widget.LockscreenCredential r6 = (com.android.internal.widget.LockscreenCredential) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential r6 = (com.android.systemui.biometrics.domain.model.BiometricPromptRequest.Credential) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6c
        L36:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r8 == 0) goto L77
            boolean r9 = r8.isNone()
            if (r9 == 0) goto L48
            goto L77
        L48:
            com.android.systemui.biometrics.domain.interactor.CredentialInteractor r9 = r6.credentialInteractor
            kotlinx.coroutines.flow.Flow r9 = r9.verifyCredential(r7, r8)
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$finalStatus$1 r2 = new com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$finalStatus$1
            r2.<init>(r6, r4)
            kotlinx.coroutines.flow.Flow r6 = kotlinx.coroutines.flow.FlowKt.onEach(r9, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.lastOrNull(r6, r0)
            if (r9 != r1) goto L6c
            return r1
        L6c:
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r9 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r9
            if (r9 != 0) goto L76
            com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error r6 = new com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error
            r6.<init>(r4, r3)
            return r6
        L76:
            return r9
        L77:
            com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error r6 = new com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error
            r6.<init>(r4, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor.access$verifyCredential(com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor, com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential, com.android.internal.widget.LockscreenCredential, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object checkCredential(BiometricPromptRequest.Credential credential, CharSequence charSequence, List<LockPatternView.Cell> list, Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(credential, charSequence, list, this, null), continuation);
    }

    public final Object checkTimeOut(BiometricPromptRequest.Credential credential, Continuation continuation) {
        Object objLastOrNull = FlowKt.lastOrNull(FlowKt.onEach(this.credentialInteractor.checkTimeOut(credential), new C12112(null)), continuation);
        return objLastOrNull == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLastOrNull : Unit.INSTANCE;
    }

    public final Flow getCredentialKind() {
        return this.credentialKind;
    }

    public final Flow getFallbackOptions() {
        return this.fallbackOptions;
    }

    public final Flow getPrompt() {
        return this.prompt;
    }

    public final Flow getShowTitleOnly() {
        return this.showTitleOnly;
    }

    public final Flow getVerificationError() {
        return this.verificationError;
    }

    public final Flow isCredentialOnly() {
        return this.isCredentialOnly;
    }

    public final Flow isShowing() {
        return this.isShowing;
    }

    public final void resetVerificationError() {
        this._verificationError.setValue(null);
    }

    public final void setVerificationError(CredentialStatus.Fail.Error error) {
        if (error != null) {
            this._verificationError.setValue(error);
        } else {
            resetVerificationError();
        }
    }
}
