package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData f$0;
    public /* synthetic */ Function1 f$1;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NameData nameData = this.f$0;
                Function1 function1 = this.f$1;
                BuildScope buildScope = (BuildScope) obj;
                Events now = buildScope.getNow();
                BuildScopeKt$$ExternalSyntheticLambda28 buildScopeKt$$ExternalSyntheticLambda28 = new BuildScopeKt$$ExternalSyntheticLambda28(2);
                buildScopeKt$$ExternalSyntheticLambda28.f$0 = function1;
                VarHandle.storeStoreFence();
                return buildScope.observeSync(now, nameData, buildScopeKt$$ExternalSyntheticLambda28);
            default:
                NameData nameData2 = this.f$0;
                Function1 function12 = this.f$1;
                BuildScope buildScope2 = (BuildScope) obj;
                Events now2 = buildScope2.getNow();
                BuildScopeKt$$ExternalSyntheticLambda28 buildScopeKt$$ExternalSyntheticLambda282 = new BuildScopeKt$$ExternalSyntheticLambda28(1);
                buildScopeKt$$ExternalSyntheticLambda282.f$0 = function12;
                VarHandle.storeStoreFence();
                return buildScope2.observe(now2, EmptyCoroutineContext.INSTANCE, nameData2, buildScopeKt$$ExternalSyntheticLambda282);
        }
    }
}
