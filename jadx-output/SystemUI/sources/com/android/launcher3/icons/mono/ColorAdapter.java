package com.android.launcher3.icons.mono;

import com.android.launcher3.icons.ComputationType;
import com.android.launcher3.icons.LuminanceComputer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ColorAdapter {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ColorAdapter";
    private final LuminanceComputer luminanceComputer = LuminanceComputer.Factory.createDefaultLuminanceComputer(ComputationType.AVERAGE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final Function1 adaptedColorProvider(Function1 function1) {
        return function1;
    }
}
