package com.oplus.systemui.plugins.tileservice.plugin;

import android.content.ComponentName;
import android.content.Context;
import android.service.quicksettings.Tile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusTileController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ITileServicesWrapper {
        Tile getQsTile(ComponentName componentName);

        void refreshState(ComponentName componentName);

        void updateQsTile(ComponentName componentName, Tile tile);
    }

    void addTile(ComponentName componentName, Context context);

    boolean bindAppWhenListening(ComponentName componentName);

    void removeTile(ComponentName componentName);

    void setListening(boolean z, ComponentName componentName, Context context);

    void setWrapper(ITileServicesWrapper iTileServicesWrapper);

    boolean shouldDisableTile(ComponentName componentName);

    void updateCurrentStateIsNotDirty(ComponentName componentName);
}
