package com.oplus.systemui.volume;

import android.view.View;
import com.android.systemui.Dependency;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusVolumeSnackBarController$showSnackBar$1$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusVolumeSnackBarController this$0;

    public /* synthetic */ OplusVolumeSnackBarController$showSnackBar$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class)).startActivity(this.this$0.getZenModeIntent(), true);
                break;
            default:
                ((ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class)).startActivity(this.this$0.getVolumeSettingIntent(), true);
                break;
        }
    }
}
