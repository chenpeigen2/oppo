package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda15 implements Function2 {
    public /* synthetic */ AtomicReference f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ BuildScopeImpl$effectScope$1 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objM5871unboximpl;
        AtomicReference atomicReference = this.f$0;
        Function3 function3 = this.f$1;
        BuildScopeImpl$effectScope$1 buildScopeImpl$effectScope$1 = this.f$2;
        EvalScope evalScope = (EvalScope) obj;
        Maybe maybe = (Maybe) atomicReference.get();
        if (maybe != null && (objM5871unboximpl = maybe.m5871unboximpl()) != Maybe.MissingValue.INSTANCE) {
            function3.invoke(evalScope, buildScopeImpl$effectScope$1, obj2);
        }
        return Unit.INSTANCE;
    }
}
