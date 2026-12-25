package com.android.systemui.qs;

import com.android.systemui.R;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSSecurityFooterUtils$$ExternalSyntheticLambda1 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSSecurityFooterUtils f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.mContext.getString(R.string.quick_settings_disclosure_management_named_vpn, this.f$1);
            case 1:
                return this.f$0.mContext.getString(R.string.monitoring_description_managed_device_named_vpn, this.f$1);
            case 2:
                return this.f$0.mContext.getString(R.string.monitoring_description_managed_profile_named_vpn, this.f$1);
            case 3:
                return this.f$0.mContext.getString(R.string.monitoring_description_personal_profile_named_vpn, this.f$1);
            case 4:
                return this.f$0.mContext.getString(R.string.quick_settings_disclosure_managed_profile_named_vpn, this.f$1);
            default:
                return this.f$0.mContext.getString(R.string.quick_settings_disclosure_personal_profile_named_vpn, this.f$1);
        }
    }
}
