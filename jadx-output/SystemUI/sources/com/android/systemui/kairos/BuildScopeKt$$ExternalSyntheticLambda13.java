package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Maybe;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda13 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objM5873presentae06X6M;
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ((MutableStateFlow) obj3).setValue(DeferredValueKt.deferredOf(obj2));
                break;
            case 1:
                Function3 function3 = (Function3) obj3;
                Map map = (Map) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object key2 = entry.getKey();
                    Object objM5871unboximpl = ((Maybe) entry.getValue()).m5871unboximpl();
                    if (objM5871unboximpl == Maybe.MissingValue.INSTANCE) {
                        objM5873presentae06X6M = Maybe.Companion.m5872getAbsentf9iE5qs();
                    } else {
                        Maybe.Companion companion = Maybe.Companion;
                        BuildScopeKt$$ExternalSyntheticLambda36 buildScopeKt$$ExternalSyntheticLambda36 = new BuildScopeKt$$ExternalSyntheticLambda36(0);
                        buildScopeKt$$ExternalSyntheticLambda36.f$0 = function3;
                        buildScopeKt$$ExternalSyntheticLambda36.f$1 = key2;
                        buildScopeKt$$ExternalSyntheticLambda36.f$2 = objM5871unboximpl;
                        VarHandle.storeStoreFence();
                        objM5873presentae06X6M = companion.m5873presentae06X6M(buildScopeKt$$ExternalSyntheticLambda36);
                    }
                    linkedHashMap.put(key, new Maybe(objM5873presentae06X6M));
                }
                break;
            case 2:
                ((MutableSharedFlow) obj3).tryEmit(obj2);
                break;
            default:
                T t = ((Ref$ObjectRef) obj3).element;
                ((CompletableDeferredImpl) (t == 0 ? null : (CompletableDeferred) t)).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
