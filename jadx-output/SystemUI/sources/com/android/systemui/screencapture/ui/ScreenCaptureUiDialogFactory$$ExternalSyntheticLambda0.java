package com.android.systemui.screencapture.ui;

import android.view.Display;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiDialogViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureUiDialogFactory$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ ScreenCaptureUiDialogViewModel f$0;
    public /* synthetic */ ScreenCaptureUiDialogFactory f$1;
    public /* synthetic */ ScreenCaptureType f$2;
    public /* synthetic */ Display f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenCaptureUiDialogViewModel screenCaptureUiDialogViewModel = this.f$0;
        ScreenCaptureUiDialogFactory screenCaptureUiDialogFactory = this.f$1;
        ScreenCaptureType screenCaptureType = this.f$2;
        Display display = this.f$3;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-564706944, iIntValue, -1, "com.android.systemui.screencapture.ui.ScreenCaptureUiDialogFactory.create.<anonymous> (ScreenCaptureUiDialogFactory.kt:90)");
        }
        boolean zChangedInstance = composer.changedInstance(screenCaptureUiDialogViewModel);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new ScreenCaptureUiDialogFactory$create$2$1$1(screenCaptureUiDialogViewModel, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        EffectsKt.LaunchedEffect(screenCaptureUiDialogViewModel, (Function2) objRememberedValue, composer, 0);
        screenCaptureUiDialogFactory.DialogContent(systemUIDialog, screenCaptureUiDialogViewModel, screenCaptureType, display, composer, iIntValue & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
