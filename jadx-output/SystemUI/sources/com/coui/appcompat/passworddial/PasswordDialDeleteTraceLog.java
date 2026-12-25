package com.coui.appcompat.passworddial;

import android.graphics.drawable.Drawable;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.passworddial.key.PasswordDialIconKeyView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialDeleteTraceLog {
    public static final PasswordDialDeleteTraceLog INSTANCE = new PasswordDialDeleteTraceLog();
    public static final String TAG = "PasswordDialDelete";

    public static String visibilityName(int i) {
        return i != 0 ? i != 4 ? i != 8 ? String.valueOf(i) : "GONE" : "INVISIBLE" : "VISIBLE";
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x000d, code lost:
    
        r2 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean hasBlockingAncestor(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r2 = r3.getParent()
            boolean r3 = r2 instanceof android.view.View
            r0 = 0
            if (r3 == 0) goto Lc
            android.view.View r2 = (android.view.View) r2
            goto Ld
        Lc:
            r2 = r0
        Ld:
            if (r2 == 0) goto L2c
            int r3 = r2.getVisibility()
            if (r3 != 0) goto L2a
            float r3 = r2.getAlpha()
            r1 = 0
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto L1f
            goto L2a
        L1f:
            android.view.ViewParent r2 = r2.getParent()
            boolean r3 = r2 instanceof android.view.View
            if (r3 == 0) goto Lc
            android.view.View r2 = (android.view.View) r2
            goto Ld
        L2a:
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.PasswordDialDeleteTraceLog.hasBlockingAncestor(android.view.View):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a2, code lost:
    
        r10 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String hostState(android.view.View r10) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.PasswordDialDeleteTraceLog.hostState(android.view.View):java.lang.String");
    }

    public final void i(String str) {
        COUILog.i(TAG, str);
    }

    public final String keyState(PasswordDialIconKeyView passwordDialIconKeyView) {
        if (passwordDialIconKeyView == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("vis=");
        PasswordDialDeleteTraceLog passwordDialDeleteTraceLog = INSTANCE;
        int visibility = passwordDialIconKeyView.getVisibility();
        passwordDialDeleteTraceLog.getClass();
        sb2.append(visibilityName(visibility));
        sb2.append(",alpha=");
        sb2.append(passwordDialIconKeyView.getAlpha());
        sb2.append(",imageAlpha=");
        sb2.append(passwordDialIconKeyView.getImageAlpha());
        sb.append(sb2.toString());
        StringBuilder sb3 = new StringBuilder(",drawableAlpha=");
        Drawable drawable = passwordDialIconKeyView.getDrawable();
        sb3.append(drawable != null ? Integer.valueOf(drawable.getAlpha()) : "null");
        sb3.append(",pressed=");
        sb3.append(passwordDialIconKeyView.isPressed());
        sb.append(sb3.toString());
        sb.append(",enabled=" + passwordDialIconKeyView.isEnabled() + ",clickable=" + passwordDialIconKeyView.isClickable() + ",shown=" + passwordDialIconKeyView.isShown());
        StringBuilder sb4 = new StringBuilder(",attached=");
        sb4.append(passwordDialIconKeyView.isAttachedToWindow());
        sb4.append(",laidOut=");
        sb4.append(passwordDialIconKeyView.isLaidOut());
        sb.append(sb4.toString());
        sb.append(",touchActive=" + passwordDialIconKeyView.isTouchInteractionActive$coui_support_passworddial_release());
        sb.append(",motionActive=" + passwordDialIconKeyView.isTouchMotionAffectingLayout$coui_support_passworddial_release());
        sb.append(",lightCycle=" + passwordDialIconKeyView.isPressLightCycleActive$coui_support_passworddial_release());
        sb.append(",tx=" + passwordDialIconKeyView.getTranslationX() + ",ty=" + passwordDialIconKeyView.getTranslationY() + ",size=" + passwordDialIconKeyView.getWidth() + 'x' + passwordDialIconKeyView.getHeight());
        return sb.toString();
    }
}
