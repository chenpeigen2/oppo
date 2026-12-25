package com.oplus.systemui.notification.dialog;

import com.coui.appcompat.clickablespan.COUIClickableSpan;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleChoiceDialogBuilder$showNotificationLink$1$linkInfo$1 implements COUIClickableSpan.SpannableStrClickListener {
    public /* synthetic */ Function0 $onLinkClick;

    @Override // com.coui.appcompat.clickablespan.COUIClickableSpan.SpannableStrClickListener
    public final void onClick() {
        Function0 function0 = this.$onLinkClick;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
