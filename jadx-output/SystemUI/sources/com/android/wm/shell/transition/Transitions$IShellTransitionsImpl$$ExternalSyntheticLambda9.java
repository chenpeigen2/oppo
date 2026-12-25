package com.android.wm.shell.transition;

import com.android.wm.shell.shared.IOverviewOverlayLeashInvalidationCallback;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ IOverviewOverlayLeashInvalidationCallback f$1;

    public /* synthetic */ Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((Transitions) obj).unregisterOverviewOverlayLeashInvalidationCallback(this.f$0, this.f$1);
                break;
            default:
                ((Transitions) obj).registerOverviewOverlayLeashInvalidationCallback(this.f$0, this.f$1);
                break;
        }
    }
}
