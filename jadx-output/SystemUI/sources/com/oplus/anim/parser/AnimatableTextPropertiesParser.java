package com.oplus.anim.parser;

import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.anim.parser.moshi.JsonReader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AnimatableTextPropertiesParser {
    public static final JsonReader.Options PROPERTIES_NAMES = JsonReader.Options.of("a");
    public static final JsonReader.Options ANIMATABLE_PROPERTIES_NAMES = JsonReader.Options.of("fc", "sc", "sw", HangViewsConstants.JSON_ITEM_TOTAL_AMOUNT);
}
