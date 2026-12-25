package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda11 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ BundleHeaderViewModel f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        BundleHeaderViewModel bundleHeaderViewModel = this.f$1;
        boolean z = this.f$2;
        Modifier modifier = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        BundleHeaderKt.BundleHeaderContent(contentScope, bundleHeaderViewModel, z, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
