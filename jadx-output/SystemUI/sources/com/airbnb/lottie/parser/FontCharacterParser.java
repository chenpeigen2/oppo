package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.oplus.utrace.lib.HLogConst;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FontCharacterParser {
    public static final JsonReader.Options NAMES = JsonReader.Options.of("ch", HLogConst.KEY_SIZE, HangViewsConstants.JSON_ITEM_WHITE, PictorialAppInfo.STYLE, "fFamily", "data");
    public static final JsonReader.Options DATA_NAMES = JsonReader.Options.of("shapes");
}
