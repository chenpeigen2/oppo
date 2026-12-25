package com.android.wm.shell.windowdecor;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopModeWindowDecoration f$0;

    public /* synthetic */ DesktopModeWindowDecoration$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.f$0;
        switch (i) {
            case 0:
                return desktopModeWindowDecoration.lambda$closeLayoutMenu$13();
            case 1:
                return desktopModeWindowDecoration.lambda$createManageWindowsMenu$17();
            case 2:
                return desktopModeWindowDecoration.lambda$createManageWindowsMenu$18();
            case 3:
                return desktopModeWindowDecoration.lambda$onAssistContentReceived$15();
            case 4:
                return desktopModeWindowDecoration.lambda$new$0();
            case 5:
                return desktopModeWindowDecoration.lambda$new$1();
            case 6:
                return desktopModeWindowDecoration.lambda$notifyCaptionStateChanged$9();
            default:
                return desktopModeWindowDecoration.lambda$createViewHolder$10();
        }
    }
}
