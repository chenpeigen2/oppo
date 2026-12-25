package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ BouncerOverlayLayout f$1;
    public /* synthetic */ BouncerOverlayContentViewModel f$2;
    public /* synthetic */ SystemUIDialog.Factory f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        BouncerOverlayLayout bouncerOverlayLayout = this.f$1;
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.f$2;
        SystemUIDialog.Factory factory = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).intValue();
        BouncerContentKt.BouncerContentLayout(contentScope, bouncerOverlayLayout, bouncerOverlayContentViewModel, factory, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
