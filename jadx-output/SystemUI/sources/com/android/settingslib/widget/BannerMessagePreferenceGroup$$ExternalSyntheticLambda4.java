package com.android.settingslib.widget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BannerMessagePreferenceGroup$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BannerMessagePreferenceGroup f$0;
    public /* synthetic */ BannerMessagePreference f$1;

    public /* synthetic */ BannerMessagePreferenceGroup$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BannerMessagePreferenceGroup.m5403$r8$lambda$6c36C3itShIAgoOc38u6NZHTkw(this.f$0, this.f$1);
                break;
            default:
                super/*androidx.preference.PreferenceGroup*/.removePreference(this.f$1);
                break;
        }
    }
}
