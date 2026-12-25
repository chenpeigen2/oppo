package com.android.settingslib.widget;

import android.view.View;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BannerMessagePreference$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ BannerMessagePreference f$0;
    public /* synthetic */ View.OnClickListener f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BannerMessagePreference bannerMessagePreference = this.f$0;
        View.OnClickListener onClickListener = this.f$2;
        view.setEnabled(false);
        BannerMessagePreference$$ExternalSyntheticLambda4 bannerMessagePreference$$ExternalSyntheticLambda4 = new BannerMessagePreference$$ExternalSyntheticLambda4();
        bannerMessagePreference$$ExternalSyntheticLambda4.f$0 = onClickListener;
        bannerMessagePreference$$ExternalSyntheticLambda4.f$1 = view;
        VarHandle.storeStoreFence();
        bannerMessagePreference.signalCollapse(true, bannerMessagePreference$$ExternalSyntheticLambda4);
    }
}
