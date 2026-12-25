package com.android.systemui.statusbar;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StatusBarStateControllerExtKt$expansionChanges$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StatusBarStateController f$0;
    public /* synthetic */ StatusBarStateControllerExtKt$expansionChanges$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
