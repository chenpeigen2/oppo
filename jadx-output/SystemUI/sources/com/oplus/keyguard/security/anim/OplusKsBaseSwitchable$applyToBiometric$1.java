package com.oplus.keyguard.security.anim;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKsBaseSwitchable$applyToBiometric$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKsBaseSwitchable this$0;

    public /* synthetic */ OplusKsBaseSwitchable$applyToBiometric$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                OplusKsBaseSwitchable oplusKsBaseSwitchable = this.this$0;
                View view = oplusKsBaseSwitchable.messageView;
                if (view != null) {
                    view.setTranslationY((1.0f - f) * 258.0f);
                }
                View view2 = oplusKsBaseSwitchable.messageView;
                if (view2 != null) {
                    view2.setAlpha(f);
                    break;
                }
                break;
            case 1:
                OplusKsBaseSwitchable oplusKsBaseSwitchable2 = this.this$0;
                View view3 = oplusKsBaseSwitchable2.showPwdView;
                if (view3 != null) {
                    view3.setTranslationY((1.0f - f) * 258.0f);
                }
                View view4 = oplusKsBaseSwitchable2.showPwdView;
                if (view4 != null) {
                    view4.setAlpha(f);
                    break;
                }
                break;
            case 2:
                OplusKsBaseSwitchable oplusKsBaseSwitchable3 = this.this$0;
                View view5 = oplusKsBaseSwitchable3.messageView;
                if (view5 != null) {
                    view5.setTranslationY((1.0f - f) * 258.0f);
                }
                View view6 = oplusKsBaseSwitchable3.messageView;
                if (view6 != null) {
                    view6.setAlpha(f);
                    break;
                }
                break;
            default:
                OplusKsBaseSwitchable oplusKsBaseSwitchable4 = this.this$0;
                View view7 = oplusKsBaseSwitchable4.showPwdView;
                if (view7 != null) {
                    view7.setTranslationY((1.0f - f) * 258.0f);
                }
                View view8 = oplusKsBaseSwitchable4.showPwdView;
                if (view8 != null) {
                    view8.setAlpha(f);
                    break;
                }
                break;
        }
    }
}
