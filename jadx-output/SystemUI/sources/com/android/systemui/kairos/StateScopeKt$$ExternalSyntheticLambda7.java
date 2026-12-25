package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.kairos.util.WithPrev;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        switch (this.$r8$classId) {
            case 0:
                return new WithPrev(this.f$0, ((TransactionScope) obj).sample((State) this.f$1));
            case 1:
                DeferredValue deferredValue = (DeferredValue) this.f$0;
                Function2 function2 = (Function2) this.f$1;
                Map map = (Map) deferredValue.getValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    StateScopeKt$$ExternalSyntheticLambda37 stateScopeKt$$ExternalSyntheticLambda37 = new StateScopeKt$$ExternalSyntheticLambda37(2);
                    stateScopeKt$$ExternalSyntheticLambda37.f$0 = function2;
                    stateScopeKt$$ExternalSyntheticLambda37.f$1 = value;
                    VarHandle.storeStoreFence();
                    linkedHashMap.put(key, stateScopeKt$$ExternalSyntheticLambda37);
                }
                return linkedHashMap;
            case 2:
                NameData nameData = (NameData) this.f$0;
                Events events = (Events) this.f$1;
                StateScope stateScope = (StateScope) obj;
                String[] strArr = {"forTruncate"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
                }
                return SwitchKt.switchEvents(StateScopeKt.holdState(stateScope, fullNameTag, EventsKt.getEmptyEvents(), events), nameData);
            default:
                return ((Function2) this.f$0).invoke((TransactionScope) obj, (Map.Entry) this.f$1);
        }
    }
}
