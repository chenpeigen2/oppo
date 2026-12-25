package com.oplus.systemui.plugins.tileservice.plugin;

import android.content.ComponentName;
import android.service.quicksettings.Tile;
import android.util.Log;
import com.oplus.systemui.plugins.tileservice.plugin.OplusTileController;
import com.oplus.systemui.plugins.tileservice.plugin.TileStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusTileControllerImpl$tileStateChangeListener$1 implements TileStateController.TileStateChangeListener {
    public /* synthetic */ OplusTileControllerImpl this$0;

    @Override // com.oplus.systemui.plugins.tileservice.plugin.TileStateController.TileStateChangeListener
    public final void onSettingsStateChange(ComponentName componentName, int i) {
        Tile qsTile;
        Log.d("OplusTileControllerImpl", "onSettingsStateChange: " + i + ", componentName: " + componentName);
        OplusTileControllerImpl oplusTileControllerImpl = this.this$0;
        OplusTileController.ITileServicesWrapper iTileServicesWrapper = oplusTileControllerImpl.wrapper;
        if (iTileServicesWrapper == null || (qsTile = iTileServicesWrapper.getQsTile(componentName)) == null) {
            return;
        }
        qsTile.setState(i);
        OplusTileController.ITileServicesWrapper iTileServicesWrapper2 = oplusTileControllerImpl.wrapper;
        if (iTileServicesWrapper2 != null) {
            iTileServicesWrapper2.updateQsTile(componentName, qsTile);
        }
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.TileStateController.TileStateChangeListener
    public final void refreshState(ComponentName componentName) {
        Log.d("OplusTileControllerImpl", "refreshState: componentName=" + componentName);
        OplusTileController.ITileServicesWrapper iTileServicesWrapper = this.this$0.wrapper;
        if (iTileServicesWrapper != null) {
            iTileServicesWrapper.refreshState(componentName);
        }
    }
}
