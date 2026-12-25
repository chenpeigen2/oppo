package com.android.systemui.statusbar.notification.row.icon;

import com.android.launcher3.icons.BitmapInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AppIconProviderImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppIconProviderImpl f$0;

    public /* synthetic */ AppIconProviderImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        AppIconProviderImpl appIconProviderImpl = this.f$0;
        BitmapInfo bitmapInfo = (BitmapInfo) obj;
        switch (i) {
            case 0:
                return appIconProviderImpl.createIconDrawable(bitmapInfo, false, false);
            default:
                return appIconProviderImpl.createIconDrawable(bitmapInfo, true, true);
        }
    }
}
