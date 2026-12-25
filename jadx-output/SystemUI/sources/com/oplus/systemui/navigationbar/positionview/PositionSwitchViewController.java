package com.oplus.systemui.navigationbar.positionview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.views.NavigationBarTransitions;
import com.android.systemui.navigationbar.views.buttons.NearestTouchFrame;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.systemui.navigationbar.utils.NavBarScreenSizeHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PositionSwitchViewController implements NavigationBarTransitions.DarkIntensityListener, View.OnClickListener {
    public Context mContext;
    public boolean mIsAnimRunning;
    public boolean mIsDisableSwitchView;
    public PositionSwitchView mLeftSwitchView;
    public NearestTouchFrame mNavButtons;
    public PositionSwitchView mRightSwitchView;
    public static final Interpolator ANIMATION_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final Interpolator ALPHA_ANIMATION_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    private int getScreenWidth() {
        int rotation = this.mContext.getDisplay().getRotation();
        Rect screenRect = NavBarScreenSizeHelper.getInstance(this.mContext).getScreenRect(this.mContext);
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(rotation, "getScreenWidth rotation:", "  ,width:");
        sbM.append(screenRect.width());
        sbM.append("  ,height:");
        sbM.append(screenRect.height());
        LogUtil.i(LogUtil.TAG_NAVBAR, "PositionSwitchViewController", sbM.toString());
        return (rotation == 0 || rotation == 2) ? screenRect.width() : (rotation == 1 || rotation == 3) ? screenRect.height() : screenRect.width();
    }

    public final Animator alphaAnimation(final View view, final boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", z ? 1.0f : 0.0f, z ? 0.0f : 1.0f);
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("alphaAnimation(): hide = ", LogUtil.TAG_NAVBAR, "PositionSwitchViewController", z);
        }
        objectAnimatorOfFloat.setInterpolator(ALPHA_ANIMATION_INTERPOLATOR);
        objectAnimatorOfFloat.setDuration(283L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.navigationbar.positionview.PositionSwitchViewController.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (z) {
                    view.setVisibility(8);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                if (z) {
                    return;
                }
                view.setVisibility(0);
            }
        });
        return objectAnimatorOfFloat;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (this.mIsAnimRunning) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "PositionSwitchViewController", "don't perform onClick for the animation is running");
                return;
            }
            return;
        }
        if (id == R.id.switch_position_left) {
            startAnimation(this.mLeftSwitchView, this.mRightSwitchView, this.mNavButtons, true);
            NavBarSettingsValueProxy.setNavButtonsSwitchDirect(view.getContext(), 0);
            Context context = view.getContext();
            HashMap map = new HashMap();
            map.put("buttons_position_switch_direction", String.valueOf(0));
            OplusTrackProxyUtil.onCommon(context, "20082002", "buttons_position_switch_event", map);
            return;
        }
        if (id == R.id.switch_position_right) {
            startAnimation(this.mLeftSwitchView, this.mRightSwitchView, this.mNavButtons, false);
            NavBarSettingsValueProxy.setNavButtonsSwitchDirect(view.getContext(), 1);
            Context context2 = view.getContext();
            HashMap map2 = new HashMap();
            map2.put("buttons_position_switch_direction", String.valueOf(1));
            OplusTrackProxyUtil.onCommon(context2, "20082002", "buttons_position_switch_event", map2);
        }
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarTransitions.DarkIntensityListener
    public final void onDarkIntensity(float f) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "PositionSwitchViewController", "onDarkIntensity(): darkIntensity = " + f);
        }
        this.mLeftSwitchView.updateDarkness(f);
        this.mRightSwitchView.updateDarkness(f);
    }

    public void setVisible(boolean z) {
        this.mLeftSwitchView.setVisibility(z ? 8 : 0);
        this.mRightSwitchView.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startAnimation(android.view.View r8, android.view.View r9, android.view.View r10, boolean r11) {
        /*
            r7 = this;
            android.view.ViewPropertyAnimator r8 = r8.animate()
            r8.cancel()
            android.view.ViewPropertyAnimator r8 = r9.animate()
            r8.cancel()
            android.view.ViewPropertyAnimator r8 = r10.animate()
            r8.cancel()
            com.oplus.systemui.navigationbar.positionview.PositionSwitchView r8 = r7.mLeftSwitchView
            android.animation.Animator r8 = r7.alphaAnimation(r8, r11)
            com.oplus.systemui.navigationbar.positionview.PositionSwitchView r9 = r7.mRightSwitchView
            r10 = r11 ^ 1
            android.animation.Animator r9 = r7.alphaAnimation(r9, r10)
            com.android.systemui.navigationbar.views.buttons.NearestTouchFrame r0 = r7.mNavButtons
            int r0 = r0.getLayoutDirection()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L2f
            r0 = r1
            goto L30
        L2f:
            r0 = r2
        L30:
            com.android.systemui.navigationbar.views.buttons.NearestTouchFrame r3 = r7.mNavButtons
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3
            int r3 = r3.gravity
            r4 = 8388611(0x800003, float:1.1754948E-38)
            if (r3 != r4) goto L41
            r3 = r1
            goto L42
        L41:
            r3 = r2
        L42:
            if (r0 == 0) goto L57
            boolean r11 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r11 == 0) goto L54
            java.lang.String r11 = "PositionSwitchViewController"
            java.lang.String r0 = "translationXAnim: in RTL layout"
            java.lang.String r4 = "NavBar"
            com.oplusos.systemui.common.util.LogUtil.d(r4, r11, r0)
        L54:
            r3 = r3 ^ 1
            r11 = r10
        L57:
            int r10 = r7.getScreenWidth()
            com.android.systemui.navigationbar.views.buttons.NearestTouchFrame r0 = r7.mNavButtons
            int r0 = r0.getWidth()
            int r10 = r10 - r0
            android.content.Context r0 = r7.mContext
            android.content.res.Resources r0 = r0.getResources()
            r4 = 2131170477(0x7f0714ad, float:1.7955313E38)
            int r0 = r0.getDimensionPixelSize(r4)
            r4 = 2
            int r0 = r0 * r4
            int r10 = r10 - r0
            com.android.systemui.navigationbar.views.buttons.NearestTouchFrame r0 = r7.mNavButtons
            float r5 = r0.getTranslationX()
            if (r11 == 0) goto L81
            if (r3 == 0) goto L7e
        L7c:
            r10 = r2
            goto L7f
        L7e:
            int r10 = -r10
        L7f:
            float r10 = (float) r10
            goto L84
        L81:
            if (r3 == 0) goto L7c
            goto L7f
        L84:
            float[] r11 = new float[r4]
            r11[r2] = r5
            r11[r1] = r10
            java.lang.String r10 = "translationX"
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofFloat(r0, r10, r11)
            android.view.animation.Interpolator r11 = com.oplus.systemui.navigationbar.positionview.PositionSwitchViewController.ANIMATION_INTERPOLATOR
            r10.setInterpolator(r11)
            r5 = 350(0x15e, double:1.73E-321)
            r10.setDuration(r5)
            android.animation.AnimatorSet r11 = new android.animation.AnimatorSet
            r11.<init>()
            r0 = 3
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            r0[r2] = r8
            r0[r1] = r9
            r0[r4] = r10
            r11.playTogether(r0)
            com.oplus.systemui.navigationbar.positionview.PositionSwitchViewController$1 r8 = new com.oplus.systemui.navigationbar.positionview.PositionSwitchViewController$1
            r8.<init>()
            r11.addListener(r8)
            r11.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.positionview.PositionSwitchViewController.startAnimation(android.view.View, android.view.View, android.view.View, boolean):void");
    }
}
