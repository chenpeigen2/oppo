package com.android.systemui.statusbar.commandline;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Type {
    public static final Type INSTANCE = new Type();
    private static final ValueParser Boolean = ValueParserKt.parseBoolean;
    private static final ValueParser Int = ValueParserKt.parseInt;
    private static final ValueParser Float = ValueParserKt.parseFloat;
    private static final ValueParser String = ValueParserKt.parseString;
    private static final ValueParser Color = ValueParserKt.parseColor;

    public final ValueParser getBoolean() {
        return Boolean;
    }

    public final ValueParser getColor() {
        return Color;
    }

    public final ValueParser getFloat() {
        return Float;
    }

    public final ValueParser getInt() {
        return Int;
    }

    public final ValueParser getString() {
        return String;
    }
}
