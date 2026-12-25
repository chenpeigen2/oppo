package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.CompletableLazy;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import java.lang.invoke.VarHandle;
import kotlin.reflect.KProperty;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateLoop extends State {
    private final CompletableLazy deferred;
    private final Init init;
    private State loopback;
    private final NameData nameData;

    /* renamed from: $r8$lambda$FBKAIigoo16uV-nNd48sCVIoQE0, reason: not valid java name */
    public static StateImpl m5821$r8$lambda$FBKAIigoo16uVnNd48sCVIoQE0(StateLoop stateLoop, InitScope initScope) {
        return (StateImpl) ((State) stateLoop.deferred.getValue()).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(initScope);
    }

    public StateLoop() {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        this.nameData = nameTaggingDisabled;
        this.deferred = new CompletableLazy((String) null, 3);
        StateLoop$$ExternalSyntheticLambda0 stateLoop$$ExternalSyntheticLambda0 = new StateLoop$$ExternalSyntheticLambda0();
        stateLoop$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.init = new Init(nameTaggingDisabled, stateLoop$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.kairos.State
    public Init getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.init;
    }

    public final State getLoopback() {
        return this.loopback;
    }

    public final State getValue(Object obj, KProperty kProperty) {
        return this;
    }

    public final void setLoopback(State state) {
        if (state != null) {
            if (this.deferred.isInitialized()) {
                Path$$ExternalSyntheticBUOutline0.m$1("StateLoop.loopback has already been set.");
            } else {
                this.deferred.setValue(state);
                this.loopback = state;
            }
        }
    }

    public final void setValue(Object obj, KProperty kProperty, State state) {
        setLoopback(state);
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
