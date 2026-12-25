package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SwitchKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ NameData f$1;
    public /* synthetic */ Events f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        NameData nameData = this.f$1;
        Events events = this.f$2;
        InitScope initScope = (InitScope) obj;
        StateImpl stateImpl = (StateImpl) state.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(initScope);
        return new IncrementalImpl(nameData, stateImpl.getChanges(), (EventsImpl) EventsKt.getInit(events).connect(initScope), stateImpl.getStore());
    }
}
