package com.android.systemui.keyboard.stickykeys.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyboard.stickykeys.ui.viewmodel.StickyKeysIndicatorViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StickyKeysIndicatorKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ StickyKeysIndicatorViewModel f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel = this.f$0;
        int i = this.f$1;
        ((Integer) obj2).intValue();
        StickyKeysIndicatorKt.StickyKeysIndicator(stickyKeysIndicatorViewModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
