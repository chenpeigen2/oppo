package com.android.wm.shell.windowdecor.caption;

import android.content.Intent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenHeaderController$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenHeaderController f$0;

    public /* synthetic */ FullscreenHeaderController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        FullscreenHeaderController fullscreenHeaderController = this.f$0;
        switch (i) {
            case 0:
                return FullscreenHeaderController.createManageWindowsMenu$lambda$18(fullscreenHeaderController, ((Integer) obj).intValue());
            case 1:
                return FullscreenHeaderController.createLayoutMenu$lambda$9$lambda$6(fullscreenHeaderController, ((Boolean) obj).booleanValue());
            default:
                return FullscreenHeaderController.createHandleMenu$lambda$16$lambda$11(fullscreenHeaderController, (Intent) obj);
        }
    }
}
