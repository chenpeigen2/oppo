package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda9 implements Function3 {
    public /* synthetic */ MediaSecondaryActionViewModel f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaSecondaryActionViewModel mediaSecondaryActionViewModel = this.f$0;
        long j = this.f$1;
        String str = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1320033612, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.SecondaryAction.<anonymous> (Media.kt:1679)");
            }
            MediaKt.m6115SecondaryActionContentsW7UJKQ(mediaSecondaryActionViewModel, j, str, null, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
