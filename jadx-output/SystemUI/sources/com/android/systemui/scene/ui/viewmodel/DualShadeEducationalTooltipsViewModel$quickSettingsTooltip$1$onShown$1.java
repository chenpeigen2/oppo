package com.android.systemui.scene.ui.viewmodel;

import com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class DualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1$onShown$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((DualShadeEducationInteractor) this.receiver).recordQuickSettingsShadeTooltipImpression();
        return Unit.INSTANCE;
    }
}
