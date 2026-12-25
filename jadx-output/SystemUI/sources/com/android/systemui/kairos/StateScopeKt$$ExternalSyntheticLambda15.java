package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Function;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda15 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function3 function3 = (Function3) this.f$0;
                TransactionScope transactionScope = (TransactionScope) obj;
                T t = ((Ref$ObjectRef) this.f$1).element;
                return function3.invoke(transactionScope, obj2, transactionScope.sample(t != 0 ? (State) t : null));
            case 1:
                Function3 function32 = (Function3) this.f$0;
                TransactionScope transactionScope2 = (TransactionScope) obj;
                T t2 = ((Ref$ObjectRef) this.f$1).element;
                return function32.invoke(transactionScope2, obj2, transactionScope2.sample(t2 != 0 ? (State) t2 : null));
            default:
                Function2 function2 = (Function2) this.f$0;
                NameData fullNameTag = (NameData) this.f$1;
                Map.Entry entry = (Map.Entry) obj2;
                State state = (State) function2.invoke((KairosScope) obj, entry);
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                    StateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1 stateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1 = new StateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1();
                    stateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1.$this_mapName = fullNameTag;
                    stateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1.$entry$inlined = entry;
                    VarHandle.storeStoreFence();
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) stateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1), ((FullNameTag) fullNameTag).getOperatorName());
                }
                StateScopeKt$$ExternalSyntheticLambda5 stateScopeKt$$ExternalSyntheticLambda5 = new StateScopeKt$$ExternalSyntheticLambda5(2);
                stateScopeKt$$ExternalSyntheticLambda5.f$0 = entry;
                VarHandle.storeStoreFence();
                return StateKt.map(state, fullNameTag, stateScopeKt$$ExternalSyntheticLambda5);
        }
    }
}
