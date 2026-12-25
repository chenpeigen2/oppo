package com.android.systemui.statusbar.policy;

import android.annotation.Nullable;
import android.app.admin.DeviceAdminInfo;
import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import com.android.systemui.Dumpable;
import com.android.systemui.supervision.data.model.SupervisionModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SecurityController extends CallbackController, Dumpable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SecurityControllerCallback {
        void onStateChanged();
    }

    @Deprecated
    DeviceAdminInfo getDeviceAdminInfo();

    ComponentName getDeviceOwnerComponentOnAnyUser();

    String getDeviceOwnerName();

    CharSequence getDeviceOwnerOrganizationName();

    @Nullable
    Drawable getIcon();

    @Nullable
    CharSequence getLabel();

    String getPrimaryVpnName();

    String getProfileOwnerName();

    @Nullable
    SupervisionModel getSupervisionModel();

    CharSequence getWorkProfileOrganizationName();

    String getWorkProfileVpnName();

    void setSupervisionModel(@Nullable SupervisionModel supervisionModel);
}
