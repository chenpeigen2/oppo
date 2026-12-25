package com.android.systemui.dream.ui.composable;

import com.android.systemui.dreams.ui.model.DreamItemUiModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamSwitcherDialogKt$DreamCarousel$1$1$1$2$1$1 implements Function0 {
    public /* synthetic */ DreamItemUiModel $dreamInfo;
    public /* synthetic */ Function1 $onDreamSelected;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.$onDreamSelected.invoke(this.$dreamInfo);
        return Unit.INSTANCE;
    }
}
