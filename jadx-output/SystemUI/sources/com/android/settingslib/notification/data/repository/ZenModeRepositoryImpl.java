package com.android.settingslib.notification.data.repository;

import android.app.ActivityManager;
import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.service.notification.Condition;
import android.service.notification.ZenModeConfig;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.settingslib.notification.modes.ZenModesBackend;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ZenModeRepositoryImpl implements ZenModeRepository {
    private final CoroutineScope applicationScope;
    private final ZenModesBackend backend;
    private final CoroutineContext backgroundCoroutineContext;
    private final Handler backgroundHandler;
    private final Lazy consolidatedNotificationPolicy$delegate;
    private final ContentResolver contentResolver;
    private final Context context;
    private final Lazy globalZenMode$delegate;
    private final MutableStateFlow hasNextAlarm;
    private final StateFlow modes;
    private final Lazy notificationBroadcasts$delegate;
    private final NotificationManager notificationManager;
    private final Lazy zenConfigChanged$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl$flowFromBroadcast$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $mapper;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$mapper = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$mapper, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Object objInvoke = this.$mapper.invoke(null);
                this.label = 1;
                if (flowCollector.emit(objInvoke, this) == coroutine_suspended) {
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

    public static NotificationManager.Policy $r8$lambda$3ybux75BFysLDrYxirpOwiEE06E(ZenModeRepositoryImpl zenModeRepositoryImpl, Intent intent) {
        Bundle extras;
        NotificationManager.Policy policy;
        return (intent == null || (extras = intent.getExtras()) == null || (policy = (NotificationManager.Policy) extras.getParcelable("android.app.extra.NOTIFICATION_POLICY", NotificationManager.Policy.class)) == null) ? zenModeRepositoryImpl.notificationManager.getConsolidatedNotificationPolicy() : policy;
    }

    public ZenModeRepositoryImpl(Context context, NotificationManager notificationManager, ZenModesBackend zenModesBackend, ContentResolver contentResolver, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Handler handler) {
        this.context = context;
        this.notificationManager = notificationManager;
        this.backend = zenModesBackend;
        this.contentResolver = contentResolver;
        this.applicationScope = coroutineScope;
        this.backgroundCoroutineContext = coroutineContext;
        this.backgroundHandler = handler;
        int i = 0;
        ZenModeRepositoryImpl$$ExternalSyntheticLambda0 zenModeRepositoryImpl$$ExternalSyntheticLambda0 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda0(i);
        zenModeRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationBroadcasts$delegate = LazyKt__LazyJVMKt.lazy(zenModeRepositoryImpl$$ExternalSyntheticLambda0);
        ZenModeRepositoryImpl$$ExternalSyntheticLambda0 zenModeRepositoryImpl$$ExternalSyntheticLambda02 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda0(1);
        zenModeRepositoryImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.consolidatedNotificationPolicy$delegate = LazyKt__LazyJVMKt.lazy(zenModeRepositoryImpl$$ExternalSyntheticLambda02);
        ZenModeRepositoryImpl$$ExternalSyntheticLambda0 zenModeRepositoryImpl$$ExternalSyntheticLambda03 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda0(2);
        zenModeRepositoryImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.globalZenMode$delegate = LazyKt__LazyJVMKt.lazy(zenModeRepositoryImpl$$ExternalSyntheticLambda03);
        ZenModeRepositoryImpl$$ExternalSyntheticLambda0 zenModeRepositoryImpl$$ExternalSyntheticLambda04 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda0(3);
        zenModeRepositoryImpl$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.zenConfigChanged$delegate = LazyKt__LazyJVMKt.lazy(zenModeRepositoryImpl$$ExternalSyntheticLambda04);
        Flow zenConfigChanged = getZenConfigChanged();
        ZenModeRepositoryImpl$special$$inlined$map$1 zenModeRepositoryImpl$special$$inlined$map$1 = new ZenModeRepositoryImpl$special$$inlined$map$1(i);
        zenModeRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = zenConfigChanged;
        zenModeRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.modes = FlowKt.stateIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(zenModeRepositoryImpl$special$$inlined$map$1), coroutineContext), coroutineScope, SharingStarted.Companion.getEagerly(), zenModesBackend.getModes());
        this.hasNextAlarm = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    private final SharedFlow getNotificationBroadcasts() {
        return (SharedFlow) this.notificationBroadcasts$delegate.getValue();
    }

    private final Flow getZenConfigChanged() {
        return (Flow) this.zenConfigChanged$delegate.getValue();
    }

    @Override // com.android.settingslib.notification.data.repository.ZenModeRepository
    public void activateMode(ZenMode zenMode, Duration duration) {
        ZenModesBackend zenModesBackend = this.backend;
        zenModesBackend.getClass();
        if (zenMode.isManualDnd()) {
            zenModesBackend.mNotificationManager.setZenMode(1, duration != null ? ZenModeConfig.toTimeCondition(zenModesBackend.mContext, (int) duration.toMinutes(), ActivityManager.getCurrentUser(), true).id : null, "ZenModeBackend", true);
        } else if (duration == null) {
            zenModesBackend.mNotificationManager.setAutomaticZenRuleState(zenMode.getId(), new Condition(zenMode.getRule().getConditionId(), "", 1, 1));
        } else {
            Path$$ExternalSyntheticBUOutline0.m("Only the manual DND mode can be activated for a specific duration");
        }
    }

    @Override // com.android.settingslib.notification.data.repository.ZenModeRepository
    public void deactivateMode(ZenMode zenMode) {
        ZenModesBackend zenModesBackend = this.backend;
        zenModesBackend.getClass();
        boolean zIsManualDnd = zenMode.isManualDnd();
        NotificationManager notificationManager = zenModesBackend.mNotificationManager;
        if (zIsManualDnd) {
            notificationManager.setZenMode(0, null, "ZenModeBackend", true);
        } else {
            notificationManager.setAutomaticZenRuleState(zenMode.getId(), new Condition(zenMode.getRule().getConditionId(), "", 0, 1));
        }
    }

    public final StateFlow flowFromBroadcast(String str, Function1 function1) {
        SharedFlow notificationBroadcasts = getNotificationBroadcasts();
        ZenModeRepositoryImpl$special$$inlined$map$1 zenModeRepositoryImpl$special$$inlined$map$1 = new ZenModeRepositoryImpl$special$$inlined$map$1(1);
        zenModeRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = notificationBroadcasts;
        zenModeRepositoryImpl$special$$inlined$map$1.this$0 = str;
        VarHandle.storeStoreFence();
        ZenModeRepositoryImpl$special$$inlined$map$1 zenModeRepositoryImpl$special$$inlined$map$12 = new ZenModeRepositoryImpl$special$$inlined$map$1(2);
        zenModeRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = zenModeRepositoryImpl$special$$inlined$map$1;
        zenModeRepositoryImpl$special$$inlined$map$12.this$0 = function1;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(zenModeRepositoryImpl$special$$inlined$map$12, new AnonymousClass3(function1, null)), this.backgroundCoroutineContext), this.applicationScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    public final CoroutineScope getApplicationScope() {
        return this.applicationScope;
    }

    public final CoroutineContext getBackgroundCoroutineContext() {
        return this.backgroundCoroutineContext;
    }

    public final Handler getBackgroundHandler() {
        return this.backgroundHandler;
    }

    @Override // com.android.settingslib.notification.data.repository.ZenModeRepository
    public StateFlow getConsolidatedNotificationPolicy() {
        return (StateFlow) this.consolidatedNotificationPolicy$delegate.getValue();
    }

    @Override // com.android.settingslib.notification.data.repository.ZenModeRepository
    public StateFlow getGlobalZenMode() {
        return (StateFlow) this.globalZenMode$delegate.getValue();
    }

    @Override // com.android.settingslib.notification.data.repository.ZenModeRepository
    public MutableStateFlow getHasNextAlarm() {
        return this.hasNextAlarm;
    }

    @Override // com.android.settingslib.notification.data.repository.ZenModeRepository
    public List<ZenMode> getModes() {
        return this.backend.getModes();
    }

    @Override // com.android.settingslib.notification.data.repository.ZenModeRepository
    /* renamed from: getModes */
    public StateFlow mo5373getModes() {
        return this.modes;
    }
}
