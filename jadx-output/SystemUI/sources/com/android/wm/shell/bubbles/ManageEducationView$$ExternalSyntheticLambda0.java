package com.android.wm.shell.bubbles;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ManageEducationView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ManageEducationView f$0;

    public /* synthetic */ ManageEducationView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ManageEducationView manageEducationView = this.f$0;
        switch (i) {
            case 0:
                return ManageEducationView.manageView_delegate$lambda$0(manageEducationView);
            case 1:
                return ManageEducationView.manageButton_delegate$lambda$1(manageEducationView);
            default:
                return ManageEducationView.gotItButton_delegate$lambda$2(manageEducationView);
        }
    }
}
