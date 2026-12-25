package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class MediaElementProvider$MediaCarouselElement$LockscreenElement$1$1$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((KeyguardMediaViewModel) this.receiver).onSwipeToDismiss();
        return Unit.INSTANCE;
    }
}
