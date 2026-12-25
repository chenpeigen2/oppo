package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusQSResizeableTileViewTwoXOne$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) obj;
        int i2 = OplusQSResizeableTileViewTwoXOne.$r8$clinit;
        int i3 = layoutParams.height;
        layoutParams.height = i;
        return Boolean.valueOf(i3 != i);
    }
}
