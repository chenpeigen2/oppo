package com.android.systemui.plugins.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenScope$Companion$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenScope.Companion f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ ElementKey f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;

    public /* synthetic */ LockscreenScope$Companion$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return LockscreenScope.Companion.ElementWithValues$lambda$7(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, ((Integer) obj2).intValue());
            case 1:
                return LockscreenScope.Companion.Element$lambda$6(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, ((Integer) obj2).intValue());
            default:
                return LockscreenScope.Companion.MovableElement$lambda$8(this.f$0, this.f$1, (MovableElementKey) this.f$2, this.f$3, this.f$4, (Composer) obj, ((Integer) obj2).intValue());
        }
    }
}
