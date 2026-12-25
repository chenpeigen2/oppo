package com.oplus.systemui.notification.blur;

import android.view.View;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpContainerWindow;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ViewBlurManager$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewBlurManager f$0;

    public /* synthetic */ ViewBlurManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ViewBlurManager viewBlurManager = this.f$0;
        switch (i) {
            case 0:
                ((Integer) obj).getClass();
                return ViewBlurManager.$r8$lambda$mzaqBMzk4aZBtxqO2eoH6J_ViSY(viewBlurManager);
            default:
                return Boolean.valueOf(((HeadsUpContainerWindow) viewBlurManager.headsUpWindow.get()).isHeadsUpView((View) obj));
        }
    }
}
