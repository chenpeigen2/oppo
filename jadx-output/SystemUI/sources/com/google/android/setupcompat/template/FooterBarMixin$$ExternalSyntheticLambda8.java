package com.google.android.setupcompat.template;

import android.view.View;
import com.google.android.setupcompat.util.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FooterBarMixin$$ExternalSyntheticLambda8 implements View.OnClickListener {
    public /* synthetic */ FooterBarMixin f$0;
    public /* synthetic */ FooterButton f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FooterBarMixin footerBarMixin = this.f$0;
        FooterButton footerButton = this.f$1;
        Logger logger = FooterBarMixin.LOG;
        if (view.getId() == footerBarMixin.primaryButtonId) {
            logger.atInfo("Primary button is clicked.");
            footerBarMixin.metrics.buttonClickOrder.add(String.valueOf(1));
        } else if (view.getId() == footerBarMixin.secondaryButtonId) {
            logger.atInfo("Secondary button is clicked.");
            footerBarMixin.metrics.buttonClickOrder.add(String.valueOf(2));
        } else if (view.getId() == footerBarMixin.tertiaryButtonId) {
            logger.atInfo("Tertiary button is clicked.");
            footerBarMixin.metrics.buttonClickOrder.add(String.valueOf(3));
        }
        footerButton.onClick(view);
    }
}
