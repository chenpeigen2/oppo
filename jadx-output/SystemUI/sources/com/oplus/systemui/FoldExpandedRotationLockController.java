package com.oplus.systemui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.OplusWindowManager;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.common.AodManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FoldExpandedRotationLockController {
    public static final Companion Companion = new Companion();
    private static final String REASON = "fold_expanded";
    private static final String TAG = "FoldExpandedRotationLock";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile FoldExpandedRotationLockController instance;
    private final Runnable applyRotationLockTask;
    private final Context context;
    private final DeviceStateController.StateChangedListener foldStateListener;
    public volatile boolean isFoldExpandedState;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final OplusWindowManager oplusWindowManager = new OplusWindowManager();
    public boolean rotationLocked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FoldExpandedRotationLockController getInstance(Context context) {
            FoldExpandedRotationLockController foldExpandedRotationLockController;
            FoldExpandedRotationLockController foldExpandedRotationLockController2 = FoldExpandedRotationLockController.instance;
            if (foldExpandedRotationLockController2 != null) {
                return foldExpandedRotationLockController2;
            }
            synchronized (this) {
                foldExpandedRotationLockController = FoldExpandedRotationLockController.instance;
                if (foldExpandedRotationLockController == null) {
                    foldExpandedRotationLockController = new FoldExpandedRotationLockController(context);
                    FoldExpandedRotationLockController.instance = foldExpandedRotationLockController;
                }
            }
            return foldExpandedRotationLockController;
        }
    }

    public FoldExpandedRotationLockController(Context context) {
        this.context = context;
        FoldExpandedRotationLockController$applyRotationLockTask$1 foldExpandedRotationLockController$applyRotationLockTask$1 = new FoldExpandedRotationLockController$applyRotationLockTask$1();
        foldExpandedRotationLockController$applyRotationLockTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.applyRotationLockTask = foldExpandedRotationLockController$applyRotationLockTask$1;
        FoldExpandedRotationLockController$foldStateListener$1 foldExpandedRotationLockController$foldStateListener$1 = new FoldExpandedRotationLockController$foldStateListener$1();
        foldExpandedRotationLockController$foldStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.foldStateListener = foldExpandedRotationLockController$foldStateListener$1;
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLargeScreenFolding()) {
            KgdLogUtil.i(TAG, "not large fold device, skip init");
        } else {
            DeviceStateController.getInstance().addCallback(foldExpandedRotationLockController$foldStateListener$1);
            updateFoldExpandedState(false);
        }
    }

    public static final FoldExpandedRotationLockController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public static void lockRotation$default(FoldExpandedRotationLockController foldExpandedRotationLockController) {
        if (!foldExpandedRotationLockController.isFoldExpandedState) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FoldExpandedRotationLock-->lockRotation ignored, device is folded");
                return;
            }
            return;
        }
        Context context = foldExpandedRotationLockController.context;
        if (context != null && !AodManager.getInstance(context).isPortrait() && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "FoldExpandedRotationLock-->lockRotation ignored, device is not portrait");
        }
        foldExpandedRotationLockController.applyRotationLock(true);
    }

    public final void applyRotationLock(boolean z) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLargeScreenFolding()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FoldExpandedRotationLock-->".concat("applyRotationLock ignored, device not supported, locked=" + z + ", delayMs=0"));
                return;
            }
            return;
        }
        boolean z2 = this.rotationLocked;
        if (z2 == z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FoldExpandedRotationLock-->".concat(IconProvider$$ExternalSyntheticOutline0.m("applyRotationLock ignored, same state, rotationLocked=", ", requestLocked=", ", delayMs=0", this.rotationLocked, z)));
                return;
            }
            return;
        }
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, TextFieldImplKt$$ExternalSyntheticOutline0.m("applyRotationLock, rotationLocked: ", " -> ", ", delayMs=0, isFoldExpandedState=", z2, z), this.isFoldExpandedState);
        this.rotationLocked = z;
        this.mainHandler.removeCallbacks(this.applyRotationLockTask);
        this.applyRotationLockTask.run();
    }

    public final Context getContext() {
        return this.context;
    }

    public final void updateFoldExpandedState(boolean z) {
        FeatureOption.INSTANCE.getClass();
        boolean z2 = FeatureOption.isLargeScreenFolding() && !DeviceStateController.getInstance().isFolding();
        if (this.isFoldExpandedState == z2) {
            return;
        }
        this.isFoldExpandedState = z2;
        OlockStateUtil$$ExternalSyntheticOutline0.m("fold expanded state changed: expanded=", ", forceUnlockIfFolded=", TAG, z2, z);
        if (z2 || !z) {
            return;
        }
        applyRotationLock(false);
    }
}
