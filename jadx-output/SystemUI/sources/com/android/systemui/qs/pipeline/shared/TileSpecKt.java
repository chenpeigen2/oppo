package com.android.systemui.qs.pipeline.shared;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileSpecKt {
    public static final String getMetricSpec(TileSpec tileSpec) {
        if (tileSpec instanceof TileSpec.Invalid) {
            return "";
        }
        if (tileSpec instanceof TileSpec.PlatformTileSpec) {
            return ((TileSpec.PlatformTileSpec) tileSpec).getSpec();
        }
        if (tileSpec instanceof TileSpec.CustomTileSpec) {
            return ((TileSpec.CustomTileSpec) tileSpec).getComponentName().getPackageName();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
