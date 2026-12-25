package com.coui.animatekit.core.manager;

import com.coui.animatekit.core.engine.ComboAnimator;
import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.engine.OplusAnimatorSet;
import com.coui.animatekit.core.engine.PropertyAnimator;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class AnimationRegistryKt {
    public static final void registerAll(OplusAnimator oplusAnimator, AnimationRegistry animationRegistry, Object obj) {
        if (oplusAnimator instanceof PropertyAnimator ? true : oplusAnimator instanceof ComboAnimator) {
            animationRegistry.register(oplusAnimator, obj);
        } else if (oplusAnimator instanceof OplusAnimatorSet) {
            Iterator<T> it = ((OplusAnimatorSet) oplusAnimator).getChildren().iterator();
            while (it.hasNext()) {
                registerAll((OplusAnimator) it.next(), animationRegistry, obj);
            }
        }
    }
}
