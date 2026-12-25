package com.android.settingslib.widget;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BannerMessagePreferenceGroup$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BannerMessagePreferenceGroup f$0;

    public /* synthetic */ BannerMessagePreferenceGroup$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        BannerMessagePreferenceGroup bannerMessagePreferenceGroup = this.f$0;
        View view = (View) obj;
        switch (i) {
            case 0:
                bannerMessagePreferenceGroup.toggleExpansion(view);
                break;
            default:
                bannerMessagePreferenceGroup.toggleDismissedExpansion(view);
                break;
        }
        return Unit.INSTANCE;
    }
}
