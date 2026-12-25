package com.oplus.systemui.statusbar;

import com.oplus.systemui.statusbar.widget.FixedStatusBarView;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FixedStatusBarControllerExImpl$applyFixedStatusBarVisibility$1 implements Runnable {
    public /* synthetic */ int $visibility;
    public /* synthetic */ FixedStatusBarControllerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.this$0.fixedStatusBarViewList;
        int i = this.$visibility;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((FixedStatusBarView) obj).setVisibility(i);
        }
    }
}
