package com.oplus.systemui.plugins.qs.animator;

import com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class QSPanelExpandFraction$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        float f = this.f$0;
        QSPanelExpandFraction.ExpandedFractionChangeListener expandedFractionChangeListener = (QSPanelExpandFraction.ExpandedFractionChangeListener) obj;
        switch (i) {
            case 0:
                expandedFractionChangeListener.onFractionChanged(f);
                break;
            case 1:
                expandedFractionChangeListener.onFractionChanged(f);
                break;
            case 2:
                expandedFractionChangeListener.onBlurFractionEnd(f == 1.0f);
                break;
            default:
                expandedFractionChangeListener.onFractionEnd(f == 1.0f);
                break;
        }
        return Unit.INSTANCE;
    }
}
