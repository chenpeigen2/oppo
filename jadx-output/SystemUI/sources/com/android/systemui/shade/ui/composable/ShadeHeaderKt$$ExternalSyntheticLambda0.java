package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.common.ui.compose.windowinsets.CutoutLocation;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CutoutLocation f$0;
    public /* synthetic */ ContentScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0 != CutoutLocation.CENTER || ShadeHeaderKt.shouldUseExpandedFormat(this.f$1.getLayoutState()));
    }
}
