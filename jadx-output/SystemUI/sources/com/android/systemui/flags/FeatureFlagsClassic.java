package com.android.systemui.flags;

import com.android.systemui.flags.FlagListenable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FeatureFlagsClassic extends FeatureFlags {
    @Override // com.android.systemui.flags.FeatureFlags, com.android.systemui.flags.FlagListenable
    /* synthetic */ void addListener(Flag flag, FlagListenable.Listener listener);

    @Override // com.android.systemui.flags.FeatureFlags
    /* synthetic */ int getInt(IntFlag intFlag);

    @Override // com.android.systemui.flags.FeatureFlags
    /* synthetic */ int getInt(ResourceIntFlag resourceIntFlag);

    @Override // com.android.systemui.flags.FeatureFlags
    /* synthetic */ String getString(ResourceStringFlag resourceStringFlag);

    @Override // com.android.systemui.flags.FeatureFlags
    /* synthetic */ String getString(StringFlag stringFlag);

    @Override // com.android.systemui.flags.FeatureFlags
    /* synthetic */ boolean isEnabled(ReleasedFlag releasedFlag);

    @Override // com.android.systemui.flags.FeatureFlags
    /* synthetic */ boolean isEnabled(ResourceBooleanFlag resourceBooleanFlag);

    @Override // com.android.systemui.flags.FeatureFlags
    /* synthetic */ boolean isEnabled(SysPropBooleanFlag sysPropBooleanFlag);

    @Override // com.android.systemui.flags.FeatureFlags
    /* synthetic */ boolean isEnabled(UnreleasedFlag unreleasedFlag);

    @Override // com.android.systemui.flags.FeatureFlags, com.android.systemui.flags.FlagListenable
    /* synthetic */ void removeListener(FlagListenable.Listener listener);
}
