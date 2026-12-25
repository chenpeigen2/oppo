package com.android.wm.shell.transition;

import android.os.IBinder;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DefaultMixedHandler$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultMixedHandler f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ DefaultMixedHandler$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$handleRecentsRequest$1(this.f$1, (IBinder) obj);
                break;
            case 1:
                this.f$0.lambda$handleRecentsRequest$2(this.f$1, (IBinder) obj);
                break;
            default:
                this.f$0.lambda$handleRecentsRequest$3(this.f$1, (IBinder) obj);
                break;
        }
    }
}
