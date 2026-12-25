package com.android.wm.shell.onehanded;

import android.os.Bundle;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.uah.UAHResClient;
import com.oplus.uah.info.UAHEventRequest;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OneHandedAnimationUtil {
    private static final int ACQUICE_EVENTID = 221;
    private static final String ACQUICE_PKG = "com.android.systemui";
    private static final int ACQUICE_TIME_OUT = 700;
    private static final int FRAME_RATE_END = -2;
    private static final int FRAME_RATE_NOT_STARTED = 0;
    private static final int FRAME_RATE_START = -1;
    private static final int FRAME_RATE_TYPE_ID = 20104;
    private static final String TAG = "OneHandedAnimationUtil";
    private static int sUniqueID;

    public static void handleUAHEventAcquire() {
        UAHResClient uAHResClient = UAHResClient.get(OneHandedAnimationUtil.class);
        if (uAHResClient == null) {
            Slog.w(TAG, "UAHResClient is null");
            return;
        }
        int iAcquireEvent = uAHResClient.acquireEvent(new UAHEventRequest(ACQUICE_EVENTID, "com.android.systemui", ACQUICE_TIME_OUT, (ArrayList) null));
        if (iAcquireEvent > 0) {
            Slog.d(TAG, "eventAcquire sucess");
        } else {
            KeyguardService$$ExternalSyntheticOutline0.m(iAcquireEvent, "eventAcquire failed handle = ", TAG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setFrameRateEnd$0(SurfaceControl.Transaction transaction, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl) {
        if (surfaceControl == null || surfaceControl.hashCode() != sUniqueID) {
            return;
        }
        boolean frameRate = DynamicFrameRateManager.setFrameRate(surfaceControl, transaction, 20104, -2, (Bundle) null);
        transaction.apply();
        Slog.d(TAG, "setFrameRateEnd success= " + frameRate + ", sc= " + surfaceControl.hashCode());
    }

    public static void setAnimationThreadUx(boolean z) {
        Log.d(TAG, "setAnimationThreadUx value:" + z);
        TransitionAnimationUtil.setAnimationThreadUx(z);
    }

    public static void setFrameRateEnd(ArrayMap<WindowContainerToken, SurfaceControl> arrayMap, SurfaceControl.Transaction transaction) {
        if (DynamicFrameRateManager.getDynamicFrameRateType() == 0) {
            return;
        }
        if (!DynamicFrameRateManager.isTypeEnable(20104)) {
            Slog.d(TAG, "setFrameRateEnd invalid typeId return!");
            return;
        }
        if (sUniqueID == 0 || arrayMap.isEmpty()) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(sUniqueID, TAG, new StringBuilder("do not need setFrameRateEnd, sUniqueID = "));
        } else {
            OneHandedAnimationUtil$$ExternalSyntheticLambda0 oneHandedAnimationUtil$$ExternalSyntheticLambda0 = new OneHandedAnimationUtil$$ExternalSyntheticLambda0();
            oneHandedAnimationUtil$$ExternalSyntheticLambda0.f$0 = transaction;
            VarHandle.storeStoreFence();
            arrayMap.forEach(oneHandedAnimationUtil$$ExternalSyntheticLambda0);
        }
    }

    public static void setFrameRateStart(ArrayMap<WindowContainerToken, SurfaceControl> arrayMap, SurfaceControl.Transaction transaction) {
        if (DynamicFrameRateManager.getDynamicFrameRateType() == 0) {
            return;
        }
        if (!DynamicFrameRateManager.isTypeEnable(20104)) {
            Slog.d(TAG, "setFrameRateStart invalid typeId return!");
            return;
        }
        SurfaceControl surfaceControlValueAt = arrayMap.valueAt(0);
        if (surfaceControlValueAt != null) {
            boolean frameRate = DynamicFrameRateManager.setFrameRate(surfaceControlValueAt, transaction, 20104, -1, (Bundle) null);
            transaction.apply();
            if (frameRate) {
                sUniqueID = surfaceControlValueAt.hashCode();
            }
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(sUniqueID, TAG, RowView$$ExternalSyntheticOutline0.m("setFrameRateStart success= ", ", sc= ", frameRate));
        }
    }
}
