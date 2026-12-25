package androidx.compose.material3.internal;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ChildParentSemanticsKt {
    public static final Modifier childSemantics(Modifier modifier, Function1 function1) {
        return modifier.then(new ChildSemanticsNodeElement(function1));
    }

    public static final Modifier parentSemantics(Modifier modifier, Function1 function1) {
        return modifier.then(new ParentSemanticsNodeElement(function1));
    }
}
