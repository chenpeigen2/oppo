package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.content.Context;
import android.content.pm.LauncherApps;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchBaseContainer;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class QuickLaunchBaseContainer$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                QuickLaunchBaseContainer.Companion companion = QuickLaunchBaseContainer.Companion;
                return context.getPackageManager();
            case 1:
                QuickLaunchBaseContainer.Companion companion2 = QuickLaunchBaseContainer.Companion;
                return (LauncherApps) context.getSystemService(LauncherApps.class);
            default:
                QuickLaunchBaseContainer.Companion companion3 = QuickLaunchBaseContainer.Companion;
                return new FpQLMoldelWriter(context);
        }
    }
}
