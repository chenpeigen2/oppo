package com.oplus.flashback.manager;

import com.oplus.flashback.model.data.FlashViewsImpl;
import java.io.PrintWriter;
import java.util.function.Consumer;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackManager$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FlashBackManager$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) obj;
                if (((Ref$IntRef) obj2).element == 0) {
                    flashViewsImpl.requestFocus();
                }
                r1.element--;
                break;
            default:
                ((FlashViewsImpl) obj).dump((PrintWriter) obj2, "  ");
                break;
        }
    }
}
