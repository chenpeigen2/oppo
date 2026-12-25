package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BouncerOverlayContentViewModel f$0;
    public /* synthetic */ PointerInputScope f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.f$0;
        PointerInputScope pointerInputScope = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (((Offset) obj).packedValue >> 32));
        int iMo230getSizeYbymL2g = (int) (pointerInputScope.mo230getSizeYbymL2g() >> 32);
        float f = BouncerContentKt.UserSwitcherDropdownExtraWidth;
        bouncerOverlayContentViewModel.onDoubleTap(fIntBitsToFloat <= ((float) (iMo230getSizeYbymL2g / 2)) ? !(!z || z2) : z && z2);
        return Unit.INSTANCE;
    }
}
