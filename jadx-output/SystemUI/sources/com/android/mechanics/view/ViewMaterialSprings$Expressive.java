package com.android.mechanics.view;

import com.android.mechanics.spec.builder.MaterialSprings;
import com.android.mechanics.spring.SpringParametersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewMaterialSprings$Expressive {
    public static final ViewMaterialSprings$Expressive INSTANCE = new ViewMaterialSprings$Expressive();
    private static final MaterialSprings Spatial = new MaterialSprings(SpringParametersKt.SpringParameters(380.0f, 0.8f), SpringParametersKt.SpringParameters(800.0f, 0.6f), SpringParametersKt.SpringParameters(200.0f, 0.8f), 1.0f);
    private static final MaterialSprings Effects = new MaterialSprings(SpringParametersKt.SpringParameters(1600.0f, 1.0f), SpringParametersKt.SpringParameters(3800.0f, 1.0f), SpringParametersKt.SpringParameters(800.0f, 1.0f), 0.01f);

    public final MaterialSprings getEffects() {
        return Effects;
    }

    public final MaterialSprings getSpatial() {
        return Spatial;
    }
}
