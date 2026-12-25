package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationStackInteractor {
    private final Lazy isShowingOnLockscreen$delegate;
    private final LockscreenNotificationsInteractor lockscreenNotificationsInteractor;

    public NotificationStackInteractor(KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, LockscreenNotificationsInteractor lockscreenNotificationsInteractor) {
        this.lockscreenNotificationsInteractor = lockscreenNotificationsInteractor;
        NotificationStackInteractor$$ExternalSyntheticLambda0 notificationStackInteractor$$ExternalSyntheticLambda0 = new NotificationStackInteractor$$ExternalSyntheticLambda0();
        notificationStackInteractor$$ExternalSyntheticLambda0.f$1 = keyguardInteractor;
        notificationStackInteractor$$ExternalSyntheticLambda0.f$2 = powerInteractor;
        VarHandle.storeStoreFence();
        this.isShowingOnLockscreen$delegate = LazyKt__LazyJVMKt.lazy(notificationStackInteractor$$ExternalSyntheticLambda0);
    }

    public final Flow isShowingOnLockscreen() {
        return (Flow) this.isShowingOnLockscreen$delegate.getValue();
    }
}
