package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.carousel.CarouselState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda65 implements Function3 {
    public /* synthetic */ CarouselState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ MediaUiBehavior f$2;
    public /* synthetic */ MediaViewModel f$3;
    public /* synthetic */ MediaPresentationStyle f$4;
    public /* synthetic */ RoundedCornerShape f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Function0 f$7;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CarouselState carouselState = this.f$0;
        boolean z = this.f$1;
        MediaUiBehavior mediaUiBehavior = this.f$2;
        MediaViewModel mediaViewModel = this.f$3;
        MediaPresentationStyle mediaPresentationStyle = this.f$4;
        RoundedCornerShape roundedCornerShape = this.f$5;
        Function0 function0 = this.f$6;
        Function0 function02 = this.f$7;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1602492540, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.CardCarouselContent.<anonymous>.<anonymous> (Media.kt:390)");
            }
            MediaKt.CardCarouselContent$lambda$31$PagerContent(carouselState, z, mediaUiBehavior, mediaViewModel, mediaPresentationStyle, roundedCornerShape, function0, function02, composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
