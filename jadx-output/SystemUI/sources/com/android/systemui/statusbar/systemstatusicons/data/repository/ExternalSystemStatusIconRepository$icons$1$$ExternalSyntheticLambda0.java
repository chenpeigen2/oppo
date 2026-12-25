package com.android.systemui.statusbar.systemstatusicons.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ExternalSystemStatusIconRepository$icons$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CommandQueue f$0;
    public /* synthetic */ ExternalSystemStatusIconRepository$icons$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeCallback((CommandQueue.Callbacks) this.f$1);
        return Unit.INSTANCE;
    }
}
