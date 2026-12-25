package com.android.systemui.shared.notifications.domain.interactor;

import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationSettingsInteractor {
    private final StateFlow isCooldownEnabled;
    private final Flow isNotificationHistoryEnabled;
    private final NotificationSettingsRepository repository;
    private final StateFlow shouldExpandBundles;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor$toggleShowNotificationsOnLockscreenEnabled$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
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
            return NotificationSettingsInteractor.this.toggleShowNotificationsOnLockscreenEnabled(this);
        }
    }

    public NotificationSettingsInteractor(NotificationSettingsRepository notificationSettingsRepository) {
        this.repository = notificationSettingsRepository;
        this.isNotificationHistoryEnabled = notificationSettingsRepository.isNotificationHistoryEnabled();
        this.isCooldownEnabled = notificationSettingsRepository.isCooldownEnabled();
        this.shouldExpandBundles = notificationSettingsRepository.getShouldExpandBundles();
    }

    public final StateFlow getShouldExpandBundles() {
        return this.shouldExpandBundles;
    }

    public final StateFlow isCooldownEnabled() {
        return this.isCooldownEnabled;
    }

    public final Flow isNotificationHistoryEnabled() {
        return this.isNotificationHistoryEnabled;
    }

    public final Object isShowNotificationsOnLockScreenEnabled(Continuation continuation) {
        return this.repository.isShowNotificationsOnLockScreenEnabled(continuation);
    }

    public final Object setShowNotificationsOnLockscreenEnabled(boolean z, Continuation continuation) {
        Object showNotificationsOnLockscreenEnabled = this.repository.setShowNotificationsOnLockscreenEnabled(z, continuation);
        return showNotificationsOnLockscreenEnabled == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? showNotificationsOnLockscreenEnabled : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r5.repository.setShowNotificationsOnLockscreenEnabled(!r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toggleShowNotificationsOnLockscreenEnabled(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor$toggleShowNotificationsOnLockscreenEnabled$1 r0 = (com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor$toggleShowNotificationsOnLockscreenEnabled$1 r0 = new com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor$toggleShowNotificationsOnLockscreenEnabled$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L60
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository r6 = r5.repository
            r0.label = r4
            java.lang.Object r6 = r6.isShowNotificationsOnLockScreenEnabled(r0)
            if (r6 != r1) goto L45
            goto L5f
        L45:
            kotlinx.coroutines.flow.StateFlow r6 = (kotlinx.coroutines.flow.StateFlow) r6
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository r5 = r5.repository
            r2 = r6 ^ 1
            r0.Z$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.setShowNotificationsOnLockscreenEnabled(r2, r0)
            if (r5 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor.toggleShowNotificationsOnLockscreenEnabled(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
