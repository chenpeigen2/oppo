package com.android.systemui.statusbar;

import android.content.ComponentName;
import android.content.res.Resources;
import com.android.systemui.R;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda6 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        ComponentName deviceOwnerComponentOnAnyUser;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((Resources) obj).getString(R.string.do_disclosure_generic);
            default:
                KeyguardIndicationController keyguardIndicationController = (KeyguardIndicationController) obj;
                boolean zIsDeviceManaged = keyguardIndicationController.mDevicePolicyManager.isDeviceManaged();
                if (zIsDeviceManaged && (deviceOwnerComponentOnAnyUser = keyguardIndicationController.mDevicePolicyManager.getDeviceOwnerComponentOnAnyUser()) != null && "com.coloros.lockassistant".equals(deviceOwnerComponentOnAnyUser.getPackageName())) {
                    zIsDeviceManaged = false;
                }
                return Boolean.valueOf(zIsDeviceManaged || keyguardIndicationController.mDevicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile());
        }
    }
}
