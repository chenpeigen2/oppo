package com.android.systemui.authentication.domain.interactor;

import com.android.internal.util.LatencyTracker;
import com.android.systemui.authentication.data.repository.AuthenticationRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AuthenticationInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AuthenticationInteractor";
    private final CoroutineScope applicationScope;
    private final StateFlow authenticationMethod;
    private final CoroutineDispatcher backgroundDispatcher;
    private final SystemClock clock;
    private final StateFlow failedAuthenticationAttempts;
    private final StateFlow hintedPinLength;
    private final StateFlow isAutoConfirmEnabled;
    private final StateFlow isPatternVisible;
    private final StateFlow isPinEnhancedPrivacyEnabled;
    private final StateFlow isShowPasswordsPhysicalEnabled;
    private final StateFlow isShowPasswordsTouchEnabled;
    private final LatencyTracker latencyTracker;
    private final Flow onAuthenticationResult;
    public final ConcurrentHashMap.KeySetView onAuthenticationResultListeners;
    private final AuthenticationRepository repository;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Flow upcomingWipe;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OnAuthenticationResultListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$authenticate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationInteractor.this.authenticate(null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isAutoConfirmEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C12031 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C12031 c12031 = new C12031(3, (Continuation) obj3);
            c12031.Z$0 = zBooleanValue;
            c12031.Z$1 = zBooleanValue2;
            return c12031.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && !z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isInputTooShort$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12041 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12041(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationInteractor.this.isInputTooShort(null, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$shouldSkipAuthenticationAttempt$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12051 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C12051(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationInteractor.this.shouldSkipAuthenticationAttempt(null, false, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$triggerAuthWarmUp$1, reason: invalid class name and case insensitive filesystem */
    final class C12061 extends ContinuationImpl {
        long J$0;
        long J$1;
        int label;
        /* synthetic */ Object result;

        public C12061(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationInteractor.this.triggerAuthWarmUp(this);
        }
    }

    public static Unit $r8$lambda$YXcH3PmVVhLtx0jYVM9pa6fV1Sg(AuthenticationInteractor authenticationInteractor, Ref$BooleanRef ref$BooleanRef) {
        authenticationInteractor.latencyTracker.onActionEnd(3);
        if (!ref$BooleanRef.element) {
            ref$BooleanRef.element = true;
            authenticationInteractor.notifyOnAuthResultListeners(true);
        }
        return Unit.INSTANCE;
    }

    public AuthenticationInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SystemClock systemClock, AuthenticationRepository authenticationRepository, SelectedUserInteractor selectedUserInteractor, LatencyTracker latencyTracker) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.clock = systemClock;
        this.repository = authenticationRepository;
        this.selectedUserInteractor = selectedUserInteractor;
        this.latencyTracker = latencyTracker;
        this.authenticationMethod = authenticationRepository.getAuthenticationMethod();
        Flow flowCombine = FlowKt.combine(authenticationRepository.isAutoConfirmFeatureEnabled(), authenticationRepository.getHasLockoutOccurred(), new C12031(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowCombine, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.FALSE);
        this.isAutoConfirmEnabled = stateFlowStateIn;
        AuthenticationInteractor$special$$inlined$map$1 authenticationInteractor$special$$inlined$map$1 = new AuthenticationInteractor$special$$inlined$map$1(0);
        authenticationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        authenticationInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hintedPinLength = FlowKt.stateIn(authenticationInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.isPatternVisible = authenticationRepository.isPatternVisible();
        this.onAuthenticationResultListeners = ConcurrentHashMap.newKeySet();
        this.onAuthenticationResult = FlowKt.callbackFlow(new AuthenticationInteractor$onAuthenticationResult$1(this, null));
        this.isPinEnhancedPrivacyEnabled = authenticationRepository.isPinEnhancedPrivacyEnabled();
        this.isShowPasswordsTouchEnabled = authenticationRepository.isShowPasswordsTouchEnabled();
        this.isShowPasswordsPhysicalEnabled = authenticationRepository.isShowPasswordsPhysicalEnabled();
        this.failedAuthenticationAttempts = authenticationRepository.getFailedAuthenticationAttempts();
        StateFlow failedAuthenticationAttempts = authenticationRepository.getFailedAuthenticationAttempts();
        AuthenticationInteractor$special$$inlined$map$1 authenticationInteractor$special$$inlined$map$12 = new AuthenticationInteractor$special$$inlined$map$1(1);
        authenticationInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = failedAuthenticationAttempts;
        authenticationInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.upcomingWipe = authenticationInteractor$special$$inlined$map$12;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getWipeTarget(com.android.systemui.authentication.domain.interactor.AuthenticationInteractor r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1
            if (r0 == 0) goto L16
            r0 = r5
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1 r0 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1 r0 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r5)
            goto L41
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.authentication.data.repository.AuthenticationRepository r5 = r4.repository
            r0.label = r3
            java.lang.Object r5 = r5.getProfileWithMinFailedUnlockAttemptsForWipe(r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            com.android.systemui.user.domain.interactor.SelectedUserInteractor r0 = r4.selectedUserInteractor
            java.lang.Integer r0 = r0.getMainUserId()
            if (r0 == 0) goto L54
            int r0 = r0.intValue()
            goto L55
        L54:
            r0 = 0
        L55:
            com.android.systemui.user.domain.interactor.SelectedUserInteractor r4 = r4.selectedUserInteractor
            int r4 = r4.getSelectedUserId()
            if (r5 != r4) goto L65
            if (r5 != r0) goto L62
            com.android.systemui.authentication.shared.model.AuthenticationWipeModel$WipeTarget$WholeDevice r4 = com.android.systemui.authentication.shared.model.AuthenticationWipeModel.WipeTarget.WholeDevice.INSTANCE
            return r4
        L62:
            com.android.systemui.authentication.shared.model.AuthenticationWipeModel$WipeTarget$User r4 = com.android.systemui.authentication.shared.model.AuthenticationWipeModel.WipeTarget.User.INSTANCE
            return r4
        L65:
            r4 = -10000(0xffffffffffffd8f0, float:NaN)
            if (r5 != r4) goto L6c
            com.android.systemui.authentication.shared.model.AuthenticationWipeModel$WipeTarget$WholeDevice r4 = com.android.systemui.authentication.shared.model.AuthenticationWipeModel.WipeTarget.WholeDevice.INSTANCE
            return r4
        L6c:
            com.android.systemui.authentication.shared.model.AuthenticationWipeModel$WipeTarget$ManagedProfile r4 = com.android.systemui.authentication.shared.model.AuthenticationWipeModel.WipeTarget.ManagedProfile.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.access$getWipeTarget(com.android.systemui.authentication.domain.interactor.AuthenticationInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Deprecated
    public static /* synthetic */ void getOnAuthenticationResult$annotations() {
    }

    public final void addOnAuthenticationResultListener(OnAuthenticationResultListener onAuthenticationResultListener) {
        this.onAuthenticationResultListeners.add(onAuthenticationResultListener);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x011a, code lost:
    
        if (r1.reportAuthenticationAttempt(r2, false, r3) == r4) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02ea, code lost:
    
        if (r2.mo5477reportLockoutStartedVtjQ1oo(r12, r3) == r4) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f6 A[Catch: CancellationException -> 0x004c, TryCatch #0 {CancellationException -> 0x004c, blocks: (B:13:0x0047, B:92:0x02ed, B:18:0x0065, B:87:0x02b3, B:89:0x02bd, B:21:0x007e, B:81:0x027f, B:24:0x0099, B:75:0x0229, B:77:0x0234, B:78:0x0239, B:27:0x00b0, B:69:0x01ed, B:71:0x01f6, B:83:0x0282, B:65:0x01b3), top: B:98:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0234 A[Catch: CancellationException -> 0x004c, TryCatch #0 {CancellationException -> 0x004c, blocks: (B:13:0x0047, B:92:0x02ed, B:18:0x0065, B:87:0x02b3, B:89:0x02bd, B:21:0x007e, B:81:0x027f, B:24:0x0099, B:75:0x0229, B:77:0x0234, B:78:0x0239, B:27:0x00b0, B:69:0x01ed, B:71:0x01f6, B:83:0x0282, B:65:0x01b3), top: B:98:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0282 A[Catch: CancellationException -> 0x004c, TryCatch #0 {CancellationException -> 0x004c, blocks: (B:13:0x0047, B:92:0x02ed, B:18:0x0065, B:87:0x02b3, B:89:0x02bd, B:21:0x007e, B:81:0x027f, B:24:0x0099, B:75:0x0229, B:77:0x0234, B:78:0x0239, B:27:0x00b0, B:69:0x01ed, B:71:0x01f6, B:83:0x0282, B:65:0x01b3), top: B:98:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02bd A[Catch: CancellationException -> 0x004c, TryCatch #0 {CancellationException -> 0x004c, blocks: (B:13:0x0047, B:92:0x02ed, B:18:0x0065, B:87:0x02b3, B:89:0x02bd, B:21:0x007e, B:81:0x027f, B:24:0x0099, B:75:0x0229, B:77:0x0234, B:78:0x0239, B:27:0x00b0, B:69:0x01ed, B:71:0x01f6, B:83:0x0282, B:65:0x01b3), top: B:98:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object authenticate(java.util.List<? extends java.lang.Object> r23, boolean r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.authenticate(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final StateFlow getAuthenticationMethod() {
        return this.authenticationMethod;
    }

    public final StateFlow getFailedAuthenticationAttempts() {
        return this.failedAuthenticationAttempts;
    }

    public final StateFlow getHintedPinLength() {
        return this.hintedPinLength;
    }

    /* renamed from: getLockoutEndTime-FghU774, reason: not valid java name */
    public final Duration m5480getLockoutEndTimeFghU774() {
        return this.repository.mo5476getLockoutEndTimeFghU774();
    }

    public final Object getMaximumTimeToLock(Continuation continuation) {
        return this.repository.getMaximumTimeToLock(continuation);
    }

    public final Flow getOnAuthenticationResult() {
        return this.onAuthenticationResult;
    }

    public final boolean getPowerButtonInstantlyLocks() {
        return this.repository.getPowerButtonInstantlyLocks();
    }

    public final Flow getUpcomingWipe() {
        return this.upcomingWipe;
    }

    public final StateFlow isAutoConfirmEnabled() {
        return this.isAutoConfirmEnabled;
    }

    public final StateFlow isDuplicateAttempt() {
        return this.repository.isDuplicateAttempt();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isInputTooShort(com.android.systemui.authentication.shared.model.AuthenticationMethodModel r6, int r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C12041
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isInputTooShort$1 r0 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C12041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isInputTooShort$1 r0 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isInputTooShort$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L30
            int r7 = r0.I$1
            java.lang.Object r5 = r0.L$0
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r5 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7a
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Pattern r8 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Pattern.INSTANCE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r8 == 0) goto L4c
            com.android.systemui.authentication.data.repository.AuthenticationRepository r5 = r5.repository
            int r5 = r5.getMinPatternLength()
            if (r7 >= r5) goto L83
        L4a:
            r3 = r4
            goto L83
        L4c:
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Password r8 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Password.INSTANCE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r8 == 0) goto L5d
            com.android.systemui.authentication.data.repository.AuthenticationRepository r5 = r5.repository
            int r5 = r5.getMinPasswordLength()
            if (r7 >= r5) goto L83
            goto L4a
        L5d:
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Pin r8 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Pin.INSTANCE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r8 == 0) goto L83
            com.android.systemui.authentication.data.repository.AuthenticationRepository r5 = r5.repository
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            r0.I$0 = r7
            r0.I$1 = r7
            r0.label = r4
            java.lang.Object r8 = r5.getPinLength(r0)
            if (r8 != r1) goto L7a
            return r1
        L7a:
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            if (r7 >= r5) goto L83
            goto L4a
        L83:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.isInputTooShort(com.android.systemui.authentication.shared.model.AuthenticationMethodModel, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final StateFlow isPatternVisible() {
        return this.isPatternVisible;
    }

    public final StateFlow isPinEnhancedPrivacyEnabled() {
        return this.isPinEnhancedPrivacyEnabled;
    }

    public final StateFlow isShowPasswordsPhysicalEnabled() {
        return this.isShowPasswordsPhysicalEnabled;
    }

    public final StateFlow isShowPasswordsTouchEnabled() {
        return this.isShowPasswordsTouchEnabled;
    }

    public final void notifyOnAuthResultListeners(boolean z) {
        Iterator it = this.onAuthenticationResultListeners.iterator();
        while (it.hasNext()) {
            ((AuthenticationInteractor$onAuthenticationResult$1$listener$1) ((OnAuthenticationResultListener) it.next())).$$this$callbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(z));
        }
    }

    public final void removeOnAuthenticationResultListener(OnAuthenticationResultListener onAuthenticationResultListener) {
        this.onAuthenticationResultListeners.remove(onAuthenticationResultListener);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r9 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
    
        if (r9 != r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object shouldSkipAuthenticationAttempt(com.android.systemui.authentication.shared.model.AuthenticationMethodModel r6, boolean r7, int r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C12051
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$shouldSkipAuthenticationAttempt$1 r0 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C12051) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$shouldSkipAuthenticationAttempt$1 r0 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$shouldSkipAuthenticationAttempt$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r5 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L94
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            int r8 = r0.I$0
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$0
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r6 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L77
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.authentication.data.repository.AuthenticationRepository r9 = r5.repository
            kotlin.time.Duration r9 = r9.mo5476getLockoutEndTimeFghU774()
            if (r9 == 0) goto L4f
            goto L9e
        L4f:
            if (r7 == 0) goto L60
            kotlinx.coroutines.flow.StateFlow r9 = r5.isAutoConfirmEnabled
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L60
            goto L9e
        L60:
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Pin r9 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Pin.INSTANCE
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r9)
            if (r9 == 0) goto L81
            r0.L$0 = r6
            r0.Z$0 = r7
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r9 = r5.isInputTooShort(r6, r8, r0)
            if (r9 != r1) goto L77
            goto L93
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L81
            r4 = r7
            goto L9e
        L81:
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r9
            r0.Z$0 = r7
            r0.I$0 = r8
            r0.label = r3
            java.lang.Object r9 = r5.isInputTooShort(r6, r8, r0)
            if (r9 != r1) goto L94
        L93:
            return r1
        L94:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r5 = r9.booleanValue()
            if (r5 == 0) goto L9d
            goto L9e
        L9d:
            r4 = 0
        L9e:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.shouldSkipAuthenticationAttempt(com.android.systemui.authentication.shared.model.AuthenticationMethodModel, boolean, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object triggerAuthWarmUp(kotlin.coroutines.Continuation r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C12061
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$triggerAuthWarmUp$1 r0 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C12061) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$triggerAuthWarmUp$1 r0 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$triggerAuthWarmUp$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2b
            long r0 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6e
        L2b:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            r12 = 0
            return r12
        L32:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.time.Duration$Companion r13 = kotlin.time.Duration.Companion
            com.android.systemui.util.time.SystemClock r13 = r12.clock
            com.android.systemui.util.time.SystemClockImpl r13 = (com.android.systemui.util.time.SystemClockImpl) r13
            r13.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            kotlin.time.DurationUnit r13 = kotlin.time.DurationUnit.MILLISECONDS
            long r4 = kotlin.time.DurationKt.toDuration(r4, r13)
            com.android.systemui.authentication.data.repository.AuthenticationRepository r13 = r12.repository
            long r6 = r13.mo5475getLastWarmUpTriggerUwyO8pc()
            long r8 = kotlin.time.Duration.m11093minusLRDsOJo(r4, r6)
            com.android.systemui.authentication.data.repository.AuthenticationRepository$Companion r13 = com.android.systemui.authentication.data.repository.AuthenticationRepository.Companion
            long r10 = r13.m5479getWARM_UP_THROTTLE_DURATIONUwyO8pc()
            int r13 = kotlin.time.Duration.m11080compareToLRDsOJo(r8, r10)
            if (r13 < 0) goto L73
            com.android.systemui.authentication.data.repository.AuthenticationRepository r13 = r12.repository
            r0.J$0 = r4
            r0.J$1 = r6
            r0.label = r3
            java.lang.Object r13 = r13.triggerAuthWarmUp(r0)
            if (r13 != r1) goto L6d
            return r1
        L6d:
            r0 = r4
        L6e:
            com.android.systemui.authentication.data.repository.AuthenticationRepository r12 = r12.repository
            r12.mo5478setLastWarmUpTriggerLRDsOJo(r0)
        L73:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.triggerAuthWarmUp(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
