package com.android.compose.ui.util;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SpaceVectorConverterKt {
    public static final SpaceVectorConverter SpaceVectorConverter(Orientation orientation) {
        int iOrdinal = orientation.ordinal();
        if (iOrdinal == 0) {
            return VerticalSpaceVectorConverter.INSTANCE;
        }
        if (iOrdinal == 1) {
            return HorizontalSpaceVectorConverter.INSTANCE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
