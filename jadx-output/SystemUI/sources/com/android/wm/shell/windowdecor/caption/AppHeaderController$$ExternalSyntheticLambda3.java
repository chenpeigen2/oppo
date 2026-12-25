package com.android.wm.shell.windowdecor.caption;

import android.content.Intent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AppHeaderController$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHeaderController f$0;

    public /* synthetic */ AppHeaderController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        AppHeaderController appHeaderController = this.f$0;
        switch (i) {
            case 0:
                return AppHeaderController.createHandleMenu$lambda$15$lambda$10(appHeaderController, (Intent) obj);
            case 1:
                return AppHeaderController.createManageWindowsMenu$lambda$17(appHeaderController, ((Integer) obj).intValue());
            default:
                return AppHeaderController.createLayoutMenu$lambda$8$lambda$5(appHeaderController, ((Boolean) obj).booleanValue());
        }
    }
}
