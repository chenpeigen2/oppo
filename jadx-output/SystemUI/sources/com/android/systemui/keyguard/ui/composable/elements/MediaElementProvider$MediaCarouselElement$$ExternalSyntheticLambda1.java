package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.compose.MediaKt;
import com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ KeyguardMediaViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardMediaViewModel keyguardMediaViewModel = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2023939913, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider.MediaCarouselElement.LockscreenElement.<anonymous> (MediaElementProvider.kt:65)");
        }
        MediaViewModel.Factory mediaViewModelFactory = keyguardMediaViewModel.getMediaViewModelFactory();
        MediaPresentationStyle mediaPresentationStyle = MediaPresentationStyle.Default;
        MediaUiBehavior mediaUiBehavior = keyguardMediaViewModel.getMediaUiBehavior();
        boolean zChangedInstance = composer.changedInstance(keyguardMediaViewModel);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            MediaElementProvider$MediaCarouselElement$LockscreenElement$1$1$1 mediaElementProvider$MediaCarouselElement$LockscreenElement$1$1$1 = new MediaElementProvider$MediaCarouselElement$LockscreenElement$1$1$1(0, keyguardMediaViewModel, KeyguardMediaViewModel.class, "onSwipeToDismiss", "onSwipeToDismiss()V", 0);
            composer.updateRememberedValue(mediaElementProvider$MediaCarouselElement$LockscreenElement$1$1$1);
            objRememberedValue = mediaElementProvider$MediaCarouselElement$LockscreenElement$1$1$1;
        }
        MediaKt.Media(mediaViewModelFactory, mediaPresentationStyle, mediaUiBehavior, (Function0) ((KFunction) objRememberedValue), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), null, null, Media.Location.LOCKSCREEN, null, composer, 12607536, 352);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
