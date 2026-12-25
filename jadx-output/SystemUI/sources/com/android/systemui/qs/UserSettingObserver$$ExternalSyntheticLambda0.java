package com.android.systemui.qs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class UserSettingObserver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ UserSettingObserver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        UserSettingObserver userSettingObserver = this.f$0;
        userSettingObserver.mObservedValue = userSettingObserver.getValueFromProvider();
    }
}
