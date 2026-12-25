package com.android.wm.shell.windowdecor;

import android.content.Intent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopModeWindowDecoration f$0;

    public /* synthetic */ DesktopModeWindowDecoration$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.f$0;
        switch (i) {
            case 0:
                return desktopModeWindowDecoration.lambda$createLayoutMenu$12((Boolean) obj);
            case 1:
                return desktopModeWindowDecoration.lambda$createManageWindowsMenu$16((Integer) obj);
            default:
                return desktopModeWindowDecoration.lambda$onAssistContentReceived$14((Intent) obj);
        }
    }
}
