package com.android.systemui.qs.panels.ui.compose;

import com.android.compose.animation.scene.ContentScope;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PaginatedGridLayout$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ ContentScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(((Boolean) this.f$0.invoke()).booleanValue() && this.f$1.getLayoutState().isIdle(null));
    }
}
