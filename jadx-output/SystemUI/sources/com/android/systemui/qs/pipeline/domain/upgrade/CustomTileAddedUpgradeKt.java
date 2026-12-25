package com.android.systemui.qs.pipeline.domain.upgrade;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CustomTileAddedUpgradeKt {
    public static final String describe(CustomTileAddedUpgrade customTileAddedUpgrade) {
        return customTileAddedUpgrade.getClass().getName() + "(version=" + customTileAddedUpgrade.getVersion() + ")";
    }
}
