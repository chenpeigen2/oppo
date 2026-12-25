package com.android.systemui.kairos.internal;

import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import com.android.systemui.kairos.MutableEvents;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BuildScopeImpl$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MutableEvents mutableEvents = new MutableEvents(this.f$0, ((BuildScopeImpl) this.f$1).getNetwork(), (InputNode) obj);
                BuildScopeImpl$events$1$1 buildScopeImpl$events$1$1 = new BuildScopeImpl$events$1$1();
                buildScopeImpl$events$1$1.$events = mutableEvents;
                VarHandle.storeStoreFence();
                return TuplesKt.to(mutableEvents, buildScopeImpl$events$1$1);
            default:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$1;
                NameData nameData = this.f$0;
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Fragment$$ExternalSyntheticBUOutline0.m$1("[", nameData, "] already deactivated");
                    return null;
                }
                Job.Key key = Job.Key;
                ((Job) t).cancel(null);
                ref$ObjectRef.element = null;
                return Unit.INSTANCE;
        }
    }
}
