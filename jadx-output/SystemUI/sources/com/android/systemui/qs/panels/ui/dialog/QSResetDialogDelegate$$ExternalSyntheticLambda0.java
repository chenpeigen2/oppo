package com.android.systemui.qs.panels.ui.dialog;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSResetDialogDelegate$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ QSResetDialogDelegate f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QSResetDialogDelegate qSResetDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1301116092, iIntValue, -1, "com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate.createDialog.<anonymous> (QSResetDialogDelegate.kt:59)");
        }
        qSResetDialogDelegate.ResetConfirmationDialog(systemUIDialog, composer, iIntValue & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
