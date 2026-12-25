package com.coui.appcompat.animation.dynamicanimation;

import com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIRtAnimationHandler extends COUIAnimationHandler {
    public static final ThreadLocal sAnimatorHandler = new ThreadLocal();

    public static COUIRtAnimationHandler getInstance() {
        ThreadLocal threadLocal = sAnimatorHandler;
        if (threadLocal.get() == null) {
            threadLocal.set(new COUIRtAnimationHandler());
        }
        return (COUIRtAnimationHandler) threadLocal.get();
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler
    public final void addAnimationFrameCallback(COUIDynamicAnimation cOUIDynamicAnimation) {
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler
    public final void removeCallback(COUIDynamicAnimation cOUIDynamicAnimation) {
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler
    public /* bridge */ /* synthetic */ void setProvider(COUIAnimationHandler.AnimationFrameCallbackProvider animationFrameCallbackProvider) {
        super.setProvider(animationFrameCallbackProvider);
    }
}
