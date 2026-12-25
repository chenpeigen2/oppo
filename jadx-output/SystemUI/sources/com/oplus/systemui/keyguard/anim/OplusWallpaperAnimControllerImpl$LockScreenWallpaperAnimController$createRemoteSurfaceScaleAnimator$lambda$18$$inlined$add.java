package com.oplus.systemui.keyguard.anim;

import android.animation.Animator;
import android.util.Log;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$createRemoteSurfaceScaleAnimator$lambda$18$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ int $animType$inlined;
    public /* synthetic */ Ref$BooleanRef $cancel$inlined;
    public /* synthetic */ Ref$BooleanRef $cancel$inlined$1;
    public /* synthetic */ OplusWallpaperAnimControllerImpl this$0;
    public /* synthetic */ OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController this$1$inlined;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.$cancel$inlined$1.element = true;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->lockScreenWallpaperScaleAnimation cancel");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->lockScreenWallpaperScaleAnimation end");
        }
        if (!this.$cancel$inlined.element && ((i = this.$animType$inlined) == 1 || i == 2)) {
            BuildersKt.launch$default(this.this$0.getWallpaperAnimScope(), Dispatchers.getIO(), null, new OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$createRemoteSurfaceScaleAnimator$1$2$2(this.this$0, this.this$1$inlined, null), 2);
            OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController lockScreenWallpaperAnimController = this.this$1$inlined;
            OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(lockScreenWallpaperAnimController, lockScreenWallpaperAnimController.getCurScale(), "anim_end", false, false, 60);
        }
        KeyguardThreadUtil.Companion.getClass();
        KeyguardThreadUtil.Companion.setKgdAnimUADState(8, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        KeyguardThreadUtil.Companion.getClass();
        KeyguardThreadUtil.Companion.setKgdAnimUADState(8, true);
    }
}
