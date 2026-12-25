package com.android.systemui.util.lifecycle.kairos;

import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface KairosBuilder extends KairosActivatable {
    @Override // com.android.systemui.KairosActivatable
    /* synthetic */ void activate(BuildScope buildScope);

    <R> Events buildEvents(Function1 function1);

    <K, V> Incremental buildIncremental(Function1 function1);

    <R> State buildState(Function1 function1);

    void onActivated(Function1 function1);
}
