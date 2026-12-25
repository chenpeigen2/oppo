package com.coui.animatekit.core.context;

import com.coui.animatekit.core.property.IAnimatedProperty;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IAnimationContext {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class DefaultImpls {
        public static <T> IAnimatedProperty replaceProperty(IAnimationContext iAnimationContext, IAnimatedProperty iAnimatedProperty) {
            return null;
        }

        public static void runOnContext(IAnimationContext iAnimationContext, Function0 function0, Function1 function1) {
            iAnimationContext.runOnContext(function0);
        }
    }

    <T> IAnimatedProperty replaceProperty(IAnimatedProperty iAnimatedProperty);

    void runOnContext(Function0 function0);

    void runOnContext(Function0 function0, Function1 function1);
}
