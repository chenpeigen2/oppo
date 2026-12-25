package com.android.systemui.statusbar.notification.data;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.shared.settings.data.repository.SystemSettingsRepository;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionLogger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationSettingsRepositoryModule {
    public static final NotificationSettingsRepositoryModule INSTANCE = new NotificationSettingsRepositoryModule();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.data.NotificationSettingsRepositoryModule$provideCoreStartable$1, reason: invalid class name */
    public final class AnonymousClass1 implements CoreStartable {
        public /* synthetic */ CoroutineScope $applicationScope;
        public /* synthetic */ VisualInterruptionDecisionLogger $logger;
        public /* synthetic */ NotificationSettingsRepository $repository;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.data.NotificationSettingsRepositoryModule$provideCoreStartable$1$1, reason: invalid class name and collision with other inner class name */
        final class C04591 extends SuspendLambda implements Function2 {
            final /* synthetic */ VisualInterruptionDecisionLogger $logger;
            final /* synthetic */ NotificationSettingsRepository $repository;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.data.NotificationSettingsRepositoryModule$provideCoreStartable$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C04601 implements FlowCollector {
                public /* synthetic */ VisualInterruptionDecisionLogger $logger;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.$logger.logCooldownSetting(((Boolean) obj).booleanValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04591(NotificationSettingsRepository notificationSettingsRepository, VisualInterruptionDecisionLogger visualInterruptionDecisionLogger, Continuation continuation) {
                super(2, continuation);
                this.$repository = notificationSettingsRepository;
                this.$logger = visualInterruptionDecisionLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04591(this.$repository, this.$logger, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04591) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsCooldownEnabled = this.$repository.isCooldownEnabled();
                    VisualInterruptionDecisionLogger visualInterruptionDecisionLogger = this.$logger;
                    C04601 c04601 = new C04601();
                    c04601.$logger = visualInterruptionDecisionLogger;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (stateFlowIsCooldownEnabled.collect(c04601, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        @Override // com.android.systemui.CoreStartable
        public final void start() {
            CoroutineTracingKt.launchTraced$default(this.$applicationScope, null, null, null, new C04591(this.$repository, this.$logger, null), 7);
        }
    }

    public final CoreStartable provideCoreStartable(CoroutineScope coroutineScope, NotificationSettingsRepository notificationSettingsRepository, VisualInterruptionDecisionLogger visualInterruptionDecisionLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$applicationScope = coroutineScope;
        anonymousClass1.$repository = notificationSettingsRepository;
        anonymousClass1.$logger = visualInterruptionDecisionLogger;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final NotificationSettingsRepository provideNotificationSettingsRepository(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SecureSettingsRepository secureSettingsRepository, SystemSettingsRepository systemSettingsRepository) {
        return new NotificationSettingsRepository(coroutineScope, coroutineDispatcher, secureSettingsRepository, systemSettingsRepository);
    }
}
