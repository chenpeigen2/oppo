package com.android.systemui.qs.tile;

import android.content.ComponentName;
import android.content.Context;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.external.TileServices;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class TileServicesEx {
    public boolean bindAppWhenListening(ComponentName componentName) {
        return true;
    }

    public void create(TileServices tileServices) {
    }

    public void onTileAddOrChange(ComponentName componentName) {
    }

    public void onTileAddOrChange(CustomTile customTile) {
    }

    public void onTileRemove(CustomTile customTile) {
    }

    public void setListening(boolean z, ComponentName componentName, Context context) {
    }

    public boolean shouldDisableTile(ComponentName componentName) {
        return true;
    }

    public void updateCurrentStateIsNotDirty(ComponentName componentName) {
    }
}
