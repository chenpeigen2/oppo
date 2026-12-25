package com.google.android.setupdesign;

import android.widget.PopupWindow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FeatureHighlightPopup$$ExternalSyntheticLambda0 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FeatureHighlightPopup f$0;

    public /* synthetic */ FeatureHighlightPopup$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int i = this.$r8$classId;
        FeatureHighlightPopup featureHighlightPopup = this.f$0;
        switch (i) {
            case 0:
                featureHighlightPopup.popUpWindow = null;
                break;
            default:
                FeatureHighlightPopup.$r8$lambda$1r6zY1OxUrfzcE_7_DuoUYHaTw8(featureHighlightPopup);
                break;
        }
    }
}
