package com.android.systemui.screencapture.ui;

import android.view.Surface;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureOverlayUiDialogViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayUi$$ExternalSyntheticLambda1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HydratedActivatable f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ScreenCaptureOverlayUi$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ScreenCaptureOverlayUiDialogViewModel screenCaptureOverlayUiDialogViewModel = (ScreenCaptureOverlayUiDialogViewModel) this.f$0;
                ScreenCaptureOverlayUi screenCaptureOverlayUi = (ScreenCaptureOverlayUi) this.f$1;
                SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-345745580, iIntValue, -1, "com.android.systemui.screencapture.ui.ScreenCaptureOverlayUi.dialog.<anonymous> (ScreenCaptureOverlayUi.kt:113)");
                }
                boolean zChangedInstance = composer.changedInstance(screenCaptureOverlayUiDialogViewModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new ScreenCaptureOverlayUi$dialog$2$1$1(screenCaptureOverlayUiDialogViewModel, null);
                    composer.updateRememberedValue(objRememberedValue);
                }
                EffectsKt.LaunchedEffect(screenCaptureOverlayUiDialogViewModel, (Function2) objRememberedValue, composer, 0);
                Window window = systemUIDialog.getWindow();
                window.getClass();
                screenCaptureOverlayUi.DialogContent(window, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                ((ScreenCaptureCameraViewModel) this.f$0).onSurfaceReady((Surface) this.f$1, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
