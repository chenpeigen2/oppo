package com.android.compose.gesture;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OverscrollToDismissKt {
    public static final Modifier overscrollToDismiss(Modifier modifier, Orientation orientation, boolean z, Function0 function0) {
        return modifier.then(new OverscrollToDismissElement(orientation, z, function0));
    }
}
