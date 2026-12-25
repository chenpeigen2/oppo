package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.shade.ui.composable.ShadeScene;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda26 implements Function3 {
    public /* synthetic */ QuickSettingsContainerViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$0;
        ContentScope contentScope = (ContentScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(contentScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1315088790, iIntValue, -1, "com.android.systemui.shade.ui.composable.SplitShade.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShadeScene.kt:666)");
            }
            ElementKey rootElementKey = ShadeScene.Companion.SplitShadeInternalScenes.INSTANCE.getEdit().getRootElementKey();
            Modifier modifier = Modifier.Companion;
            ShadeSceneKt$$ExternalSyntheticLambda33 shadeSceneKt$$ExternalSyntheticLambda33 = new ShadeSceneKt$$ExternalSyntheticLambda33();
            shadeSceneKt$$ExternalSyntheticLambda33.f$0 = contentScope;
            shadeSceneKt$$ExternalSyntheticLambda33.f$1 = quickSettingsContainerViewModel;
            VarHandle.storeStoreFence();
            contentScope.Element(rootElementKey, modifier, ComposableLambdaKt.rememberComposableLambda(-117392510, true, shadeSceneKt$$ExternalSyntheticLambda33, composer, 54), composer, ((iIntValue << 9) & 7168) | 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
