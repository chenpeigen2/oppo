package com.android.systemui.controls.management;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.UserAwareController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ControlsListingController extends CallbackController, UserAwareController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ControlsListingCallback {
        void onServicesUpdated(List<? extends ControlsServiceInfo> list);
    }

    @Override // com.android.systemui.util.UserAwareController
    /* bridge */ /* synthetic */ default void changeUser(UserHandle userHandle) {
        super.changeUser(userHandle);
    }

    default CharSequence getAppLabel(ComponentName componentName) {
        return "";
    }

    List<ControlsServiceInfo> getCurrentServices();

    @Override // com.android.systemui.util.UserAwareController
    /* synthetic */ int getCurrentUserId();
}
