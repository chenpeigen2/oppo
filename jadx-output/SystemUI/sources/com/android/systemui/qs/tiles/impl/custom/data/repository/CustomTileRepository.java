package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.os.UserHandle;
import android.service.quicksettings.Tile;
import com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CustomTileRepository {
    Tile getTile(UserHandle userHandle);

    Flow getTiles(UserHandle userHandle);

    Object isTileActive(Continuation continuation);

    Object isTileToggleable(Continuation continuation);

    Object restoreForTheUserIfNeeded(UserHandle userHandle, boolean z, Continuation continuation);

    Object updateWithDefaults(UserHandle userHandle, CustomTileDefaults customTileDefaults, boolean z, Continuation continuation);

    Object updateWithTile(UserHandle userHandle, Tile tile, boolean z, Continuation continuation);
}
