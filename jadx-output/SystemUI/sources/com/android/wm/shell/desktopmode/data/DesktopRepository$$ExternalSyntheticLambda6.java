package com.android.wm.shell.desktopmode.data;

import android.graphics.Rect;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopRepository$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DesktopRepository$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return DesktopRepository.getDisplayIdForTask$lambda$60(this.f$0, (Ref$ObjectRef) this.f$1, ((Integer) obj).intValue(), (Desk) obj2);
            default:
                return DesktopRepository.addOrMoveTaskToTopOfDesk$lambda$57(this.f$0, (Rect) this.f$1, ((Integer) obj).intValue(), (Desk) obj2);
        }
    }
}
