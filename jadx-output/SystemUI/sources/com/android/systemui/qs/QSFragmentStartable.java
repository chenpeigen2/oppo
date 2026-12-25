package com.android.systemui.qs;

import com.android.systemui.CoreStartable;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.qs.composefragment.QSFragmentCompose;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSFragmentStartable implements CoreStartable {
    private final FragmentService fragmentService;
    private final OplusQsFragmentStartableEx oplusQsFragmentStartableEx;
    private final Provider qsFragmentComposeProvider;

    public QSFragmentStartable(FragmentService fragmentService, OplusQsFragmentStartableEx oplusQsFragmentStartableEx, Provider provider) {
        this.fragmentService = fragmentService;
        this.oplusQsFragmentStartableEx = oplusQsFragmentStartableEx;
        this.qsFragmentComposeProvider = provider;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.oplusQsFragmentStartableEx.addFragmentInstantiationProvider(this.fragmentService);
        this.fragmentService.addFragmentInstantiationProvider(QSFragmentCompose.class, this.qsFragmentComposeProvider);
    }
}
