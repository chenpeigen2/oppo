package com.android.systemui.headline.ui.compose;

import com.android.systemui.headline.ui.viewmodel.HeadlineItem;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class HeadlineImplKt$Headline$1$2$1$1$1$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((HeadlineViewModel) this.receiver).onItemClicked((HeadlineItem) obj);
        return Unit.INSTANCE;
    }
}
