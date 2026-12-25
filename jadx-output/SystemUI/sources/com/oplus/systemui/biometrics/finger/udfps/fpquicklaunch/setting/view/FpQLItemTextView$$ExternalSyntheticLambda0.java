package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view;

import android.content.res.Resources;
import android.widget.TextView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.IconConfigUtils;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FpQLItemTextView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FpQLItemTextView f$0;

    public /* synthetic */ FpQLItemTextView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        float styleIconSize;
        int i = this.$r8$classId;
        FpQLItemTextView fpQLItemTextView = this.f$0;
        switch (i) {
            case 0:
                styleIconSize = IconConfigUtils.getStyleIconSize(((TextView) fpQLItemTextView).mContext.getResources());
                break;
            case 1:
                styleIconSize = IconConfigUtils.getForegroundIconSize(((TextView) fpQLItemTextView).mContext.getResources());
                break;
            case 2:
                styleIconSize = FpQLItemTextView.$r8$lambda$FjdXCdSX4nmtppOe9WMNfisP5pU(fpQLItemTextView);
                break;
            case 3:
                styleIconSize = FpQLItemTextView.m10169$r8$lambda$eDiUSPRs6qVsRMfC0JR30wSDfo(fpQLItemTextView);
                break;
            default:
                styleIconSize = FpQLItemTextView.$r8$lambda$g2m3jKUBpYjhlEhOkGHHvW6wZq0(fpQLItemTextView);
                break;
        }
        return Float.valueOf(styleIconSize);
    }
}
