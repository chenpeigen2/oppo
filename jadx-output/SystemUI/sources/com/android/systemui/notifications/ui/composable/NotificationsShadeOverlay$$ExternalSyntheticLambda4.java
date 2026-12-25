package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.geometry.Rect;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.compose.MediaKt;
import com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsShadeOverlay$$ExternalSyntheticLambda4 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationsShadeOverlayContentViewModel f$0;

    public /* synthetic */ NotificationsShadeOverlay$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ((Float) obj2).getClass();
                ((Float) obj3).getClass();
                this.f$0.onShadeOverlayBoundsChanged((Rect) obj);
                break;
            default:
                NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel = this.f$0;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1519167724, iIntValue, -1, "com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NotificationsShadeOverlay.kt:209)");
                    }
                    MediaViewModel.Factory mediaViewModelFactory = notificationsShadeOverlayContentViewModel.getMediaViewModelFactory();
                    MediaPresentationStyle mediaPresentationStyle = MediaPresentationStyle.Default;
                    MediaUiBehavior mediaUiBehavior = notificationsShadeOverlayContentViewModel.getMediaUiBehavior();
                    boolean zChangedInstance = composer.changedInstance(notificationsShadeOverlayContentViewModel);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        NotificationsShadeOverlay$Content$6$3$4$1$1$1 notificationsShadeOverlay$Content$6$3$4$1$1$1 = new NotificationsShadeOverlay$Content$6$3$4$1$1$1(0, notificationsShadeOverlayContentViewModel, NotificationsShadeOverlayContentViewModel.class, "onMediaSwipeToDismiss", "onMediaSwipeToDismiss()V", 0);
                        composer.updateRememberedValue(notificationsShadeOverlay$Content$6$3$4$1$1$1);
                        objRememberedValue = notificationsShadeOverlay$Content$6$3$4$1$1$1;
                    }
                    MediaKt.Media(mediaViewModelFactory, mediaPresentationStyle, mediaUiBehavior, (Function0) ((KFunction) objRememberedValue), null, null, null, Media.Location.SHADE, null, composer, 12582960, 368);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
