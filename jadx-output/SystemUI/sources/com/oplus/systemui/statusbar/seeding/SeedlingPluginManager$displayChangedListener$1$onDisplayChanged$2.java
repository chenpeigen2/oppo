package com.oplus.systemui.statusbar.seeding;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingPluginManager$displayChangedListener$1$onDisplayChanged$2 implements Runnable {
    public /* synthetic */ int $state;
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SeedlingPluginManager.dispatchScreenDisplayState$default(this.this$0, null, Integer.valueOf(this.$state), "onDisplayChanged", 1);
    }
}
