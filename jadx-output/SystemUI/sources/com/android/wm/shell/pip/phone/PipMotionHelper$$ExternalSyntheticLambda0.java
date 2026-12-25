package com.android.wm.shell.pip.phone;

import android.graphics.Rect;
import com.android.wm.shell.common.pip.PipPerfHintController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipMotionHelper$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipMotionHelper f$0;

    public /* synthetic */ PipMotionHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        PipMotionHelper pipMotionHelper = this.f$0;
        switch (i) {
            case 0:
                pipMotionHelper.onHighPerfSessionTimeout((PipPerfHintController.PipHighPerfSession) obj);
                break;
            default:
                pipMotionHelper.lambda$new$0((Rect) obj);
                break;
        }
    }
}
