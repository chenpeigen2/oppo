package com.android.systemui.headline.ui.compose;

import com.android.systemui.headline.ui.viewmodel.HeadlineItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineImplKt$DotIndicator$2$1 implements Function0 {
    public /* synthetic */ HeadlineItem $item;
    public /* synthetic */ Function1 $onClick;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.$onClick.invoke(this.$item);
        return Unit.INSTANCE;
    }
}
