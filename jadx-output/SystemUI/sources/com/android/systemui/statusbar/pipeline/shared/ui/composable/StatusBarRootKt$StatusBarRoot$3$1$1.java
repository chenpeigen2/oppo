package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.view.View;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final /* synthetic */ class StatusBarRootKt$StatusBarRoot$3$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((SystemStatusEventAnimationInteractor) this.receiver).animateStatusBarContentForChipEnter((View) obj);
        return Unit.INSTANCE;
    }
}
