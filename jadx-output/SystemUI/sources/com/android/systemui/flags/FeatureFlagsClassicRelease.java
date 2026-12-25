package com.android.systemui.flags;

import android.content.res.Resources;
import com.android.systemui.flags.FlagListenable;
import com.android.systemui.recordissue.IssueRecordingState;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FeatureFlagsClassicRelease implements FeatureFlagsClassic {
    public final Resources mResources;
    public final ServerFlagReader mServerFlagReader;
    public final SystemPropertiesHelper mSystemProperties;
    public final Map mBooleanCache = new HashMap();
    public final Map mStringCache = new HashMap();
    public final Map mIntCache = new HashMap();

    public FeatureFlagsClassicRelease(Resources resources, SystemPropertiesHelper systemPropertiesHelper, ServerFlagReader serverFlagReader, Map<String, Flag> map, Restarter restarter) {
        this.mResources = resources;
        this.mSystemProperties = systemPropertiesHelper;
        this.mServerFlagReader = serverFlagReader;
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags, com.android.systemui.flags.FlagListenable
    public final void addListener(Flag flag, FlagListenable.Listener listener) {
    }

    @Override // android.util.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        printWriter.println("can override: false");
        Map<String, Flag> knownFlags = FlagsFactory.INSTANCE.getKnownFlags();
        printWriter.println("Booleans: ");
        Iterator<Map.Entry<String, Flag>> it = knownFlags.entrySet().iterator();
        while (it.hasNext()) {
            Flag value = it.next().getValue();
            if ((value instanceof BooleanFlag) && ((z2 = value instanceof ResourceBooleanFlag)) && ((z3 = value instanceof SysPropBooleanFlag))) {
                if (this.mBooleanCache.containsKey(value.getName())) {
                    z4 = false;
                } else if (z3) {
                    SysPropBooleanFlag sysPropBooleanFlag = (SysPropBooleanFlag) value;
                    z4 = this.mSystemProperties.getBoolean(sysPropBooleanFlag.getName(), sysPropBooleanFlag.getDefault().booleanValue());
                } else {
                    z4 = z2 ? this.mResources.getBoolean(((ResourceBooleanFlag) value).getResourceId()) : ((BooleanFlag) value).getDefault().booleanValue();
                }
                printWriter.println("  " + value.getName() + IssueRecordingState.TAG_TITLE_DELIMITER + ((HashMap) this.mBooleanCache).getOrDefault(value.getName(), Boolean.valueOf(z4)));
            }
        }
        printWriter.println("Strings: ");
        Iterator<Map.Entry<String, Flag>> it2 = knownFlags.entrySet().iterator();
        while (it2.hasNext()) {
            Flag value2 = it2.next().getValue();
            if ((value2 instanceof StringFlag) && ((z = value2 instanceof ResourceStringFlag))) {
                String str = (String) ((HashMap) this.mStringCache).getOrDefault(value2.getName(), !this.mBooleanCache.containsKey(value2.getName()) ? z ? this.mResources.getString(((ResourceStringFlag) value2).getResourceId()) : ((StringFlag) value2).getDefault() : "");
                printWriter.println("  " + value2.getName() + ": [length=" + str.length() + "] \"" + str + "\"");
            }
        }
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags
    public final int getInt(IntFlag intFlag) {
        String name = intFlag.getName();
        Integer num = intFlag.getDefault();
        num.intValue();
        if (!this.mIntCache.containsKey(name)) {
            this.mIntCache.put(name, num);
        }
        return ((Integer) this.mIntCache.get(name)).intValue();
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags
    public final String getString(ResourceStringFlag resourceStringFlag) throws Resources.NotFoundException {
        String name = resourceStringFlag.getName();
        String string = this.mResources.getString(resourceStringFlag.getResourceId());
        Objects.requireNonNull(string);
        if (!this.mStringCache.containsKey(name)) {
            this.mStringCache.put(name, string);
        }
        return (String) this.mStringCache.get(name);
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags
    public final boolean isEnabled(SysPropBooleanFlag sysPropBooleanFlag) {
        return isEnabledInternal(sysPropBooleanFlag.getName(), this.mSystemProperties.getBoolean(sysPropBooleanFlag.getName(), sysPropBooleanFlag.getDefault().booleanValue()));
    }

    public final boolean isEnabledInternal(String str, boolean z) {
        if (!this.mBooleanCache.containsKey(str)) {
            this.mBooleanCache.put(str, Boolean.valueOf(z));
        }
        return ((Boolean) ((HashMap) this.mBooleanCache).getOrDefault(str, Boolean.valueOf(z))).booleanValue();
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags, com.android.systemui.flags.FlagListenable
    public final void removeListener(FlagListenable.Listener listener) {
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags
    public boolean isEnabled(ReleasedFlag releasedFlag) {
        return isEnabledInternal(releasedFlag.getName(), this.mServerFlagReader.readServerOverride(releasedFlag.getNamespace(), releasedFlag.getName(), true));
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags
    public final boolean isEnabled(ResourceBooleanFlag resourceBooleanFlag) {
        return isEnabledInternal(resourceBooleanFlag.getName(), this.mResources.getBoolean(resourceBooleanFlag.getResourceId()));
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags
    public boolean isEnabled(UnreleasedFlag unreleasedFlag) {
        return false;
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags
    public final int getInt(ResourceIntFlag resourceIntFlag) {
        return this.mResources.getInteger(resourceIntFlag.getResourceId());
    }

    @Override // com.android.systemui.flags.FeatureFlagsClassic, com.android.systemui.flags.FeatureFlags
    public final String getString(StringFlag stringFlag) {
        String name = stringFlag.getName();
        String str = stringFlag.getDefault();
        if (!this.mStringCache.containsKey(name)) {
            this.mStringCache.put(name, str);
        }
        return (String) this.mStringCache.get(name);
    }
}
