package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Output {
    private final NameData nameData;
    private final Function0 onDeath;
    private final Function2 onEmit;
    private Object result;
    private final Schedulable.O schedulable;
    private NodeConnection upstream;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoResult {
        public static final NoResult INSTANCE = new NoResult();
    }

    public Output(NameData nameData, Function0 function0, Function2 function2) {
        this.nameData = nameData;
        this.onDeath = function0;
        this.onEmit = function2;
        TaggingKt.forceInit(nameData);
        this.schedulable = new Schedulable.O(this);
        this.result = NoResult.INSTANCE;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final Function0 getOnDeath() {
        return this.onDeath;
    }

    public final Function2 getOnEmit() {
        return this.onEmit;
    }

    public final Object getResult() {
        return this.result;
    }

    public final Schedulable.O getSchedulable() {
        return this.schedulable;
    }

    public final NodeConnection getUpstream() {
        return this.upstream;
    }

    public final void kill() {
        this.onDeath.invoke();
        this.upstream = null;
    }

    public final void schedule(int i, EvalScope evalScope) {
        NodeConnection nodeConnection = this.upstream;
        if (nodeConnection == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("output scheduled with null upstream");
        } else {
            this.result = EventsImplKt.getPushEvent(nodeConnection, i, evalScope);
            evalScope.scheduleOutput(this);
        }
    }

    public final void setResult(Object obj) {
        this.result = obj;
    }

    public final void setUpstream(NodeConnection nodeConnection) {
        this.upstream = nodeConnection;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }

    public final void visit(EvalScope evalScope) {
        Object obj = this.result;
        NoResult noResult = NoResult.INSTANCE;
        if (obj == noResult) {
            Path$$ExternalSyntheticBUOutline0.m$1("output visited with null upstream result");
        } else {
            this.result = noResult;
            this.onEmit.invoke(evalScope, obj);
        }
    }

    public /* synthetic */ Output(NameData nameData, Function2 function2) {
        this(nameData, new Output$$ExternalSyntheticLambda0(), function2);
    }
}
