package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.ui.composable.QuickSettingsScene;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsSceneKt$$ExternalSyntheticLambda7 implements Function3 {
    public /* synthetic */ QuickSettingsSceneContentViewModel f$0;
    public /* synthetic */ ShadeHeaderViewModel f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel = this.f$0;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$1;
        ContentScope contentScope = (ContentScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(contentScope) ? 4 : 2;
        }
        int i = 1;
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(362415664, iIntValue, -1, "com.android.systemui.qs.ui.composable.QuickSettingsScene.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickSettingsScene.kt:283)");
            }
            ElementKey rootElementKey = QuickSettingsScene.Companion.InternalScenes.INSTANCE.getEdit().getRootElementKey();
            Modifier modifier = Modifier.Companion;
            QuickSettingsSceneKt$$ExternalSyntheticLambda6 quickSettingsSceneKt$$ExternalSyntheticLambda6 = new QuickSettingsSceneKt$$ExternalSyntheticLambda6(i);
            quickSettingsSceneKt$$ExternalSyntheticLambda6.f$2 = contentScope;
            quickSettingsSceneKt$$ExternalSyntheticLambda6.f$0 = quickSettingsSceneContentViewModel;
            quickSettingsSceneKt$$ExternalSyntheticLambda6.f$1 = shadeHeaderViewModel;
            VarHandle.storeStoreFence();
            contentScope.Element(rootElementKey, modifier, ComposableLambdaKt.rememberComposableLambda(-983577272, true, quickSettingsSceneKt$$ExternalSyntheticLambda6, composer, 54), composer, ((iIntValue << 9) & 7168) | 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
