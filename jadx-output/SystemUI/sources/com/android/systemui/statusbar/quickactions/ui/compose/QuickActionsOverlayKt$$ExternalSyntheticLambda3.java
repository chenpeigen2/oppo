package com.android.systemui.statusbar.quickactions.ui.compose;

import android.graphics.RectF;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class QuickActionsOverlayKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ StatusBarPopupViewModel f$1;
    public /* synthetic */ RectF f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        StatusBarPopupViewModel statusBarPopupViewModel = this.f$1;
        RectF rectF = this.f$2;
        Function1 function1 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        QuickActionsOverlayKt.QuickActionsPanel(contentScope, statusBarPopupViewModel, rectF, function1, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
