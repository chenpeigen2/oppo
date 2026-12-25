package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsSceneKt$$ExternalSyntheticLambda8 implements Function3 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ QuickSettingsSceneContentViewModel f$1;
    public /* synthetic */ ShadeHeaderViewModel f$2;
    public /* synthetic */ ContentScope f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ContentScope contentScope = this.f$0;
        QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel = this.f$1;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$2;
        ContentScope contentScope2 = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-261238767, iIntValue, -1, "com.android.systemui.qs.ui.composable.QuickSettingsScene.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickSettingsScene.kt:273)");
            }
            QuickSettingsSceneKt.QuickSettingsContent(contentScope, Modifier.Companion, quickSettingsSceneContentViewModel, shadeHeaderViewModel, contentScope2.getVerticalOverscrollEffect(), composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
