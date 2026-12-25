package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenElementFactoryImpl$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ LockscreenScope f$0;
    public /* synthetic */ BaseLockscreenElement f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.getContext().getOnElementPositioned().invoke(this.f$1.getKey(), VRectF.m6343boximpl(VRectF.m6348constructorimpl(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, true))));
        return Unit.INSTANCE;
    }
}
