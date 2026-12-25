package com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        int i = this.$r8$classId;
        String str2 = this.f$0;
        CastToOtherDeviceChipViewModel.Companion companion = CastToOtherDeviceChipViewModel.Companion;
        switch (i) {
            case 0:
                str = "Stop casting requested from dialog (router) package = ";
                break;
            default:
                str = "Stop casting requested from dialog (projection) package = ";
                break;
        }
        return FileProvider$$ExternalSyntheticOutline0.m(str, str2);
    }
}
