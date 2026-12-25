package com.google.android.setupcompat.template;

import android.widget.LinearLayout;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FooterBarMixin$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LinearLayout.LayoutParams f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        LinearLayout.LayoutParams layoutParams = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                layoutParams.setMarginEnd(iIntValue);
                break;
            default:
                layoutParams.setMarginStart(iIntValue);
                break;
        }
    }
}
