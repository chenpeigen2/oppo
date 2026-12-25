package com.coui.animatekit.core.context;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.coui.animatekit.core.context.IAnimationContext;
import com.coui.animatekit.core.property.IAnimatedProperty;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AnimationContext implements IAnimationContext {
    private final Handler handler;
    private final Looper looper;
    public static final Companion Companion = new Companion();
    private static final Lazy mainCached$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.animatekit.core.context.AnimationContext$Companion$mainCached$2
        @Override // kotlin.jvm.functions.Function0
        public final AnimationContext invoke() {
            return new AnimationContext(Looper.getMainLooper());
        }
    });
    private static final ConcurrentHashMap<Looper, AnimationContext> byLooper = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final AnimationContext getMainCached() {
            return (AnimationContext) AnimationContext.mainCached$delegate.getValue();
        }

        public final AnimationContext create(Looper looper) {
            Object objPutIfAbsent;
            if (Looper.getMainLooper() == looper) {
                return getMainCached();
            }
            ConcurrentHashMap concurrentHashMap = AnimationContext.byLooper;
            Object animationContext = concurrentHashMap.get(looper);
            if (animationContext == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(looper, (animationContext = new AnimationContext(looper)))) != null) {
                animationContext = objPutIfAbsent;
            }
            return (AnimationContext) animationContext;
        }

        public final AnimationContext createForHandlerThread(HandlerThread handlerThread) {
            return create(handlerThread.getLooper());
        }

        public final AnimationContext currentThread() {
            if (Looper.myLooper() == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("AnimationContext.currentThread requires a looper thread");
                return null;
            }
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            return create(looperMyLooper);
        }

        public final AnimationContext main() {
            return getMainCached();
        }
    }

    public AnimationContext(Looper looper) {
        this.looper = looper;
        this.handler = new Handler(looper);
    }

    public static final AnimationContext create(Looper looper) {
        return Companion.create(looper);
    }

    public static final AnimationContext createForHandlerThread(HandlerThread handlerThread) {
        return Companion.createForHandlerThread(handlerThread);
    }

    public static final AnimationContext currentThread() {
        return Companion.currentThread();
    }

    public static final AnimationContext main() {
        return Companion.main();
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    @Override // com.coui.animatekit.core.context.IAnimationContext
    public <T> IAnimatedProperty replaceProperty(IAnimatedProperty iAnimatedProperty) {
        return IAnimationContext.DefaultImpls.replaceProperty(this, iAnimatedProperty);
    }

    @Override // com.coui.animatekit.core.context.IAnimationContext
    public void runOnContext(Function0 function0) {
        if (Looper.myLooper() == this.looper) {
            function0.invoke();
            return;
        }
        Handler handler = this.handler;
        AnimationContext$$ExternalSyntheticLambda0 animationContext$$ExternalSyntheticLambda0 = new AnimationContext$$ExternalSyntheticLambda0();
        animationContext$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        handler.post(animationContext$$ExternalSyntheticLambda0);
    }

    @Override // com.coui.animatekit.core.context.IAnimationContext
    public void runOnContext(Function0 function0, Function1 function1) {
        IAnimationContext.DefaultImpls.runOnContext(this, function0, function1);
    }
}
