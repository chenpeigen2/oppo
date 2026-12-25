package com.android.systemui.statusbar;

import android.app.ActivityManager;
import android.content.res.Resources;
import android.gui.EarlyWakeupInfo;
import android.os.Binder;
import android.os.Build;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import android.view.CrossWindowBlurListeners;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewRootImpl;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BlurUtils implements Dumpable {
    private static final String TAG = "BlurUtils";
    public static final String TRACK_NAME = "BlurUtils";
    private SyncRtSurfaceTransactionApplier _transactionApplier = new SyncRtSurfaceTransactionApplier((View) null);
    private final CrossWindowBlurListeners crossWindowBlurListeners;
    public boolean earlyWakeupEnabled;
    private final EarlyWakeupInfo earlyWakeupInfo;
    public int lastAppliedBlur;
    private ViewRootImpl lastTargetViewRootImpl;
    public final float maxBlurRadius;
    public final float minBlurRadius;
    public boolean persistentEarlyWakeupRequired;
    public static final Companion Companion = new Companion();
    private static final String PREPARE_BLUR_TRACE_NAME = BlurUtils.class.getName().concat("::prepareBlur");
    private static final String APPLY_BLUR_TRACE_NAME = BlurUtils.class.getName().concat("::applyBlur");
    private static final String SET_PERSISTENT_EARLY_WAKEUP_TRACE_NAME = BlurUtils.class.getName().concat("::setPersistentEarlyWakeup");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        boolean z = Build.IS_ENG;
    }

    public BlurUtils(Resources resources, BlurConfig blurConfig, CrossWindowBlurListeners crossWindowBlurListeners, DumpManager dumpManager) {
        this.crossWindowBlurListeners = crossWindowBlurListeners;
        this.minBlurRadius = resources.getDimensionPixelSize(R.dimen.min_window_blur_radius);
        this.maxBlurRadius = blurConfig.getMaxBlurRadiusPx();
        EarlyWakeupInfo earlyWakeupInfo = new EarlyWakeupInfo();
        this.earlyWakeupInfo = earlyWakeupInfo;
        dumpManager.registerDumpable(this);
        earlyWakeupInfo.token = new Binder();
    }

    public static /* synthetic */ void getTransactionApplier$annotations() {
    }

    public static boolean supportsBlursOnWindowsBase() {
        return CrossWindowBlurListeners.CROSS_WINDOW_BLUR_SUPPORTED && ActivityManager.isHighEndGfx() && !SystemProperties.getBoolean("persist.sysui.disableBlur", false);
    }

    public final void applyBlur(ViewRootImpl viewRootImpl, int i, boolean z, float f) {
        if (viewRootImpl == null || !viewRootImpl.getSurfaceControl().isValid()) {
            return;
        }
        if (!Intrinsics.areEqual(this.lastTargetViewRootImpl, viewRootImpl)) {
            this._transactionApplier = new SyncRtSurfaceTransactionApplier(viewRootImpl.getView());
            this.lastTargetViewRootImpl = viewRootImpl;
        }
        SyncRtSurfaceTransactionApplier.SurfaceParams.Builder builder = new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(viewRootImpl.getSurfaceControl());
        if (supportsBlursOnWindowsBase() || (supportsBlursOnWindowsBase() && this.lastAppliedBlur > 0 && i == 0)) {
            builder.withBackgroundBlurRadius(i);
            builder.withBackgroundBlurScale(f);
            if (this.lastAppliedBlur == 0 && i != 0) {
                Trace.instantForTrack(4096L, "BlurUtils", "notifyRendererForGpuLoadUp");
                viewRootImpl.notifyRendererForGpuLoadUp("applyBlur");
                if (!this.earlyWakeupEnabled) {
                    this.earlyWakeupInfo.trace = APPLY_BLUR_TRACE_NAME;
                    Trace.asyncTraceForTrackBegin(4096L, "BlurUtils", "earlyWakeupStartNextFrame", 0);
                    Trace.instantForTrack(4096L, "BlurUtils", "earlyWakeupStartNextFrame");
                    builder.withEarlyWakeupStart(this.earlyWakeupInfo);
                    this.earlyWakeupEnabled = true;
                }
            }
            if (this.earlyWakeupEnabled && this.lastAppliedBlur != 0 && i == 0 && !this.persistentEarlyWakeupRequired) {
                this.earlyWakeupInfo.trace = APPLY_BLUR_TRACE_NAME;
                Trace.asyncTraceForTrackEnd(4096L, "BlurUtils", 0);
                Trace.instantForTrack(4096L, "BlurUtils", "earlyWakeupEndNextFrame");
                builder.withEarlyWakeupEnd(this.earlyWakeupInfo);
                this.earlyWakeupEnabled = false;
            }
            this.lastAppliedBlur = i;
        }
        builder.withOpaque(z);
        getTransactionApplier().scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{builder.build()});
    }

    public final float blurRadiusOfRatio(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        return MathUtils.lerp(this.minBlurRadius, this.maxBlurRadius, f);
    }

    public SurfaceControl.Transaction createTransaction() {
        return new SurfaceControl.Transaction();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("BlurUtils:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("minBlurRadius: " + this.minBlurRadius);
        indentingPrintWriter.println("maxBlurRadius: " + this.maxBlurRadius);
        ExpandHelper$$ExternalSyntheticOutline0.m("supportsBlursOnWindows: ", supportsBlursOnWindowsBase(), indentingPrintWriter);
        indentingPrintWriter.println("CROSS_WINDOW_BLUR_SUPPORTED: " + CrossWindowBlurListeners.CROSS_WINDOW_BLUR_SUPPORTED);
        ExpandHelper$$ExternalSyntheticOutline0.m("isHighEndGfx: ", ActivityManager.isHighEndGfx(), indentingPrintWriter);
    }

    public final float getMaxBlurRadius() {
        return this.maxBlurRadius;
    }

    public final float getMinBlurRadius() {
        return this.minBlurRadius;
    }

    public SyncRtSurfaceTransactionApplier getTransactionApplier() {
        return this._transactionApplier;
    }

    public final void immediateEarlyWakeupStart(String str) {
        this.earlyWakeupInfo.trace = str;
        Trace.asyncTraceForTrackBegin(4096L, "BlurUtils", "immediateEarlyWakeupStart", 0);
        Trace.instantForTrack(4096L, "BlurUtils", "immediateEarlyWakeupStart");
        createTransaction().setEarlyWakeupStart(this.earlyWakeupInfo).apply();
        this.earlyWakeupEnabled = true;
    }

    public final void prepareBlur(int i) {
        if ((supportsBlursOnWindowsBase() || (supportsBlursOnWindowsBase() && this.lastAppliedBlur > 0 && i == 0)) && !this.earlyWakeupEnabled && this.lastAppliedBlur == 0 && i != 0) {
            immediateEarlyWakeupStart(PREPARE_BLUR_TRACE_NAME);
        }
    }

    public final float ratioOfBlurRadius(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        return MathUtils.map(this.minBlurRadius, this.maxBlurRadius, 0.0f, 1.0f, f);
    }

    public final void setPersistentEarlyWakeup(boolean z, ViewRootImpl viewRootImpl) {
        this.persistentEarlyWakeupRequired = z;
        if (viewRootImpl == null || !supportsBlursOnWindowsBase()) {
            return;
        }
        boolean z2 = this.persistentEarlyWakeupRequired;
        boolean z3 = this.earlyWakeupEnabled;
        if (z2) {
            if (z3) {
                return;
            }
            Trace.instantForTrack(4096L, "BlurUtils", "setPersistentEarlyWakeup earlyWakeupStart");
            immediateEarlyWakeupStart(SET_PERSISTENT_EARLY_WAKEUP_TRACE_NAME);
            return;
        }
        if (z3) {
            int i = this.lastAppliedBlur;
            if (i > 0) {
                ChildHelper$$ExternalSyntheticOutline0.m(i, "resetEarlyWakeup invoked when lastAppliedBlur ", " is non-zero, this means that the early wakeup signal was reset while blur was still active", "BlurUtils");
            }
            Trace.instantForTrack(4096L, "BlurUtils", "setPersistentEarlyWakeup earlyWakeupEnd");
            this.earlyWakeupInfo.trace = SET_PERSISTENT_EARLY_WAKEUP_TRACE_NAME;
            Trace.asyncTraceForTrackEnd(4096L, "BlurUtils", 0);
            Trace.instantForTrack(4096L, "BlurUtils", "immediateEarlyWakeupEnd");
            createTransaction().setEarlyWakeupEnd(this.earlyWakeupInfo).apply();
            this.earlyWakeupEnabled = false;
        }
    }
}
