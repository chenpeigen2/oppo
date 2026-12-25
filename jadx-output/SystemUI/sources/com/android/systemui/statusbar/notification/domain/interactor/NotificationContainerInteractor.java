package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationContainerInteractor extends ExclusiveActivatable {
    private final HeadsUpNotificationInteractor headsUpNotificationInteractor;
    private final ShadeInteractor shadeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.domain.interactor.NotificationContainerInteractor$onActivated$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ NotificationContainerInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.this$0.headsUpNotificationInteractor.unpinAll(true, "NotifContainerInteractor.shadeExpansion");
            return Unit.INSTANCE;
        }
    }

    public NotificationContainerInteractor(ShadeInteractor shadeInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor) {
        this.shadeInteractor = shadeInteractor;
        this.headsUpNotificationInteractor = headsUpNotificationInteractor;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Flow flowPairwise = FlowKt.pairwise(this.shadeInteractor.getShadeExpansion());
        NotificationContainerInteractor$onActivated$$inlined$filter$1 notificationContainerInteractor$onActivated$$inlined$filter$1 = new NotificationContainerInteractor$onActivated$$inlined$filter$1();
        notificationContainerInteractor$onActivated$$inlined$filter$1.$this_unsafeTransform$inlined = flowPairwise;
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = notificationContainerInteractor$onActivated$$inlined$filter$1.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
