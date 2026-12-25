package com.android.systemui.globalactions;

import android.R;
import android.annotation.Nullable;
import android.content.Context;
import android.nearby.NearbyManager;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ShutdownUi {
    public final Context mContext;
    public final NearbyManager mNearbyManager;

    public ShutdownUi(Context context, NearbyManager nearbyManager) {
        this.mContext = context;
        this.mNearbyManager = nearbyManager;
    }

    @Nullable
    public String getReasonMessage(@Nullable String str) {
        if (str != null && str.startsWith("recovery-update")) {
            return this.mContext.getString(R.string.usb_notification_message);
        }
        if (str == null || !str.equals("recovery")) {
            return null;
        }
        return this.mContext.getString(R.string.usb_midi_peripheral_product_name);
    }

    public int getRebootMessage(boolean z, @Nullable String str) {
        if (str != null && str.startsWith("recovery-update")) {
            return R.string.usb_mtp_notification_title;
        }
        if ((str == null || !str.equals("recovery")) && !z) {
            return 17042089;
        }
        return R.string.usb_midi_peripheral_name;
    }

    public int getShutdownDialogContent(boolean z) {
        int poweredOffFindingMode = this.mNearbyManager.getPoweredOffFindingMode();
        if (poweredOffFindingMode != 1 && poweredOffFindingMode != 0) {
            if (poweredOffFindingMode == 2) {
                return z ? R.layout.transient_notification_with_icon : com.android.systemui.R.layout.shutdown_dialog_finder_active;
            }
            RecordingInputConnection$$ExternalSyntheticOutline0.m(poweredOffFindingMode, "Unexpected value for finder active: ", "ShutdownUi");
        }
        return R.layout.transient_notification_with_icon;
    }
}
