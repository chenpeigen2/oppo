package com.android.systemui.statusbar.policy;

import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.ModesTile;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PolicyModule_Companion_BindModesTileFactory implements Factory {
    public static QSTileImpl bindModesTile(ModesTile modesTile) {
        QSTileImpl qSTileImplBindModesTile = PolicyModule.Companion.bindModesTile(modesTile);
        qSTileImplBindModesTile.getClass();
        return qSTileImplBindModesTile;
    }
}
