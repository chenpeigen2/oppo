package com.android.systemui.util.kotlin;

import com.android.systemui.statusbar.phone.ManagedProfileController;
import com.android.systemui.statusbar.phone.ManagedProfileControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ManagedProfileControllerExtKt$hasActiveWorkProfile$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ManagedProfileController f$0;
    public /* synthetic */ ManagedProfileControllerExtKt$hasActiveWorkProfile$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((ManagedProfileControllerImpl) this.f$0).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
