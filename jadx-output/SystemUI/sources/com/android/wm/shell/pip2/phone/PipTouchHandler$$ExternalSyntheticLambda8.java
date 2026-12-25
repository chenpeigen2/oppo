package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.pip2.phone.PipTouchHandler;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda8 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipTouchHandler$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((PipTouchHandler) obj2).lambda$new$1((Float) obj);
                break;
            default:
                ((PipTouchHandler.DefaultPipTouchGesture) obj2).onHighPerfSessionTimeout((PipPerfHintController.PipHighPerfSession) obj);
                break;
        }
    }
}
