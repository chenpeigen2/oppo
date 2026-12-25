package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.compose.MediaKt;
import com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda27 implements Function3 {
    public /* synthetic */ ShadeSceneContentViewModel f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShadeSceneContentViewModel shadeSceneContentViewModel = this.f$0;
        boolean z = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2081687561, iIntValue, -1, "com.android.systemui.shade.ui.composable.SingleShade.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShadeScene.kt:413)");
            }
            MediaViewModel.Factory mediaViewModelFactory = shadeSceneContentViewModel.getMediaViewModelFactory();
            MediaPresentationStyle mediaPresentationStyle = z ? MediaPresentationStyle.Compressed : MediaPresentationStyle.Default;
            MediaUiBehavior qqsMediaUiBehavior = ShadeSceneContentViewModel.Companion.getQqsMediaUiBehavior();
            boolean zChangedInstance = composer.changedInstance(shadeSceneContentViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                ShadeSceneKt$SingleShade$4$3$3$1$1$1 shadeSceneKt$SingleShade$4$3$3$1$1$1 = new ShadeSceneKt$SingleShade$4$3$3$1$1$1(0, shadeSceneContentViewModel, ShadeSceneContentViewModel.class, "onMediaSwipeToDismiss", "onMediaSwipeToDismiss()V", 0);
                composer.updateRememberedValue(shadeSceneKt$SingleShade$4$3$3$1$1$1);
                objRememberedValue = shadeSceneKt$SingleShade$4$3$3$1$1$1;
            }
            MediaKt.Media(mediaViewModelFactory, mediaPresentationStyle, qqsMediaUiBehavior, (Function0) ((KFunction) objRememberedValue), null, null, null, Media.Location.SHADE, null, composer, 12583296, 368);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
