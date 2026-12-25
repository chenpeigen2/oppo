package com.android.wm.shell.draganddrop;

import android.content.res.Configuration;
import com.android.wm.shell.draganddrop.DragAndDropController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DragAndDropController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DragAndDropController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$handleDrop$5((DragAndDropController.PerDisplay) this.f$1);
                break;
            case 1:
                this.f$0.lambda$onDrag$2((DragAndDropController.PerDisplay) this.f$1);
                break;
            default:
                this.f$0.lambda$onConfigurationChanged$6((Configuration) this.f$1);
                break;
        }
    }
}
