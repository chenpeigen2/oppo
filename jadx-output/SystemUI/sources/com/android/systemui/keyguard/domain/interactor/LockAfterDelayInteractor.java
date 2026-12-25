package com.android.systemui.keyguard.domain.interactor;

import android.app.AlarmManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.shared.model.LockAfterDelayTimerState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.shared.settings.data.repository.SystemSettingsRepository;
import com.android.systemui.util.PendingIntentCreator;
import com.android.systemui.util.time.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockAfterDelayInteractor {
    public static final Companion Companion = new Companion();
    private static final String DELAYED_KEYGUARD_ACTION = "com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD";
    private static final String DELAYED_LOCK_PROFILE_ACTION = "com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK";
    private static final String SEQ_EXTRA_KEY = "count";
    private static final String SYSTEMUI_PERMISSION = "com.android.systemui.permission.SELF";
    private static final String TAG = "LockAfterDelayInteractor";
    private final AlarmManager alarmManager;
    private final AuthenticationInteractor authenticationInteractor;
    private final Context context;
    private final KeyguardInteractor keyguardInteractor;
    private final StateFlow lockAfterDelayState;
    private final PendingIntentCreator pendingIntentCreator;
    private final PowerInteractor powerInteractor;
    private final KeyguardRepository repository;
    private final CoroutineScope scope;
    private final SecureSettingsRepository secureSettingsRepository;
    private final SystemClock systemClock;
    private final SystemSettingsRepository systemSettingsRepository;
    private final AtomicInteger timeoutCounter = new AtomicInteger(0);
    private final BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD".equals(intent.getAction())) {
                if (this.this$0.timeoutCounter.get() == intent.getIntExtra("count", 0)) {
                    this.this$0.repository.getLockAfterDelayState().setValue(LockAfterDelayTimerState.ELAPSED);
                }
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor$delayLockIsImmediate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LockAfterDelayInteractor.this.delayLockIsImmediate(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor$lockDelay$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14101 extends ContinuationImpl {
        long J$0;
        long J$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C14101(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LockAfterDelayInteractor.this.lockDelay(this);
        }
    }

    public LockAfterDelayInteractor(CoroutineScope coroutineScope, Context context, PendingIntentCreator pendingIntentCreator, KeyguardRepository keyguardRepository, AuthenticationInteractor authenticationInteractor, KeyguardInteractor keyguardInteractor, SystemClock systemClock, AlarmManager alarmManager, SecureSettingsRepository secureSettingsRepository, SystemSettingsRepository systemSettingsRepository, PowerInteractor powerInteractor) {
        this.scope = coroutineScope;
        this.context = context;
        this.pendingIntentCreator = pendingIntentCreator;
        this.repository = keyguardRepository;
        this.authenticationInteractor = authenticationInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.systemClock = systemClock;
        this.alarmManager = alarmManager;
        this.secureSettingsRepository = secureSettingsRepository;
        this.systemSettingsRepository = systemSettingsRepository;
        this.powerInteractor = powerInteractor;
        this.lockAfterDelayState = keyguardRepository.getLockAfterDelayState();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object delayLockIsImmediate(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor$delayLockIsImmediate$1 r0 = (com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor$delayLockIsImmediate$1 r0 = new com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor$delayLockIsImmediate$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3c
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            java.lang.Object r5 = r4.lockDelay(r0)
            if (r5 != r1) goto L3c
            return r1
        L3c:
            java.lang.Number r5 = (java.lang.Number) r5
            long r4 = r5.longValue()
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L49
            goto L4a
        L49:
            r3 = 0
        L4a:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor.delayLockIsImmediate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final StateFlow getLockAfterDelayState() {
        return this.lockAfterDelayState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (r14 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object lockDelay(kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor.lockDelay(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @VisibleForTesting
    public final void timeoutElapsedForTesting() {
        this.repository.getLockAfterDelayState().setValue(LockAfterDelayTimerState.ELAPSED);
    }

    public final Object wakefulnessStateTriggersDelayedLock(WakefulnessModel wakefulnessModel, Continuation continuation) {
        if (!wakefulnessModel.isAsleep()) {
            return Boxing.boxBoolean(false);
        }
        if (wakefulnessModel.getLastSleepReason() == WakeSleepReason.TIMEOUT) {
            return Boxing.boxBoolean(true);
        }
        if (wakefulnessModel.getLastSleepReason() == WakeSleepReason.POWER_BUTTON && !wakefulnessModel.getPowerButtonLaunchGestureTriggered() && !this.authenticationInteractor.getPowerButtonInstantlyLocks()) {
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }
}
