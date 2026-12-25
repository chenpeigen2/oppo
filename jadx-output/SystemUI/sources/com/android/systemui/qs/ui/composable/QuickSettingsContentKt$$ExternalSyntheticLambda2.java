package com.android.systemui.qs.ui.composable;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsContentKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ QuickSettingsContainerViewModel f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$1;
        Function0 function0 = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i = 0;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1772068766, iIntValue, -1, "com.android.systemui.qs.ui.composable.QuickSettingsContent.<anonymous> (QuickSettingsContent.kt:107)");
            }
            if (contentScope.isAlwaysComposedContentVisible()) {
                composer.startReplaceGroup(2037469672);
                ElementKey mediaCarousel = Media.Elements.INSTANCE.getMediaCarousel();
                Modifier.Companion companion = Modifier.Companion;
                QuickSettingsContentKt$$ExternalSyntheticLambda4 quickSettingsContentKt$$ExternalSyntheticLambda4 = new QuickSettingsContentKt$$ExternalSyntheticLambda4(i);
                quickSettingsContentKt$$ExternalSyntheticLambda4.f$0 = quickSettingsContainerViewModel;
                quickSettingsContentKt$$ExternalSyntheticLambda4.f$1 = function0;
                VarHandle.storeStoreFence();
                contentScope.Element(mediaCarousel, companion, ComposableLambdaKt.rememberComposableLambda(-832893617, true, quickSettingsContentKt$$ExternalSyntheticLambda4, composer, 54), composer, 438);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2038089021);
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
