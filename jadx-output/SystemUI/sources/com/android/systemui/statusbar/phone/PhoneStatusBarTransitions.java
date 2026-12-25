package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.oplusos.systemui.navigationbar.OplusBarBackgroundDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PhoneStatusBarTransitions extends BarTransitions {
    public Animator mCurrentAnimation;
    public float mIconAlphaWhenOpaque;
    public boolean mIsHeadsUp;
    public View mStartSide;
    public View mStatusIcons;

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyMode(int r12, boolean r13) {
        /*
            r11 = this;
            float r0 = r11.mIconAlphaWhenOpaque
            android.view.View r1 = r11.mStartSide
            if (r1 != 0) goto L7
            return
        L7:
            boolean r1 = r11.mIsHeadsUp
            r2 = 0
            r3 = 3
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 6
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L1e
            if (r12 == r7) goto L1c
            if (r12 == r6) goto L1c
            if (r12 == 0) goto L1c
            if (r12 == r5) goto L1c
        L1a:
            r1 = r0
            goto L2d
        L1c:
            r1 = r4
            goto L2d
        L1e:
            if (r12 == r3) goto L2c
            if (r12 != r5) goto L23
            goto L2c
        L23:
            if (r12 == r7) goto L1c
            if (r12 == r6) goto L1c
            if (r12 == 0) goto L1c
            if (r12 == r5) goto L1c
            goto L1a
        L2c:
            r1 = r2
        L2d:
            if (r12 == r3) goto L3d
            if (r12 != r5) goto L32
            goto L3d
        L32:
            if (r12 == r7) goto L3b
            if (r12 == r6) goto L3b
            if (r12 == 0) goto L3b
            if (r12 == r5) goto L3b
            goto L3e
        L3b:
            r0 = r4
            goto L3e
        L3d:
            r0 = r2
        L3e:
            android.animation.Animator r2 = r11.mCurrentAnimation
            if (r2 == 0) goto L45
            r2.cancel()
        L45:
            if (r13 == 0) goto L87
            android.animation.AnimatorSet r13 = new android.animation.AnimatorSet
            r13.<init>()
            android.animation.Animator[] r2 = new android.animation.Animator[r6]
            android.view.View r4 = r11.mStartSide
            float r8 = r4.getAlpha()
            float[] r9 = new float[r6]
            r10 = 0
            r9[r10] = r8
            r9[r7] = r1
            java.lang.String r1 = "alpha"
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r4, r1, r9)
            r2[r10] = r4
            android.view.View r4 = r11.mStatusIcons
            float r8 = r4.getAlpha()
            float[] r6 = new float[r6]
            r6[r10] = r8
            r6[r7] = r0
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r4, r1, r6)
            r2[r7] = r0
            r13.playTogether(r2)
            if (r12 == r3) goto L7c
            if (r12 != r5) goto L81
        L7c:
            r0 = 1500(0x5dc, double:7.41E-321)
            r13.setDuration(r0)
        L81:
            r13.start()
            r11.mCurrentAnimation = r13
            return
        L87:
            android.view.View r12 = r11.mStartSide
            r12.setAlpha(r1)
            android.view.View r11 = r11.mStatusIcons
            r11.setAlpha(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.PhoneStatusBarTransitions.applyMode(int, boolean):void");
    }

    @Override // com.android.systemui.shared.statusbar.phone.BarTransitions
    public final OplusBarBackgroundDrawable getBarBackground(Context context, int i, View view) {
        return new OplusBarBackgroundDrawable(context, i, view);
    }

    @Override // com.android.systemui.shared.statusbar.phone.BarTransitions
    public final void onTransition(int i, int i2, boolean z) {
        applyModeBackground(i, i2, z);
        applyMode(i2, z);
    }
}
