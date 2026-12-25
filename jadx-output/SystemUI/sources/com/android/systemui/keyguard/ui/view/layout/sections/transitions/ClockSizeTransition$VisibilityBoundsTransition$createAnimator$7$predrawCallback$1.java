package com.android.systemui.keyguard.ui.view.layout.sections.transitions;

import com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$predrawCallback$1 extends FunctionReferenceImpl implements Function4 {
    final /* synthetic */ ClockSizeTransition.VisibilityBoundsTransition.Target $from;
    final /* synthetic */ ClockSizeTransition.VisibilityBoundsTransition.Target $to;
    final /* synthetic */ ClockSizeTransition.VisibilityBoundsTransition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$predrawCallback$1(ClockSizeTransition.VisibilityBoundsTransition visibilityBoundsTransition, ClockSizeTransition.VisibilityBoundsTransition.Target target, ClockSizeTransition.VisibilityBoundsTransition.Target target2) {
        super(4, Intrinsics.Kotlin.class, "assignAnimValues", "createAnimator$assignAnimValues(Lcom/android/systemui/keyguard/ui/view/layout/sections/transitions/ClockSizeTransition$VisibilityBoundsTransition;Lcom/android/systemui/keyguard/ui/view/layout/sections/transitions/ClockSizeTransition$VisibilityBoundsTransition$Target;Lcom/android/systemui/keyguard/ui/view/layout/sections/transitions/ClockSizeTransition$VisibilityBoundsTransition$Target;Ljava/lang/String;FLjava/lang/Integer;Z)V", 0);
        this.this$0 = visibilityBoundsTransition;
        this.$from = target;
        this.$to = target2;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        ClockSizeTransition.VisibilityBoundsTransition.createAnimator$assignAnimValues(this.this$0, this.$from, this.$to, (String) obj, ((Number) obj2).floatValue(), (Integer) obj3, zBooleanValue);
        return Unit.INSTANCE;
    }
}
