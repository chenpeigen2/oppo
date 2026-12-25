package com.oplus.systemui.biometrics.finger.udfps;

import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFingerprintUiMech$fadeInAnimationDrawableListener$1 implements OplusAnimationDrawable.OnAnimationDrawableListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    public /* synthetic */ OnScreenFingerprintUiMech$fadeInAnimationDrawableListener$1(int i) {
        this.$r8$classId = i;
    }

    private final void onAnimationDrawableStop$com$oplus$systemui$biometrics$finger$udfps$OnScreenFingerprintUiMech$fadeOutAnimationDrawableListener$1() {
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.OnAnimationDrawableListener
    public final void onAnimationDrawableEnd() {
        switch (this.$r8$classId) {
            case 0:
                OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
                onScreenFingerprintUiMech.restoreIconDrawable(true);
                OnScreenFingerprintUiMech.updateFpIconAlpha$default(onScreenFingerprintUiMech);
                KgdLogUtil.i("OnScreenFingerprintUiMech", "FadeIn Animation, end");
                OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_DIMLAYER);
                break;
            case 1:
                KgdLogUtil.i("OnScreenFingerprintUiMech", "FadeOut Animation, end");
                this.this$0.fadeOutFlag = true;
                break;
            default:
                KgdLogUtil.i("OnScreenFingerprintUiMech", "Pressed Animation, end");
                OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0;
                OnScreenFingerprintUiMech.access$onPressedAnimEnd(onScreenFingerprintUiMech2);
                if (onScreenFingerprintUiMech2.pressedAnimDrawable != null) {
                    OplusAnimationDrawable oplusAnimationDrawable = onScreenFingerprintUiMech2.pressedAnimDrawable;
                    if ((oplusAnimationDrawable != null ? oplusAnimationDrawable.getOptions() : null) != null) {
                        onScreenFingerprintUiMech2.fadeOutFlag = false;
                        OnScreenFingerprintIcon onScreenFingerprintIcon = onScreenFingerprintUiMech2.fpIcon;
                        if (onScreenFingerprintIcon != null) {
                            onScreenFingerprintIcon.setImageDrawable(onScreenFingerprintUiMech2.imMobileDrawable);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.OnAnimationDrawableListener
    public final void onAnimationDrawableStart() {
        switch (this.$r8$classId) {
            case 0:
                KgdLogUtil.i("OnScreenFingerprintUiMech", "FadeIn Animation, start");
                break;
            case 1:
                KgdLogUtil.i("OnScreenFingerprintUiMech", "FadeOut Animation, start");
                break;
            default:
                KgdLogUtil.i("OnScreenFingerprintUiMech", "Pressed Animation, start");
                break;
        }
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.OnAnimationDrawableListener
    public final void onAnimationDrawableStop() {
        switch (this.$r8$classId) {
            case 0:
                OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
                OnScreenFingerprintIcon onScreenFingerprintIcon = onScreenFingerprintUiMech.fpIcon;
                if (onScreenFingerprintIcon != null) {
                    onScreenFingerprintIcon.setImageDrawable(onScreenFingerprintUiMech.imMobileDrawable);
                }
                KgdLogUtil.i("OnScreenFingerprintUiMech", "FadeIn Animation, stop");
                break;
            case 1:
                break;
            default:
                KgdLogUtil.i("OnScreenFingerprintUiMech", "Pressed Animation, stop");
                OnScreenFingerprintUiMech.access$onPressedAnimEnd(this.this$0);
                break;
        }
    }
}
