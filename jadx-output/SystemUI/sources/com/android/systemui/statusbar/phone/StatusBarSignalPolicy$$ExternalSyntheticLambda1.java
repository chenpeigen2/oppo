package com.android.systemui.statusbar.phone;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarSignalPolicy$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarSignalPolicy f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        boolean z = false;
        StatusBarSignalPolicy statusBarSignalPolicy = this.f$0;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = statusBarSignalPolicy.mSlotAirplane;
                StatusBarIconController statusBarIconController = statusBarSignalPolicy.mIconController;
                if (zBooleanValue && !statusBarSignalPolicy.mHideAirplane) {
                    z = true;
                }
                StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
                statusBarIconControllerImpl.setIconVisibility(str, z);
                if (z) {
                    statusBarIconControllerImpl.setIcon(str, R.drawable.stat_sys_airplane_mode, statusBarSignalPolicy.mContext.getString(R.string.accessibility_airplane_mode));
                    break;
                }
                break;
            default:
                Icon.Resource resource = (Icon.Resource) obj;
                String str2 = statusBarSignalPolicy.mSlotEthernet;
                StatusBarIconController statusBarIconController2 = statusBarSignalPolicy.mIconController;
                if (resource == null) {
                    ((StatusBarIconControllerImpl) statusBarIconController2).setIconVisibility(str2, false);
                    break;
                } else {
                    StatusBarIconControllerImpl statusBarIconControllerImpl2 = (StatusBarIconControllerImpl) statusBarIconController2;
                    statusBarIconControllerImpl2.setIcon(str2, resource.getResId().intValue(), ContentDescription.loadContentDescription(resource.getContentDescription(), statusBarSignalPolicy.mContext));
                    statusBarIconControllerImpl2.setIconVisibility(str2, true);
                    break;
                }
        }
    }
}
