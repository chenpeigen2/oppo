package com.android.systemui.util.composable.kairos;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class HydratedComposeStateOfKt {
    public static final <T> State hydratedComposeStateOf(KairosBuilder kairosBuilder, String str, com.android.systemui.kairos.State state, T t) {
        MutableState mutableStateMutableStateOf = SnapshotStateKt.mutableStateOf(t, SnapshotStateKt.structuralEqualityPolicy());
        HydratedComposeStateOfKt$$ExternalSyntheticLambda0 hydratedComposeStateOfKt$$ExternalSyntheticLambda0 = new HydratedComposeStateOfKt$$ExternalSyntheticLambda0();
        hydratedComposeStateOfKt$$ExternalSyntheticLambda0.f$0 = state;
        hydratedComposeStateOfKt$$ExternalSyntheticLambda0.f$1 = str;
        hydratedComposeStateOfKt$$ExternalSyntheticLambda0.f$2 = mutableStateMutableStateOf;
        VarHandle.storeStoreFence();
        kairosBuilder.onActivated(hydratedComposeStateOfKt$$ExternalSyntheticLambda0);
        return mutableStateMutableStateOf;
    }
}
