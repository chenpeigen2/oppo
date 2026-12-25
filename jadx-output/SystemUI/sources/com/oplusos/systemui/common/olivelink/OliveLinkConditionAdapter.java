package com.oplusos.systemui.common.olivelink;

import com.innopeaktech.olivelink.server_1_18.OliveLink;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OliveLinkConditionAdapter implements Condition {
    private final OliveLink.Condition condition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.olivelink.OliveLinkConditionAdapter$registerChangeListener$1, reason: invalid class name */
    public final class AnonymousClass1 implements OliveLink.ValueChangeListener {
        public /* synthetic */ Function0 $listener;

        public final void onValueChanged(Object obj, OliveLink.Property property) {
            this.$listener.invoke();
        }
    }

    public OliveLinkConditionAdapter(OliveLink.Condition condition) {
        this.condition = condition;
    }

    @Override // com.oplusos.systemui.common.olivelink.Condition
    public boolean get() {
        return this.condition.get();
    }

    @Override // com.oplusos.systemui.common.olivelink.Condition
    public void registerChangeListener(Object obj, Function0 function0) {
        OliveLink.Condition condition = this.condition;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$listener = function0;
        VarHandle.storeStoreFence();
        condition.registerChangeListener(obj, anonymousClass1);
    }

    @Override // com.oplusos.systemui.common.olivelink.Condition
    public void set(boolean z) {
        this.condition.set(z);
    }
}
