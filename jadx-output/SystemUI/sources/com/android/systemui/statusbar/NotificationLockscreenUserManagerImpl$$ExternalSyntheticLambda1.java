package com.android.systemui.statusbar;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda1 implements Supplier {
    public /* synthetic */ NotificationLockscreenUserManagerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.f$0;
        return Boolean.valueOf(notificationLockscreenUserManagerImpl.mLockPatternUtils.isSeparateProfileChallengeEnabled(this.f$1));
    }
}
