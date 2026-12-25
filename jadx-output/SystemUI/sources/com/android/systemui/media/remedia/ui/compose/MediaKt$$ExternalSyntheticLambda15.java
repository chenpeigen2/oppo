package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda15 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$1;
    public /* synthetic */ AnimatedColorScheme f$2;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = this.f$0;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$1;
                AnimatedColorScheme animatedColorScheme = this.f$2;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-341361741, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous>.<anonymous> (Media.kt:789)");
                }
                MediaPlayPauseActionViewModel playPauseAction = mediaViewModel$cards$2$1$1.getPlayPauseAction();
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = (MediaKt$rememberAnimatedColorScheme$1$1) animatedColorScheme;
                long jMo6103getPrimary0d7_KjU = mediaKt$rememberAnimatedColorScheme$1$1.mo6103getPrimary0d7_KjU();
                long jMo6102getOnPrimary0d7_KjU = mediaKt$rememberAnimatedColorScheme$1$1.mo6102getOnPrimary0d7_KjU();
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new MediaKt$$ExternalSyntheticLambda26(1);
                    composer.updateRememberedValue(objRememberedValue);
                }
                MediaKt.m6113PlayPauseActionY0xEhic(contentScope, playPauseAction, jMo6103getPrimary0d7_KjU, jMo6102getOnPrimary0d7_KjU, (Function1) objRememberedValue, null, composer, 24576);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                ContentScope contentScope2 = this.f$0;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$12 = this.f$1;
                AnimatedColorScheme animatedColorScheme2 = this.f$2;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-778248310, iIntValue2, -1, "com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous>.<anonymous> (Media.kt:874)");
                }
                MediaPlayPauseActionViewModel playPauseAction2 = mediaViewModel$cards$2$1$12.getPlayPauseAction();
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$12 = (MediaKt$rememberAnimatedColorScheme$1$1) animatedColorScheme2;
                long jMo6103getPrimary0d7_KjU2 = mediaKt$rememberAnimatedColorScheme$1$12.mo6103getPrimary0d7_KjU();
                long jMo6102getOnPrimary0d7_KjU2 = mediaKt$rememberAnimatedColorScheme$1$12.mo6102getOnPrimary0d7_KjU();
                Object objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new MediaKt$$ExternalSyntheticLambda26(2);
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                MediaKt.m6113PlayPauseActionY0xEhic(contentScope2, playPauseAction2, jMo6103getPrimary0d7_KjU2, jMo6102getOnPrimary0d7_KjU2, (Function1) objRememberedValue2, null, composer2, 24576);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
