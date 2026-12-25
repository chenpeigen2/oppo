package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.view.ViewGroup;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewVisibilityHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$$ExternalSyntheticLambda22 implements Function2 {
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ StatusBarIconView f$1;
    public /* synthetic */ ViewGroup f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ViewGroup viewGroup = this.f$0;
        StatusBarIconView statusBarIconView = this.f$1;
        ViewGroup viewGroup2 = this.f$2;
        ModernStatusBarViewVisibilityHelper.Companion.setVisibilityState(((Integer) obj2).intValue(), viewGroup, statusBarIconView);
        viewGroup2.requestLayout();
        return Unit.INSTANCE;
    }
}
