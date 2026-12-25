package com.android.systemui.fragments;

import android.app.Fragment;
import com.android.systemui.fragments.FragmentHostManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FragmentHostManager$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Fragment f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Fragment fragment = this.f$1;
        FragmentHostManager.FragmentListener fragmentListener = (FragmentHostManager.FragmentListener) obj;
        switch (i) {
            case 0:
                fragmentListener.onFragmentViewCreated(fragment);
                break;
            default:
                fragmentListener.onFragmentViewDestroyed(fragment);
                break;
        }
    }
}
