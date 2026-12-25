package com.oplus.systemui.notification.lockscreen.stack;

import com.oplusos.systemui.common.sample.DisplacementThresholdSampler;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenNotificationDragHelperExImpl f$0;

    public /* synthetic */ LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LockscreenNotificationDragHelperExImpl lockscreenNotificationDragHelperExImpl = this.f$0;
        switch (i) {
            case 0:
                LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda2 lockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda2 = new LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda2();
                LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda0 lockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda0 = new LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda0(2);
                lockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda0.f$0 = lockscreenNotificationDragHelperExImpl;
                VarHandle.storeStoreFence();
                LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda4 lockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda4 = new LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda4();
                lockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda4.f$0 = lockscreenNotificationDragHelperExImpl;
                VarHandle.storeStoreFence();
                return new DisplacementThresholdSampler(lockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda2, lockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda0, lockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda4);
            case 1:
                return LockscreenNotificationDragHelperExImpl.$r8$lambda$m7leiEHLXXN1XE9DCHopm0LInEw(lockscreenNotificationDragHelperExImpl);
            default:
                return Boolean.valueOf(LockscreenNotificationDragHelperExImpl.m10325$r8$lambda$DS52g9EPPZ4OzFbapoilcBcKQ(lockscreenNotificationDragHelperExImpl));
        }
    }
}
