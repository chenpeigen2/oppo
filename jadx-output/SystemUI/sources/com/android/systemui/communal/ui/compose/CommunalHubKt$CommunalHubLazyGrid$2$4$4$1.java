package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.ui.viewmodel.ResizeInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$CommunalHubLazyGrid$2$4$4$1 implements Function1 {
    public /* synthetic */ ContentListState $contentListState;
    public /* synthetic */ int $index;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$contentListState.resize(this.$index, (ResizeInfo) obj);
        return Unit.INSTANCE;
    }
}
