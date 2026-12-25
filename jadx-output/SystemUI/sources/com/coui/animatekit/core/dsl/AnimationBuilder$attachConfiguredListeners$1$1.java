package com.coui.animatekit.core.dsl;

import com.coui.animatekit.core.context.AnimationContext;
import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.listener.OnEndListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimationBuilder$attachConfiguredListeners$1$1 implements OnEndListener {
    public /* synthetic */ Function1 $cb;
    public /* synthetic */ AnimationContext $context;

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public void onCancel(OplusAnimator oplusAnimator, int i) {
        OnEndListener.DefaultImpls.onCancel(this, oplusAnimator, i);
    }

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public final void onEnd(OplusAnimator oplusAnimator, final boolean z) {
        AnimationContext animationContext = this.$context;
        final Function1 function1 = this.$cb;
        animationContext.runOnContext(new Function0() { // from class: com.coui.animatekit.core.dsl.AnimationBuilder$attachConfiguredListeners$1$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                function1.invoke(Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public void onLogicEnd(OplusAnimator oplusAnimator) {
        OnEndListener.DefaultImpls.onLogicEnd(this, oplusAnimator);
    }
}
