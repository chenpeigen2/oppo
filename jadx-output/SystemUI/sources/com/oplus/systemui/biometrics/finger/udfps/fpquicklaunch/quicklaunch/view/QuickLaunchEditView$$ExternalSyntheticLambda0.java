package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchEditView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class QuickLaunchEditView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickLaunchEditView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        QuickLaunchEditView quickLaunchEditView = this.f$0;
        switch (i) {
            case 0:
                QuickLaunchEditView.Companion companion = QuickLaunchEditView.Companion;
                return (ImageView) quickLaunchEditView.findViewById(R.id.circle);
            default:
                QuickLaunchEditView.Companion companion2 = QuickLaunchEditView.Companion;
                return (ImageView) quickLaunchEditView.findViewById(R.id.icon);
        }
    }
}
