package androidx.fragment.app;

import androidx.core.util.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FragmentActivity$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FragmentActivity f$0;

    public /* synthetic */ FragmentActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        FragmentActivity fragmentActivity = this.f$0;
        switch (i) {
            case 0:
                fragmentActivity.mFragments.noteStateNotSaved();
                break;
            default:
                fragmentActivity.mFragments.noteStateNotSaved();
                break;
        }
    }
}
