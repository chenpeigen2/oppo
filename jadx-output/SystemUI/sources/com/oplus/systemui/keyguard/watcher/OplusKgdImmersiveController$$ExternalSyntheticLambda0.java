package com.oplus.systemui.keyguard.watcher;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusKgdImmersiveController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKgdImmersiveController f$0;

    public /* synthetic */ OplusKgdImmersiveController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        int i2 = 0;
        int i3 = 1;
        OplusKgdImmersiveController oplusKgdImmersiveController = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                oplusKgdImmersiveController.onMusicLockEnterAnimationFinished();
                break;
            case 2:
                break;
            case 3:
                COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.3f));
                cOUISpringAnimation.setMinimumVisibleChange(0.001f);
                OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1 oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1 = new OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1(i2);
                oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1.this$0 = oplusKgdImmersiveController;
                VarHandle.storeStoreFence();
                cOUISpringAnimation.addUpdateListener(oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1);
                OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2 oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2 = new OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2(i2);
                oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2.this$0 = oplusKgdImmersiveController;
                VarHandle.storeStoreFence();
                cOUISpringAnimation.addEndListener(oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2);
                break;
            case 4:
                COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
                cOUISpringAnimation2.setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.3f));
                cOUISpringAnimation2.setMinimumVisibleChange(0.001f);
                OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1 oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$12 = new OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1(i3);
                oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$12.this$0 = oplusKgdImmersiveController;
                VarHandle.storeStoreFence();
                cOUISpringAnimation2.addUpdateListener(oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$12);
                OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2 oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$22 = new OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2(i3);
                oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$22.this$0 = oplusKgdImmersiveController;
                VarHandle.storeStoreFence();
                cOUISpringAnimation2.addEndListener(oplusKgdImmersiveController$immersiveAlphaAnimation$2$1$22);
                break;
            case 5:
                oplusKgdImmersiveController.releaseMaskViewSurface();
                oplusKgdImmersiveController.clearCropBitmap(false);
                break;
            case 6:
                oplusKgdImmersiveController.clearStaleMusicImmersiveState(true);
                break;
            default:
                oplusKgdImmersiveController.releaseAppSleepScreenshot();
                break;
        }
        return Unit.INSTANCE;
    }
}
