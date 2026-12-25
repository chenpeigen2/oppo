package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationLoggerViewModel;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.Utils;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationStatsLoggerBinder {
    public static final NotificationStatsLoggerBinder INSTANCE = new NotificationStatsLoggerBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinder$bindLogger$4, reason: invalid class name */
    final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), (List) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinder$bindLogger$5, reason: invalid class name */
    /* loaded from: classes2.dex */
    final /* synthetic */ class AnonymousClass5 extends AdaptedFunctionReference implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            return ((Utils.Companion) this.receiver).toTriple((Utils.Companion) Boxing.boxBoolean(zBooleanValue), (Pair) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinder$bindLogger$6, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ NotificationStatsLogger $logger;
        final /* synthetic */ SystemClock $systemClock;
        final /* synthetic */ NotificationStackScrollLayout $view;
        final /* synthetic */ NotificationLoggerViewModel $viewModel;
        /* synthetic */ Object L$0;
        Object L$1;
        boolean Z$0;
        boolean Z$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinder$bindLogger$6$3, reason: invalid class name */
        final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
            public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

            public AnonymousClass3() {
                super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new Pair((Callable) obj, (Map) obj2);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinder$bindLogger$6$4, reason: invalid class name */
        public final class AnonymousClass4 implements FlowCollector {
            public /* synthetic */ NotificationStatsLogger $logger;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Pair pair = (Pair) obj;
                Callable<Map<String, Integer>> callable = (Callable) pair.component1();
                Map<String, Integer> map = (Map) pair.component2();
                NotificationStatsLogger notificationStatsLogger = this.$logger;
                callable.getClass();
                notificationStatsLogger.onNotificationLocationsChanged(callable, map);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(NotificationStackScrollLayout notificationStackScrollLayout, NotificationStatsLogger notificationStatsLogger, NotificationLoggerViewModel notificationLoggerViewModel, SystemClock systemClock, Continuation continuation) {
            super(2, continuation);
            this.$logger = notificationStatsLogger;
            this.$view = notificationStackScrollLayout;
            this.$systemClock = systemClock;
            this.$viewModel = notificationLoggerViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            NotificationStatsLogger notificationStatsLogger = this.$logger;
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$view, notificationStatsLogger, this.$viewModel, this.$systemClock, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Triple triple = (Triple) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
                boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
                List<ActiveNotificationModel> list = (List) triple.component3();
                NotificationStatsLogger notificationStatsLogger = this.$logger;
                if (zBooleanValue) {
                    notificationStatsLogger.onLockscreenOrShadeInteractive(zBooleanValue2, list);
                    Flow flowSample = FlowKt.sample(FlowKt.throttle(FlowConflatedKt.conflatedCallbackFlow(new NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1(this.$view, null)), 500L, this.$systemClock), this.$viewModel.getActiveNotificationRanks(), AnonymousClass3.INSTANCE);
                    NotificationStatsLogger notificationStatsLogger2 = this.$logger;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                    anonymousClass4.$logger = notificationStatsLogger2;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(triple);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    this.Z$0 = zBooleanValue;
                    this.Z$1 = zBooleanValue2;
                    this.label = 1;
                    if (flowSample.collect(anonymousClass4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    notificationStatsLogger.onLockscreenOrShadeNotInteractive(list);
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

    public final Object bindLogger(NotificationStackScrollLayout notificationStackScrollLayout, NotificationStatsLogger notificationStatsLogger, NotificationLoggerViewModel notificationLoggerViewModel, SystemClock systemClock, Continuation continuation) {
        Object objCollectLatest = kotlinx.coroutines.flow.FlowKt.collectLatest(FlowKt.sample(notificationLoggerViewModel.isLockscreenOrShadeInteractive(), kotlinx.coroutines.flow.FlowKt.combine(notificationLoggerViewModel.isOnLockScreen(), notificationLoggerViewModel.getActiveNotifications(), AnonymousClass4.INSTANCE), new AnonymousClass5(3, Utils.Companion, Utils.Companion.class, "toTriple", "toTriple(Ljava/lang/Object;Lkotlin/Pair;)Lkotlin/Triple;", 4)), new AnonymousClass6(notificationStackScrollLayout, notificationStatsLogger, notificationLoggerViewModel, systemClock, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }
}
