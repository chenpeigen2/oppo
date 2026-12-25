package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsShadeOverlay$$ExternalSyntheticLambda12 implements Function3 {
    public /* synthetic */ NotificationsShadeOverlayContentViewModel f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel = this.f$0;
        ContentScope contentScope = this.f$1;
        float f = this.f$2;
        Modifier modifier = (Modifier) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(modifier) ? 4 : 2;
        }
        int i = 1;
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(668827839, iIntValue, -1, "com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay.Content.<anonymous>.<anonymous>.<anonymous> (NotificationsShadeOverlay.kt:204)");
            }
            if (notificationsShadeOverlayContentViewModel.getShowMedia()) {
                composer.startReplaceGroup(696951873);
                ElementKey mediaCarousel = Media.Elements.INSTANCE.getMediaCarousel();
                Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(modifier, f, 0.0f, 2, null);
                NotificationsShadeOverlay$$ExternalSyntheticLambda4 notificationsShadeOverlay$$ExternalSyntheticLambda4 = new NotificationsShadeOverlay$$ExternalSyntheticLambda4(i);
                notificationsShadeOverlay$$ExternalSyntheticLambda4.f$0 = notificationsShadeOverlayContentViewModel;
                VarHandle.storeStoreFence();
                contentScope.Element(mediaCarousel, modifierM466paddingVpY3zN4$default, ComposableLambdaKt.rememberComposableLambda(1519167724, true, notificationsShadeOverlay$$ExternalSyntheticLambda4, composer, 54), composer, 390);
            } else {
                composer.startReplaceGroup(687354211);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
