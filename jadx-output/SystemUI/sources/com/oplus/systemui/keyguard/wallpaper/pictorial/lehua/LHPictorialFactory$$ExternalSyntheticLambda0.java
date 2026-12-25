package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.transition.OplusAnimationController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class LHPictorialFactory$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ PackageManager f$2;

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f$0;
        String str2 = this.f$1;
        PackageManager packageManager = this.f$2;
        Intent intent = new Intent();
        intent.setClassName(str, str2);
        if (packageManager != null) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
            if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).setIsSupportLeftSwipe(false);
            } else {
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).setIsSupportLeftSwipe(true);
            }
        }
    }
}
