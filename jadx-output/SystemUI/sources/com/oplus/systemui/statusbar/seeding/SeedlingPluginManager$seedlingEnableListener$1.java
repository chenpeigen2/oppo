package com.oplus.systemui.statusbar.seeding;

import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingPluginManager$seedlingEnableListener$1 implements IObserverListener {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        SeedlingPluginManager seedlingPluginManager = this.this$0;
        SeedlingPluginManager.AnonymousClass1 anonymousClass1 = new SeedlingPluginManager.AnonymousClass1(1);
        anonymousClass1.this$0 = seedlingPluginManager;
        anonymousClass1.$listener = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }
}
