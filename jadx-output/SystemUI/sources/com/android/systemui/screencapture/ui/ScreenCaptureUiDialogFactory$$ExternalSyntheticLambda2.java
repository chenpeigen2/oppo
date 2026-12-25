package com.android.systemui.screencapture.ui;

import android.view.Display;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiDialogViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureUiDialogFactory$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureUiDialogFactory f$0;
    public /* synthetic */ SystemUIDialog f$1;
    public /* synthetic */ ScreenCaptureUiDialogViewModel f$2;
    public /* synthetic */ ScreenCaptureType f$3;
    public /* synthetic */ Display f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ ScreenCaptureUiDialogFactory$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ScreenCaptureUiDialogFactory screenCaptureUiDialogFactory = this.f$0;
                SystemUIDialog systemUIDialog = this.f$1;
                ScreenCaptureUiDialogViewModel screenCaptureUiDialogViewModel = this.f$2;
                ScreenCaptureType screenCaptureType = this.f$3;
                Display display = this.f$4;
                int i = this.f$5;
                ((Integer) obj2).getClass();
                screenCaptureUiDialogFactory.DialogContent(systemUIDialog, screenCaptureUiDialogViewModel, screenCaptureType, display, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ScreenCaptureUiDialogFactory screenCaptureUiDialogFactory2 = this.f$0;
                SystemUIDialog systemUIDialog2 = this.f$1;
                ScreenCaptureUiDialogViewModel screenCaptureUiDialogViewModel2 = this.f$2;
                ScreenCaptureType screenCaptureType2 = this.f$3;
                Display display2 = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).getClass();
                screenCaptureUiDialogFactory2.DialogContent(systemUIDialog2, screenCaptureUiDialogViewModel2, screenCaptureType2, display2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
