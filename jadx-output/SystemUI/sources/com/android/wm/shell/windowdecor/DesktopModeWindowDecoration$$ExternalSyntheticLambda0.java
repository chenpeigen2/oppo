package com.android.wm.shell.windowdecor;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopModeWindowDecoration f$0;

    public /* synthetic */ DesktopModeWindowDecoration$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.f$0;
        switch (i) {
            case 0:
                return desktopModeWindowDecoration.lambda$createLayoutMenu$11((Integer) obj, (Integer) obj2);
            default:
                return desktopModeWindowDecoration.lambda$relayout$5((CharSequence) obj, (Bitmap) obj2);
        }
    }
}
