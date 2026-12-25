package com.oplus.systemui.keyguard.presentation.view;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationLockIconView extends FrameLayout {
    public static final Companion Companion = new Companion();
    public static final String DRAWABLE_DEF_TYPE = "drawable";
    public static final String TAG = "PresentationLockIconView";
    private EffectiveAnimationView lockIcon;
    private Drawable lockedDrawable;
    private AnimationDrawable unlockingDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ PresentationLockIconView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFinishInflate() throws android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            super.onFinishInflate()
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            java.lang.String r1 = "SystemUi--Keyguard"
            java.lang.String r2 = "Keyguard"
            if (r0 == 0) goto L18
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r0 == 0) goto L18
            java.lang.String r0 = "PresentationLockIconView-->onFinishInflate"
            android.util.Log.d(r1, r0)
        L18:
            android.content.Context r0 = r11.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.content.Context r3 = r11.getContext()
            java.lang.String r3 = r3.getPackageName()
            r4 = 2131954129(0x7f1309d1, float:1.9544749E38)
            java.lang.String r4 = r0.getString(r4)
            r5 = 2131427556(0x7f0b00e4, float:1.8476732E38)
            int r5 = r0.getInteger(r5)
            r6 = 2131427557(0x7f0b00e5, float:1.8476734E38)
            int r6 = r0.getInteger(r6)
            com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView$Companion r7 = com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView.Companion
            r7.getClass()
            r7 = 1
            if (r6 == 0) goto L5d
            if (r6 == r7) goto L5a
            r8 = 2
            if (r6 == r8) goto L57
            r8 = 3
            if (r6 == r8) goto L54
            r8 = 4
            if (r6 == r8) goto L51
            goto L57
        L51:
            r8 = 42
            goto L5f
        L54:
            r8 = 20
            goto L5f
        L57:
            r8 = 33
            goto L5f
        L5a:
            r8 = 48
            goto L5f
        L5d:
            r8 = 64
        L5f:
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r9 == 0) goto L81
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r2 == 0) goto L81
            java.lang.String r2 = ", name="
            java.lang.String r9 = ", frames="
            java.lang.String r10 = "initDrawables: pkgName="
            java.lang.StringBuilder r2 = androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1.m(r10, r3, r2, r4, r9)
            java.lang.String r9 = ", rate="
            java.lang.String r10 = ", duration="
            androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0.m(r5, r6, r9, r10, r2)
            java.lang.String r6 = "PresentationLockIconView-->"
            com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0.m(r8, r6, r1, r2)
        L81:
            java.lang.String r1 = "PresentationLockIconView"
            r2 = 2131236109(0x7f08150d, float:1.808843E38)
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            r11.lockedDrawable = r2
            android.graphics.drawable.AnimationDrawable r2 = new android.graphics.drawable.AnimationDrawable
            r2.<init>()
            r11.unlockingDrawable = r2
            r2 = 0
            r6 = 0
        L95:
            if (r6 >= r5) goto Lcf
            java.lang.String r9 = "_"
            java.lang.String r9 = com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(r6, r4, r9)
            java.lang.String r10 = "drawable"
            int r9 = r0.getIdentifier(r9, r10, r3)
            if (r9 > 0) goto Lbf
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "can not find drawable, name="
            r9.<init>(r10)
            r9.append(r4)
            java.lang.String r10 = ", i="
            r9.append(r10)
            r9.append(r6)
            java.lang.String r9 = r9.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.w(r1, r9)
            goto Lcc
        Lbf:
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r9)
            if (r2 == 0) goto Lcc
            android.graphics.drawable.AnimationDrawable r9 = r11.unlockingDrawable
            if (r9 == 0) goto Lcc
            r9.addFrame(r2, r8)
        Lcc:
            int r6 = r6 + 1
            goto L95
        Lcf:
            if (r2 == 0) goto Ld8
            android.graphics.drawable.AnimationDrawable r0 = r11.unlockingDrawable
            if (r0 == 0) goto Ld8
            r0.addFrame(r2, r8)
        Ld8:
            android.graphics.drawable.AnimationDrawable r0 = r11.unlockingDrawable
            if (r0 == 0) goto Ldf
            r0.setOneShot(r7)
        Ldf:
            r0 = 2131363787(0x7f0a07cb, float:1.8347393E38)
            android.view.View r0 = r11.findViewById(r0)
            com.oplus.anim.EffectiveAnimationView r0 = (com.oplus.anim.EffectiveAnimationView) r0
            r11.lockIcon = r0
            if (r0 == 0) goto Lf1
            android.graphics.drawable.Drawable r11 = r11.lockedDrawable
            r0.setImageDrawable(r11)
        Lf1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView.onFinishInflate():void");
    }

    public final void startUnlockAnimation() {
        AnimationDrawable animationDrawable = this.unlockingDrawable;
        if (animationDrawable == null) {
            return;
        }
        EffectiveAnimationView effectiveAnimationView = this.lockIcon;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.setImageDrawable(animationDrawable);
        }
        AnimationDrawable animationDrawable2 = this.unlockingDrawable;
        if (animationDrawable2 != null) {
            animationDrawable2.start();
        }
    }

    public PresentationLockIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public PresentationLockIconView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public PresentationLockIconView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public PresentationLockIconView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
