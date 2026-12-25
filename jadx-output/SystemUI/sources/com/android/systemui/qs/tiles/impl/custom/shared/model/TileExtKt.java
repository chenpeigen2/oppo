package com.android.systemui.qs.tiles.impl.custom.shared.model;

import android.service.quicksettings.Tile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileExtKt {
    public static final Tile copy(Tile tile) {
        Tile tile2 = new Tile();
        tile2.setIcon(tile.getIcon());
        tile2.setLabel(tile.getLabel());
        tile2.setSubtitle(tile.getSubtitle());
        tile2.setContentDescription(tile.getContentDescription());
        tile2.setStateDescription(tile.getStateDescription());
        tile2.setActivityLaunchForClick(tile.getActivityLaunchForClick());
        tile2.setState(tile.getState());
        return tile2;
    }

    public static final void setFrom(Tile tile, Tile tile2) {
        if (tile2.getIcon() != null) {
            tile.setIcon(tile2.getIcon());
        }
        if (tile2.getCustomLabel() != null) {
            tile.setLabel(tile2.getCustomLabel());
        }
        if (tile2.getSubtitle() != null) {
            tile.setSubtitle(tile2.getSubtitle());
        }
        if (tile2.getContentDescription() != null) {
            tile.setContentDescription(tile2.getContentDescription());
        }
        if (tile2.getStateDescription() != null) {
            tile.setStateDescription(tile2.getStateDescription());
        }
        tile.setActivityLaunchForClick(tile2.getActivityLaunchForClick());
        tile.setState(tile2.getState());
    }
}
