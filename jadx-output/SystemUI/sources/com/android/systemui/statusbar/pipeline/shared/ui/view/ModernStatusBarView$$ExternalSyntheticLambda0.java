package com.android.systemui.statusbar.pipeline.shared.ui.view;

import com.android.systemui.statusbar.phone.OplusSysIconVisStateApplier;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ModernStatusBarView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ModernStatusBarView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ModernStatusBarView modernStatusBarView = this.f$0;
        ModernStatusBarView.Companion companion = ModernStatusBarView.Companion;
        return new OplusSysIconVisStateApplier(modernStatusBarView);
    }
}
