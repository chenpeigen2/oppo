package com.android.settingslib.widget;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BannerMessagePreferenceGroup$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BannerMessagePreferenceGroup f$0;

    public /* synthetic */ BannerMessagePreferenceGroup$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        BannerMessagePreferenceGroup bannerMessagePreferenceGroup = this.f$0;
        switch (i) {
            case 0:
                bannerMessagePreferenceGroup.toggleExpansion(view);
                break;
            default:
                bannerMessagePreferenceGroup.toggleDismissedExpansion(view);
                break;
        }
    }
}
