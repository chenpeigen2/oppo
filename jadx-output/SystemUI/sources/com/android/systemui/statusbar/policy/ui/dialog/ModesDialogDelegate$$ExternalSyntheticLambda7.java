package com.android.systemui.statusbar.policy.ui.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ ModesDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ModesDialogDelegate modesDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        ModesDialogDelegate.Companion companion = ModesDialogDelegate.Companion;
        modesDialogDelegate.openSettings(systemUIDialog);
        return Unit.INSTANCE;
    }
}
