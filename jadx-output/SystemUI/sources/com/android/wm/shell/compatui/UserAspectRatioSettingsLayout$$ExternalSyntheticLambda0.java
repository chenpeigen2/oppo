package com.android.wm.shell.compatui;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserAspectRatioSettingsLayout f$0;

    public /* synthetic */ UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = this.f$0;
        switch (i) {
            case 0:
                userAspectRatioSettingsLayout.lambda$onFinishInflate$0(view);
                break;
            default:
                userAspectRatioSettingsLayout.lambda$onFinishInflate$2(view);
                break;
        }
    }
}
