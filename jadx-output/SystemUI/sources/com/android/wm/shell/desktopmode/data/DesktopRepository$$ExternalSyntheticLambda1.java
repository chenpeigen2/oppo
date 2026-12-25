package com.android.wm.shell.desktopmode.data;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopRepository$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopRepository f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ DesktopRepository$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DesktopRepository.unminimizeTask$lambda$59(this.f$0, this.f$1, (Desk) obj);
            case 1:
                return DesktopRepository.removeTaskFromDisplay$lambda$62(this.f$0, this.f$1, (Desk) obj);
            default:
                return DesktopRepository.removeClosingTask$lambda$36(this.f$1, this.f$0, (Desk) obj);
        }
    }
}
