package com.android.wm.shell.compatui.api;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatUILifecyclePredicates {
    private final Function2 creationPredicate;
    private final Function2 onRemoval;
    private final Function3 removalPredicate;
    private final Function2 stateBuilder;

    public /* synthetic */ CompatUILifecyclePredicates(Function2 function2, Function3 function3, Function2 function22, Function2 function23, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, function3, (i & 4) != 0 ? new Function2() { // from class: com.android.wm.shell.compatui.api.CompatUILifecyclePredicates.1
            @Override // kotlin.jvm.functions.Function2
            public final Void invoke(CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState) {
                return null;
            }
        } : function22, (i & 8) != 0 ? new CompatUILifecyclePredicates$$ExternalSyntheticLambda0() : function23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState) {
        return Unit.INSTANCE;
    }

    public final Function2 getCreationPredicate() {
        return this.creationPredicate;
    }

    public final Function2 getOnRemoval() {
        return this.onRemoval;
    }

    public final Function3 getRemovalPredicate() {
        return this.removalPredicate;
    }

    public final Function2 getStateBuilder() {
        return this.stateBuilder;
    }

    public CompatUILifecyclePredicates(Function2 function2, Function3 function3, Function2 function22, Function2 function23) {
        this.creationPredicate = function2;
        this.removalPredicate = function3;
        this.stateBuilder = function22;
        this.onRemoval = function23;
    }
}
