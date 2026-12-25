package com.android.systemui.authentication.data.repository;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.internal.widget.VerifyCredentialResponse;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.authentication.shared.model.AuthenticationResult;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.function.Function;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AuthenticationRepositoryImpl implements AuthenticationRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AuthenticationRepository";
    private final MutableStateFlow _failedAuthenticationAttempts;
    private final MutableStateFlow _hasLockoutOccurred;
    private final MutableStateFlow _isDuplicateAttempt;
    private final CoroutineScope applicationScope;
    private final StateFlow authenticationMethod;
    private final CoroutineDispatcher backgroundDispatcher;
    private final SystemClock clock;
    private final Context context;
    private final DevicePolicyManager devicePolicyManager;
    private final StateFlow failedAuthenticationAttempts;
    private final Function<Integer, KeyguardSecurityModel.SecurityMode> getSecurityMode;
    private final StateFlow hasLockoutOccurred;
    private final StateFlow isAutoConfirmFeatureEnabled;
    private final StateFlow isDuplicateAttempt;
    private final StateFlow isPatternVisible;
    private final StateFlow isPinEnhancedPrivacyEnabled;
    private final StateFlow isShowPasswordsPhysicalEnabled;
    private final StateFlow isShowPasswordsTouchEnabled;
    public long lastWarmUpTrigger;
    private final LockPatternUtils lockPatternUtils;
    public final int minPasswordLength;
    public final int minPatternLength;
    private final TableLogBuffer tableLogBuffer;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$checkCredential$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ LockscreenCredential $credential;
        final /* synthetic */ Function0 $onEarlyMatched;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LockscreenCredential lockscreenCredential, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$credential = lockscreenCredential;
            this.$onEarlyMatched = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new AnonymousClass2(this.$credential, this.$onEarlyMatched, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            LockPatternUtils lockPatternUtils = AuthenticationRepositoryImpl.this.lockPatternUtils;
            LockscreenCredential lockscreenCredential = this.$credential;
            int selectedUserId = AuthenticationRepositoryImpl.this.getSelectedUserId();
            Function0 function0 = this.$onEarlyMatched;
            AuthenticationRepositoryImpl$checkCredential$2$response$1 authenticationRepositoryImpl$checkCredential$2$response$1 = new AuthenticationRepositoryImpl$checkCredential$2$response$1();
            authenticationRepositoryImpl$checkCredential$2$response$1.$onEarlyMatched = function0;
            VarHandle.storeStoreFence();
            VerifyCredentialResponse verifyCredentialResponseCheckCredential = lockPatternUtils.checkCredential(lockscreenCredential, selectedUserId, authenticationRepositoryImpl$checkCredential$2$response$1);
            boolean zIsMatched = verifyCredentialResponseCheckCredential.isMatched();
            Duration timeout = verifyCredentialResponseCheckCredential.getTimeout();
            return new AuthenticationResultModel(zIsMatched, kotlin.time.Duration.m11094plusLRDsOJo(DurationKt.toDuration(timeout.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(timeout.getNano(), DurationUnit.NANOSECONDS)), verifyCredentialResponseCheckCredential.isCredAlreadyTried());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getMaxFailedUnlockAttemptsForWipe$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11942 extends SuspendLambda implements Function2 {
        int label;

        public C11942(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C11942(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11942) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(AuthenticationRepositoryImpl.this.lockPatternUtils.getMaximumFailedPasswordsForWipe(AuthenticationRepositoryImpl.this.getSelectedUserId()));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getMaximumTimeToLock$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11952 extends SuspendLambda implements Function2 {
        int label;

        public C11952(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C11952(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11952) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxLong(AuthenticationRepositoryImpl.this.devicePolicyManager.getMaximumTimeToLock(null, AuthenticationRepositoryImpl.this.getSelectedUserId()));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getPinLength$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11962 extends SuspendLambda implements Function2 {
        int label;

        public C11962(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C11962(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11962) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(AuthenticationRepositoryImpl.this.lockPatternUtils.getPinLength(AuthenticationRepositoryImpl.this.getSelectedUserId()));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getProfileWithMinFailedUnlockAttemptsForWipe$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11972 extends SuspendLambda implements Function2 {
        int label;

        public C11972(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C11972(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11972) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(AuthenticationRepositoryImpl.this.devicePolicyManager.getProfileWithMinimumFailedPasswordsForWipe(AuthenticationRepositoryImpl.this.getSelectedUserId()));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$isAutoConfirmFeatureEnabled$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boxing.boxBoolean(((LockPatternUtils) this.receiver).isAutoPinConfirmEnabled(((Number) obj).intValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$isPatternVisible$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final /* synthetic */ class C11981 extends AdaptedFunctionReference implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boxing.boxBoolean(((LockPatternUtils) this.receiver).isVisiblePatternEnabled(((Number) obj).intValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$isPinEnhancedPrivacyEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C11991 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;

        public C11991(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C11991 c11991 = AuthenticationRepositoryImpl.this.new C11991(continuation);
            c11991.I$0 = ((Number) obj).intValue();
            return c11991;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11991) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(AuthenticationRepositoryImpl.this.lockPatternUtils.isPinEnhancedPrivacyEnabled(i));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportAuthenticationAttempt$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12012 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isDuplicate;
        final /* synthetic */ AuthenticationResult $result;
        Object L$0;
        int label;
        final /* synthetic */ AuthenticationRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12012(AuthenticationResult authenticationResult, AuthenticationRepositoryImpl authenticationRepositoryImpl, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$result = authenticationResult;
            this.this$0 = authenticationRepositoryImpl;
            this.$isDuplicate = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12012(this.$result, this.this$0, this.$isDuplicate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12012) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iOrdinal = this.$result.ordinal();
                if (iOrdinal == 0) {
                    this.this$0.lockPatternUtils.userPresent(this.this$0.getSelectedUserId());
                    this.this$0.lockPatternUtils.reportSuccessfulPasswordAttempt(this.this$0.getSelectedUserId());
                    this.this$0._hasLockoutOccurred.setValue(Boxing.boxBoolean(false));
                } else if (iOrdinal == 1) {
                    this.this$0.lockPatternUtils.reportFailedPasswordAttempt(this.this$0.getSelectedUserId());
                } else if (iOrdinal != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                this.this$0._isDuplicateAttempt.setValue(Boxing.boxBoolean(this.$isDuplicate));
                if (this.$result != AuthenticationResult.SKIPPED) {
                    MutableStateFlow mutableStateFlow2 = this.this$0._failedAuthenticationAttempts;
                    AuthenticationRepositoryImpl authenticationRepositoryImpl = this.this$0;
                    this.L$0 = mutableStateFlow2;
                    this.label = 1;
                    Object objAccess$getFailedAuthenticationAttemptCount = AuthenticationRepositoryImpl.access$getFailedAuthenticationAttemptCount(authenticationRepositoryImpl, this);
                    if (objAccess$getFailedAuthenticationAttemptCount == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objAccess$getFailedAuthenticationAttemptCount;
                    mutableStateFlow = mutableStateFlow2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutableStateFlow = (MutableStateFlow) this.L$0;
            ResultKt.throwOnFailure(obj);
            mutableStateFlow.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$triggerAuthWarmUp$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C12022 extends SuspendLambda implements Function2 {
        int label;

        public C12022(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C12022(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12022) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Duration.Companion companion = kotlin.time.Duration.Companion;
            ((SystemClockImpl) AuthenticationRepositoryImpl.this.clock).getClass();
            long duration = DurationKt.toDuration(android.os.SystemClock.elapsedRealtime(), DurationUnit.MILLISECONDS);
            AuthenticationRepositoryImpl.this.lockPatternUtils.prepareToVerifyCredential(AuthenticationRepositoryImpl.this.getSelectedUserId());
            return Boxing.boxInt(Log.d(AuthenticationRepositoryImpl.TAG, "Triggered a background auth warm up for user " + AuthenticationRepositoryImpl.this.getSelectedUserId() + " at " + kotlin.time.Duration.m11105toStringimpl(duration)));
        }
    }

    public AuthenticationRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Context context, SystemClock systemClock, Function<Integer, KeyguardSecurityModel.SecurityMode> function, UserRepository userRepository, LockPatternUtils lockPatternUtils, DevicePolicyManager devicePolicyManager, BroadcastDispatcher broadcastDispatcher, MobileConnectionsRepository mobileConnectionsRepository, TableLogBuffer tableLogBuffer) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.context = context;
        this.clock = systemClock;
        this.getSecurityMode = function;
        this.userRepository = userRepository;
        this.lockPatternUtils = lockPatternUtils;
        this.devicePolicyManager = devicePolicyManager;
        this.tableLogBuffer = tableLogBuffer;
        Boolean bool = Boolean.TRUE;
        this.isPatternVisible = refreshingFlow(bool, new C11981(2, lockPatternUtils, LockPatternUtils.class, "isVisiblePatternEnabled", "isVisiblePatternEnabled(I)Z", 4));
        this.isAutoConfirmFeatureEnabled = refreshingFlow(Boolean.valueOf(lockPatternUtils.isAutoPinConfirmEnabled(userRepository.getSelectedUserInfo().id)), new AnonymousClass1(2, lockPatternUtils, LockPatternUtils.class, "isAutoPinConfirmEnabled", "isAutoPinConfirmEnabled(I)Z", 4));
        Flow flowTransformLatest = FlowKt.transformLatest(FlowKt.combine(userRepository.selectedUserInfo(), mobileConnectionsRepository.isAnySimSecure(), new AuthenticationRepositoryImpl$authenticationMethod$1(3, null)), new AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1(null, broadcastDispatcher));
        AuthenticationRepositoryImpl$special$$inlined$map$1 authenticationRepositoryImpl$special$$inlined$map$1 = new AuthenticationRepositoryImpl$special$$inlined$map$1();
        authenticationRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        authenticationRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(authenticationRepositoryImpl$special$$inlined$map$1, tableLogBuffer, "", AuthenticationMethodModel.None.INSTANCE);
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.authenticationMethod = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, companion.getEagerly(), getAuthenticationMethodBlocking(getSelectedUserId()));
        this.minPatternLength = 4;
        this.minPasswordLength = 4;
        this.isPinEnhancedPrivacyEnabled = refreshingFlow(bool, new C11991(null));
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        AuthenticationRepositoryImpl$special$$inlined$map$2 authenticationRepositoryImpl$special$$inlined$map$2 = new AuthenticationRepositoryImpl$special$$inlined$map$2(0);
        authenticationRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        VarHandle.storeStoreFence();
        Flow flowTransformLatest2 = FlowKt.transformLatest(FlowKt.distinctUntilChanged(authenticationRepositoryImpl$special$$inlined$map$2), new AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$2(this, null));
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool2 = Boolean.FALSE;
        this.isShowPasswordsTouchEnabled = FlowKt.stateIn(flowTransformLatest2, coroutineScope, eagerly, bool2);
        Flow flowSelectedUserInfo2 = userRepository.selectedUserInfo();
        AuthenticationRepositoryImpl$special$$inlined$map$2 authenticationRepositoryImpl$special$$inlined$map$22 = new AuthenticationRepositoryImpl$special$$inlined$map$2(2);
        authenticationRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = flowSelectedUserInfo2;
        VarHandle.storeStoreFence();
        this.isShowPasswordsPhysicalEnabled = FlowKt.stateIn(FlowKt.transformLatest(FlowKt.distinctUntilChanged(authenticationRepositoryImpl$special$$inlined$map$22), new AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$3(this, null)), coroutineScope, companion.getEagerly(), bool2);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._failedAuthenticationAttempts = MutableStateFlow;
        this.failedAuthenticationAttempts = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool2);
        this._hasLockoutOccurred = MutableStateFlow2;
        this.hasLockoutOccurred = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool2);
        this._isDuplicateAttempt = MutableStateFlow3;
        this.isDuplicateAttempt = FlowKt.asStateFlow(MutableStateFlow3);
        this.lastWarmUpTrigger = kotlin.time.Duration.m11093minusLRDsOJo(kotlin.time.Duration.Companion.m11111getZEROUwyO8pc(), AuthenticationRepository.Companion.m5479getWARM_UP_THROTTLE_DURATIONUwyO8pc());
    }

    public static final Object access$getFailedAuthenticationAttemptCount(AuthenticationRepositoryImpl authenticationRepositoryImpl, Continuation continuation) {
        return BuildersKt.withContext(authenticationRepositoryImpl.backgroundDispatcher, new AuthenticationRepositoryImpl$getFailedAuthenticationAttemptCount$2(authenticationRepositoryImpl, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSelectedUserId() {
        return this.userRepository.getSelectedUserInfo().id;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public Object checkCredential(LockscreenCredential lockscreenCredential, Function0 function0, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(lockscreenCredential, function0, null), continuation);
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow getAuthenticationMethod() {
        return this.authenticationMethod;
    }

    public final AuthenticationMethodModel getAuthenticationMethodBlocking(int i) {
        switch (this.getSecurityMode.apply(Integer.valueOf(i)).ordinal()) {
            case 0:
                Path$$ExternalSyntheticBUOutline0.m$1("Invalid security mode!");
                return null;
            case 1:
                return AuthenticationMethodModel.None.INSTANCE;
            case 2:
                return AuthenticationMethodModel.Pattern.INSTANCE;
            case 3:
                return AuthenticationMethodModel.Password.INSTANCE;
            case 4:
                return AuthenticationMethodModel.Pin.INSTANCE;
            case 5:
            case 6:
                return AuthenticationMethodModel.Sim.INSTANCE;
            case 7:
            case 8:
            case 9:
            case 10:
                return AuthenticationMethodModel.None.INSTANCE;
            case 11:
                return AuthenticationMethodModel.Biometric.INSTANCE;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow getFailedAuthenticationAttempts() {
        return this.failedAuthenticationAttempts;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow getHasLockoutOccurred() {
        return this.hasLockoutOccurred;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public int getHintedPinLength() {
        return 6;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    /* renamed from: getLastWarmUpTrigger-UwyO8pc */
    public long mo5475getLastWarmUpTriggerUwyO8pc() {
        return this.lastWarmUpTrigger;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    /* renamed from: getLockoutEndTime-FghU774 */
    public kotlin.time.Duration mo5476getLockoutEndTimeFghU774() {
        java.time.Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(getSelectedUserId());
        kotlin.time.Duration durationM11079boximpl = kotlin.time.Duration.m11079boximpl(kotlin.time.Duration.m11094plusLRDsOJo(DurationKt.toDuration(lockoutEndTime.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(lockoutEndTime.getNano(), DurationUnit.NANOSECONDS)));
        long j = durationM11079boximpl.rawValue;
        ((SystemClockImpl) this.clock).getClass();
        if (kotlin.time.Duration.m11080compareToLRDsOJo(DurationKt.toDuration(android.os.SystemClock.elapsedRealtime(), DurationUnit.MILLISECONDS), j) < 0) {
            return durationM11079boximpl;
        }
        return null;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public Object getMaxFailedUnlockAttemptsForWipe(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C11942(null), continuation);
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public Object getMaximumTimeToLock(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C11952(null), continuation);
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public int getMinPasswordLength() {
        return this.minPasswordLength;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public int getMinPatternLength() {
        return this.minPatternLength;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public Object getPinLength(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C11962(null), continuation);
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public boolean getPowerButtonInstantlyLocks() {
        return !this.lockPatternUtils.isSecure(getSelectedUserId()) || this.lockPatternUtils.getPowerButtonInstantlyLocks(getSelectedUserId());
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public Object getProfileWithMinFailedUnlockAttemptsForWipe(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C11972(null), continuation);
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow isAutoConfirmFeatureEnabled() {
        return this.isAutoConfirmFeatureEnabled;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow isDuplicateAttempt() {
        return this.isDuplicateAttempt;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow isPatternVisible() {
        return this.isPatternVisible;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow isPinEnhancedPrivacyEnabled() {
        return this.isPinEnhancedPrivacyEnabled;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow isShowPasswordsPhysicalEnabled() {
        return this.isShowPasswordsPhysicalEnabled;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public StateFlow isShowPasswordsTouchEnabled() {
        return this.isShowPasswordsTouchEnabled;
    }

    public final StateFlow refreshingFlow(Object obj, Function2 function2) {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(obj);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C12001(MutableStateFlow, function2, null), 7);
        return FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public Object reportAuthenticationAttempt(AuthenticationResult authenticationResult, boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12012(authenticationResult, this, z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    /* renamed from: reportLockoutStarted-VtjQ1oo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo5477reportLockoutStartedVtjQ1oo(long r6, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1 r0 = (com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1 r0 = new com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L45
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = r5.backgroundDispatcher
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$2 r2 = new com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$2
            r2.<init>(r5, r6, r3)
            r0.J$0 = r6
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            kotlinx.coroutines.flow.MutableStateFlow r5 = r5._hasLockoutOccurred
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            r5.setValue(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl.mo5477reportLockoutStartedVtjQ1oo(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    /* renamed from: setLastWarmUpTrigger-LRDsOJo */
    public void mo5478setLastWarmUpTriggerLRDsOJo(long j) {
        this.lastWarmUpTrigger = j;
    }

    @Override // com.android.systemui.authentication.data.repository.AuthenticationRepository
    public Object triggerAuthWarmUp(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12022(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C12001 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableStateFlow $flow;
        final /* synthetic */ Function2 $getFreshValue;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function3 {
            /* synthetic */ int I$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int iIntValue = ((Number) obj).intValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
                anonymousClass2.I$0 = iIntValue;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxInt(i);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12001(MutableStateFlow mutableStateFlow, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$flow = mutableStateFlow;
            this.$getFreshValue = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C12001(this.$flow, this.$getFreshValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12001) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowSelectedUserInfo = AuthenticationRepositoryImpl.this.userRepository.selectedUserInfo();
                AuthenticationRepositoryImpl$special$$inlined$map$2 authenticationRepositoryImpl$special$$inlined$map$2 = new AuthenticationRepositoryImpl$special$$inlined$map$2(1);
                authenticationRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flowSelectedUserInfo;
                VarHandle.storeStoreFence();
                Flow flowCombine = FlowKt.combine(FlowKt.distinctUntilChanged(authenticationRepositoryImpl$special$$inlined$map$2), com.android.systemui.util.kotlin.FlowKt.onSubscriberAdded(this.$flow), new AnonymousClass2(3, null));
                MutableStateFlow mutableStateFlow = this.$flow;
                AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
                Function2 function2 = this.$getFreshValue;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.$flow = mutableStateFlow;
                anonymousClass3.this$0 = authenticationRepositoryImpl;
                anonymousClass3.$getFreshValue = function2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowCombine.collect(anonymousClass3, this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3, reason: invalid class name */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ MutableStateFlow $flow;
            public /* synthetic */ Function2 $getFreshValue;
            public /* synthetic */ AuthenticationRepositoryImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            final class C00801 extends SuspendLambda implements Function2 {
                final /* synthetic */ Function2 $getFreshValue;
                final /* synthetic */ int $selectedUserId;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00801(Function2 function2, int i, Continuation continuation) {
                    super(2, continuation);
                    this.$getFreshValue = function2;
                    this.$selectedUserId = i;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00801(this.$getFreshValue, this.$selectedUserId, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00801) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$getFreshValue;
                    Integer numBoxInt = Boxing.boxInt(this.$selectedUserId);
                    this.label = 1;
                    Object objInvoke = function2.invoke(numBoxInt, this);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(int r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1 r0 = (com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1 r0 = new com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L34
                    if (r2 != r4) goto L2e
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.MutableStateFlow r7 = (kotlinx.coroutines.flow.MutableStateFlow) r7
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L56
                L2e:
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                    return r3
                L34:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlinx.coroutines.flow.MutableStateFlow r9 = r7.$flow
                    com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl r2 = r7.this$0
                    kotlinx.coroutines.CoroutineDispatcher r2 = com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl.access$getBackgroundDispatcher$p(r2)
                    com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$1 r5 = new com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$1
                    kotlin.jvm.functions.Function2 r7 = r7.$getFreshValue
                    r5.<init>(r7, r8, r3)
                    r0.L$0 = r9
                    r0.I$0 = r8
                    r0.label = r4
                    java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0)
                    if (r7 != r1) goto L53
                    return r1
                L53:
                    r6 = r9
                    r9 = r7
                    r7 = r6
                L56:
                    r7.setValue(r9)
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl.C12001.AnonymousClass3.emit(int, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit(((Number) obj).intValue(), continuation);
            }
        }
    }
}
