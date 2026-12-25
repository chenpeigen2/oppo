package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class GradientFillParser {
    public static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "g", HangViewsConstants.JSON_ITEM_OTHER, HangViewsConstants.JSON_ITEM_TOTAL_AMOUNT, "s", "e", "r", "hd");
    public static final JsonReader.Options GRADIENT_NAMES = JsonReader.Options.of(HangViewsConstants.JSON_ITEM_PACKAGE, "k");
}
