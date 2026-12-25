package com.android.systemui.monet;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TonalPalette$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TonalPalette f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        TonalPalette tonalPalette = this.f$0;
        Integer num = (Integer) obj;
        switch (i) {
            case 0:
                return Integer.valueOf(tonalPalette.mMaterialTonalPalette.tone((int) ((1000.0f - num.floatValue()) / 10.0f)));
            default:
                return Integer.valueOf(tonalPalette.mMaterialTonalPalette.tone((int) ((1000.0f - num.floatValue()) / 10.0f)));
        }
    }
}
