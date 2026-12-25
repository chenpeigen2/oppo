package com.oplus.anim.parser;

import com.oplus.anim.parser.moshi.JsonReader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FloatParser implements ValueParser {
    public static final FloatParser INSTANCE = new FloatParser();

    @Override // com.oplus.anim.parser.ValueParser
    public final Object parse(JsonReader jsonReader, float f) {
        return Float.valueOf(JsonUtils.valueFromObject(jsonReader) * f);
    }
}
