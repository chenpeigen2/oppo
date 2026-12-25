package com.google.protobuf;

import com.google.protobuf.TextFormat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UnredactedDebugFormatForTest {
    private UnredactedDebugFormatForTest() {
    }

    public static String unredactedMultilineString(MessageOrBuilder messageOrBuilder) {
        return TextFormat.printer().printToString(messageOrBuilder, TextFormat.Printer.FieldReporterLevel.TEXT_GENERATOR);
    }

    public static String unredactedSingleLineString(MessageOrBuilder messageOrBuilder) {
        return TextFormat.printer().emittingSingleLine(true).printToString(messageOrBuilder, TextFormat.Printer.FieldReporterLevel.TEXT_GENERATOR);
    }

    public static String unredactedStringValueOf(Object obj) {
        return LegacyUnredactedTextFormat.legacyUnredactedStringValueOf(obj);
    }

    public static String unredactedToString(Object obj) {
        return LegacyUnredactedTextFormat.legacyUnredactedToString(obj);
    }

    public static String[] unredactedToStringArray(Object[] objArr) {
        return LegacyUnredactedTextFormat.legacyUnredactedToStringArray(objArr);
    }

    public static Iterable<String> unredactedToStringList(Iterable<?> iterable) {
        return LegacyUnredactedTextFormat.legacyUnredactedToStringList(iterable);
    }

    public static String unredactedMultilineString(UnknownFieldSet unknownFieldSet) {
        return TextFormat.printer().printToString(unknownFieldSet);
    }

    public static String unredactedSingleLineString(UnknownFieldSet unknownFieldSet) {
        return TextFormat.printer().emittingSingleLine(true).printToString(unknownFieldSet);
    }
}
