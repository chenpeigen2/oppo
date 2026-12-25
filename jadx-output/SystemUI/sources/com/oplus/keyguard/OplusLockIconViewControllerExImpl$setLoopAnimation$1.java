package com.oplus.keyguard;

import com.android.keyguard.OplusLockIconView;
import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLockIconViewControllerExImpl$setLoopAnimation$1 implements OplusAnimationDrawable.OnAnimationDrawableListener {
    public /* synthetic */ int $curIndex;
    public /* synthetic */ int $state;
    public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.OnAnimationDrawableListener
    public final void onAnimationDrawableEnd() {
        OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
        if (this.$state == 2) {
            KgdLogUtil.i("OplusLockIconViewController", "onAnimationDrawableEnd, set loop");
            OplusLockIconViewControllerExImpl.access$createLoopAnimation(oplusLockIconViewControllerExImpl, this.$curIndex);
            OplusAnimationDrawable oplusAnimationDrawable = oplusLockIconViewControllerExImpl.newAnim;
            if (oplusAnimationDrawable != null) {
                OplusLockIconView oplusLockIconView = oplusLockIconViewControllerExImpl.lockIconView;
                if (oplusLockIconView != null) {
                    oplusLockIconView.setImageDrawable(oplusAnimationDrawable);
                }
                oplusAnimationDrawable.start();
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.OnAnimationDrawableListener
    public final void onAnimationDrawableStart() {
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.OnAnimationDrawableListener
    public final void onAnimationDrawableStop() {
    }
}
