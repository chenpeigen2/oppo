package com.android.systemui.util.settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SettingObserver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SettingObserver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SettingObserver settingObserver = this.f$0;
        settingObserver.mObservedValue = settingObserver.getValueFromProvider();
    }
}
