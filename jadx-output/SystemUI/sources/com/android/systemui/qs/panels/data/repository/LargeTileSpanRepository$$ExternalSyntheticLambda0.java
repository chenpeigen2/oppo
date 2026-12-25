package com.android.systemui.qs.panels.data.repository;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LargeTileSpanRepository$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LargeTileSpanRepository f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        LargeTileSpanRepository largeTileSpanRepository = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(largeTileSpanRepository.getCurrentUseExtraLargeTiles());
            default:
                return Integer.valueOf(largeTileSpanRepository.getCurrentTileMaxWidth());
        }
    }
}
