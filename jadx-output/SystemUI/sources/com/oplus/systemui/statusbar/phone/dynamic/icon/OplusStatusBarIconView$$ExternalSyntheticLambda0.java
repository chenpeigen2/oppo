package com.oplus.systemui.statusbar.phone.dynamic.icon;

import com.android.systemui.statusbar.phone.OplusSysIconVisStateApplier;
import com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusStatusBarIconView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusStatusBarIconView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusStatusBarIconView oplusStatusBarIconView = this.f$0;
        OplusStatusBarIconView.Companion companion = OplusStatusBarIconView.Companion;
        return new OplusSysIconVisStateApplier(oplusStatusBarIconView);
    }
}
