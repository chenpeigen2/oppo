package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.IncrementalImplKt;
import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class IncrementalKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ IncrementalKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NameData nameData = this.f$0;
                Incremental incremental = (Incremental) this.f$1;
                Function2 function2 = (Function2) this.f$2;
                IncrementalKt$$ExternalSyntheticLambda0 incrementalKt$$ExternalSyntheticLambda0 = new IncrementalKt$$ExternalSyntheticLambda0(1);
                incrementalKt$$ExternalSyntheticLambda0.f$0 = incremental;
                VarHandle.storeStoreFence();
                IncrementalKt$$ExternalSyntheticLambda7 incrementalKt$$ExternalSyntheticLambda7 = new IncrementalKt$$ExternalSyntheticLambda7();
                incrementalKt$$ExternalSyntheticLambda7.f$0 = function2;
                VarHandle.storeStoreFence();
                return IncrementalImplKt.mapValuesImpl(incrementalKt$$ExternalSyntheticLambda0, nameData, incrementalKt$$ExternalSyntheticLambda7);
            default:
                State state = this.f$1;
                NameData nameData2 = this.f$0;
                Events events = (Events) this.f$2;
                InitScope initScope = (InitScope) obj;
                StateImpl stateImpl = (StateImpl) state.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(initScope);
                return new IncrementalImpl(nameData2, stateImpl.getChanges(), (EventsImpl) EventsKt.getInit(events).connect(initScope), stateImpl.getStore());
        }
    }
}
