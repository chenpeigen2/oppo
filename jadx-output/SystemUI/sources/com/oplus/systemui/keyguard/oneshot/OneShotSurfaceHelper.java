package com.oplus.systemui.keyguard.oneshot;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.window.InputTransferToken;
import android.window.SurfaceSyncGroup;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.plugin.ClockPlugin;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.controller.PanoramicAODUIDeBurnInControllerImpl;
import com.oplus.systemui.common.OplusHdrUIController;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotSurfaceHelper {
    private static final String DEBUG_BG_COLOR_ON_NS = "#4000FF00";
    private static final String DEBUG_BG_COLOR_ON_SC = "#400000FF";
    private static final String DEBUG_BG_COLOR_ON_SC_CONTAINER = "#80FF0000";
    private static final String SCVH_TAG = "OneShotClockSurface";
    private static final String TAG = "OneShotSurfaceHelper";
    private final Lazy clockPluginLazy;
    public volatile int clockSurfaceEpoch;
    private View clockView;
    private ViewGroup.LayoutParams clockViewLayoutParams;
    private ViewGroup clockViewParent;
    private final Context context;
    public boolean isClockSurfaceSyncMigrating;
    public volatile boolean isClockTimeViewInSC;
    private final Lazy keyguardPluginLazy;
    private volatile View keyguardShadeWindowView;
    private final Lazy keyguardStyleClockControllerImpl;
    private final Lazy kgdMaskSection;
    public float lastLauncherVHSCPivotX;
    public float lastLauncherVHSCPivotY;
    public float lastLauncherVHSCTranslationY;
    private volatile SurfaceControl launcherVHSC;
    private SurfaceSyncGroup lockEndShowKgdClockSyncGroup;
    private final Executor mainExecutor;
    private final OneShotMaskCoordinator maskCoordinator;
    private final Lazy oplusHdrUIController;
    private final Lazy panoramicAODUIDeBurnInController;
    public boolean pendingReparentToKeyguard;
    private Function0 pendingReparentToLauncherAction;
    private SurfaceControl.Transaction reusableScaleLVHSCTransaction;
    public float sliderLayoutTranslationX;
    private volatile View surfaceBackgroundMask;
    private volatile FrameLayout surfaceContainer;
    private volatile SurfaceControlViewHost surfaceControlViewHost;
    public static final Companion Companion = new Companion();
    public static final boolean debugScContainerColorEnabled = SystemProperties.getBoolean("persist.debug.oneshot.color.container", false);
    public static final boolean debugClockColorEnabled = SystemProperties.getBoolean("persist.debug.oneshot.color.clock", false);
    public boolean allowSetLauncherVHSCPosition = true;
    public final boolean shouldReleaseVHSC = SystemProperties.getBoolean("persist.debug.oneshot.sc.release", true);
    public int clockViewIndex = -1;
    private final ArrayList<Function0> pendingAfterClockSurfaceSyncIdle = new ArrayList<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    public float lastLauncherVHSCScale = 1.0f;
    public float clockSurfaceAlpha = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final String generateLayoutId() {
            return FileProvider$$ExternalSyntheticOutline0.m("OneShotClockSurface_", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.oneshot.OneShotSurfaceHelper$reparentClockToKeyguard$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Runnable $onComplete;
        public /* synthetic */ int $teardownEpoch;
        public /* synthetic */ SurfaceControlViewHost $teardownScvh;
        public /* synthetic */ OneShotSurfaceHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OneShotSurfaceHelper.removeClockSurfaceControlViewHost$default(this.this$0, this.$teardownEpoch, this.$teardownScvh, 1);
            OneShotSurfaceHelper.access$endClockSurfaceSyncMigration(this.this$0, "oneShot_kgd_resume_clock_to_NS");
            Runnable runnable = this.$onComplete;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.oneshot.OneShotSurfaceHelper$reparentClockToLauncher$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ boolean $isSetOneshotReparentToLauncher;
        public /* synthetic */ OneShotSurfaceHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$isSetOneshotReparentToLauncher) {
                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = (KeyguardStyleClockControllerImpl) this.this$0.keyguardStyleClockControllerImpl.get();
                Bundle bundle = new Bundle();
                bundle.putBoolean("isCacheCommand", false);
                keyguardStyleClockControllerImpl.onCall("setOneshotReparentToLauncher", bundle);
            }
            OneShotSurfaceHelper.access$endClockSurfaceSyncMigration(this.this$0, "oneShot_kgd_add_clock_to_SC");
        }
    }

    /* renamed from: $r8$lambda$_R0BQBOgJvsF2q9l4sQIH5IGZ-M, reason: not valid java name */
    public static Unit m10251$r8$lambda$_R0BQBOgJvsF2q9l4sQIH5IGZM(OneShotSurfaceHelper oneShotSurfaceHelper, float f) {
        View view;
        boolean zIsSetBackgroundScMask = oneShotSurfaceHelper.maskCoordinator.isSetBackgroundScMask();
        View view2 = oneShotSurfaceHelper.surfaceBackgroundMask;
        if (!zIsSetBackgroundScMask) {
            if (!Intrinsics.areEqual(view2 != null ? Float.valueOf(view2.getAlpha()) : null, 0.0f) && (view = oneShotSurfaceHelper.surfaceBackgroundMask) != null) {
                view.setAlpha(0.0f);
            }
        } else if (view2 != null) {
            view2.setAlpha(f);
        }
        return Unit.INSTANCE;
    }

    public OneShotSurfaceHelper(Context context, OneShotMaskCoordinator oneShotMaskCoordinator, Lazy lazy, Lazy lazy2, Lazy lazy3, Executor executor, Lazy lazy4, Lazy lazy5, Lazy lazy6) {
        this.context = context;
        this.maskCoordinator = oneShotMaskCoordinator;
        this.keyguardPluginLazy = lazy;
        this.clockPluginLazy = lazy2;
        this.kgdMaskSection = lazy3;
        this.mainExecutor = executor;
        this.keyguardStyleClockControllerImpl = lazy4;
        this.oplusHdrUIController = lazy5;
        this.panoramicAODUIDeBurnInController = lazy6;
    }

    public static final boolean access$addClockViewToSurfaceContainerIfNeeded(OneShotSurfaceHelper oneShotSurfaceHelper, View view) {
        FrameLayout frameLayout = oneShotSurfaceHelper.surfaceContainer;
        if (frameLayout == null) {
            KgdLogUtil.e(TAG, "addClockViewToSurfaceContainerIfNeeded: surfaceContainer is null");
            return false;
        }
        if (view.getParent() == frameLayout) {
            KgdLogUtil.i(TAG, "addClockViewToSurfaceContainerIfNeeded: already in surfaceContainer");
            return true;
        }
        if (view.getParent() == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            oneShotSurfaceHelper.syncPanoramicDeBurnInTranslationYIfNeeded(frameLayout);
            frameLayout.addView(view);
            return true;
        }
        ViewParent parent = view.getParent();
        KgdLogUtil.e(TAG, "addClockViewToSurfaceContainerIfNeeded: still has parent=" + (parent != null ? parent.getClass().getSimpleName() : null) + ", cannot addView");
        return false;
    }

    public static final void access$endClockSurfaceSyncMigration(OneShotSurfaceHelper oneShotSurfaceHelper, String str) {
        int i = 0;
        if (oneShotSurfaceHelper.isClockSurfaceSyncMigrating) {
            oneShotSurfaceHelper.isClockSurfaceSyncMigrating = false;
            KgdLogUtil.i(TAG, "endClockSurfaceSyncMigration(" + str + ")");
        } else {
            KgdLogUtil.w(TAG, "endClockSurfaceSyncMigration(" + str + "): not migrating");
        }
        boolean z = oneShotSurfaceHelper.pendingReparentToKeyguard;
        oneShotSurfaceHelper.pendingReparentToKeyguard = false;
        Function0 function0 = oneShotSurfaceHelper.pendingReparentToLauncherAction;
        oneShotSurfaceHelper.pendingReparentToLauncherAction = null;
        if (z) {
            KgdLogUtil.i(TAG, "drainPendingClockSurfaceMigration: run pending reparentClockToKeyguard");
            oneShotSurfaceHelper.reparentClockToKeyguard(null);
            if (function0 != null) {
                KgdLogUtil.w(TAG, "drainPendingClockSurfaceMigration: drop pending toLauncher while restoring keyguard");
            }
        } else if (function0 != null) {
            KgdLogUtil.i(TAG, "drainPendingClockSurfaceMigration: run pending reparentClockToLauncher");
            oneShotSurfaceHelper.reparentClockToLauncher(function0, false);
        }
        if (oneShotSurfaceHelper.isClockSurfaceSyncMigrating || oneShotSurfaceHelper.pendingAfterClockSurfaceSyncIdle.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(oneShotSurfaceHelper.pendingAfterClockSurfaceSyncIdle);
        oneShotSurfaceHelper.pendingAfterClockSurfaceSyncIdle.clear();
        KgdLogUtil.i(TAG, "flushAfterClockSurfaceSyncIdle: run " + arrayList.size() + " pending action(s)");
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Function0) obj).invoke();
        }
    }

    public static final void access$removeClockViewFromNsIfNeeded(OneShotSurfaceHelper oneShotSurfaceHelper, View view, ViewGroup viewGroup, String str) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 == null) {
            KgdLogUtil.i(TAG, str.concat(": no parent, skip remove"));
            return;
        }
        if (viewGroup2 == oneShotSurfaceHelper.surfaceContainer) {
            KgdLogUtil.i(TAG, str.concat(": already in SC, skip NS remove"));
            return;
        }
        if (viewGroup2 == viewGroup) {
            viewGroup2.removeView(view);
            KgdLogUtil.i(TAG, str + ": removed from NS at index=" + oneShotSurfaceHelper.clockViewIndex);
            return;
        }
        KgdLogUtil.w(TAG, str + ": unexpected parent=" + viewGroup2.getClass().getSimpleName() + ", skip remove");
    }

    private final SurfaceControl.Transaction getScaleVHSCTransaction() {
        SurfaceControl.Transaction transaction = this.reusableScaleLVHSCTransaction;
        if (transaction != null) {
            return transaction;
        }
        SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
        this.reusableScaleLVHSCTransaction = transaction2;
        return transaction2;
    }

    public static void removeClockSurfaceControlViewHost$default(OneShotSurfaceHelper oneShotSurfaceHelper, int i, SurfaceControlViewHost surfaceControlViewHost, int i2) {
        Object objM10817constructorimpl;
        boolean z = oneShotSurfaceHelper.shouldReleaseVHSC;
        if ((i2 & 2) != 0) {
            i = oneShotSurfaceHelper.clockSurfaceEpoch;
        }
        if ((i2 & 4) != 0) {
            surfaceControlViewHost = oneShotSurfaceHelper.surfaceControlViewHost;
        }
        if (i != oneShotSurfaceHelper.clockSurfaceEpoch || surfaceControlViewHost != oneShotSurfaceHelper.surfaceControlViewHost) {
            int i3 = oneShotSurfaceHelper.clockSurfaceEpoch;
            SurfaceControlViewHost surfaceControlViewHost2 = oneShotSurfaceHelper.surfaceControlViewHost;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("removeClockSurfaceControlViewHost: skip, surface taken by newer round, epoch=", i, i3, " -> ", ", scvh=");
            sbM.append(surfaceControlViewHost);
            sbM.append(" -> ");
            sbM.append(surfaceControlViewHost2);
            KgdLogUtil.w(TAG, sbM.toString());
            return;
        }
        if (oneShotSurfaceHelper.isClockTimeViewInSC) {
            KgdLogUtil.i(TAG, "removeClockSurfaceControlViewHost(release isClockTimeViewInSC");
            return;
        }
        KgdLogUtil.i(TAG, "removeClockSurfaceControlViewHost(release=" + z + "), scvh=" + oneShotSurfaceHelper.surfaceControlViewHost);
        SurfaceControl clockSurfaceControl = oneShotSurfaceHelper.getClockSurfaceControl();
        if (clockSurfaceControl != null && clockSurfaceControl.isValid()) {
            new SurfaceControl.Transaction().reparent(clockSurfaceControl, null).hide(clockSurfaceControl).apply();
            KgdLogUtil.i(TAG, "removeClockSurfaceControlViewHost: hidden");
        }
        oneShotSurfaceHelper.resetClockSurfaceAlphaCache("removeClockSurfaceControlViewHost");
        if (z) {
            SurfaceControlViewHost surfaceControlViewHost3 = oneShotSurfaceHelper.surfaceControlViewHost;
            oneShotSurfaceHelper.surfaceControlViewHost = null;
            oneShotSurfaceHelper.surfaceContainer = null;
            oneShotSurfaceHelper.surfaceBackgroundMask = null;
            if (surfaceControlViewHost3 != null) {
                try {
                    surfaceControlViewHost3.release();
                    KgdLogUtil.i(TAG, "removeClockSurfaceControlViewHost: released SurfaceControlViewHost");
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    if (thM10818exceptionOrNullimpl instanceof IllegalStateException) {
                        KgdLogUtil.e(TAG, "removeClockSurfaceControlViewHost: SurfaceControlViewHost already released or invalid state", thM10818exceptionOrNullimpl);
                    } else if (thM10818exceptionOrNullimpl instanceof ViewRootImpl.CalledFromWrongThreadException) {
                        KgdLogUtil.e(TAG, "removeClockSurfaceControlViewHost: SurfaceControlViewHost release called from wrong thread", thM10818exceptionOrNullimpl);
                    } else {
                        KgdLogUtil.e(TAG, "removeClockSurfaceControlViewHost: unknown exception when released SurfaceControlViewHost", thM10818exceptionOrNullimpl);
                    }
                }
            }
            KgdLogUtil.i(TAG, "removeClockSurfaceControlViewHost: released all resources");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setClockTimeViewInSc(boolean z) {
        this.isClockTimeViewInSC = z;
        this.maskCoordinator.isClockTimeViewInSc = z;
    }

    public static void translateKeyguardSurfaceContainer$default(OneShotSurfaceHelper oneShotSurfaceHelper, float f) {
        if (oneShotSurfaceHelper.isClockTimeViewInSC) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                float f2 = oneShotSurfaceHelper.sliderLayoutTranslationX;
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("translateKeyguardSurfaceContainer(x=", 0.0f, ", y=", f, ", magazineX=");
                sbM.append(f2);
                sbM.append(")");
                Log.d("SystemUi--Keyguard", "OneShotSurfaceHelper-->".concat(sbM.toString()));
            }
            FrameLayout frameLayout = oneShotSurfaceHelper.surfaceContainer;
            if (frameLayout != null) {
                float f3 = oneShotSurfaceHelper.sliderLayoutTranslationX + 0.0f;
                if (frameLayout.getTranslationX() != f3) {
                    frameLayout.setTranslationX(f3);
                }
                if (frameLayout.getTranslationY() == f) {
                    return;
                }
                frameLayout.setTranslationY(f);
            }
        }
    }

    public final void applyLauncherVHSCTransform() {
        SurfaceControl surfaceControl = this.launcherVHSC;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float f = this.lastLauncherVHSCScale;
        float f2 = 1.0f - f;
        float f3 = this.lastLauncherVHSCPivotX * f2;
        float f4 = this.lastLauncherVHSCPivotY * f2;
        SurfaceControl.Transaction alpha = getScaleVHSCTransaction().setScale(surfaceControl, f, f).setAlpha(surfaceControl, this.clockSurfaceAlpha);
        if (this.allowSetLauncherVHSCPosition) {
            alpha.setPosition(surfaceControl, f3 + this.sliderLayoutTranslationX, f4 + this.lastLauncherVHSCTranslationY);
        }
        alpha.apply();
    }

    public final boolean beginClockSurfaceSyncMigration(String str) {
        if (this.isClockSurfaceSyncMigrating) {
            KgdLogUtil.w(TAG, "beginClockSurfaceSyncMigration(" + str + "): already migrating");
            return false;
        }
        this.isClockSurfaceSyncMigrating = true;
        KgdLogUtil.i(TAG, "beginClockSurfaceSyncMigration(" + str + ")");
        return true;
    }

    public final void bindKeyguardShadeWindowView(View view) {
        this.keyguardShadeWindowView = view;
    }

    public final void clearClockSurfaceAlpha(String str) {
        if (this.clockSurfaceAlpha == 1.0f) {
            return;
        }
        setClockSurfaceAlpha(1.0f);
    }

    public final void clearLauncherVHSC(String str) {
        KgdLogUtil.i(TAG, "clearLauncherVHSC(" + str + ")");
        this.sliderLayoutTranslationX = 0.0f;
        this.launcherVHSC = null;
        int i = 1;
        setAllowSetLauncherVHSCPosition(true);
        this.lastLauncherVHSCScale = 1.0f;
        this.lastLauncherVHSCPivotX = 0.0f;
        this.lastLauncherVHSCPivotY = 0.0f;
        this.lastLauncherVHSCTranslationY = 0.0f;
        resetClockSurfaceAlphaCache("clearLauncherVHSC:" + str);
        SurfaceControl.Transaction transaction = this.reusableScaleLVHSCTransaction;
        if (transaction != null) {
            Handler handler = this.mainHandler;
            OneShotSurfaceHelper$reparentToLauncher$2$1 oneShotSurfaceHelper$reparentToLauncher$2$1 = new OneShotSurfaceHelper$reparentToLauncher$2$1(i);
            oneShotSurfaceHelper$reparentToLauncher$2$1.this$0 = transaction;
            VarHandle.storeStoreFence();
            handler.postDelayed(oneShotSurfaceHelper$reparentToLauncher$2$1, 1000L);
        }
        this.reusableScaleLVHSCTransaction = null;
    }

    public final void clearSliderLayoutTranslationX(String str) {
        if (this.sliderLayoutTranslationX == 0.0f) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("clearSliderLayoutTranslationX(", str, ")", "OneShotSurfaceHelper-->", "SystemUi--Keyguard");
        }
        swipeOneShotClockTransXForSliderLayout(0.0f);
    }

    public final void debugBgColorForClock(String str, String str2) {
        View view;
        if (!debugClockColorEnabled || (view = ((KeyguardPlugin) this.keyguardPluginLazy.get()).getClockPlugin().getView(0)) == null) {
            return;
        }
        view.setBackgroundColor(Color.parseColor(str2));
        KgdLogUtil.i(TAG, str + ", " + view + ".setBackgroundColor(" + str2 + ")");
    }

    public final View findClockView() {
        View view = ((ClockPlugin) this.clockPluginLazy.get()).getView(0);
        KgdLogUtil.i(TAG, "clockPluginView = " + view);
        return view;
    }

    public final boolean getAllowSetLauncherVHSCPosition() {
        return this.allowSetLauncherVHSCPosition;
    }

    public final SurfaceControl getClockSurfaceControl() {
        SurfaceControlViewHost.SurfacePackage surfacePackage;
        SurfaceControlViewHost surfaceControlViewHost = this.surfaceControlViewHost;
        if (surfaceControlViewHost == null || (surfacePackage = surfaceControlViewHost.getSurfacePackage()) == null) {
            return null;
        }
        return surfacePackage.getSurfaceControl();
    }

    public final SurfaceControl.Transaction getHideLauncherVHSC() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OneShotSurfaceHelper-->hideLauncherVHSC()");
        }
        SurfaceControl surfaceControl = this.launcherVHSC;
        if (surfaceControl != null) {
            return new SurfaceControl.Transaction().hide(surfaceControl);
        }
        return null;
    }

    public final SurfaceControl getKeyguardClockSurfaceControl() {
        return getClockSurfaceControl();
    }

    public final ViewRootImpl getKeyguardShadeViewRootImpl() {
        View view = this.keyguardShadeWindowView;
        if (view != null) {
            return view.getViewRootImpl();
        }
        return null;
    }

    public final View getKeyguardShadeWindowView() {
        return this.keyguardShadeWindowView;
    }

    public final SurfaceControl getKeyguardWindowSurfaceControl() {
        ViewRootImpl viewRootImpl;
        View view = this.keyguardShadeWindowView;
        if (view == null || (viewRootImpl = view.getViewRootImpl()) == null) {
            return null;
        }
        return viewRootImpl.getSurfaceControl();
    }

    public final void hideLauncherClockVHSC() {
        SurfaceControl.Transaction hideLauncherVHSC = getHideLauncherVHSC();
        if (hideLauncherVHSC == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OneShotSurfaceHelper-->hideLauncherClockVHSC: transaction is null, nothing to hide");
                return;
            }
            return;
        }
        hideLauncherVHSC.apply();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OneShotSurfaceHelper-->hideLauncherClockVHSC: hidden");
        }
    }

    public final void init() {
        OneShotMaskCoordinator oneShotMaskCoordinator = this.maskCoordinator;
        OneShotSurfaceHelper$$ExternalSyntheticLambda0 oneShotSurfaceHelper$$ExternalSyntheticLambda0 = new OneShotSurfaceHelper$$ExternalSyntheticLambda0();
        oneShotSurfaceHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        oneShotMaskCoordinator.registerSurfaceMaskAlphaApplier(oneShotSurfaceHelper$$ExternalSyntheticLambda0);
        this.clockView = findClockView();
    }

    public final boolean isClockSurfaceActive() {
        return this.surfaceControlViewHost != null;
    }

    public final void logClockMigrationState(View view, String str) {
        boolean z = this.isClockTimeViewInSC;
        boolean z2 = this.isClockSurfaceSyncMigrating;
        boolean z3 = this.pendingReparentToKeyguard;
        boolean z4 = this.pendingReparentToLauncherAction != null;
        String simpleName = view.getClass().getSimpleName();
        int iIdentityHashCode = System.identityHashCode(view);
        ViewParent parent = view.getParent();
        String simpleName2 = parent != null ? parent.getClass().getSimpleName() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(": isClockTimeViewInSC=");
        sb.append(z);
        sb.append(", isMigrating=");
        sb.append(z2);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", pendingToKg=", ", pendingToLauncher=", sb, z3, z4);
        sb.append(", view=");
        sb.append(simpleName);
        sb.append("@");
        sb.append(iIdentityHashCode);
        sb.append(", parent=");
        sb.append(simpleName2);
        KgdLogUtil.i(TAG, sb.toString());
    }

    public final View refreshClockViewForMigration() {
        View viewFindClockView = findClockView();
        if (viewFindClockView != null) {
            this.clockView = viewFindClockView;
        }
        return this.clockView;
    }

    public final void releaseLauncherSC() {
        SurfaceControl surfaceControl = this.launcherVHSC;
        if (surfaceControl != null && surfaceControl.isValid()) {
            new SurfaceControl.Transaction().reparent(surfaceControl, null).hide(surfaceControl).apply();
            KgdLogUtil.i(TAG, "clearLauncherVHSC: reparented to null and hidden");
        }
        this.launcherVHSC = null;
        resetClockSurfaceAlphaCache("releaseLauncherSC");
    }

    public final void removeClockViewFromScIfNeeded(View view, String str) {
        if (view.getParent() == this.surfaceContainer) {
            FrameLayout frameLayout = this.surfaceContainer;
            if (frameLayout != null) {
                frameLayout.removeView(view);
            }
            KgdLogUtil.i(TAG, str.concat(": removed from SC"));
            return;
        }
        ViewParent parent = view.getParent();
        KgdLogUtil.i(TAG, str + ": not in SC (parent=" + (parent != null ? parent.getClass().getSimpleName() : null) + "), skip SC remove");
    }

    public final void reparentClockToKeyguard(Runnable runnable) {
        ViewGroup viewGroup;
        if (this.isClockSurfaceSyncMigrating) {
            KgdLogUtil.w(TAG, "reparentClockToKeyguard: SSG migration in flight, pend");
            this.pendingReparentToKeyguard = true;
            return;
        }
        View viewRefreshClockViewForMigration = refreshClockViewForMigration();
        if (viewRefreshClockViewForMigration == null) {
            viewRefreshClockViewForMigration = this.clockView;
        }
        syncClockInScFlagWithViewParent(viewRefreshClockViewForMigration);
        if (!this.isClockTimeViewInSC) {
            if ((viewRefreshClockViewForMigration != null ? viewRefreshClockViewForMigration.getParent() : null) != this.surfaceContainer) {
                KgdLogUtil.e(TAG, "reparentClockToKeyguard, clock not in SC, return");
                return;
            }
        }
        SurfaceControlViewHost surfaceControlViewHost = this.surfaceControlViewHost;
        SurfaceControlViewHost.SurfacePackage surfacePackage = surfaceControlViewHost != null ? surfaceControlViewHost.getSurfacePackage() : null;
        SurfaceControl surfaceControl = surfacePackage != null ? surfacePackage.getSurfaceControl() : null;
        int i = 0;
        if (surfaceControl == null || !surfaceControl.isValid() || surfacePackage == null) {
            KgdLogUtil.w(TAG, "reparentClockToKeyguard: SC invalid (sc=" + surfaceControl + ", surfacePackage=" + surfacePackage + "), fallback to WithoutSync");
            reparentClockToKeyguardWithoutSync();
            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, "reparentClockToKeyguard fallback");
            return;
        }
        if (viewRefreshClockViewForMigration == null || (viewGroup = this.clockViewParent) == null) {
            return;
        }
        if (!beginClockSurfaceSyncMigration("oneShot_kgd_resume_clock_to_NS")) {
            this.pendingReparentToKeyguard = true;
            return;
        }
        SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("oneShot_kgd_resume_clock_to_NS");
        int i2 = this.clockSurfaceEpoch;
        SurfaceControlViewHost surfaceControlViewHost2 = this.surfaceControlViewHost;
        Executor executor = this.mainExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$teardownEpoch = i2;
        anonymousClass1.$teardownScvh = surfaceControlViewHost2;
        anonymousClass1.$onComplete = runnable;
        VarHandle.storeStoreFence();
        surfaceSyncGroup.addSyncCompleteCallback(executor, anonymousClass1);
        OneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1 oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1 = new OneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1(i);
        oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1.this$0 = this;
        oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1.$clockViewToRestore = viewRefreshClockViewForMigration;
        VarHandle.storeStoreFence();
        boolean zAdd = surfaceSyncGroup.add(surfacePackage, oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1);
        View view = this.keyguardShadeWindowView;
        AttachedSurfaceControl viewRootImpl = view != null ? view.getViewRootImpl() : null;
        OneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1 oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1 = new OneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1(i);
        oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1.this$0 = this;
        oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1.$clockViewToRestore = viewRefreshClockViewForMigration;
        oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1.$parent = viewGroup;
        VarHandle.storeStoreFence();
        boolean zAdd2 = surfaceSyncGroup.add(viewRootImpl, oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1);
        if (!zAdd || !zAdd2) {
            ViewParent parent = viewRefreshClockViewForMigration.getParent();
            String simpleName = parent != null ? parent.getClass().getSimpleName() : null;
            FrameLayout frameLayout = this.surfaceContainer;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("reparentClockToKeyguard: add failed, scResult=", ", nsResult=", ", viewParent=", zAdd, zAdd2);
            sbM.append(simpleName);
            sbM.append(", surfaceContainer=");
            sbM.append(frameLayout);
            sbM.append(", parent=");
            sbM.append(viewGroup);
            KgdLogUtil.e(TAG, sbM.toString());
        }
        surfaceSyncGroup.markSyncReady();
    }

    public final void reparentClockToKeyguardWithoutSync() {
        ViewGroup viewGroup;
        View viewRefreshClockViewForMigration = refreshClockViewForMigration();
        if (viewRefreshClockViewForMigration == null) {
            viewRefreshClockViewForMigration = this.clockView;
        }
        syncClockInScFlagWithViewParent(viewRefreshClockViewForMigration);
        if (!this.isClockTimeViewInSC) {
            if ((viewRefreshClockViewForMigration != null ? viewRefreshClockViewForMigration.getParent() : null) != this.surfaceContainer) {
                KgdLogUtil.i(TAG, "reparentClockToKeyguardWithoutSync, clock not in SC, return");
                return;
            }
        }
        if (viewRefreshClockViewForMigration == null || (viewGroup = this.clockViewParent) == null) {
            return;
        }
        removeClockViewFromScIfNeeded(viewRefreshClockViewForMigration, "reparentClockToKeyguardWithoutSync");
        clearSliderLayoutTranslationX("reparentClockToKeyguardWithoutSync");
        translateKeyguardSurfaceContainer$default(this, 0.0f);
        ViewGroup.LayoutParams layoutParams = this.clockViewLayoutParams;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(this.clockViewIndex, 0, viewGroup.getChildCount());
        KgdLogUtil.i(TAG, "reparentClockToKeyguardWithoutSync: add clock begin");
        if (viewRefreshClockViewForMigration.getParent() == null) {
            viewGroup.addView(viewRefreshClockViewForMigration, iCoerceIn, layoutParams);
        }
        KgdLogUtil.i(TAG, "reparentClockToKeyguardWithoutSync: add clock end");
        KgdLogUtil.i(TAG, "reparentClockToKeyguardWithoutSync: restored at index=" + iCoerceIn);
        setClockTimeViewInSc(false);
        debugBgColorForClock("reparentClockToKeyguardWithoutSync", DEBUG_BG_COLOR_ON_NS);
        removeClockSurfaceControlViewHost$default(this, 0, null, 7);
    }

    public final void reparentClockToLauncher(Function0 function0, boolean z) {
        if (this.isClockSurfaceSyncMigrating) {
            KgdLogUtil.w(TAG, "reparentClockToLauncher: SSG migration in flight, pend");
            this.pendingReparentToLauncherAction = function0;
            return;
        }
        View viewRefreshClockViewForMigration = refreshClockViewForMigration();
        if (viewRefreshClockViewForMigration == null) {
            KgdLogUtil.e(TAG, "reparentClockToLauncher: clockView is null");
            return;
        }
        syncClockInScFlagWithViewParent(viewRefreshClockViewForMigration);
        int i = 1;
        if (this.isClockTimeViewInSC || viewRefreshClockViewForMigration.getParent() == this.surfaceContainer) {
            setClockTimeViewInSc(true);
            function0.invoke();
            KgdLogUtil.i(TAG, "reparentClockToLauncher: clock already in SC, skip migration");
            return;
        }
        ViewParent parent = viewRefreshClockViewForMigration.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            KgdLogUtil.e(TAG, "reparentClockToLauncher: view has no parent");
            return;
        }
        this.clockViewParent = viewGroup;
        this.clockViewIndex = viewGroup.indexOfChild(viewRefreshClockViewForMigration);
        this.clockViewLayoutParams = viewRefreshClockViewForMigration.getLayoutParams();
        SurfaceControlViewHost surfaceControlViewHost = this.surfaceControlViewHost;
        SurfaceControlViewHost.SurfacePackage surfacePackage = surfaceControlViewHost != null ? surfaceControlViewHost.getSurfacePackage() : null;
        if (surfacePackage == null) {
            KgdLogUtil.e(TAG, "reparentClockToLauncher: surfacePackage is null");
            return;
        }
        logClockMigrationState(viewRefreshClockViewForMigration, "reparentClockToLauncher.before");
        if (!beginClockSurfaceSyncMigration("oneShot_kgd_add_clock_to_SC")) {
            this.pendingReparentToLauncherAction = function0;
            return;
        }
        SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("oneShot_kgd_add_clock_to_SC");
        Executor executor = this.mainExecutor;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$isSetOneshotReparentToLauncher = z;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        surfaceSyncGroup.addSyncCompleteCallback(executor, anonymousClass2);
        AttachedSurfaceControl viewRootImpl = viewRefreshClockViewForMigration.getRootView().getViewRootImpl();
        OneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1 oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1 = new OneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1(i);
        oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1.this$0 = this;
        oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1.$clockViewToRestore = viewRefreshClockViewForMigration;
        oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1.$parent = viewGroup;
        VarHandle.storeStoreFence();
        boolean zAdd = surfaceSyncGroup.add(viewRootImpl, oneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1);
        OneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1 oneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1 = new OneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1();
        oneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1.this$0 = this;
        oneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1.$view = viewRefreshClockViewForMigration;
        oneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1.$nsParent = viewGroup;
        oneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1.$action = function0;
        VarHandle.storeStoreFence();
        boolean zAdd2 = surfaceSyncGroup.add(surfacePackage, oneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1);
        if (!zAdd || !zAdd2) {
            ViewParent parent2 = viewRefreshClockViewForMigration.getParent();
            String simpleName = parent2 != null ? parent2.getClass().getSimpleName() : null;
            FrameLayout frameLayout = this.surfaceContainer;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("reparentClockToLauncher: add failed, nsResult=", ", scResult=", ", viewParent=", zAdd, zAdd2);
            sbM.append(simpleName);
            sbM.append(", surfaceContainer=");
            sbM.append(frameLayout);
            sbM.append(", scPackage=");
            sbM.append(surfacePackage);
            KgdLogUtil.e(TAG, sbM.toString());
        }
        surfaceSyncGroup.markSyncReady();
    }

    public final void reparentToKeyguard(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, boolean z) {
        if (!surfaceControl.isValid()) {
            KgdLogUtil.e(TAG, "reparentToKeyguard: source SurfaceControl is invalid");
            return;
        }
        if (!surfaceControl2.isValid()) {
            KgdLogUtil.e(TAG, "reparentToKeyguard: target SurfaceControl is invalid");
            return;
        }
        new SurfaceControl.Transaction().reparent(surfaceControl, surfaceControl2).setRelativeLayer(surfaceControl, surfaceControl2, z ? 1 : -1).show(surfaceControl).apply();
        KgdLogUtil.i(TAG, "reparentToKeyguard: attached, above=" + z);
    }

    public final void reparentToKeyguardWithClockWithoutSync() {
        if (!this.isClockSurfaceSyncMigrating) {
            reparentClockToKeyguardWithoutSync();
        } else {
            KgdLogUtil.w(TAG, "reparentToKeyguardWithClockWithoutSync: SSG migration in flight, pend to keyguard");
            this.pendingReparentToKeyguard = true;
        }
    }

    public final void reparentToLauncher(SurfaceControl surfaceControl, boolean z, Handler handler, boolean z2, Function0 function0) {
        Object objM10817constructorimpl;
        FrameLayout frameLayout;
        SurfaceControlViewHost.SurfacePackage surfacePackage;
        this.clockSurfaceEpoch++;
        SurfaceControl surfaceControl2 = null;
        if (this.surfaceControlViewHost == null || this.surfaceContainer == null) {
            View view = this.keyguardShadeWindowView;
            if (view == null) {
                KgdLogUtil.e(TAG, "createKeyguardClockVHSCIfNeeded: windowView is null");
            } else {
                ViewRootImpl viewRootImpl = view.getViewRootImpl();
                if (viewRootImpl == null) {
                    KgdLogUtil.e(TAG, "createKeyguardClockVHSCIfNeeded: viewRootImpl is null");
                } else {
                    if (this.surfaceContainer == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.context);
                        frameLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        syncPanoramicDeBurnInTranslationYIfNeeded(frameLayout2);
                        this.surfaceContainer = frameLayout2;
                        View view2 = new View(this.context);
                        view2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        view2.setBackgroundColor(-16777216);
                        view2.setAlpha(0.0f);
                        this.surfaceBackgroundMask = view2;
                        FrameLayout frameLayout3 = this.surfaceContainer;
                        if (frameLayout3 != null) {
                            frameLayout3.addView(this.surfaceBackgroundMask);
                        }
                        if (debugScContainerColorEnabled && (frameLayout = this.surfaceContainer) != null) {
                            frameLayout.setBackgroundColor(Color.parseColor(DEBUG_BG_COLOR_ON_SC_CONTAINER));
                        }
                        KgdLogUtil.i(TAG, "createKeyguardClockVHSCIfNeeded: created surfaceContainer successfully");
                    }
                    if (this.surfaceControlViewHost == null) {
                        InputTransferToken inputTransferToken = viewRootImpl.getInputTransferToken();
                        int width = view.getWidth();
                        int height = view.getHeight();
                        try {
                            Context context = this.context;
                            SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), inputTransferToken, SCVH_TAG);
                            FrameLayout frameLayout4 = this.surfaceContainer;
                            if (frameLayout4 != null) {
                                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(width, height, 2, 0, -2);
                                layoutParams.setTitle(Companion.generateLayoutId());
                                if (((OplusHdrUIController) this.oplusHdrUIController.get()).isHdrEffectEnabled()) {
                                    layoutParams.setColorMode(2);
                                    layoutParams.setDesiredHdrHeadroom(1.1f);
                                } else if (KeyguardFeatureOption.INSTANCE.getSSupportWcgColorMode()) {
                                    layoutParams.setColorMode(1);
                                }
                                surfaceControlViewHost.setView(frameLayout4, layoutParams);
                                frameLayout4.measure(width, height);
                                frameLayout4.layout(0, 0, width, height);
                                frameLayout4.invalidate();
                            }
                            this.surfaceControlViewHost = surfaceControlViewHost;
                            this.clockSurfaceEpoch++;
                            KgdLogUtil.i(TAG, "createKeyguardClockVHSCIfNeeded: create SurfaceControlViewHost successfully, size=" + width + " * " + height + ", epoch=" + this.clockSurfaceEpoch);
                            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                        if (thM10818exceptionOrNullimpl != null) {
                            if (thM10818exceptionOrNullimpl instanceof IllegalArgumentException) {
                                KgdLogUtil.e(TAG, "createKeyguardClockVHSCIfNeeded: invalid arg when creating/setView SurfaceControlViewHost", thM10818exceptionOrNullimpl);
                            } else if (thM10818exceptionOrNullimpl instanceof SecurityException) {
                                KgdLogUtil.e(TAG, "createKeyguardClockVHSCIfNeeded: security denied when creating SurfaceControlViewHost", thM10818exceptionOrNullimpl);
                            } else if (thM10818exceptionOrNullimpl instanceof IllegalStateException) {
                                KgdLogUtil.e(TAG, "createKeyguardClockVHSCIfNeeded: IllegalStateException when creating SurfaceControlViewHost", thM10818exceptionOrNullimpl);
                            } else {
                                KgdLogUtil.e(TAG, "createKeyguardClockVHSCIfNeeded: unknown exception when creating SurfaceControlViewHost", thM10818exceptionOrNullimpl);
                            }
                            this.surfaceControlViewHost = null;
                            this.surfaceContainer = null;
                            this.surfaceBackgroundMask = null;
                        }
                    }
                }
            }
        }
        SurfaceControlViewHost surfaceControlViewHost2 = this.surfaceControlViewHost;
        if (surfaceControlViewHost2 != null && (surfacePackage = surfaceControlViewHost2.getSurfacePackage()) != null) {
            surfaceControl2 = surfacePackage.getSurfaceControl();
        }
        if (surfaceControl2 == null || !surfaceControl2.isValid()) {
            KgdLogUtil.e(TAG, "reparentToLauncher: source SurfaceControl is invalid");
            function0.invoke();
            return;
        }
        if (surfaceControl == null || !surfaceControl.isValid()) {
            KgdLogUtil.e(TAG, "reparentToLauncher: target SurfaceControl is null or invalid");
            function0.invoke();
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            int i = this.clockSurfaceEpoch;
            StringBuilder sb = new StringBuilder("reparentToLauncher(), sourceSc = ");
            sb.append(surfaceControl2);
            sb.append(", targetSc = ");
            sb.append(surfaceControl);
            sb.append(", epoch = ");
            MobileInputLogger$$ExternalSyntheticOutline0.m(i, "OneShotSurfaceHelper-->", "SystemUi--Keyguard", sb);
        }
        new SurfaceControl.Transaction().reparent(surfaceControl2, surfaceControl).setPosition(surfaceControl2, 0.0f, 0.0f).setRelativeLayer(surfaceControl2, surfaceControl, z ? 1 : -1).show(surfaceControl2).apply();
        KgdLogUtil.i(TAG, "reparentToLauncher: attached, above=" + z);
        OneShotSurfaceHelper$$ExternalSyntheticLambda1 oneShotSurfaceHelper$$ExternalSyntheticLambda1 = new OneShotSurfaceHelper$$ExternalSyntheticLambda1();
        oneShotSurfaceHelper$$ExternalSyntheticLambda1.f$0 = function0;
        oneShotSurfaceHelper$$ExternalSyntheticLambda1.f$1 = handler;
        oneShotSurfaceHelper$$ExternalSyntheticLambda1.f$2 = this;
        VarHandle.storeStoreFence();
        reparentClockToLauncher(oneShotSurfaceHelper$$ExternalSyntheticLambda1, z2);
    }

    public final void resetClockSurfaceAlphaCache(String str) {
        if (this.clockSurfaceAlpha == 1.0f) {
            return;
        }
        this.clockSurfaceAlpha = 1.0f;
    }

    public final void runWhenClockSurfaceSyncIdle(Function0 function0) {
        if (!this.isClockSurfaceSyncMigrating) {
            function0.invoke();
        } else {
            OplusLockIconView$$ExternalSyntheticOutline0.m(this.pendingAfterClockSurfaceSyncIdle.size() + 1, "runWhenClockSurfaceSyncIdle: pend until SSG idle, queued=", TAG);
            this.pendingAfterClockSurfaceSyncIdle.add(function0);
        }
    }

    public final void setAllowSetLauncherVHSCPosition(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("set allowSetLauncherVHSCPosition=", TAG, z);
        this.allowSetLauncherVHSCPosition = z;
    }

    public final void setClockSurfaceAlpha(float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (this.clockSurfaceAlpha == fCoerceIn) {
            return;
        }
        this.clockSurfaceAlpha = fCoerceIn;
        SurfaceControl surfaceControl = this.launcherVHSC;
        if (surfaceControl != null && surfaceControl.isValid()) {
            applyLauncherVHSCTransform();
            return;
        }
        SurfaceControl clockSurfaceControl = getClockSurfaceControl();
        if (clockSurfaceControl == null || !clockSurfaceControl.isValid()) {
            return;
        }
        new SurfaceControl.Transaction().setAlpha(clockSurfaceControl, this.clockSurfaceAlpha).apply();
    }

    public final void setLauncherVHSC(SurfaceControl surfaceControl) {
        KgdLogUtil.i(TAG, "setLauncherVHSC(" + surfaceControl + ")");
        this.launcherVHSC = surfaceControl;
    }

    public final boolean showLauncherClockVHSC(String str, boolean z) {
        SurfaceControl surfaceControl = this.launcherVHSC;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            KgdLogUtil.e(TAG, "showLauncherClockVHSC(" + str + "): launcherVHSC is null or invalid, sc = " + surfaceControl);
            return false;
        }
        SurfaceSyncGroup surfaceSyncGroup = this.lockEndShowKgdClockSyncGroup;
        if (!z || surfaceSyncGroup == null) {
            new SurfaceControl.Transaction().show(surfaceControl).apply();
            KgdLogUtil.i(TAG, "showLauncherClockVHSC(" + str + "): shown, alpha = " + this.clockSurfaceAlpha);
            return true;
        }
        surfaceSyncGroup.addTransaction(new SurfaceControl.Transaction().show(surfaceControl));
        KgdLogUtil.i(TAG, "showLauncherClockVHSC(" + str + "): add show to lockEnd SSG, alpha = " + this.clockSurfaceAlpha);
        return true;
    }

    public final void swipeOneShotClockTransXForSliderLayout(float f) {
        if (this.sliderLayoutTranslationX == f) {
            return;
        }
        this.sliderLayoutTranslationX = f;
        KgdLogUtil.i(TAG, "swipeOneShotClockTransXForSliderLayout(" + f + ")");
        if (this.isClockTimeViewInSC) {
            FrameLayout frameLayout = this.surfaceContainer;
            if (frameLayout != null && frameLayout.getTranslationX() != f) {
                frameLayout.setTranslationX(f);
            }
        } else {
            SurfaceControl surfaceControl = this.launcherVHSC;
            if (surfaceControl != null && surfaceControl.isValid()) {
                applyLauncherVHSCTransform();
            }
        }
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).requestLiveClockMirrorRedraw();
    }

    public final void syncClockInScFlagWithViewParent(View view) {
        if (view == null) {
            return;
        }
        boolean z = view.getParent() == this.surfaceContainer;
        if (z != this.isClockTimeViewInSC) {
            boolean z2 = this.isClockTimeViewInSC;
            ViewParent parent = view.getParent();
            String simpleName = parent != null ? parent.getClass().getSimpleName() : null;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("syncClockInScFlagWithViewParent: flag=", " -> ", ", parent=", z2, z);
            sbM.append(simpleName);
            KgdLogUtil.w(TAG, sbM.toString());
            setClockTimeViewInSc(z);
        }
    }

    public final void syncPanoramicDeBurnInTranslationYIfNeeded(FrameLayout frameLayout) {
        if (AodData.getInstance(this.context).isPanoramicAod()) {
            float currentStyleClockDeBurnInTranslationY = ((PanoramicAODUIDeBurnInControllerImpl) this.panoramicAODUIDeBurnInController.get()).getCurrentStyleClockDeBurnInTranslationY();
            if ((currentStyleClockDeBurnInTranslationY == 0.0f && frameLayout.getTranslationY() == 0.0f) || frameLayout.getTranslationY() == currentStyleClockDeBurnInTranslationY) {
                return;
            }
            frameLayout.setTranslationY(currentStyleClockDeBurnInTranslationY);
            KgdLogUtil.i(TAG, "syncPanoramicDeBurnInTranslationYIfNeeded: translationY=" + currentStyleClockDeBurnInTranslationY);
        }
    }

    public final void syncShowKeyguardClockAndHideLauncherVhsc(String str, Function0 function0) {
        SurfaceControl surfaceControl;
        AttachedSurfaceControl keyguardShadeViewRootImpl = getKeyguardShadeViewRootImpl();
        if (keyguardShadeViewRootImpl == null) {
            KgdLogUtil.e(TAG, "syncShowKeyguardClockAndHideLauncherVhsc: viewRootImpl is null, fallback");
            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, str);
            SurfaceControl.Transaction hideLauncherVHSC = getHideLauncherVHSC();
            if (hideLauncherVHSC != null) {
                hideLauncherVHSC.apply();
            }
            function0.invoke();
            return;
        }
        KgdLogUtil.i(TAG, "syncShowKeyguardClockAndHideLauncherVhsc: sync start");
        SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("oneShot_lock_end_show_kgd_clock");
        this.lockEndShowKgdClockSyncGroup = surfaceSyncGroup;
        Executor executor = this.mainExecutor;
        boolean z = true;
        z = true;
        OneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1 oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1 = new OneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1(z ? 1 : 0);
        oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1.this$0 = this;
        oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1.$clockViewToRestore = function0;
        VarHandle.storeStoreFence();
        surfaceSyncGroup.addSyncCompleteCallback(executor, oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1);
        OneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1 oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$12 = new OneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1(2);
        oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$12.this$0 = this;
        oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$12.$clockViewToRestore = str;
        VarHandle.storeStoreFence();
        boolean zAdd = surfaceSyncGroup.add(keyguardShadeViewRootImpl, oneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$12);
        SurfaceControl.Transaction hideLauncherVHSC2 = getHideLauncherVHSC();
        if (hideLauncherVHSC2 != null && ((surfaceControl = this.launcherVHSC) == null || !surfaceControl.isValid())) {
            z = false;
        }
        if (z && hideLauncherVHSC2 != null) {
            surfaceSyncGroup.addTransaction(hideLauncherVHSC2);
        }
        if (zAdd && z) {
            surfaceSyncGroup.markSyncReady();
            return;
        }
        KgdLogUtil.e(TAG, IconProvider$$ExternalSyntheticOutline0.m("syncShowKeyguardClockAndHideLauncherVhsc: add failed, nsResult=", ", laScResult=", ", fallback", zAdd, z));
        this.lockEndShowKgdClockSyncGroup = null;
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, str);
        SurfaceControl.Transaction hideLauncherVHSC3 = getHideLauncherVHSC();
        if (hideLauncherVHSC3 != null) {
            hideLauncherVHSC3.apply();
        }
        function0.invoke();
    }
}
