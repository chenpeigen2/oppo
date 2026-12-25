package com.android.systemui.common.ui.domain.interactor;

import android.content.res.Configuration;
import android.graphics.Rect;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ConfigurationInteractor {
    Flow dimensionPixelSize(int i);

    Flow dimensionPixelSize(Set<Integer> set);

    Flow directionalDimensionPixelSize(int i, int i2);

    Flow getConfigurationValues();

    Flow getDisplayRotation();

    Flow getLayoutDirection();

    Flow getMaxBounds();

    Flow getNaturalMaxBounds();

    Rect getNaturalScreenBounds(Configuration configuration);

    Flow getOnAnyConfigurationChange();

    float getScaleForResolution();

    /* renamed from: getScaleForResolution, reason: collision with other method in class */
    StateFlow mo5564getScaleForResolution();
}
