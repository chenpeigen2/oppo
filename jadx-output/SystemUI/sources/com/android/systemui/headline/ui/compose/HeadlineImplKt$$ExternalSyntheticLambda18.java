package com.android.systemui.headline.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda18 implements Function2 {
    public /* synthetic */ HeadlineItemContent.TextBasedContent f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        HeadlineItemContent.TextBasedContent textBasedContent = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        boolean z3 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        HeadlineImplKt.TextBasedHeadlineItem(textBasedContent, z, z2, z3, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
