package com.android.wm.shell.pip.tv;

import android.graphics.Rect;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipKeepClearAlgorithm$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TvPipKeepClearAlgorithm f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ List f$2;

    public /* synthetic */ TvPipKeepClearAlgorithm$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return TvPipKeepClearAlgorithm.findMinMoveDown$lambda$18(this.f$0, this.f$1, this.f$2, ((Boolean) obj).booleanValue());
            default:
                return TvPipKeepClearAlgorithm.findMinMoveUp$lambda$16(this.f$0, this.f$1, this.f$2, ((Boolean) obj).booleanValue());
        }
    }
}
