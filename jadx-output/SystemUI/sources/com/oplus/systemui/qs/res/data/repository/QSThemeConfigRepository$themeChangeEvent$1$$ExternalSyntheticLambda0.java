package com.oplus.systemui.qs.res.data.repository;

import com.oplusos.systemui.common.receiver.ThemeReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class QSThemeConfigRepository$themeChangeEvent$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSThemeConfigRepository$themeChangeEvent$1$listener$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ThemeReceiver.Companion.getInstance().removeListener(this.f$0);
        return Unit.INSTANCE;
    }
}
