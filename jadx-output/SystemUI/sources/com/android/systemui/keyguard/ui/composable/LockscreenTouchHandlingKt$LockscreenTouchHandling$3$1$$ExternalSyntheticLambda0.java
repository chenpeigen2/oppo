package com.android.systemui.keyguard.ui.composable;

import androidx.compose.ui.geometry.Offset;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardTouchHandlingViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel = this.f$0;
        Offset offset = (Offset) obj;
        switch (i) {
            case 0:
                keyguardTouchHandlingViewModel.onDoubleClick();
                break;
            case 1:
                if (keyguardTouchHandlingViewModel.isLongPressHandlingEnabled()) {
                    keyguardTouchHandlingViewModel.onLongPress();
                }
                break;
            default:
                keyguardTouchHandlingViewModel.onClick(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)));
                break;
        }
        return Unit.INSTANCE;
    }
}
