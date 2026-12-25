package com.android.settingslib.widget;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BannerMessagePreferenceGroup$$ExternalSyntheticLambda9 implements Runnable {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ BannerMessagePreference f$2;
    public /* synthetic */ BannerMessagePreferenceGroup f$3;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f$0;
        int i2 = this.f$1;
        BannerMessagePreference bannerMessagePreference = this.f$2;
        BannerMessagePreferenceGroup bannerMessagePreferenceGroup = this.f$3;
        if (i != i2) {
            bannerMessagePreference.signalCollapse(false, null);
            return;
        }
        BannerMessagePreferenceGroup$$ExternalSyntheticLambda10 bannerMessagePreferenceGroup$$ExternalSyntheticLambda10 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda10();
        bannerMessagePreferenceGroup$$ExternalSyntheticLambda10.f$0 = bannerMessagePreferenceGroup;
        VarHandle.storeStoreFence();
        bannerMessagePreference.signalCollapse(false, bannerMessagePreferenceGroup$$ExternalSyntheticLambda10);
    }
}
