package com.android.wm.shell.windowdecor.caption;

import android.content.Intent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AppHandleController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHandleController f$0;

    public /* synthetic */ AppHandleController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        AppHandleController appHandleController = this.f$0;
        switch (i) {
            case 0:
                return AppHandleController.createHandleMenu$lambda$11$lambda$6(appHandleController, (Intent) obj);
            default:
                return AppHandleController.createManageWindowsMenu$lambda$13(appHandleController, ((Integer) obj).intValue());
        }
    }
}
