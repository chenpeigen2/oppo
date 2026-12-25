package com.android.systemui.shared.notifications.data.repository;

import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.shared.settings.data.repository.SystemSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationSettingsRepository {
    public static final Companion Companion = new Companion();
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope backgroundScope;
    private final StateFlow isCooldownEnabled;
    private final Flow isNotificationHistoryEnabled;
    private final SecureSettingsRepository secureSettingsRepository;
    private final StateFlow shouldExpandBundles;
    private final StateFlow zenDuration;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository$setShowNotificationsOnLockscreenEnabled$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationSettingsRepository.this.new AnonymousClass2(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureSettingsRepository secureSettingsRepository = NotificationSettingsRepository.this.secureSettingsRepository;
                boolean z = this.$enabled;
                this.label = 1;
                if (secureSettingsRepository.setInt("lock_screen_show_notifications", z ? 1 : 0, this) == coroutine_suspended) {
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

    public NotificationSettingsRepository(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SecureSettingsRepository secureSettingsRepository, SystemSettingsRepository systemSettingsRepository) {
        this.backgroundScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.secureSettingsRepository = secureSettingsRepository;
        Flow flowIntSetting = secureSettingsRepository.intSetting("notification_history_enabled", 0);
        NotificationSettingsRepository$special$$inlined$map$1 notificationSettingsRepository$special$$inlined$map$1 = new NotificationSettingsRepository$special$$inlined$map$1(0);
        notificationSettingsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        VarHandle.storeStoreFence();
        this.isNotificationHistoryEnabled = FlowKt.distinctUntilChanged(notificationSettingsRepository$special$$inlined$map$1);
        Flow flowFlowOn = FlowKt.flowOn(secureSettingsRepository.intSetting("notification_bundles_always_expand", 0), coroutineDispatcher);
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.shouldExpandBundles = FlowKt.stateIn(flowFlowOn, coroutineScope, companion.getEagerly(), 0);
        Flow flowIntSetting2 = systemSettingsRepository.intSetting("notification_cooldown_enabled", 0);
        NotificationSettingsRepository$special$$inlined$map$1 notificationSettingsRepository$special$$inlined$map$12 = new NotificationSettingsRepository$special$$inlined$map$1(2);
        notificationSettingsRepository$special$$inlined$map$12.$this_unsafeTransform$inlined = flowIntSetting2;
        VarHandle.storeStoreFence();
        this.isCooldownEnabled = FlowKt.stateIn(FlowKt.flowOn(notificationSettingsRepository$special$$inlined$map$12, coroutineDispatcher), coroutineScope, companion.getEagerly(), Boolean.TRUE);
        this.zenDuration = FlowKt.stateIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(secureSettingsRepository.intSetting("zen_duration", 0)), coroutineDispatcher), coroutineScope, companion.getEagerly(), -1);
    }

    public final StateFlow getShouldExpandBundles() {
        return this.shouldExpandBundles;
    }

    public final StateFlow getZenDuration() {
        return this.zenDuration;
    }

    public final StateFlow isCooldownEnabled() {
        return this.isCooldownEnabled;
    }

    public final Flow isNotificationHistoryEnabled() {
        return this.isNotificationHistoryEnabled;
    }

    public final Object isShowNotificationsOnLockScreenEnabled(Continuation continuation) {
        Flow flowIntSetting = this.secureSettingsRepository.intSetting("lock_screen_show_notifications", 0);
        NotificationSettingsRepository$special$$inlined$map$1 notificationSettingsRepository$special$$inlined$map$1 = new NotificationSettingsRepository$special$$inlined$map$1(1);
        notificationSettingsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(notificationSettingsRepository$special$$inlined$map$1, this.backgroundDispatcher), this.backgroundScope, continuation);
    }

    public final Object setShowNotificationsOnLockscreenEnabled(boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
