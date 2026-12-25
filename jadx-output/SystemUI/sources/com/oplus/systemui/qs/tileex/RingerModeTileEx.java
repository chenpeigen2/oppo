package com.oplus.systemui.qs.tileex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RingerModeTileEx extends QSTileExImpl {
    public RingerModeTileEx(QSTileExParams qSTileExParams) {
        super(qSTileExParams);
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public TileUiFirst newUiFirstInteractor() {
        return TileUiFirstHelper.INSTANCE;
    }
}
