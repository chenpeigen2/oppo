package com.android.wm.shell.compatui;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CompatUILayout$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CompatUILayout f$0;

    public /* synthetic */ CompatUILayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        CompatUILayout compatUILayout = this.f$0;
        switch (i) {
            case 0:
                compatUILayout.lambda$onFinishInflate$0(view);
                break;
            default:
                compatUILayout.lambda$onFinishInflate$2(view);
                break;
        }
    }
}
