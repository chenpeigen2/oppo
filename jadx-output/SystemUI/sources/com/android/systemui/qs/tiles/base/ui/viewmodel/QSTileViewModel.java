package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.os.UserHandle;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSTileViewModel {
    /* renamed from: destroy */
    void mo6522destroy();

    /* renamed from: forceUpdate */
    void mo6523forceUpdate();

    QSTileConfig getConfig();

    int getCurrentTileUser();

    StateFlow getState();

    default TileDetailsViewModel getTileDetailsViewModel() {
        return null;
    }

    StateFlow isAvailable();

    /* renamed from: onActionPerformed */
    void mo6524onActionPerformed(QSTileUserAction qSTileUserAction);

    /* renamed from: onUserChanged */
    void mo6525onUserChanged(UserHandle userHandle);
}
