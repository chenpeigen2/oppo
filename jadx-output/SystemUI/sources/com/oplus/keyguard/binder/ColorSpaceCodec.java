package com.oplus.keyguard.binder;

import android.graphics.ColorSpace;
import android.os.Bundle;
import android.os.Parcel;
import com.oplus.keyguard.util.LogLimitUtils;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ColorSpaceCodec {
    public static final ColorSpaceCodec INSTANCE = new ColorSpaceCodec();
    private static final String TAG = "ColorSpaceCodec";

    public static ColorSpace decodeFromId(int i) {
        if (i < 0 || i >= 64) {
            LogLimitUtils.logWarning(TAG, "decodeFromId: invalid id=" + i, 5000L, 5);
            return null;
        }
        for (ColorSpace.Named named : ColorSpace.Named.values()) {
            if (ColorSpace.get(named).getId() == i) {
                ColorSpace colorSpace = ColorSpace.get(named);
                LogLimitUtils.logDebug(TAG, "decodeFromId: id=" + i + " -> " + named + " -> " + colorSpace, 5000L, 5);
                return colorSpace;
            }
        }
        LogLimitUtils.logWarning(TAG, "decodeFromId: no Named matches id=" + i, 5000L, 5);
        return null;
    }

    public final ColorSpace readFromBundle(Bundle bundle) {
        if (bundle.containsKey(WallpaperPeerTransfer.KEY_COLOR_SPACE_ID)) {
            return decodeFromId(bundle.getInt(WallpaperPeerTransfer.KEY_COLOR_SPACE_ID, -1));
        }
        String string = bundle.getString(WallpaperPeerTransfer.KEY_COLOR_SPACE_NAME);
        if (string == null || StringsKt__StringsKt.isBlank(string)) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith(string, "sRGB", false)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) "Display P3", true) || StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) "DCI-P3", true)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        LogLimitUtils.logWarning(TAG, "decodeLegacyName: fallback null for name=".concat(string), 5000L, 5);
        return null;
    }

    public final ColorSpace readFromParcel(Parcel parcel) {
        if (parcel.readInt() == 1) {
            return decodeFromId(parcel.readInt());
        }
        return null;
    }

    public final void writeToBundle(Bundle bundle, ColorSpace colorSpace) {
        if (colorSpace != null) {
            int id = colorSpace.getId();
            if (id < 0 || id >= 64) {
                LogLimitUtils.logWarning(TAG, "writeToBundle: skip non-named colorSpace id=" + id + ", name=" + colorSpace.getName(), 5000L, 5);
                return;
            }
            bundle.putInt(WallpaperPeerTransfer.KEY_COLOR_SPACE_ID, id);
            LogLimitUtils.logDebug(TAG, "writeToBundle: colorSpaceId=" + id + ", name=" + colorSpace.getName(), 5000L, 5);
        }
    }

    public final void writeToParcel(Parcel parcel, ColorSpace colorSpace) {
        int iIntValue;
        Integer numValueOf = colorSpace != null ? Integer.valueOf(colorSpace.getId()) : null;
        if (numValueOf == null || (iIntValue = numValueOf.intValue()) < 0 || iIntValue >= 64) {
            if (colorSpace != null) {
                LogLimitUtils.logWarning(TAG, "writeToParcel: skip non-named colorSpace id=" + numValueOf + ", name=" + colorSpace.getName(), 5000L, 5);
            }
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(numValueOf.intValue());
        LogLimitUtils.logDebug(TAG, "writeToParcel: colorSpaceId=" + numValueOf + ", name=" + colorSpace.getName(), 5000L, 5);
    }
}
