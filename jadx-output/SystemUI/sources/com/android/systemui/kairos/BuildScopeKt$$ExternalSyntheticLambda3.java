package com.android.systemui.kairos;

import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DisposableHandle disposableHandle = (DisposableHandle) this.f$0;
                Job job = (Job) this.f$1;
                disposableHandle.dispose();
                Job.Key key = Job.Key;
                job.cancel(null);
                return Unit.INSTANCE;
            case 1:
                return ((Function2) this.f$0).invoke((BuildScope) obj, ((DeferredValue) this.f$1).getValue());
            default:
                DeferredValue deferredValue = (DeferredValue) this.f$0;
                Function3 function3 = (Function3) this.f$1;
                Map map = (Map) deferredValue.getValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key2 = entry.getKey();
                    Object key3 = entry.getKey();
                    Object value = entry.getValue();
                    BuildScopeKt$$ExternalSyntheticLambda36 buildScopeKt$$ExternalSyntheticLambda36 = new BuildScopeKt$$ExternalSyntheticLambda36(1);
                    buildScopeKt$$ExternalSyntheticLambda36.f$0 = function3;
                    buildScopeKt$$ExternalSyntheticLambda36.f$1 = key3;
                    buildScopeKt$$ExternalSyntheticLambda36.f$2 = value;
                    VarHandle.storeStoreFence();
                    linkedHashMap.put(key2, buildScopeKt$$ExternalSyntheticLambda36);
                }
                return linkedHashMap;
        }
    }
}
