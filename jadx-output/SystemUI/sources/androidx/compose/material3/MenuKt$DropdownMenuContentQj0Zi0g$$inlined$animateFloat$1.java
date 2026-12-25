package androidx.compose.material3;

import androidx.compose.animation.core.Transition;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: androidx.compose.material3.MenuKt$DropdownMenuContent-Qj0Zi0g$$inlined$animateFloat$1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class MenuKt$DropdownMenuContentQj0Zi0g$$inlined$animateFloat$1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition $this_animateValue;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return this.$this_animateValue.getTargetState();
            case 1:
                return this.$this_animateValue.getSegment();
            case 2:
                return this.$this_animateValue.getTargetState();
            default:
                return this.$this_animateValue.getSegment();
        }
    }
}
