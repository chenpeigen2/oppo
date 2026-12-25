package com.android.systemui.statusbar.policy.ui.dialog;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ ModesDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ModesDialogDelegate modesDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        ModesDialogDelegate.Companion companion = ModesDialogDelegate.Companion;
        modesDialogDelegate.ModesDialogContent(systemUIDialog, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
