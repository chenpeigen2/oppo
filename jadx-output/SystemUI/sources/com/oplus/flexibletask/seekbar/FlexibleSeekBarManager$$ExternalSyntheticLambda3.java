package com.oplus.flexibletask.seekbar;

import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlexibleSeekBarManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FlexibleSeekBarManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((FlexibleSeekBarManager) obj).dismissViewInner();
                break;
            default:
                ((FlexibleSeekBarManager.AnonymousClass2) obj).lambda$onAnimationEnd$0();
                break;
        }
    }
}
