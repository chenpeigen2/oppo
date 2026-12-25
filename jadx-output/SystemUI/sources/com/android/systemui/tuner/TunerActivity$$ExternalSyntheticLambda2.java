package com.android.systemui.tuner;

import com.android.systemui.fragments.FragmentService;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TunerActivity$$ExternalSyntheticLambda2 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = TunerActivity.$r8$clinit;
        Iterator it = ((FragmentService) obj).mHosts.values().iterator();
        while (it.hasNext()) {
            ((FragmentService.FragmentHostState) it.next()).mFragmentHostManager.mFragments.dispatchDestroy();
        }
    }
}
