package com.oplus.systemui.keyguard.anim.transition;

import android.view.SurfaceControl;
import com.oplus.graphics.OplusBlurManager;
import com.oplus.graphics.OplusBlurParam;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMultiLayerBlurManager {
    public static final OplusMultiLayerBlurManager INSTANCE = new OplusMultiLayerBlurManager();
    private static final String TAG = "OplusMultiLayerBlurManager";
    public static int lastBlurRadius;
    public static float lastFactor;
    private static volatile SurfaceControl occludedAppLayer;
    private static volatile SurfaceControl quickAffordanceLayer;

    public static void releaseBlurLayer() {
        SurfaceControl surfaceControl = occludedAppLayer;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            surfaceControl = null;
        }
        SurfaceControl surfaceControl2 = quickAffordanceLayer;
        if (surfaceControl2 == null || !surfaceControl2.isValid()) {
            surfaceControl2 = null;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        if (surfaceControl != null) {
            try {
                transaction.setLayer(surfaceControl, 0);
            } finally {
            }
        }
        if (surfaceControl2 != null) {
            transaction.hide(surfaceControl2).remove(surfaceControl2);
        }
        transaction.apply();
        CloseableKt.closeFinally(transaction, null);
        occludedAppLayer = null;
        quickAffordanceLayer = null;
        lastBlurRadius = 0;
        lastFactor = 0.0f;
    }

    public static void updateLayerOrder(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = occludedAppLayer;
        SurfaceControl surfaceControl2 = null;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            surfaceControl = null;
        }
        SurfaceControl surfaceControl3 = quickAffordanceLayer;
        if (surfaceControl3 != null && surfaceControl3.isValid()) {
            surfaceControl2 = surfaceControl3;
        }
        if (surfaceControl == null || surfaceControl2 == null) {
            return;
        }
        transaction.setRelativeLayer(surfaceControl, surfaceControl2, 1);
        KgdLogUtil.i(TAG, "updateLayerOrder");
    }

    public final SurfaceControl.Transaction applyBlur(boolean z, SurfaceControl surfaceControl, Integer num, Float f, SurfaceControl.Transaction transaction) {
        int iIntValue = num != null ? num.intValue() : lastBlurRadius;
        float fFloatValue = f != null ? f.floatValue() : lastFactor;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            KgdLogUtil.i(TAG, "applyBlur error surfaceControl:" + surfaceControl);
            return null;
        }
        if (transaction == null) {
            transaction = new SurfaceControl.Transaction();
        }
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setMirrorParams(2, fFloatValue);
        oplusBlurParam.setBlurType(5);
        OplusBlurManager.setBackgroundBlurRadius(transaction, surfaceControl, iIntValue, oplusBlurParam);
        if (z) {
            transaction.apply();
        }
        lastBlurRadius = iIntValue;
        lastFactor = fFloatValue;
        return transaction;
    }

    public final void attachOccludedAppLayer(SurfaceControl surfaceControl, SurfaceControl surfaceControl2) {
        if (surfaceControl.isValid() && surfaceControl2.isValid()) {
            occludedAppLayer = surfaceControl;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setRelativeLayer(surfaceControl, surfaceControl2, 2);
                INSTANCE.getClass();
                updateLayerOrder(transaction);
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(transaction, th);
                    throw th2;
                }
            }
        }
    }

    public final void attachQuickAffordanceLayer(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Runnable runnable) {
        KgdLogUtil.i(TAG, "attachQuickAffordanceLayer:" + surfaceControl);
        if (surfaceControl.isValid() && surfaceControl2.isValid()) {
            quickAffordanceLayer = surfaceControl;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.reparent(surfaceControl, surfaceControl2);
                transaction.show(surfaceControl);
                INSTANCE.getClass();
                updateLayerOrder(transaction);
                OplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$1 oplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$1 = OplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$1.INSTANCE;
                OplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$2 oplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$2 = new OplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$2();
                oplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$2.$applyCompleted = runnable;
                VarHandle.storeStoreFence();
                transaction.addTransactionCompletedListener(oplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$1, oplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$2);
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(transaction, th);
                    throw th2;
                }
            }
        }
    }

    public final void bindQuickAffordanceLayer(SurfaceControl surfaceControl) {
        if (surfaceControl.isValid()) {
            quickAffordanceLayer = surfaceControl;
            KgdLogUtil.i(TAG, "bindQuickAffordanceLayer:" + surfaceControl);
        }
    }

    public final int getLastBlurRadius() {
        return lastBlurRadius;
    }

    public final float getLastFactor() {
        return lastFactor;
    }
}
