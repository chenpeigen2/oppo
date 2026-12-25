package com.android.systemui.statusbar.notification.stack;

import com.android.internal.util.LatencyTracker;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DisplaySwitchNotificationsHiderTracker {
    private final LatencyTracker latencyTracker;
    private final ShadeInteractor notificationsInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.DisplaySwitchNotificationsHiderTracker$trackNotificationHideTime$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DisplaySwitchNotificationsHiderTracker this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker = this.this$0;
                    if (zBooleanValue) {
                        displaySwitchNotificationsHiderTracker.latencyTracker.onActionStart(26);
                    } else {
                        displaySwitchNotificationsHiderTracker.latencyTracker.onActionEnd(26);
                    }
                    break;
                default:
                    boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                    DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker2 = this.this$0;
                    if (zBooleanValue2) {
                        displaySwitchNotificationsHiderTracker2.latencyTracker.onActionStart(27);
                    } else {
                        displaySwitchNotificationsHiderTracker2.latencyTracker.onActionEnd(27);
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.DisplaySwitchNotificationsHiderTracker$trackNotificationHideTimeWhenVisible$2, reason: invalid class name and case insensitive filesystem */
    final class C16442 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C16442 c16442 = new C16442(3, (Continuation) obj3);
            c16442.Z$0 = zBooleanValue;
            c16442.Z$1 = zBooleanValue2;
            return c16442.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public DisplaySwitchNotificationsHiderTracker(ShadeInteractor shadeInteractor, LatencyTracker latencyTracker) {
        this.notificationsInteractor = shadeInteractor;
        this.latencyTracker = latencyTracker;
    }

    public final Object trackNotificationHideTime(Flow flow, Continuation continuation) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object trackNotificationHideTimeWhenVisible(Flow flow, Continuation continuation) {
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(flow, this.notificationsInteractor.isAnyExpanded(), new C16442(3, null)));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowDistinctUntilChanged.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
