package com.android.systemui.qs.external.ui.dialog;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileRequestDialogDelegate$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ TileRequestDialogDelegate f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TileRequestDialogDelegate tileRequestDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(171607973, iIntValue, -1, "com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate.createDialog.<anonymous> (TileRequestDialogDelegate.kt:72)");
        }
        tileRequestDialogDelegate.TileRequestDialogContent(systemUIDialog, composer, iIntValue & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
