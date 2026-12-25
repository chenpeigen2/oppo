package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import android.telecom.TelecomManager;
import com.android.internal.widget.LockPatternView;
import com.android.systemui.biometrics.domain.interactor.CredentialStatus;
import com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.WatchRangingState;
import com.android.systemui.biometrics.ui.BiometricPromptLogoProvider;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.shared.model.DisplayRotation;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialViewModel {
    private final MutableStateFlow _animateContents;
    private final MutableStateFlow _remainingAttempts;
    private final MutableSharedFlow _subCredentialViewAnimateStyle;
    private final MutableSharedFlow _validatedAttestation;
    private final MutableStateFlow _verifiedResult;
    private final StateFlow animateContents;
    private final Context applicationContext;
    private final Flow biometricsRequested;
    private final Flow credentialKind;
    private final Flow currentView;
    private final Flow errorMessage;
    private final Flow failMessage;
    private final Flow fallbackOptions;
    private final Flow header;
    private final Flow inputBoxContentDescription;
    private final Flow inputFlags;
    private final Flow isBackButtonVisible;
    private final Flow isCredentialAllowed;
    private final Flow isPinCredential;
    private final StateFlow isShadeInteracted;
    private final Flow isTwoPane;
    private final MSDLPlayer msdlPlayer;
    private final PromptCredentialInteractor promptCredentialInteractor;
    private final PromptSelectorInteractor promptSelectorInteractor;
    private final Flow remainingAttempts;
    private final Flow showFallbackButton;
    private final Flow stealthMode;
    private final Flow subCredentialViewAnimateStyle;
    private final Flow timeOut;
    private final Flow timeOutMessage;
    private final Flow validatedAttestation;
    private final Flow verifiedResult;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        CredentialViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CredentialViewModel.this.checkCredential((CharSequence) null, (CredentialHeaderViewModel) null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$2, reason: invalid class name */
    final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CredentialViewModel.this.checkCredential((List<LockPatternView.Cell>) null, (CredentialHeaderViewModel) null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$3, reason: invalid class name */
    final class AnonymousClass3 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CredentialViewModel.this.checkCredential(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$isCredentialAllowed$1, reason: invalid class name and case insensitive filesystem */
    final class C12161 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C12161 c12161 = new C12161(3, (Continuation) obj3);
            c12161.L$0 = (BiometricPromptRequest.Credential) obj;
            c12161.L$1 = (WatchRangingState) obj2;
            return c12161.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            /*
                r2 = this;
                java.lang.Object r0 = r2.L$0
                com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential r0 = (com.android.systemui.biometrics.domain.model.BiometricPromptRequest.Credential) r0
                java.lang.Object r1 = r2.L$1
                com.android.systemui.biometrics.shared.model.WatchRangingState r1 = (com.android.systemui.biometrics.shared.model.WatchRangingState) r1
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r2.label
                if (r2 != 0) goto L2c
                kotlin.ResultKt.throwOnFailure(r3)
                if (r0 == 0) goto L26
                boolean r2 = r0.getCredentialRequested()
                r3 = 1
                if (r2 != r3) goto L26
                com.android.systemui.biometrics.shared.model.WatchRangingState r2 = com.android.systemui.biometrics.shared.model.WatchRangingState.WATCH_RANGING_SUCCESSFUL
                if (r1 == r2) goto L27
                boolean r2 = r0.getCredentialAllowed()
                if (r2 == 0) goto L26
                goto L27
            L26:
                r3 = 0
            L27:
                java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                return r2
            L2c:
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r2)
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.C12161.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$isTwoPane$1, reason: invalid class name and case insensitive filesystem */
    final class C12171 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C12171 c12171 = new C12171(3, (Continuation) obj3);
            c12171.Z$0 = zBooleanValue;
            c12171.L$0 = (DisplayRotation) obj2;
            return c12171.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            DisplayRotation displayRotation = (DisplayRotation) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((displayRotation == DisplayRotation.ROTATION_90 || displayRotation == DisplayRotation.ROTATION_270) && !z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public CredentialViewModel(Context context, PromptCredentialInteractor promptCredentialInteractor, ShadeInteractor shadeInteractor, PromptSelectorInteractor promptSelectorInteractor, MSDLPlayer mSDLPlayer, DisplayStateInteractor displayStateInteractor, BiometricPromptLogoProvider biometricPromptLogoProvider) {
        this.applicationContext = context;
        this.promptCredentialInteractor = promptCredentialInteractor;
        this.promptSelectorInteractor = promptSelectorInteractor;
        this.msdlPlayer = mSDLPlayer;
        this.credentialKind = promptSelectorInteractor.getCredentialKind();
        Flow flowCombine = FlowKt.combine(promptCredentialInteractor.getPrompt(), promptSelectorInteractor.getWatchRangingState(), new C12161(3, null));
        this.isCredentialAllowed = flowCombine;
        Flow prompt = promptCredentialInteractor.getPrompt();
        CredentialViewModel$special$$inlined$map$1 credentialViewModel$special$$inlined$map$1 = new CredentialViewModel$special$$inlined$map$1(1);
        credentialViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = prompt;
        VarHandle.storeStoreFence();
        this.header = FlowKt.combine(credentialViewModel$special$$inlined$map$1, promptCredentialInteractor.getShowTitleOnly(), flowCombine, promptCredentialInteractor.getCredentialKind(), new CredentialViewModel$header$1(biometricPromptLogoProvider, this, null));
        this.isShadeInteracted = shadeInteractor.isUserInteracting();
        this.isBackButtonVisible = promptCredentialInteractor.isCredentialOnly();
        Flow prompt2 = promptCredentialInteractor.getPrompt();
        CredentialViewModel$special$$inlined$map$1 credentialViewModel$special$$inlined$map$12 = new CredentialViewModel$special$$inlined$map$1(0);
        credentialViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = prompt2;
        VarHandle.storeStoreFence();
        this.inputFlags = credentialViewModel$special$$inlined$map$12;
        Flow prompt3 = promptCredentialInteractor.getPrompt();
        CredentialViewModel$special$$inlined$map$1 credentialViewModel$special$$inlined$map$13 = new CredentialViewModel$special$$inlined$map$1(2);
        credentialViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = prompt3;
        VarHandle.storeStoreFence();
        this.inputBoxContentDescription = credentialViewModel$special$$inlined$map$13;
        Flow prompt4 = promptCredentialInteractor.getPrompt();
        CredentialViewModel$special$$inlined$map$1 credentialViewModel$special$$inlined$map$14 = new CredentialViewModel$special$$inlined$map$1(3);
        credentialViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = prompt4;
        VarHandle.storeStoreFence();
        this.stealthMode = credentialViewModel$special$$inlined$map$14;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._animateContents = MutableStateFlow;
        this.animateContents = FlowKt.asStateFlow(MutableStateFlow);
        this.errorMessage = FlowKt.combine(promptCredentialInteractor.getVerificationError(), promptCredentialInteractor.getPrompt(), new CredentialViewModel$errorMessage$1(this, null));
        Flow prompt5 = promptCredentialInteractor.getPrompt();
        CredentialViewModel$special$$inlined$map$1 credentialViewModel$special$$inlined$map$15 = new CredentialViewModel$special$$inlined$map$1(4);
        credentialViewModel$special$$inlined$map$15.$this_unsafeTransform$inlined = prompt5;
        VarHandle.storeStoreFence();
        this.isPinCredential = credentialViewModel$special$$inlined$map$15;
        Flow verificationError = promptCredentialInteractor.getVerificationError();
        CredentialViewModel$special$$inlined$map$1 credentialViewModel$special$$inlined$map$16 = new CredentialViewModel$special$$inlined$map$1(5);
        credentialViewModel$special$$inlined$map$16.$this_unsafeTransform$inlined = verificationError;
        VarHandle.storeStoreFence();
        this.timeOutMessage = credentialViewModel$special$$inlined$map$16;
        this.failMessage = FlowKt.combine(promptCredentialInteractor.getVerificationError(), promptCredentialInteractor.getPrompt(), new CredentialViewModel$failMessage$1(this, null));
        Flow verificationError2 = promptCredentialInteractor.getVerificationError();
        CredentialViewModel$special$$inlined$map$1 credentialViewModel$special$$inlined$map$17 = new CredentialViewModel$special$$inlined$map$1(6);
        credentialViewModel$special$$inlined$map$17.$this_unsafeTransform$inlined = verificationError2;
        VarHandle.storeStoreFence();
        this.timeOut = credentialViewModel$special$$inlined$map$17;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(new VerifiedResult(null, ""));
        this._verifiedResult = MutableStateFlow2;
        this.verifiedResult = FlowKt.asStateFlow(MutableStateFlow2);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._validatedAttestation = mutableSharedFlowMutableSharedFlow$default;
        this.validatedAttestation = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(new RemainingAttempts());
        this._remainingAttempts = MutableStateFlow3;
        this.remainingAttempts = FlowKt.asStateFlow(MutableStateFlow3);
        Flow prompt6 = promptCredentialInteractor.getPrompt();
        CredentialViewModel$special$$inlined$map$1 credentialViewModel$special$$inlined$map$18 = new CredentialViewModel$special$$inlined$map$1(7);
        credentialViewModel$special$$inlined$map$18.$this_unsafeTransform$inlined = prompt6;
        VarHandle.storeStoreFence();
        this.biometricsRequested = credentialViewModel$special$$inlined$map$18;
        this.currentView = promptSelectorInteractor.getCurrentView();
        Flow fallbackOptions = promptCredentialInteractor.getFallbackOptions();
        this.fallbackOptions = fallbackOptions;
        this.showFallbackButton = FlowKt.combine(credentialViewModel$special$$inlined$map$18, fallbackOptions, new CredentialViewModel$showFallbackButton$1(3, null));
        this.isTwoPane = FlowKt.combine(displayStateInteractor.isLargeScreen(), displayStateInteractor.getCurrentRotation(), new C12171(3, null));
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6);
        this._subCredentialViewAnimateStyle = mutableSharedFlowMutableSharedFlow$default2;
        this.subCredentialViewAnimateStyle = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (r9.emit(r2, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (r9.emit(null, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
    
        if (r9.emit(null, r0) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkCredential(com.android.systemui.biometrics.domain.interactor.CredentialStatus r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.checkCredential(com.android.systemui.biometrics.domain.interactor.CredentialStatus, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object checkTimeOut(CredentialHeaderViewModel credentialHeaderViewModel, Continuation continuation) {
        Object objCheckTimeOut = this.promptCredentialInteractor.checkTimeOut(((BiometricPromptHeaderViewModelImpl) credentialHeaderViewModel).getRequest(), continuation);
        return objCheckTimeOut == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckTimeOut : Unit.INSTANCE;
    }

    public final void doEmergencyCall(Context context) {
        Object systemService = context.getSystemService((Class<Object>) TelecomManager.class);
        systemService.getClass();
        context.startActivity(((TelecomManager) systemService).createLaunchEmergencyDialerIntent(null).setFlags(335544320));
    }

    public final StateFlow getAnimateContents() {
        return this.animateContents;
    }

    public final Flow getCredentialKind() {
        return this.credentialKind;
    }

    public final Flow getCurrentView() {
        return this.currentView;
    }

    public final Flow getErrorMessage() {
        return this.errorMessage;
    }

    public final Flow getFailMessage() {
        return this.failMessage;
    }

    public final Flow getFallbackOptions() {
        return this.fallbackOptions;
    }

    public final Flow getHeader() {
        return this.header;
    }

    public final Flow getInputBoxContentDescription() {
        return this.inputBoxContentDescription;
    }

    public final Flow getInputFlags() {
        return this.inputFlags;
    }

    public final Flow getRemainingAttempts() {
        return this.remainingAttempts;
    }

    public final Flow getShowFallbackButton() {
        return this.showFallbackButton;
    }

    public final Flow getStealthMode() {
        return this.stealthMode;
    }

    public final Flow getSubCredentialViewAnimateStyle() {
        return this.subCredentialViewAnimateStyle;
    }

    public final Flow getTimeOut() {
        return this.timeOut;
    }

    public final Flow getTimeOutMessage() {
        return this.timeOutMessage;
    }

    public final Flow getValidatedAttestation() {
        return this.validatedAttestation;
    }

    public final Flow getVerifiedResult() {
        return this.verifiedResult;
    }

    public final Flow isBackButtonVisible() {
        return this.isBackButtonVisible;
    }

    public final Flow isCredentialAllowed() {
        return this.isCredentialAllowed;
    }

    public final Flow isPinCredential() {
        return this.isPinCredential;
    }

    public final StateFlow isShadeInteracted() {
        return this.isShadeInteracted;
    }

    public final Flow isTwoPane() {
        return this.isTwoPane;
    }

    public final void onSwitchToFallbackScreen() {
        ((PromptSelectorInteractorImpl) this.promptSelectorInteractor).onSwitchToFallback();
    }

    public final void performPatternDotFeedback() {
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        MSDLToken mSDLToken = MSDLToken.DRAG_INDICATOR_DISCRETE;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }

    public final void performPinPressFeedback() {
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        MSDLToken mSDLToken = MSDLToken.KEYPRESS_STANDARD;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }

    public final Object resetAttestation(Continuation continuation) {
        Object objEmit = this._validatedAttestation.emit(null, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final void resetErrorMessage() {
        this.promptCredentialInteractor.resetVerificationError();
    }

    public final void setAnimateContents(boolean z) {
        this._animateContents.setValue(Boolean.valueOf(z));
    }

    public final void setSubCredentialViewAnimateStyle(SubCredentialViewAnimatorStyle subCredentialViewAnimatorStyle) {
        this._subCredentialViewAnimateStyle.tryEmit(subCredentialViewAnimatorStyle);
    }

    public final void showPatternTooShortError() {
        this.promptCredentialInteractor.setVerificationError(new CredentialStatus.Fail.Error(CredentialViewModelKt.asBadCredentialErrorMessage(this.applicationContext, Reflection.getOrCreateKotlinClass(BiometricPromptRequest.Credential.Pattern.class)), 6));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkCredential(java.util.List<com.android.internal.widget.LockPatternView.Cell> r8, com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$2 r0 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$2 r0 = new com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$2
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r7 = r0.L$1
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r7 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r7
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r10)
            return r10
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3b:
            java.lang.Object r7 = r0.L$2
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel r7 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel) r7
            java.lang.Object r8 = r0.L$1
            r9 = r8
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r9 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r9
            java.lang.Object r8 = r0.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6f
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor r10 = r7.promptCredentialInteractor
            r2 = r9
            com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl r2 = (com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl) r2
            com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential r2 = r2.getRequest()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r5
            java.lang.Object r10 = r10.checkCredential(r2, r3, r8, r0)
            if (r10 != r1) goto L6f
            goto L87
        L6f:
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r10 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r10
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r8
            r0.L$2 = r3
            r0.label = r4
            java.lang.Object r7 = r7.checkCredential(r10, r0)
            if (r7 != r1) goto L88
        L87:
            return r1
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.checkCredential(java.util.List, com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkCredential(java.lang.CharSequence r8, com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r7 = r0.L$1
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r7 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r7
            java.lang.Object r7 = r0.L$0
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            kotlin.ResultKt.throwOnFailure(r10)
            return r10
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3b:
            java.lang.Object r7 = r0.L$2
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel r7 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel) r7
            java.lang.Object r8 = r0.L$1
            r9 = r8
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r9 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r9
            java.lang.Object r8 = r0.L$0
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6f
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor r10 = r7.promptCredentialInteractor
            r2 = r9
            com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl r2 = (com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl) r2
            com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential r2 = r2.getRequest()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r5
            java.lang.Object r10 = r10.checkCredential(r2, r8, r3, r0)
            if (r10 != r1) goto L6f
            goto L87
        L6f:
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r10 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r10
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r8
            r0.L$2 = r3
            r0.label = r4
            java.lang.Object r7 = r7.checkCredential(r10, r0)
            if (r7 != r1) goto L88
        L87:
            return r1
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.checkCredential(java.lang.CharSequence, com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
