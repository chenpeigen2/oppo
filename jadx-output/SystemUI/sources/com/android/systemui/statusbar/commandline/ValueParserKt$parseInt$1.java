package com.android.systemui.statusbar.commandline;

import android.graphics.Color;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ValueParserKt$parseInt$1 implements ValueParser {
    public final /* synthetic */ int $r8$classId;
    public static final ValueParserKt$parseInt$1 INSTANCE$1 = new ValueParserKt$parseInt$1(1);
    public static final ValueParserKt$parseInt$1 INSTANCE$2 = new ValueParserKt$parseInt$1(2);
    public static final ValueParserKt$parseInt$1 INSTANCE$3 = new ValueParserKt$parseInt$1(3);
    public static final ValueParserKt$parseInt$1 INSTANCE = new ValueParserKt$parseInt$1(0);
    public static final ValueParserKt$parseInt$1 INSTANCE$4 = new ValueParserKt$parseInt$1(4);

    public /* synthetic */ ValueParserKt$parseInt$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.commandline.ValueParser
    /* renamed from: parseValue-IoAF18A */
    public final Object mo5703parseValueIoAF18A(String str) {
        switch (this.$r8$classId) {
            case 0:
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                return intOrNull != null ? Result.m10817constructorimpl(Integer.valueOf(intOrNull.intValue())) : Result.m10817constructorimpl(ResultKt.createFailure(new ArgParseError(Bundler$$ExternalSyntheticOutline0.m("Failed to parse ", str, " as an int"))));
            case 1:
                Boolean booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(str);
                return booleanStrictOrNull != null ? Result.m10817constructorimpl(booleanStrictOrNull) : Result.m10817constructorimpl(ResultKt.createFailure(new ArgParseError(Bundler$$ExternalSyntheticOutline0.m("Failed to parse ", str, " as a boolean"))));
            case 2:
                try {
                    return Result.m10817constructorimpl(Integer.valueOf(Color.parseColor(str)));
                } catch (IllegalArgumentException e) {
                    return Result.m10817constructorimpl(ResultKt.createFailure(new ArgParseError("Failed to parse " + str + " as a color: " + e)));
                }
            case 3:
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str);
                return floatOrNull != null ? Result.m10817constructorimpl(Float.valueOf(floatOrNull.floatValue())) : Result.m10817constructorimpl(ResultKt.createFailure(new ArgParseError(Bundler$$ExternalSyntheticOutline0.m("Failed to parse ", str, " as a float"))));
            default:
                return Result.m10817constructorimpl(str);
        }
    }
}
