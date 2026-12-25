package com.coui.appcompat.passworddial.gesture;

import android.view.View;
import com.coui.appcompat.passworddial.key.PasswordDialIconKeyView;
import com.coui.appcompat.passworddial.key.PasswordDialKeyPivot;
import com.coui.appcompat.passworddial.key.PasswordDialKeyView;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialKeyRevealHelper {
    public static final Companion Companion = new Companion();
    public float blurRadiusPx;
    public final float density;
    public float scaleFrom;
    public final boolean blurRevealEnabled = UIUtil.confirmLevelAnim(AnimLevel.MID_END);
    private final Map<View, Float> appliedBlurRadius = new LinkedHashMap();
    public float scaleTo = 1.0f;
    public float deformAmount = 0.06f;
    public float lightPeakIntensity = 0.55f;
    public boolean renderBlurAllowed = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialKeyRevealHelper(float f) {
        this.density = f;
        refreshParams();
    }

    public static float computeProgressFromTranslationY(float f, int i) {
        if (i <= 0) {
            return 1.0f;
        }
        float f2 = i;
        return RangesKt___RangesKt.coerceIn(1.0f - (RangesKt___RangesKt.coerceIn(f, 0.0f, f2) / f2), 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void apply(android.view.View r8, float r9, boolean r10, int r11) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.gesture.PasswordDialKeyRevealHelper.apply(android.view.View, float, boolean, int):void");
    }

    public final void clearRevealBlur(View view) {
        if (this.appliedBlurRadius.containsKey(view)) {
            this.appliedBlurRadius.remove(view);
            view.setRenderEffect(null);
        }
    }

    public final void prepareForPress(View view) {
        view.setAlpha(1.0f);
        PasswordDialKeyPivot passwordDialKeyPivot = PasswordDialKeyPivot.INSTANCE;
        float f = this.scaleTo;
        passwordDialKeyPivot.applyCenteredScale(view, f, f);
        clearRevealBlur(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshParams() {
        /*
            r3 = this;
            com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveParamsHolder r0 = com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveParamsHolder.INSTANCE
            com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveParams r0 = r0.get()
            float r1 = r0.getKeyRevealScaleFrom()
            r3.scaleFrom = r1
            float r1 = r0.getKeyRevealScaleTo()
            r3.scaleTo = r1
            float r1 = r0.getKeyRevealDeformAmount()
            r3.deformAmount = r1
            float r1 = r0.getKeyRevealBlurRadiusDp()
            float r2 = r3.density
            float r1 = r1 * r2
            r3.blurRadiusPx = r1
            float r0 = r0.getKeyRevealLightPeakIntensity()
            r3.lightPeakIntensity = r0
            boolean r0 = r3.blurRevealEnabled
            if (r0 == 0) goto L3d
            com.coui.appcompat.COUIMaterialEffect r0 = com.coui.appcompat.COUIMaterialEffect.INSTANCE
            boolean r0 = com.coui.appcompat.COUIEffectVersionUtil.isMaterialVersion()
            if (r0 == 0) goto L3b
            com.coui.appcompat.uiutil.AnimLevel r0 = com.coui.appcompat.uiutil.AnimLevel.MID_END
            boolean r0 = com.coui.appcompat.uiutil.UIUtil.confirmLevelAnim(r0)
            if (r0 != 0) goto L3d
        L3b:
            r0 = 1
            goto L3e
        L3d:
            r0 = 0
        L3e:
            r3.renderBlurAllowed = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.gesture.PasswordDialKeyRevealHelper.refreshParams():void");
    }

    public final void release() {
        this.appliedBlurRadius.clear();
    }

    public final void resetToResting(View view) {
        view.setAlpha(1.0f);
        boolean z = view instanceof PasswordDialKeyView;
        if (!(z ? ((PasswordDialKeyView) view).isTouchMotionAffectingLayout$coui_support_passworddial_release() : view instanceof PasswordDialIconKeyView ? ((PasswordDialIconKeyView) view).isTouchMotionAffectingLayout$coui_support_passworddial_release() : false)) {
            PasswordDialKeyPivot passwordDialKeyPivot = PasswordDialKeyPivot.INSTANCE;
            float f = this.scaleTo;
            passwordDialKeyPivot.applyCenteredScale(view, f, f);
        }
        clearRevealBlur(view);
        float f2 = this.lightPeakIntensity;
        if (z) {
            ((PasswordDialKeyView) view).applyChainRevealLight$coui_support_passworddial_release(1.0f, f2);
        } else if (view instanceof PasswordDialIconKeyView) {
            ((PasswordDialIconKeyView) view).applyChainRevealLight$coui_support_passworddial_release(1.0f, f2);
        }
    }
}
