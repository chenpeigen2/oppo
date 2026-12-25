package com.android.systemui.qs;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusQsBackUpEx {
    public static final String NEW_AUTO_SCREEN_TEMPERATURE_TILE = "autoscreentemperature";
    public static final String NEW_DARK_MODE_TILE = "darkmode";
    public static final String NEW_INPUT_METHOD_TILE = "inputmethod";
    public static final String NEW_IRIS5_TILE = "lris";
    public static final String NEW_OSIE_TILE = "osie";
    public static final String OLD_AUTO_SCREEN_TEMPERATURE_TILE = "custom(com.android.settings/com.oplus.settings.feature.display.nightmode.AutoScreenTemperatureTileService)";
    public static final Companion Companion = new Companion();
    public static final String OLD_IRIS5_TILE = "custom(com.android.settings/com.oplus.settings.feature.display.video.Iris5TileService)";
    public static final String OLD_OSIE_TILE = "custom(com.android.settings/com.oplus.settings.feature.display.video.OsieTileService)";
    public static final String OLD_DARK_MODE_TILE = "custom(com.android.settings/com.oplus.settings.feature.display.darkmode.DarkModeTileService)";
    public static final String OLD_INPUT_METHOD_TILE = "custom(com.android.settings/com.oplus.settings.feature.display.video.InputMethodTile)";
    public static final Map<String, String> historyTileData = MapsKt__MapsKt.hashMapOf(TuplesKt.to(OLD_IRIS5_TILE, "lris"), TuplesKt.to(OLD_OSIE_TILE, "osie"), TuplesKt.to(OLD_DARK_MODE_TILE, "darkmode"), TuplesKt.to("custom(com.android.settings/com.oplus.settings.feature.display.nightmode.AutoScreenTemperatureTileService)", "autoscreentemperature"), TuplesKt.to(OLD_INPUT_METHOD_TILE, "inputmethod"));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public boolean replaceQsTileToNew(int i, String str) {
        return false;
    }
}
