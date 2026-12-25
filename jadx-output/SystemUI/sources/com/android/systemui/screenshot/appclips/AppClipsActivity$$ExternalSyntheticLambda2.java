package com.android.systemui.screenshot.appclips;

import android.content.pm.PackageManager;
import android.view.View;
import android.widget.ListPopupWindow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AppClipsActivity$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                PackageManager.ApplicationInfoFlags applicationInfoFlags = AppClipsActivity.APPLICATION_INFO_FLAGS;
                ((ListPopupWindow) obj).show();
                break;
            default:
                AppClipsActivity.$r8$lambda$stcjMVf1JwQ0vVO3T941Qunv0VY((AppClipsActivity) obj, view);
                break;
        }
    }
}
