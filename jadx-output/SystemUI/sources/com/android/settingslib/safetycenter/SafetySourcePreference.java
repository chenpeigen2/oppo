package com.android.settingslib.safetycenter;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.android.settingslib.R$styleable;
import com.android.systemui.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SafetySourcePreference extends Preference {
    public static final Companion Companion = new Companion();
    private Profile profile;
    private String safetySource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Profile {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Profile[] $VALUES;
        public static final Companion Companion;
        public static final Profile PERSONAL;
        private static final Map<Integer, Profile> intValueToProfileMap;
        private final int intValue;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final Profile fromIntValue(int i) {
                Profile profile = (Profile) Profile.intValueToProfileMap.get(Integer.valueOf(i));
                return profile == null ? Profile.PERSONAL : profile;
            }
        }

        static {
            Profile profile = new Profile("PERSONAL", 0, 0);
            PERSONAL = profile;
            Profile[] profileArr = {profile, new Profile("WORK", 1, 1), new Profile("PRIVATE", 2, 2)};
            $VALUES = profileArr;
            $ENTRIES = EnumEntriesKt.enumEntries(profileArr);
            Companion = new Companion();
            EnumEntries entries = getEntries();
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
            for (Object obj : entries) {
                linkedHashMap.put(Integer.valueOf(((Profile) obj).intValue), obj);
            }
            intValueToProfileMap = linkedHashMap;
        }

        public Profile(String str, int i, int i2) {
            this.intValue = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Profile valueOf(String str) {
            return (Profile) Enum.valueOf(Profile.class, str);
        }

        public static Profile[] values() {
            return (Profile[]) $VALUES.clone();
        }

        public final int getIntValue() {
            return this.intValue;
        }
    }

    public SafetySourcePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.profile = Profile.PERSONAL;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SafetySourcePreference, i, i2);
            this.safetySource = typedArrayObtainStyledAttributes.getString(1);
            this.profile = Profile.Companion.fromIntValue(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final Profile getProfile() {
        return this.profile;
    }

    public final String getSafetySource() {
        return this.safetySource;
    }

    public final void setProfile(Profile profile) {
        this.profile = profile;
    }

    public final void setSafetySource(String str) {
        this.safetySource = str;
    }

    public SafetySourcePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public SafetySourcePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ SafetySourcePreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.preferenceStyle : i, 0);
    }

    public SafetySourcePreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
