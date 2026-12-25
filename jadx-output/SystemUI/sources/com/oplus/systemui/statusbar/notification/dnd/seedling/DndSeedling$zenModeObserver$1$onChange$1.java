package com.oplus.systemui.statusbar.notification.dnd.seedling;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DndSeedling$zenModeObserver$1$onChange$1 implements Runnable {
    public /* synthetic */ DndSeedling this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsZenModeOn = this.this$0.isZenModeOn();
        LogUtil.i$default(LogUtil.TAG_COMMON, "DndSeedling", KeyguardLogger$$ExternalSyntheticOutline0.m("Dnd Mode Change, newValue=", zIsZenModeOn), null, 8);
        SeedlingPluginManager.Companion.getClass();
        if (!SeedlingPluginManager.Companion.isFluidEntrySupported()) {
            LogUtil.i$default(LogUtil.TAG_COMMON, "DndSeedling", "fluid seedling is not support", null, 8);
            return;
        }
        DndSeedling dndSeedling = this.this$0;
        if (dndSeedling.isZenModeOn != zIsZenModeOn) {
            dndSeedling.isZenModeOn = zIsZenModeOn;
            DndSeedling.access$updateDndSeeding(dndSeedling, zIsZenModeOn);
        }
    }
}
