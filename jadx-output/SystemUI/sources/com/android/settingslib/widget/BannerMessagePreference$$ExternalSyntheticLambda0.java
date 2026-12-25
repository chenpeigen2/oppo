package com.android.settingslib.widget;

import com.android.settingslib.widget.BannerMessagePreference;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BannerMessagePreference$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BannerMessagePreference f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Runnable f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BannerMessagePreference bannerMessagePreference = this.f$0;
        boolean z = this.f$1;
        Runnable runnable = this.f$2;
        bannerMessagePreference.mState = BannerMessagePreference.AnimationState.IDLE_HIDDEN;
        if (z) {
            bannerMessagePreference.setVisible(false);
        }
        if (runnable == null) {
            return null;
        }
        runnable.run();
        return null;
    }
}
