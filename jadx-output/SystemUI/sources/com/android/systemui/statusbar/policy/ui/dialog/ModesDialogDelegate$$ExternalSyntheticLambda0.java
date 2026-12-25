package com.android.systemui.statusbar.policy.ui.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ModesDialogDelegate$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ModesDialogDelegate.$r8$lambda$u72MmJZiklQZ5OJS3AnjVGK_IGQ((ModesDialogDelegate) obj);
            default:
                ModesDialogDelegate.Companion companion = ModesDialogDelegate.Companion;
                ((SystemUIDialog) obj).dismiss();
                return Unit.INSTANCE;
        }
    }
}
