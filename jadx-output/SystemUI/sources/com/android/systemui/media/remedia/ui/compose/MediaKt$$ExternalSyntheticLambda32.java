package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutModifierKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda32 implements Function3 {
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$0;
    public /* synthetic */ AnimatedColorScheme f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$0;
        AnimatedColorScheme animatedColorScheme = this.f$1;
        int i = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-859696885, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:711)");
        }
        MediaDeviceChipViewModel mediaDeviceChipViewModel = (MediaDeviceChipViewModel) MediaKt.rememberLastNonNull(mediaViewModel$cards$2$1$1.getDeviceSuggestionChip(), composer, 0);
        if (mediaDeviceChipViewModel == null) {
            composer.startReplaceGroup(-339809400);
        } else {
            composer.startReplaceGroup(-339809399);
            MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = (MediaKt$rememberAnimatedColorScheme$1$1) animatedColorScheme;
            DeviceChipStyle deviceChipStyle = new DeviceChipStyle(Color.Companion.m3027getTransparent0d7_KjU(), mediaKt$rememberAnimatedColorScheme$1$1.mo6103getPrimary0d7_KjU(), Color.m2994boximpl(mediaKt$rememberAnimatedColorScheme$1$1.mo6103getPrimary0d7_KjU()));
            Modifier.Companion companion = Modifier.Companion;
            MediaKt$$ExternalSyntheticLambda41 mediaKt$$ExternalSyntheticLambda41 = new MediaKt$$ExternalSyntheticLambda41();
            mediaKt$$ExternalSyntheticLambda41.f$0 = i;
            mediaKt$$ExternalSyntheticLambda41.f$1 = 0.5f;
            VarHandle.storeStoreFence();
            MediaKt.DeviceChip(mediaDeviceChipViewModel, deviceChipStyle, SysuiTestTagKt.sysuiResTag(LayoutModifierKt.layout(companion, mediaKt$$ExternalSyntheticLambda41), "device_suggestion_button"), composer, 0);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
