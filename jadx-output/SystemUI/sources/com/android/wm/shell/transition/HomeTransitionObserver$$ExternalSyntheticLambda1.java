package com.android.wm.shell.transition;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HomeTransitionObserver$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HomeTransitionObserver f$0;
    public /* synthetic */ Transitions f$1;

    public /* synthetic */ HomeTransitionObserver$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setHomeTransitionListener$0(this.f$1, (HomeTransitionObserver) obj);
                break;
            default:
                this.f$0.lambda$setHomeTransitionListener$1(this.f$1, (HomeTransitionObserver) obj);
                break;
        }
    }
}
