package com.oplus.systemui.qs.tileex;

import com.android.systemui.util.JankUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DarkModeTileEx extends QSTileExImpl {
    public DarkModeTileEx(QSTileExParams qSTileExParams) {
        super(qSTileExParams);
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl, com.android.systemui.qs.tile.QSTileEx
    public final void onClick() {
        QSTileExImpl.requestUxForTileThread();
        JankUtils.darkModeChangeSceneBegin(getContext());
    }
}
