package com.android.systemui.headline.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.headline.ui.viewmodel.HeadlineItem;
import com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ HeadlineItemImpl f$1;
    public /* synthetic */ HeadlineItem f$2;
    public /* synthetic */ HeadlineItem f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        HeadlineItemImpl headlineItemImpl = this.f$1;
        HeadlineItem headlineItem = this.f$2;
        HeadlineItem headlineItem2 = this.f$3;
        Function1 function1 = this.f$4;
        Function1 function12 = this.f$5;
        Modifier modifier = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        HeadlineImplKt.HeadlineItemScene(contentScope, headlineItemImpl, headlineItem, headlineItem2, function1, function12, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
