package com.oplus.anim.parser;

import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.anim.parser.moshi.JsonReader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ShapeStrokeParser {
    public static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "c", HangViewsConstants.JSON_ITEM_WHITE, HangViewsConstants.JSON_ITEM_OTHER, "lc", "lj", "ml", "hd", HangViewsConstants.JSON_ITEM_INTERVAL);
    public static final JsonReader.Options DASH_PATTERN_NAMES = JsonReader.Options.of(HangViewsConstants.JSON_ITEM_NUMBER, "v");
}
