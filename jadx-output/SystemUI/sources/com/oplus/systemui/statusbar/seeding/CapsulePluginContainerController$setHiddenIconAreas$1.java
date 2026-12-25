package com.oplus.systemui.statusbar.seeding;

import com.android.systemui.statusbar.phone.StatusBarLocation;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsulePluginContainerController$setHiddenIconAreas$1 implements Runnable {
    public /* synthetic */ List $areas;
    public /* synthetic */ StatusBarLocation $location;
    public /* synthetic */ CapsulePluginContainerController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.hiddenIconDispatcher.setHiddenIconAreas(this.$location, this.$areas);
    }
}
