package com.android.compose.theme.typography;

import android.content.Context;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TypefaceNames {
    public static final Companion Companion = new Companion();
    private final String brand;
    private final String plain;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static String getTypefaceName(Context context, Config config) {
            String string = context.getString(context.getResources().getIdentifier(config.getConfigName(), "string", "android"));
            string.getClass();
            if (string.length() <= 0) {
                string = null;
            }
            return string == null ? config.getDefault() : string;
        }

        public final TypefaceNames get(Context context) {
            return new TypefaceNames(getTypefaceName(context, Config.Brand), getTypefaceName(context, Config.Plain));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    final class Config {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Config[] $VALUES;
        public static final Config Brand;
        public static final Config Plain;
        private final String configName;

        /* renamed from: default, reason: not valid java name */
        private final String f33default = "sans-serif";

        static {
            Config config = new Config("Brand", 0, "config_headlineFontFamily");
            Brand = config;
            Config config2 = new Config("Plain", 1, "config_bodyFontFamily");
            Plain = config2;
            Config[] configArr = {config, config2};
            $VALUES = configArr;
            $ENTRIES = EnumEntriesKt.enumEntries(configArr);
        }

        public Config(String str, int i, String str2) {
            this.configName = str2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Config valueOf(String str) {
            return (Config) Enum.valueOf(Config.class, str);
        }

        public static Config[] values() {
            return (Config[]) $VALUES.clone();
        }

        public final String getConfigName() {
            return this.configName;
        }

        public final String getDefault() {
            return this.f33default;
        }
    }

    public TypefaceNames(String str, String str2) {
        this.brand = str;
        this.plain = str2;
    }

    public final String component1() {
        return this.brand;
    }

    public final String component2() {
        return this.plain;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypefaceNames)) {
            return false;
        }
        TypefaceNames typefaceNames = (TypefaceNames) obj;
        return Intrinsics.areEqual(this.brand, typefaceNames.brand) && Intrinsics.areEqual(this.plain, typefaceNames.plain);
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getPlain() {
        return this.plain;
    }

    public final int hashCode() {
        return this.plain.hashCode() + (this.brand.hashCode() * 31);
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("TypefaceNames(brand=", this.brand, ", plain=", this.plain, ")");
    }
}
