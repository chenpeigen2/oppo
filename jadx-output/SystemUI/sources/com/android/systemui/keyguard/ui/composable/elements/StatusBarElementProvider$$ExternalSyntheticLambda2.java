package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StatusBarElementProvider$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ StatusBarElementProvider f$0;
    public /* synthetic */ KeyguardStatusBarView f$1;
    public /* synthetic */ KeyguardStatusBarViewModel f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ KeyguardStatusBarViewController f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Resources.NotFoundException {
        StatusBarElementProvider statusBarElementProvider = this.f$0;
        KeyguardStatusBarView keyguardStatusBarView = this.f$1;
        StatusBarElementProvider.$r8$lambda$qb0fU_14jT9csqT_dNPopwpfmJU(statusBarElementProvider, keyguardStatusBarView, this.f$2, this.f$4);
        return keyguardStatusBarView;
    }
}
