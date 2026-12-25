package androidx.window.area;

import androidx.window.extensions.area.ExtensionWindowAreaStatus;
import androidx.window.reflection.Consumer2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WindowAreaControllerImpl$$ExternalSyntheticLambda2 implements Consumer2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowAreaControllerImpl f$0;

    public /* synthetic */ WindowAreaControllerImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.window.reflection.Consumer2
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        WindowAreaControllerImpl windowAreaControllerImpl = this.f$0;
        switch (i) {
            case 0:
                WindowAreaControllerImpl.m4805$r8$lambda$X4_O4ZbKh0y4polQ6_wsRuEia8(windowAreaControllerImpl, ((Integer) obj).intValue());
                break;
            default:
                WindowAreaControllerImpl.$r8$lambda$TveVUEOuqAawoIGt5qXEZ_y4Uwg(windowAreaControllerImpl, (ExtensionWindowAreaStatus) obj);
                break;
        }
    }
}
