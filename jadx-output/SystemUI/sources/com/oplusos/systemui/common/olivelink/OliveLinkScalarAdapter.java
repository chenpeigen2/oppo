package com.oplusos.systemui.common.olivelink;

import com.innopeaktech.olivelink.server_1_18.OliveLink;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OliveLinkScalarAdapter implements Scalar {
    private final OliveLink.Scalar<Number> scalar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.olivelink.OliveLinkScalarAdapter$registerChangeListener$1, reason: invalid class name */
    public final class AnonymousClass1 implements OliveLink.ValueChangeListener {
        public /* synthetic */ Function0 $listener;

        public final void onValueChanged(Object obj, OliveLink.Property property) {
            this.$listener.invoke();
        }
    }

    public OliveLinkScalarAdapter(OliveLink.Scalar<Number> scalar) {
        this.scalar = scalar;
    }

    @Override // com.oplusos.systemui.common.olivelink.Scalar
    public Number get() {
        return this.scalar.get();
    }

    @Override // com.oplusos.systemui.common.olivelink.Scalar
    public void registerChangeListener(Object obj, Function0 function0) {
        OliveLink.Scalar<Number> scalar = this.scalar;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$listener = function0;
        VarHandle.storeStoreFence();
        scalar.registerChangeListener(obj, anonymousClass1);
    }

    @Override // com.oplusos.systemui.common.olivelink.Scalar
    public void set(Number number) {
        this.scalar.set(number);
    }
}
