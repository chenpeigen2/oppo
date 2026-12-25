package com.android.systemui.keyguard.ui.composable.elements;

import android.content.res.Resources;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ShortcutElementProvider f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Resources.NotFoundException {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        shortcutElementProvider.indicationController.showTransientIndication(((Integer) obj).intValue());
        return Unit.INSTANCE;
    }
}
