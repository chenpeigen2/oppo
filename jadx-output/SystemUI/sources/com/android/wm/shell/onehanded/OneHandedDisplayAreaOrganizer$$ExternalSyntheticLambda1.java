package com.android.wm.shell.onehanded;

import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneHandedDisplayAreaOrganizer f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;

    public /* synthetic */ OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$abortEnteringAndResetOffset$2(this.f$1, (WindowContainerToken) obj, (SurfaceControl) obj2);
                break;
            default:
                this.f$0.lambda$resetWindowsOffset$1(this.f$1, (WindowContainerToken) obj, (SurfaceControl) obj2);
                break;
        }
    }
}
