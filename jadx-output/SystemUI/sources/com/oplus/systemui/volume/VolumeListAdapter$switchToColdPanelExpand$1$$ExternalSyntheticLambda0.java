package com.oplus.systemui.volume;

import com.oplus.systemui.volume.VolumeListAdapter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ VolumeListAdapter f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        VolumeListAdapter volumeListAdapter = this.f$0;
        ArrayList arrayList = this.f$1;
        Function0 function0 = this.f$2;
        VolumeListAdapter.AnonymousClass1.RunnableC10051 runnableC10051 = new VolumeListAdapter.AnonymousClass1.RunnableC10051(3);
        runnableC10051.$onComplete = function0;
        VarHandle.storeStoreFence();
        volumeListAdapter.submitList(arrayList, runnableC10051);
        return Unit.INSTANCE;
    }
}
