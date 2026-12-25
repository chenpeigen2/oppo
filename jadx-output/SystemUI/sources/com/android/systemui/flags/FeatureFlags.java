package com.android.systemui.flags;

import android.util.Dumpable;
import com.android.systemui.flags.FlagListenable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FeatureFlags extends FlagListenable, Dumpable {
    @Override // com.android.systemui.flags.FlagListenable
    /* synthetic */ void addListener(Flag flag, FlagListenable.Listener listener);

    int getInt(IntFlag intFlag);

    int getInt(ResourceIntFlag resourceIntFlag);

    String getString(ResourceStringFlag resourceStringFlag);

    String getString(StringFlag stringFlag);

    boolean isEnabled(ReleasedFlag releasedFlag);

    boolean isEnabled(ResourceBooleanFlag resourceBooleanFlag);

    boolean isEnabled(SysPropBooleanFlag sysPropBooleanFlag);

    boolean isEnabled(UnreleasedFlag unreleasedFlag);

    @Override // com.android.systemui.flags.FlagListenable
    /* synthetic */ void removeListener(FlagListenable.Listener listener);
}
