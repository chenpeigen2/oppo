package com.android.systemui.common.ui.compose.gestures;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DragSpyKt {
    public static final Modifier dragSpy(Modifier modifier, Function0 function0, Function0 function02) {
        return modifier.then(new DragSpyElement(function0, function02));
    }
}
