package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MutableState extends State {
    Object component1();

    Function1 component2();

    @Override // androidx.compose.runtime.State
    Object getValue();

    void setValue(Object obj);
}
