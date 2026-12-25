package com.android.systemui.authentication.data.repository;

import com.android.internal.widget.LockscreenCredential;
import com.android.systemui.authentication.shared.model.AuthenticationResult;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AuthenticationRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final long WARM_UP_THROTTLE_DURATION;

        static {
            Duration.Companion companion = Duration.Companion;
            WARM_UP_THROTTLE_DURATION = DurationKt.toDuration(5, DurationUnit.SECONDS);
        }

        /* renamed from: getWARM_UP_THROTTLE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5479getWARM_UP_THROTTLE_DURATIONUwyO8pc() {
            return WARM_UP_THROTTLE_DURATION;
        }
    }

    Object checkCredential(LockscreenCredential lockscreenCredential, Function0 function0, Continuation continuation);

    StateFlow getAuthenticationMethod();

    StateFlow getFailedAuthenticationAttempts();

    StateFlow getHasLockoutOccurred();

    int getHintedPinLength();

    /* renamed from: getLastWarmUpTrigger-UwyO8pc, reason: not valid java name */
    long mo5475getLastWarmUpTriggerUwyO8pc();

    /* renamed from: getLockoutEndTime-FghU774, reason: not valid java name */
    Duration mo5476getLockoutEndTimeFghU774();

    Object getMaxFailedUnlockAttemptsForWipe(Continuation continuation);

    Object getMaximumTimeToLock(Continuation continuation);

    int getMinPasswordLength();

    int getMinPatternLength();

    Object getPinLength(Continuation continuation);

    boolean getPowerButtonInstantlyLocks();

    Object getProfileWithMinFailedUnlockAttemptsForWipe(Continuation continuation);

    StateFlow isAutoConfirmFeatureEnabled();

    StateFlow isDuplicateAttempt();

    StateFlow isPatternVisible();

    StateFlow isPinEnhancedPrivacyEnabled();

    StateFlow isShowPasswordsPhysicalEnabled();

    StateFlow isShowPasswordsTouchEnabled();

    Object reportAuthenticationAttempt(AuthenticationResult authenticationResult, boolean z, Continuation continuation);

    /* renamed from: reportLockoutStarted-VtjQ1oo, reason: not valid java name */
    Object mo5477reportLockoutStartedVtjQ1oo(long j, Continuation continuation);

    /* renamed from: setLastWarmUpTrigger-LRDsOJo, reason: not valid java name */
    void mo5478setLastWarmUpTriggerLRDsOJo(long j);

    Object triggerAuthWarmUp(Continuation continuation);
}
