package com.android.wm.shell.pip.phone;

import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.pip.phone.PipController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ PipController$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((PipController) this.f$0).lambda$onDisplayChangedUncheck$10((DisplayLayout) this.f$1);
                break;
            case 1:
                ((PipController.PipImpl) this.f$0).lambda$removePipExclusionBoundsChangeListener$5((Consumer) this.f$1);
                break;
            default:
                ((PipController.PipImpl) this.f$0).lambda$removeOnIsInPipStateChangedListener$3((Consumer) this.f$1);
                break;
        }
    }
}
