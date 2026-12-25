package com.android.systemui.media.controls.ui.animation;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ColorSchemeTransition$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSchemeTransition f$0;

    public /* synthetic */ ColorSchemeTransition$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ColorSchemeTransition colorSchemeTransition = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                return ColorSchemeTransition.$r8$lambda$a4XGP5CZQIDyhaJySm27OesU6pE(colorSchemeTransition, iIntValue);
            case 1:
                return ColorSchemeTransition.$r8$lambda$IVa1loVPsCfUrdyYenRHKqsGF6Y(colorSchemeTransition, iIntValue);
            case 2:
                return ColorSchemeTransition.m6091$r8$lambda$hjZr_bQcQkmRRpGzjKR1YzyLO8(colorSchemeTransition, iIntValue);
            default:
                return ColorSchemeTransition.m6090$r8$lambda$TBHIQcNfksO8hU1GyfEN9mh0kE(colorSchemeTransition, iIntValue);
        }
    }
}
