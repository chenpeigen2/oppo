package com.android.wm.shell.common.split;

import android.view.SurfaceControl;
import com.android.wm.shell.common.split.SplitWindowManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda7 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SplitLayout$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((SplitWindowManager.ParentContainerCallbacks) obj2).inflateOnStageRoot((OffscreenTouchZone) obj);
                break;
            default:
                ((OffscreenTouchZone) obj).release((SurfaceControl.Transaction) obj2);
                break;
        }
    }
}
