package com.oplus.keyguard;

import android.animation.AnimationHandler;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.SurfaceControlAddon$TransactionAddon;
import android.view.SurfaceControlViewHost;
import android.view.animation.PathInterpolator;
import android.window.InputTransferToken;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.Symbol;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VFXController {
    public static final String CALL_SITE = "SystemUI_VFX";
    public static final Companion Companion = new Companion();
    public static final String LOG_TAG_ANIMATION_UPDATE = "onAnimationUpdate";
    public static final String TAG = "KeyguardVFXController";
    private final Context context;
    private float[] mCHACenter;
    private SurfaceControl mCHSurfaceControl;
    private ValueAnimator mChargingAnimator;
    private InputTransferToken mInputTransferToken;
    public float mSOAAlpha;
    private VFXController$mSOAListener$1 mSOAListener;
    private AtomicInteger mSOAState;
    public int mSOAType;
    private final ValueAnimator.AnimatorUpdateListener mSOAUpdateListener;
    public int mSOAVFXType;
    private ValueAnimator mSOAnimator;
    private final Runnable mShowVFXTimeout;
    private SurfaceControlViewHost mSurfaceControlViewHost;
    public float mURAAlpha;
    private float[] mURACenter;
    public float mURAEndRadius;
    private VFXController$mURAListener$1 mURAListener;
    public float mURAStartRadius;
    private final ValueAnimator.AnimatorUpdateListener mURAUpdateListener;
    public int mURAVFXType;
    private ValueAnimator mUnLockRippleAnimator;
    private SurfaceControl mVfxSurfaceControl;
    private SurfaceControlViewHost.SurfacePackage mVfxSurfacePackage;
    private final Object lock = new Object();
    private final Object logBufferLock = new Object();
    private final float[] mDefaultCenter = {0.0f, 0.0f};
    private final String[] logBufferArray = new String[5];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.VFXController$startVFX$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $animation;
        public /* synthetic */ float[] $center;
        public /* synthetic */ float $endRadius;
        public /* synthetic */ boolean $showVFX;
        public /* synthetic */ float $startRadius;
        public /* synthetic */ SurfaceControl $surfaceControl;
        public /* synthetic */ int $type;
        public /* synthetic */ boolean $withAnim;
        public /* synthetic */ VFXController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.$showVFX;
            boolean z2 = this.$withAnim;
            KeyguardVFXController$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("startVFX showVFX: ", " withAnim: ", " ", z, z2), this.this$0.stateTypeToString(), "KeyguardVFXController");
            if (VFXController.access$isReturnNecessary(this.this$0, this.$showVFX, this.$withAnim)) {
                return;
            }
            Trace.traceBegin(8L, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("KeyguardVFXControllerSOA_startVFX, show=", ", anim=", this.$showVFX, this.$withAnim));
            VFXController.access$cancelExistAnim(this.this$0, KeyguardVFXController.ANIMATION_SOA);
            if (this.$withAnim) {
                VFXController.access$removeShowVFXTimeoutCallbacks(this.this$0);
                VFXController.access$startAnim(this.this$0, this.$animation, this.$type, this.$center, this.$startRadius, this.$endRadius, this.$showVFX);
            } else if (this.$showVFX && this.this$0.mSOAState.get() != 4) {
                VFXController.access$showImmediately(this.this$0);
            } else if (!this.$showVFX) {
                VFXController.access$removeShowVFXTimeoutCallbacks(this.this$0);
                VFXController.access$hideImmediately(this.this$0);
            }
            Trace.traceEnd(8L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.VFXController$startVFX$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ String $animation;
        public /* synthetic */ float[] $center;
        public /* synthetic */ float $endRadius;
        public /* synthetic */ boolean $showVFX;
        public /* synthetic */ float $startRadius;
        public /* synthetic */ SurfaceControl $surfaceControl;
        public /* synthetic */ int $type;
        public /* synthetic */ VFXController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            VFXController.access$cancelExistAnim(this.this$0, KeyguardVFXController.ANIMATION_URA);
            ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).requestRippleBoost();
            VFXController.access$startAnim(this.this$0, this.$animation, this.$type, this.$center, this.$startRadius, this.$endRadius, this.$showVFX);
        }
    }

    public VFXController(Context context) {
        this.context = context;
        VFXController$closeSOAVFX$1 vFXController$closeSOAVFX$1 = new VFXController$closeSOAVFX$1(2);
        vFXController$closeSOAVFX$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShowVFXTimeout = vFXController$closeSOAVFX$1;
        this.mSOAType = 2;
        this.mSOAState = new AtomicInteger(-1);
        this.mURAAlpha = 1.0f;
        this.mURACenter = new float[]{0.0f, 0.0f};
        this.mCHACenter = new float[]{0.0f, 0.0f};
        VFXController$mSOAUpdateListener$1 vFXController$mSOAUpdateListener$1 = new VFXController$mSOAUpdateListener$1(0);
        vFXController$mSOAUpdateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSOAUpdateListener = vFXController$mSOAUpdateListener$1;
        VFXController$mSOAUpdateListener$1 vFXController$mSOAUpdateListener$12 = new VFXController$mSOAUpdateListener$1(1);
        vFXController$mSOAUpdateListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mURAUpdateListener = vFXController$mSOAUpdateListener$12;
        VFXController$mSOAListener$1 vFXController$mSOAListener$1 = new VFXController$mSOAListener$1();
        vFXController$mSOAListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSOAListener = vFXController$mSOAListener$1;
        VFXController$mURAListener$1 vFXController$mURAListener$1 = new VFXController$mURAListener$1();
        vFXController$mURAListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mURAListener = vFXController$mURAListener$1;
    }

    public static final void access$cancelExistAnim(VFXController vFXController, String str) {
        ValueAnimator valueAnimator;
        if (!str.equals(KeyguardVFXController.ANIMATION_SOA)) {
            if (!str.equals(KeyguardVFXController.ANIMATION_URA) || (valueAnimator = vFXController.mUnLockRippleAnimator) == null) {
                return;
            }
            valueAnimator.cancel();
            return;
        }
        if (vFXController.mSOAState.get() == 0) {
            vFXController.mSOAState.set(4);
        }
        ValueAnimator valueAnimator2 = vFXController.mSOAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    public static final void access$hideImmediately(VFXController vFXController) {
        if (vFXController.mSOAState.get() != 2) {
            vFXController.logInfo(Protection$$ExternalSyntheticOutline0.m(vFXController.mSOAAlpha, "hideImmediately SOA alpha="), vFXController.mSOAVFXType, getAnimationProgress(vFXController.mSOAAlpha), KeyguardVFXController.ANIMATION_SOA);
            vFXController.hideVFX();
            vFXController.closeVFX();
        }
    }

    public static final boolean access$isReturnNecessary(VFXController vFXController, boolean z, boolean z2) {
        if (z) {
            if (!z2 || (vFXController.mSOAState.get() != 0 && vFXController.mSOAState.get() != 3)) {
                if (z2 || vFXController.mSOAState.get() != 1) {
                    return false;
                }
                KgdLogUtil.i("KeyguardVFXController", " SOA is running ");
                return true;
            }
        } else if (vFXController.mSOAState.get() != 2 && (!z2 || vFXController.mSOAState.get() != 1)) {
            return false;
        }
        return true;
    }

    public static final void access$removeShowVFXTimeoutCallbacks(VFXController vFXController) {
        KeyguardThreadUtil.Companion.getAnimHandler().removeCallbacks(vFXController.mShowVFXTimeout);
    }

    public static final void access$showImmediately(VFXController vFXController) {
        if (vFXController.mSOAState.get() != 3) {
            vFXController.logInfo(Protection$$ExternalSyntheticOutline0.m(vFXController.mSOAAlpha, "showImmediately SOA alpha="), vFXController.mSOAVFXType, getAnimationProgress(vFXController.mSOAAlpha), KeyguardVFXController.ANIMATION_SOA);
            vFXController.showFullyVFX();
        }
    }

    public static final void access$startAnim(VFXController vFXController, String str, int i, float[] fArr, float f, float f2, boolean z) {
        if (i == -1) {
            Path$$ExternalSyntheticBUOutline0.m$1("The animation type should not be VFX_UNKNOWN");
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setAnimationHandler(AnimationHandler.getInstance());
        if (!Intrinsics.areEqual(str, KeyguardVFXController.ANIMATION_SOA)) {
            if (!Intrinsics.areEqual(str, KeyguardVFXController.ANIMATION_URA)) {
                KgdLogUtil.i("KeyguardVFXController", "animation is not correct in startAnim");
                return;
            }
            vFXController.mURAAlpha = 0.69f;
            vFXController.mURAVFXType = i | 1;
            vFXController.mURACenter = fArr;
            vFXController.mURAStartRadius = f;
            vFXController.mURAEndRadius = f2;
            valueAnimator.setFloatValues(0.69f, 0.0f);
            valueAnimator.setDuration(800L);
            valueAnimator.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
            valueAnimator.addUpdateListener(vFXController.mURAUpdateListener);
            valueAnimator.addListener(vFXController.mURAListener);
            valueAnimator.start();
            vFXController.mUnLockRippleAnimator = valueAnimator;
            return;
        }
        AtomicInteger atomicInteger = vFXController.mSOAState;
        long j = 200;
        if (z) {
            atomicInteger.set(0);
            vFXController.mSOAAlpha = 0.0f;
            valueAnimator.setFloatValues(0.0f, 1.0f);
            if (KeyguardVFXController.Companion.getSIsMiddleOrHighAnimLevel()) {
                j = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing ? 500L : 400L;
            }
        } else {
            atomicInteger.set(1);
            float f3 = vFXController.mSOAAlpha;
            if (f3 > 0.65f || f3 == 0.0f) {
                vFXController.mSOAAlpha = 0.65f;
            }
            valueAnimator.setFloatValues(vFXController.mSOAAlpha, 0.0f);
            if (KeyguardVFXController.Companion.getSIsMiddleOrHighAnimLevel()) {
                j = 420;
            }
        }
        valueAnimator.setDuration(j);
        KgdLogUtil.i("KeyguardVFXController", "SOA startAnim duration: " + j);
        vFXController.mSOAType = i;
        if (i == 2) {
            valueAnimator.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        } else if (i == 4 || i == 8 || i == 16) {
            valueAnimator.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f));
        } else {
            valueAnimator.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        }
        if (vFXController.mSOAState.get() == 1) {
            vFXController.updateVFX(null, vFXController.mSOAType | 1, getAnimationProgress(vFXController.mSOAAlpha), vFXController.mDefaultCenter, 0.0f, 0.0f, KeyguardVFXController.ANIMATION_SOA, "SOA Start", true);
        }
        valueAnimator.addUpdateListener(vFXController.mSOAUpdateListener);
        valueAnimator.addListener(vFXController.mSOAListener);
        valueAnimator.start();
        vFXController.mSOAnimator = valueAnimator;
        KgdLogUtil.i("KeyguardVFXController", "startVFXAmimation type=" + vFXController.animTypeToString() + ", showVFX=" + z);
    }

    public static float getAnimationProgress(float f) {
        return Math.max(0.0f, Math.min(1.0f, 1.0f - f));
    }

    private final String getSOAStateAndAnimType() {
        return CursorUtil$$ExternalSyntheticOutline0.m(", ", stateTypeToString(), ", ", animTypeToString());
    }

    private final String getTime() {
        return new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT).format(new Date(System.currentTimeMillis()));
    }

    public static List transformParameters(int i, float f, float[] fArr, float f2, float f3, String str, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Float fValueOf = Float.valueOf(0.5f);
        float f4 = 1.0f;
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(0.0f);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!Intrinsics.areEqual(str, KeyguardVFXController.ANIMATION_SOA)) {
            if (Intrinsics.areEqual(str, KeyguardVFXController.ANIMATION_URA)) {
                arrayList = arrayList3;
                arrayList2 = arrayList4;
                arrayList2.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(101.0f), fValueOf3, Float.valueOf(i & 1), Float.valueOf(16.0f), fValueOf3, Float.valueOf(f), Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(60.0f)}));
            }
            arrayList.add(arrayList2);
            return arrayList;
        }
        boolean z2 = (i & 4) != 0;
        boolean z3 = (i & 8) != 0;
        boolean z4 = (i & 16) != 0;
        if (z2 || z3 || z4) {
            if (z) {
                arrayList3.add(CollectionsKt__CollectionsKt.mutableListOf(fValueOf2, fValueOf3, fValueOf3, fValueOf2, fValueOf3, fValueOf3));
            }
            f4 = 2.0f;
        }
        arrayList4.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(f4), fValueOf3, Float.valueOf(i & 1), fValueOf2, fValueOf3, Float.valueOf(f)}));
        if (z2) {
            arrayList4.add(fValueOf);
            arrayList4.add(Float.valueOf(0.88723f));
        } else if (z3) {
            arrayList4.add(fValueOf);
            arrayList4.add(Float.valueOf(1.06965f));
        } else if (z4) {
            arrayList4.add(fValueOf);
            arrayList4.add(fValueOf);
        }
        arrayList = arrayList3;
        arrayList2 = arrayList4;
        arrayList.add(arrayList2);
        return arrayList;
    }

    public final String animTypeToString() {
        int i = this.mSOAType;
        return i != -1 ? i != 2 ? i != 4 ? i != 8 ? i != 16 ? "Error Animation Type" : "VFX_OVAL_WIRELESS" : "VFX_OVAL_USB" : "VFX_OVAL_FP" : "VFX_HSL_ANIMATION" : "VFX_UNKNOWN";
    }

    public final void closeVFX() {
        int i = this.mSOAType;
        if (i == 0) {
            i = 2;
        }
        int i2 = i;
        this.mSOAVFXType = i2;
        updateVFX(null, i2, getAnimationProgress(this.mSOAAlpha), this.mDefaultCenter, 0.0f, 0.0f, KeyguardVFXController.ANIMATION_SOA, Protection$$ExternalSyntheticOutline0.m(this.mSOAAlpha, "closeVFX alpha="), true);
        releaseVfxSurface();
    }

    public final SurfaceControl ensureVfxSurfaceControl() {
        SurfaceControlViewHost.SurfacePackage surfacePackage;
        SurfaceControl surfaceControl = this.mVfxSurfaceControl;
        if (surfaceControl != null) {
            if (surfaceControl.isValid()) {
                return surfaceControl;
            }
            releaseVfxSurface();
        }
        if (this.mSurfaceControlViewHost == null) {
            Context context = this.context;
            this.mSurfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), this.mInputTransferToken, CALL_SITE);
        }
        SurfaceControlViewHost surfaceControlViewHost = this.mSurfaceControlViewHost;
        if (surfaceControlViewHost == null || (surfacePackage = surfaceControlViewHost.getSurfacePackage()) == null) {
            return null;
        }
        this.mVfxSurfacePackage = surfacePackage;
        SurfaceControl surfaceControl2 = surfacePackage.getSurfaceControl();
        this.mVfxSurfaceControl = surfaceControl2;
        return surfaceControl2;
    }

    public final int getSOAState() {
        return this.mSOAState.get();
    }

    public final void hideVFX() {
        this.mSOAState.set(2);
        this.mSOAAlpha = 0.0f;
        this.mSOAVFXType = 3;
        updateVFX(null, 3, getAnimationProgress(0.0f), this.mDefaultCenter, 0.0f, 0.0f, KeyguardVFXController.ANIMATION_SOA, "hideVFX", false);
    }

    public final boolean isSOAFullyShowOrInterrupt() {
        return this.mSOAState.get() == 3 || this.mSOAState.get() == 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        r2 = r5.logBufferArray;
        r3 = getTime();
        r7 = java.lang.Integer.toHexString(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (com.oplus.keyguard.KeyguardVFXController.ANIMATION_SOA.equals(r9) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        r9 = getSOAStateAndAnimType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        r9 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        r2[r1] = r3 + ", " + r6 + ", type=0x" + r7 + ", progress=" + r8 + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logInfo(java.lang.String r6, int r7, float r8, java.lang.String r9) {
        /*
            r5 = this;
            if (r6 == 0) goto Lb8
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L78
            java.lang.String r0 = "onAnimationUpdate"
            r1 = 0
            boolean r0 = kotlin.text.StringsKt__StringsJVMKt.startsWith(r6, r0, r1)
            if (r0 == 0) goto L78
            java.lang.Object r0 = r5.logBufferLock
            monitor-enter(r0)
        L15:
            java.lang.String[] r2 = r5.logBufferArray     // Catch: java.lang.Throwable -> L39
            int r3 = r2.length     // Catch: java.lang.Throwable -> L39
            if (r1 >= r3) goto L6c
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L39
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L69
            java.lang.String[] r2 = r5.logBufferArray     // Catch: java.lang.Throwable -> L39
            java.lang.String r3 = r5.getTime()     // Catch: java.lang.Throwable -> L39
            java.lang.String r7 = java.lang.Integer.toHexString(r7)     // Catch: java.lang.Throwable -> L39
            java.lang.String r4 = "SOA"
            boolean r9 = r4.equals(r9)     // Catch: java.lang.Throwable -> L39
            if (r9 == 0) goto L3b
            java.lang.String r9 = r5.getSOAStateAndAnimType()     // Catch: java.lang.Throwable -> L39
            goto L3d
        L39:
            r5 = move-exception
            goto L76
        L3b:
            java.lang.String r9 = ""
        L3d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39
            r4.<init>()     // Catch: java.lang.Throwable -> L39
            r4.append(r3)     // Catch: java.lang.Throwable -> L39
            java.lang.String r3 = ", "
            r4.append(r3)     // Catch: java.lang.Throwable -> L39
            r4.append(r6)     // Catch: java.lang.Throwable -> L39
            java.lang.String r6 = ", type=0x"
            r4.append(r6)     // Catch: java.lang.Throwable -> L39
            r4.append(r7)     // Catch: java.lang.Throwable -> L39
            java.lang.String r6 = ", progress="
            r4.append(r6)     // Catch: java.lang.Throwable -> L39
            r4.append(r8)     // Catch: java.lang.Throwable -> L39
            r4.append(r9)     // Catch: java.lang.Throwable -> L39
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L39
            r2[r1] = r6     // Catch: java.lang.Throwable -> L39
            int r1 = r1 + 1
            goto L6c
        L69:
            int r1 = r1 + 1
            goto L15
        L6c:
            monitor-exit(r0)
            java.lang.String[] r6 = r5.logBufferArray
            int r6 = r6.length
            if (r1 < r6) goto Lb8
            r5.printLogBuffer()
            return
        L76:
            monitor-exit(r0)
            throw r5
        L78:
            java.lang.String r0 = "Keyguard"
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r1 == 0) goto Lb8
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto Lb8
            java.lang.String r0 = "SystemUi--Keyguard"
            java.lang.String r7 = java.lang.Integer.toHexString(r7)
            java.lang.String r1 = "SOA"
            boolean r9 = r1.equals(r9)
            if (r9 == 0) goto L99
            java.lang.String r5 = r5.getSOAStateAndAnimType()
            goto L9b
        L99:
            java.lang.String r5 = ""
        L9b:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r6)
            java.lang.String r6 = ", type=0x"
            r9.append(r6)
            r9.append(r7)
            java.lang.String r6 = ", progress="
            r9.append(r6)
            r9.append(r8)
            java.lang.String r6 = "KeyguardVFXController-->"
            com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(r5, r6, r0, r9)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.VFXController.logInfo(java.lang.String, int, float, java.lang.String):void");
    }

    public final void printLogBuffer() {
        synchronized (this.logBufferLock) {
            try {
                if (!TextUtils.isEmpty(this.logBufferArray[0]) && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    String string = Arrays.toString(this.logBufferArray);
                    if (string == null) {
                        string = "";
                    }
                    Log.d("SystemUi--Keyguard", "KeyguardVFXController-->".concat(string));
                }
                String[] strArr = this.logBufferArray;
                ArraysKt___ArraysJvmKt.fill((Symbol[]) strArr, (Symbol) null, 0, strArr.length);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void releaseVfxSurface() {
        synchronized (this.lock) {
            try {
                SurfaceControlViewHost.SurfacePackage surfacePackage = this.mVfxSurfacePackage;
                if (surfacePackage != null) {
                    surfacePackage.release();
                }
                this.mVfxSurfacePackage = null;
                this.mVfxSurfaceControl = null;
                SurfaceControlViewHost surfaceControlViewHost = this.mSurfaceControlViewHost;
                if (surfaceControlViewHost != null) {
                    surfaceControlViewHost.release();
                }
                this.mSurfaceControlViewHost = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void showFullyVFX() {
        this.mSOAState.set(3);
        this.mSOAAlpha = 1.0f;
        this.mSOAVFXType = 3;
        updateVFX(null, 3, getAnimationProgress(1.0f), this.mDefaultCenter, 0.0f, 0.0f, KeyguardVFXController.ANIMATION_SOA, Protection$$ExternalSyntheticOutline0.m(this.mSOAAlpha, "showFullyVFX alpha="), false);
    }

    public final void startVFX(String str, int i, int i2, SurfaceControl surfaceControl, int i3, float[] fArr, float f, float f2, boolean z, boolean z2) {
        if (!Intrinsics.areEqual(str, KeyguardVFXController.ANIMATION_SOA)) {
            if (Intrinsics.areEqual(str, KeyguardVFXController.ANIMATION_URA)) {
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = this;
                anonymousClass2.$animation = str;
                anonymousClass2.$surfaceControl = surfaceControl;
                anonymousClass2.$type = i3;
                anonymousClass2.$center = fArr;
                anonymousClass2.$startRadius = f;
                anonymousClass2.$endRadius = f2;
                anonymousClass2.$showVFX = z;
                VarHandle.storeStoreFence();
                companion.runOnAnimThread(anonymousClass2);
                return;
            }
            return;
        }
        if (z2) {
            KeyguardThreadUtil.Companion.getClass();
            KeyguardThreadUtil.Companion.setKgdAnimUADState(1, true);
        }
        KeyguardThreadUtil.Companion companion2 = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$showVFX = z;
        anonymousClass1.$withAnim = z2;
        anonymousClass1.this$0 = this;
        anonymousClass1.$animation = str;
        anonymousClass1.$surfaceControl = surfaceControl;
        anonymousClass1.$type = i3;
        anonymousClass1.$center = fArr;
        anonymousClass1.$startRadius = f;
        anonymousClass1.$endRadius = f2;
        VarHandle.storeStoreFence();
        companion2.runOnAnimThread(anonymousClass1);
    }

    public final String stateTypeToString() {
        int i = this.mSOAState.get();
        return i != -1 ? i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Error state !!!" : "STATE_ANIM_SHOW_INTERRUPT" : "STATE_ALREADY_SHOW" : "STATE_ALREADY_HIDE" : "STATE_ANIM_HIDE" : "STATE_ANIM_SHOW" : "STATE_ANIM_UNKNOWN";
    }

    public final void stopVFX(String str) {
        if (Intrinsics.areEqual(str, KeyguardVFXController.ANIMATION_URA)) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            VFXController$stopAnim$1 vFXController$stopAnim$1 = new VFXController$stopAnim$1();
            vFXController$stopAnim$1.$animation = str;
            vFXController$stopAnim$1.this$0 = this;
            VarHandle.storeStoreFence();
            companion.runOnAnimThread(vFXController$stopAnim$1);
        }
    }

    public String toString() {
        return "VFXController{mSOAAlpha=" + this.mSOAAlpha + ", mSOAState=" + stateTypeToString() + ", mSOAType=" + animTypeToString() + ", mSOAVFXType=" + this.mSOAVFXType + "}";
    }

    public final void updateVFX(SurfaceControl surfaceControl, int i, float f, float[] fArr, float f2, float f3, String str, String str2, boolean z) {
        synchronized (this.lock) {
            if (surfaceControl == null) {
                try {
                    surfaceControl = ensureVfxSurfaceControl();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (surfaceControl != null && surfaceControl.isValid()) {
                logInfo(str2, i, f, str);
                Trace.traceBegin(8L, "KeyguardVFXController_anim=" + str + "_progress=" + f);
                try {
                    try {
                        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                        SurfaceControlAddon$TransactionAddon.INSTANCE.setVfxAnimation(transaction, surfaceControl, transformParameters(i, f, fArr, f2, f3, str, z));
                        transaction.apply();
                    } catch (Exception unused) {
                        KgdLogUtil.e("KeyguardVFXController", "updateVFX Error");
                    }
                    Trace.traceEnd(8L);
                    return;
                } catch (Throwable th2) {
                    Trace.traceEnd(8L);
                    throw th2;
                }
            }
            KgdLogUtil.i("KeyguardVFXController", "updateVFX sc is invalid");
        }
    }
}
