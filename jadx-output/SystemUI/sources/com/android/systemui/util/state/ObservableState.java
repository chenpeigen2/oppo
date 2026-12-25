package com.android.systemui.util.state;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ObservableState {
    Object getValue();

    DisposableHandle observe(boolean z, Function1 function1);
}
