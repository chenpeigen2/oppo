package com.oplus.systemui.plugins.qs.customize.viewmodel.model;

import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSTileAndConfig {
    private final QSTile qsTile;
    private final TileConfig uiConfig;

    public QSTileAndConfig(QSTile qSTile, TileConfig tileConfig) {
        this.qsTile = qSTile;
        this.uiConfig = tileConfig;
    }

    public final QSTile component1() {
        return this.qsTile;
    }

    public final TileConfig component2() {
        return this.uiConfig;
    }

    public final QSTileAndConfig copy(QSTile qSTile, TileConfig tileConfig) {
        return new QSTileAndConfig(qSTile, tileConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QSTileAndConfig)) {
            return false;
        }
        QSTileAndConfig qSTileAndConfig = (QSTileAndConfig) obj;
        return Intrinsics.areEqual(this.qsTile, qSTileAndConfig.qsTile) && Intrinsics.areEqual(this.uiConfig, qSTileAndConfig.uiConfig);
    }

    public final QSTile getQsTile() {
        return this.qsTile;
    }

    public final TileConfig getUiConfig() {
        return this.uiConfig;
    }

    public final int hashCode() {
        QSTile qSTile = this.qsTile;
        return this.uiConfig.hashCode() + ((qSTile == null ? 0 : qSTile.hashCode()) * 31);
    }

    public String toString() {
        return "QSTileAndConfig(qsTile=" + this.qsTile + ", uiConfig=" + this.uiConfig + ")";
    }
}
