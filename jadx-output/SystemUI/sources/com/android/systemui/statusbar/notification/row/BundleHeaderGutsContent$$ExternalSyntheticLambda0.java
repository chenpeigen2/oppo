package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BundleHeaderGutsContent$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ BundleRepository f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.invoke(Integer.valueOf(this.f$1.getBundleType()), Boolean.FALSE);
        return Unit.INSTANCE;
    }
}
