package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.os.SystemProperties;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.coe.syseffect.COESysEffect;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplus.vfxsdk.common.Animator;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHyWaterAnimationDrawable extends OplusAnimationDrawable {
    public static final boolean IS_FORBIDDEN_MODEL = new HashSet(Set.of("PLK110", "CPH2749")).contains(SystemProperties.get("ro.product.model", ""));
    public float[] mCenter;
    public COESysEffect mCoeSysEffect;
    public Context mContext;
    public WeakReference mTargetViewRef;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.view.OplusHyWaterAnimationDrawable$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusHyWaterAnimationDrawable this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.startEffect(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.view.OplusHyWaterAnimationDrawable$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).requestRippleBoost();
        }
    }

    private SurfaceControl getFingerprintAnimSurfaceControl() {
        WeakReference weakReference = this.mTargetViewRef;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null) {
            KgdLogUtil.e("OplusHYWaterAnimationDrawable", "getFingerprintAnimSurfaceControl target is null");
            return null;
        }
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        if (viewRootImpl == null) {
            KgdLogUtil.e("OplusHYWaterAnimationDrawable", "getFingerprintAnimSurfaceControl viewRoot is null");
            return null;
        }
        SurfaceControl surfaceControl = viewRootImpl.getSurfaceControl();
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return null;
        }
        return surfaceControl;
    }

    public void setTargetView(View view) {
        this.mTargetViewRef = new WeakReference(view);
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable, android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void start() {
        super.start();
        startEffect(true);
    }

    public final void startEffect(boolean z) {
        try {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("OplusHYWaterAnimationDrawable", "startEffect, isFirstStart: " + z);
            }
            SurfaceControl fingerprintAnimSurfaceControl = getFingerprintAnimSurfaceControl();
            if (fingerprintAnimSurfaceControl != null && fingerprintAnimSurfaceControl.isValid()) {
                float[] fArr = this.mCenter;
                if (fArr[0] > fArr[1]) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("OplusHYWaterAnimationDrawable", "center error, return");
                        return;
                    }
                    return;
                }
                if (this.mCoeSysEffect != null) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("OplusHYWaterAnimationDrawable", " center (" + this.mCenter[0] + "," + this.mCenter[1] + ")");
                    }
                    float f = 16.0f;
                    if (!IS_FORBIDDEN_MODEL || !AODDisplayUtil.getInstance(this.mContext).isDreaming() || AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessType()) {
                        KeyguardFeatureOption.INSTANCE.getClass();
                        if (!KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
                            f = 256.0f;
                        }
                    }
                    this.mCoeSysEffect.setParameter("sys_action", Float.valueOf(f));
                    this.mCoeSysEffect.stopAllAnim();
                    this.mCoeSysEffect.seekAnimTo("animator1", 0.0d);
                    this.mCoeSysEffect.setSurfaceControl(fingerprintAnimSurfaceControl);
                    this.mCoeSysEffect.setAnimMode("animator1", Animator.AnimMode.ONCE);
                    KeyguardThreadUtil.runOnAnimThread(new AnonymousClass2());
                    this.mCoeSysEffect.playAnim("animator1");
                    this.mCoeSysEffect.setParameter("uRippleSource", Float.valueOf(this.mCenter[0]), Float.valueOf(this.mCenter[1]));
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("OplusHYWaterAnimationDrawable", "surfaceControl is invalid");
            }
            WeakReference weakReference = this.mTargetViewRef;
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (!z || view == null) {
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            view.post(anonymousClass1);
        } catch (Exception e) {
            KgdLogUtil.e("OplusHYWaterAnimationDrawable", "start animator e:" + e.getMessage());
        }
    }
}
