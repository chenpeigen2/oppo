package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SystemGestureExclusionKt {
    public static final Modifier systemGestureExclusion(Modifier modifier) {
        return modifier.then(new ExcludeFromSystemGestureElement(null));
    }

    public static final Modifier systemGestureExclusion(Modifier modifier, Function1 function1) {
        return modifier.then(new ExcludeFromSystemGestureElement(function1));
    }
}
