package com.oplus.systemui.qs.base.springtransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class IntTransitionProperty extends TransitionProperty {
    public IntTransitionProperty(IIntTarget iIntTarget, int i) {
        super(iIntTarget, Integer.valueOf(i));
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public Integer getValue() {
        IIntTarget iIntTarget = (IIntTarget) getTargetObject();
        return Integer.valueOf(iIntTarget != null ? iIntTarget.get() : ((Number) getInvalidValue()).intValue());
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public final void onTransitionEnd(boolean z) {
    }

    public void setValue(int i) {
        IIntTarget iIntTarget = (IIntTarget) getTargetObject();
        if (iIntTarget != null) {
            iIntTarget.set(i);
        }
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        setValue(((Number) obj).intValue());
    }
}
