package com.android.wm.shell.bubbles;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackEducationView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackEducationView f$0;

    public /* synthetic */ StackEducationView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StackEducationView stackEducationView = this.f$0;
        switch (i) {
            case 0:
                return StackEducationView.view_delegate$lambda$0(stackEducationView);
            case 1:
                return StackEducationView.titleTextView_delegate$lambda$1(stackEducationView);
            default:
                return StackEducationView.descTextView_delegate$lambda$2(stackEducationView);
        }
    }
}
