package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda16 implements Function1 {
    public /* synthetic */ MutableIntState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((SnapshotMutableIntStateImpl) this.f$0).setIntValue(((Integer) obj).intValue());
        return Unit.INSTANCE;
    }
}
