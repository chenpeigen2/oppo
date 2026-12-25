package com.android.systemui.media.remedia.ui.compose;

import android.util.Log;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.carousel.CarouselItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda71 implements Function4 {
    public /* synthetic */ MediaUiBehavior f$0;
    public /* synthetic */ MediaViewModel f$1;
    public /* synthetic */ MediaPresentationStyle f$2;
    public /* synthetic */ RoundedCornerShape f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MediaUiBehavior mediaUiBehavior = this.f$0;
        MediaViewModel mediaViewModel = this.f$1;
        MediaPresentationStyle mediaPresentationStyle = this.f$2;
        RoundedCornerShape roundedCornerShape = this.f$3;
        Function0 function0 = this.f$4;
        Function0 function02 = this.f$5;
        CarouselItemScope carouselItemScope = (CarouselItemScope) obj;
        int iIntValue = ((Integer) obj2).intValue();
        Composer composer = (Composer) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-239129073, iIntValue2, -1, "com.android.systemui.media.remedia.ui.compose.CardCarouselContent.<anonymous>.PagerContent.<anonymous>.<anonymous> (Media.kt:343)");
        }
        if (mediaUiBehavior.isCarouselScrollingEnabled || iIntValue == 0) {
            composer.startReplaceGroup(1456670567);
            if (Media.INSTANCE.getDEBUG()) {
                Log.d("Media", "composing media card " + ((MediaViewModel$cards$2$1$1) mediaViewModel.getCards().get(iIntValue)).getKey());
            }
            MediaKt.Card(mediaViewModel, iIntValue, (iIntValue == mediaViewModel.getCurrentIndex() || !mediaUiBehavior.isCarouselScrollingEnabled) ? mediaPresentationStyle : MediaPresentationStyle.Thumbnail, mediaPresentationStyle, SysuiTestTagKt.sysuiResTag(SizeKt.fillMaxWidth$default(carouselItemScope.maskClip(Modifier.Companion, roundedCornerShape, composer, ((iIntValue2 << 6) & 896) | 54), 0.0f, 1, null), "qs_media_controls"), function0, function02, composer, iIntValue2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        } else {
            composer.startReplaceGroup(1441450931);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
