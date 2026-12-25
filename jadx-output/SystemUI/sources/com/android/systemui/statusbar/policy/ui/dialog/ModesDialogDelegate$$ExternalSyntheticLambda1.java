package com.android.systemui.statusbar.policy.ui.dialog;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ ModesDialogDelegate f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ModesDialogDelegate modesDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ModesDialogDelegate.Companion companion = ModesDialogDelegate.Companion;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-256186960, iIntValue, -1, "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.createDialog.<anonymous> (ModesDialogDelegate.kt:95)");
        }
        modesDialogDelegate.ModesDialogContent(systemUIDialog, composer, iIntValue & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
