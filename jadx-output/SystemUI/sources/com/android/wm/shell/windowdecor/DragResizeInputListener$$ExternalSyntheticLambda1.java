package com.android.wm.shell.windowdecor;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.windowdecor.DragResizeInputListener;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DragResizeInputListener$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DragResizeInputListener f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Consumer f$2;
    public /* synthetic */ Runnable f$3;
    public /* synthetic */ Consumer f$4;

    public /* synthetic */ DragResizeInputListener$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$new$1((DragResizeInputListener.InputSetUpResult) this.f$1, this.f$2, this.f$3, this.f$4);
                break;
            default:
                this.f$0.lambda$new$2((ShellExecutor) this.f$1, this.f$2, this.f$3, this.f$4);
                break;
        }
    }
}
