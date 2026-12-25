package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda24 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ ShadeSceneContentViewModel f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        ShadeSceneContentViewModel shadeSceneContentViewModel = this.f$1;
        boolean z = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(375492549, iIntValue, -1, "com.android.systemui.shade.ui.composable.SingleShade.<anonymous>.<anonymous>.<anonymous> (ShadeScene.kt:410)");
            }
            if (contentScope.isAlwaysComposedContentVisible()) {
                composer.startReplaceGroup(-2091181696);
                if (shadeSceneContentViewModel.isQsEnabled() && shadeSceneContentViewModel.getShowMedia()) {
                    composer.startReplaceGroup(-2091105622);
                    ElementKey mediaCarousel = Media.Elements.INSTANCE.getMediaCarousel();
                    Modifier.Companion companion = Modifier.Companion;
                    ShadeSceneKt$$ExternalSyntheticLambda27 shadeSceneKt$$ExternalSyntheticLambda27 = new ShadeSceneKt$$ExternalSyntheticLambda27();
                    shadeSceneKt$$ExternalSyntheticLambda27.f$0 = shadeSceneContentViewModel;
                    shadeSceneKt$$ExternalSyntheticLambda27.f$1 = z;
                    VarHandle.storeStoreFence();
                    contentScope.Element(mediaCarousel, companion, ComposableLambdaKt.rememberComposableLambda(-2081687561, true, shadeSceneKt$$ExternalSyntheticLambda27, composer, 54), composer, 438);
                } else {
                    composer.startReplaceGroup(-2109965123);
                }
                composer.endReplaceGroup();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2090125991);
                BoxKt.Box(Modifier.Companion, composer, 6);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
