package com.android.settingslib.widget;

import com.android.settingslib.widget.BannerMessagePreference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BannerMessagePreference$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BannerMessagePreference f$0;

    public /* synthetic */ BannerMessagePreference$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BannerMessagePreference bannerMessagePreference = this.f$0;
        switch (i) {
            case 0:
                bannerMessagePreference.mState = BannerMessagePreference.AnimationState.IDLE_VISIBLE;
                break;
            default:
                bannerMessagePreference.mState = BannerMessagePreference.AnimationState.IDLE_HIDDEN;
                bannerMessagePreference.setVisible(false);
                break;
        }
        return Unit.INSTANCE;
    }
}
