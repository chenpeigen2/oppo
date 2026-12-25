package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ FooterActionsViewModel f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        FooterActionsViewModel footerActionsViewModel = this.f$1;
        boolean z = this.f$2;
        int i = this.f$3;
        Modifier modifier = this.f$4;
        int i2 = this.f$5;
        int i3 = this.f$6;
        ((Integer) obj2).intValue();
        FooterActionsKt.FooterActionsWithAnimatedVisibility(contentScope, footerActionsViewModel, z, i, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
