package com.android.settingslib.metadata;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CatalystFlagProviderFactory implements CatalystFlagProvider {
    public static final CatalystFlagProviderFactory INSTANCE = new CatalystFlagProviderFactory();
    private static CatalystFlagProvider currentProvider = new AospCatalystFlagProvider();

    @Override // com.android.settingslib.metadata.CatalystFlagProvider
    public final boolean catalystUseKeyParameters() {
        return currentProvider.catalystUseKeyParameters();
    }

    public final CatalystFlagProvider getInstance() {
        return currentProvider;
    }

    public final void setProvider(CatalystFlagProvider catalystFlagProvider) {
        currentProvider = catalystFlagProvider;
    }
}
