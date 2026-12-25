package com.oplus.systemui.toast;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSystemUIToast$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSystemUIToast f$0;
    public /* synthetic */ OplusToastLayout f$1;

    public /* synthetic */ OplusSystemUIToast$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                OplusSystemUIToast oplusSystemUIToast = this.f$0;
                OplusToastLayout oplusToastLayout = this.f$1;
                if (((Integer) obj).intValue() == 0) {
                    oplusToastLayout.setVisibilityChangedListener(null);
                    Animator animator = oplusSystemUIToast.mInAnimator;
                    if (animator != null) {
                        animator.start();
                        break;
                    }
                }
                break;
            default:
                OplusSystemUIToast oplusSystemUIToast2 = this.f$0;
                OplusToastLayout oplusToastLayout2 = this.f$1;
                int lineCount = oplusSystemUIToast2.mTextView.getLineCount();
                oplusSystemUIToast2.mToastcontainer.setBackground(oplusSystemUIToast2.mToastBlurHelper.applyBackground(oplusSystemUIToast2.mToastcontainer, (Drawable) obj, lineCount));
                oplusToastLayout2.mMotionBlurEnable = oplusSystemUIToast2.mToastMotionBlurEnabled;
                oplusToastLayout2.mDrawableShowListener = null;
                break;
        }
    }
}
