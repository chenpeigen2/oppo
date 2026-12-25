package com.coui.animatekit.core.engine;

import com.coui.animatekit.core.context.IAnimationContext;
import com.coui.animatekit.core.property.IAnimatedProperty;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusAnimatorSet extends OplusAnimator {
    private final List<OplusAnimator> children;

    public OplusAnimatorSet(OplusAnimator... oplusAnimatorArr) {
        this((List<? extends OplusAnimator>) ArraysKt___ArraysKt.toList(oplusAnimatorArr));
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public void attachContext(IAnimationContext iAnimationContext) {
        super.attachContext(iAnimationContext);
        Iterator<T> it = getChildren().iterator();
        while (it.hasNext()) {
            ((OplusAnimator) it.next()).attachContext(iAnimationContext);
        }
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public void attachDebugTrace(String str, String str2, String str3, String str4) {
        super.attachDebugTrace(str, str2, str3, str4);
        Iterator<T> it = getChildren().iterator();
        while (it.hasNext()) {
            ((OplusAnimator) it.next()).attachDebugTrace(str, str2, str3, str4);
        }
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public IAnimatedProperty getAnimatedProperty() {
        throw new UnsupportedOperationException("AnimatorSet does not support animated property");
    }

    public List<OplusAnimator> getChildren() {
        return this.children;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusAnimatorSet(List<? extends OplusAnimator> list) {
        this.children = list;
    }
}
