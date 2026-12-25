package com.android.systemui.bouncer.ui.viewmodel;

import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.authentication.shared.model.AuthenticationResult;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.lifecycle.HydratedActivatable;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AuthMethodBouncerViewModel extends HydratedActivatable {
    private final MutableStateFlow _animateFailure;
    private final StateFlow animateFailure;
    private final Channel authenticationRequests;
    private final BouncerHapticPlayer bouncerHapticPlayer;
    private final BouncerInteractor interactor;
    private final StateFlow isInputEnabled;
    private final String traceName;
    public boolean wasSuccessfullyAuthenticated;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AuthenticationRequest {
        private final List<Object> input;
        public final boolean useAutoConfirm;

        public AuthenticationRequest(List<? extends Object> list, boolean z) {
            this.input = list;
            this.useAutoConfirm = z;
        }

        public final List<Object> component1() {
            return this.input;
        }

        public final AuthenticationRequest copy(List<? extends Object> list, boolean z) {
            return new AuthenticationRequest(list, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticationRequest)) {
                return false;
            }
            AuthenticationRequest authenticationRequest = (AuthenticationRequest) obj;
            return Intrinsics.areEqual(this.input, authenticationRequest.input) && this.useAutoConfirm == authenticationRequest.useAutoConfirm;
        }

        public final List<Object> getInput() {
            return this.input;
        }

        public final boolean getUseAutoConfirm() {
            return this.useAutoConfirm;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.useAutoConfirm) + (this.input.hashCode() * 31);
        }

        public String toString() {
            return "AuthenticationRequest(input=" + this.input + ", useAutoConfirm=" + this.useAutoConfirm + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthMethodBouncerViewModel.onActivated$suspendImpl(AuthMethodBouncerViewModel.this, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AuthMethodBouncerViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((AuthenticationRequest) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AuthenticationRequest authenticationRequest = (AuthenticationRequest) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) AuthMethodBouncerViewModel.this.isInputEnabled().getValue()).booleanValue()) {
                    return Unit.INSTANCE;
                }
                BouncerInteractor interactor = AuthMethodBouncerViewModel.this.getInteractor();
                List<? extends Object> input = authenticationRequest.getInput();
                boolean useAutoConfirm = authenticationRequest.getUseAutoConfirm();
                this.L$0 = authenticationRequest;
                this.label = 1;
                obj = interactor.authenticate(input, useAutoConfirm, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            AuthenticationResult authenticationResult = (AuthenticationResult) obj;
            if (authenticationResult == AuthenticationResult.SKIPPED && authenticationRequest.getUseAutoConfirm()) {
                return Unit.INSTANCE;
            }
            AuthMethodBouncerViewModel.access$performAuthenticationHapticFeedback(AuthMethodBouncerViewModel.this, authenticationResult);
            MutableStateFlow mutableStateFlow = AuthMethodBouncerViewModel.this._animateFailure;
            AuthenticationResult authenticationResult2 = AuthenticationResult.SUCCEEDED;
            mutableStateFlow.setValue(Boxing.boxBoolean(authenticationResult != authenticationResult2));
            AuthMethodBouncerViewModel.this.clearInput();
            if (authenticationResult == authenticationResult2) {
                AuthMethodBouncerViewModel.this.setWasSuccessfullyAuthenticated(true);
                AuthMethodBouncerViewModel.this.getClass();
            }
            return Unit.INSTANCE;
        }
    }

    public AuthMethodBouncerViewModel(BouncerInteractor bouncerInteractor, StateFlow stateFlow, String str, BouncerHapticPlayer bouncerHapticPlayer) {
        super(3, null, false);
        this.interactor = bouncerInteractor;
        this.isInputEnabled = stateFlow;
        this.traceName = str;
        this.bouncerHapticPlayer = bouncerHapticPlayer;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._animateFailure = MutableStateFlow;
        this.animateFailure = FlowKt.asStateFlow(MutableStateFlow);
        this.authenticationRequests = ChannelKt.Channel$default(-2, 6, null);
    }

    public static final void access$performAuthenticationHapticFeedback(AuthMethodBouncerViewModel authMethodBouncerViewModel, AuthenticationResult authenticationResult) {
        authMethodBouncerViewModel.getClass();
        if (authenticationResult == AuthenticationResult.SKIPPED) {
            return;
        }
        authMethodBouncerViewModel.bouncerHapticPlayer.playAuthenticationFeedback(authenticationResult == AuthenticationResult.SUCCEEDED);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        if (kotlinx.coroutines.DelayKt.awaitCancellation(r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object onActivated$suspendImpl(com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1 r0 = (com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1 r0 = new com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L39
            if (r2 == r4) goto L2f
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L2f:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel r6 = (com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L37
            goto L65
        L37:
            r7 = move-exception
            goto L6b
        L39:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel r6 = (com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L37
            goto L5a
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.Channel r7 = r6.authenticationRequests     // Catch: java.lang.Throwable -> L37
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(r7)     // Catch: java.lang.Throwable -> L37
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$2 r2 = new com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$2     // Catch: java.lang.Throwable -> L37
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L37
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L37
            r0.label = r5     // Catch: java.lang.Throwable -> L37
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.collectLatest(r7, r2, r0)     // Catch: java.lang.Throwable -> L37
            if (r7 != r1) goto L5a
            goto L64
        L5a:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L37
            r0.label = r4     // Catch: java.lang.Throwable -> L37
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L37
            if (r7 != r1) goto L65
        L64:
            return r1
        L65:
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L37
            r7.<init>()     // Catch: java.lang.Throwable -> L37
            throw r7     // Catch: java.lang.Throwable -> L37
        L6b:
            r0 = 0
            r6.wasSuccessfullyAuthenticated = r0
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel.onActivated$suspendImpl(com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void tryAuthenticate$default(AuthMethodBouncerViewModel authMethodBouncerViewModel, List list, boolean z, int i) {
        if ((i & 1) != 0) {
            list = authMethodBouncerViewModel.getInput();
        }
        if ((i & 2) != 0) {
            z = false;
        }
        authMethodBouncerViewModel.tryAuthenticate(list, z);
    }

    public abstract void clearInput();

    public final StateFlow getAnimateFailure() {
        return this.animateFailure;
    }

    public abstract AuthenticationMethodModel getAuthenticationMethod();

    public final BouncerHapticPlayer getBouncerHapticPlayer() {
        return this.bouncerHapticPlayer;
    }

    public abstract List<Object> getInput();

    public final BouncerInteractor getInteractor() {
        return this.interactor;
    }

    public abstract int getLockoutMessageId();

    public final StateFlow getReadyToTryAuthenticate() {
        return FlowKt.asStateFlow(get_readyToTryAuthenticate());
    }

    public boolean getShowSignInButton() {
        return false;
    }

    public final String getTraceName() {
        return this.traceName;
    }

    public final boolean getWasSuccessfullyAuthenticated() {
        return this.wasSuccessfullyAuthenticated;
    }

    public abstract MutableStateFlow get_readyToTryAuthenticate();

    public final StateFlow isInputEnabled() {
        return this.isInputEnabled;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        return onActivated$suspendImpl(this, continuation);
    }

    public final void onDown() {
        this.interactor.onDown();
    }

    public final void onFailureAnimationShown() {
        this._animateFailure.setValue(Boolean.FALSE);
    }

    /* renamed from: onKeyEvent-uiMRsoQ, reason: not valid java name */
    public boolean mo5511onKeyEventuiMRsoQ(int i, int i2) {
        return false;
    }

    public final void setWasSuccessfullyAuthenticated(boolean z) {
        this.wasSuccessfullyAuthenticated = z;
    }

    public final void tryAuthenticate(List<? extends Object> list, boolean z) {
        this.authenticationRequests.mo11133trySendJP2dKIU(new AuthenticationRequest(list, z));
    }
}
