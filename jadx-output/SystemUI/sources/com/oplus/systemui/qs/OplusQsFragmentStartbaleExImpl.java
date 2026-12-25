package com.oplus.systemui.qs;

import com.android.systemui.fragments.FragmentService;
import com.android.systemui.qs.OplusQsFragmentStartableEx;
import com.android.systemui.qs.deprecated.QSFragmentLegacy;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsFragmentStartbaleExImpl extends OplusQsFragmentStartableEx {
    private final Provider qsFragmentLegacyProvider;

    public OplusQsFragmentStartbaleExImpl(Provider provider) {
        this.qsFragmentLegacyProvider = provider;
    }

    @Override // com.android.systemui.qs.OplusQsFragmentStartableEx
    public void addFragmentInstantiationProvider(FragmentService fragmentService) {
        fragmentService.addFragmentInstantiationProvider(QSFragmentLegacy.class, this.qsFragmentLegacyProvider);
    }
}
