package com.oplus.systemui.plugins.tileservice.plugin;

import android.content.ComponentName;
import com.oplus.systemui.plugins.tileservice.plugin.TileStateController;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TileStateController$onKeyguardStateChange$1 implements BiConsumer {
    public /* synthetic */ TileStateController this$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        TileStateController.TileStateChangeListener tileStateChangeListener;
        ComponentName componentName = (ComponentName) obj;
        if (((TileStateController.OplusCustomTileServiceInfo) obj2).getAvailableWhenLock() || (tileStateChangeListener = this.this$0.listener) == null) {
            return;
        }
        ((OplusTileControllerImpl$tileStateChangeListener$1) tileStateChangeListener).refreshState(componentName);
    }
}
