package com.oplus.systemui.subdisplay.security;

import com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardTipView$keyguardTipsCallback$1;
import com.oplus.systemui.subdisplay.security.SubKeyguardForbidTipController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubKeyguardForbidTipController$notifyTipsUpdateInner$2 implements Consumer {
    public /* synthetic */ String $tipsContent;
    public /* synthetic */ String $tipsTitle;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        SubKeyguardForbidTipController.KeyguardTipsCallback keyguardTipsCallback = (SubKeyguardForbidTipController.KeyguardTipsCallback) obj;
        if (keyguardTipsCallback != null) {
            ((SubDisplayKeyguardTipView$keyguardTipsCallback$1) keyguardTipsCallback).updateKeyguardTips(this.$tipsTitle, this.$tipsContent);
        }
    }
}
