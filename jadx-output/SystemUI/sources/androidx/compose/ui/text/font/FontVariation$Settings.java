package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FontVariation$Settings {
    private final List<FontVariation$Setting> settings;

    public FontVariation$Settings(FontVariation$Setting... fontVariation$SettingArr) {
        if (fontVariation$SettingArr.length <= 0) {
            this.settings = ArraysKt___ArraysKt.toList(fontVariation$SettingArr);
        } else {
            FontVariation$Setting fontVariation$Setting = fontVariation$SettingArr[0];
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FontVariation$Settings) && Intrinsics.areEqual(this.settings, ((FontVariation$Settings) obj).settings);
    }

    public final boolean getNeedsDensity$ui_text() {
        return false;
    }

    public final List<FontVariation$Setting> getSettings() {
        return this.settings;
    }

    public final int hashCode() {
        return this.settings.hashCode();
    }
}
