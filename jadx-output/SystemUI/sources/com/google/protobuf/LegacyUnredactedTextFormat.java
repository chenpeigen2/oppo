package com.google.protobuf;

import com.google.protobuf.TextFormat;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LegacyUnredactedTextFormat {
    private LegacyUnredactedTextFormat() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$legacyUnredactedStringFormat$2(String[] strArr, String str, Object[] objArr) {
        strArr[0] = String.format(str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$legacyUnredactedToString$0(String[] strArr, Object obj) {
        strArr[0] = obj.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String[] lambda$legacyUnredactedToStringArray$1(int i) {
        return new String[i];
    }

    public static String legacyUnredactedMultilineString(MessageOrBuilder messageOrBuilder) {
        return TextFormat.printer().printToString(messageOrBuilder, TextFormat.Printer.FieldReporterLevel.LEGACY_MULTILINE);
    }

    public static String legacyUnredactedSingleLineString(MessageOrBuilder messageOrBuilder) {
        return TextFormat.printer().emittingSingleLine(true).printToString(messageOrBuilder, TextFormat.Printer.FieldReporterLevel.LEGACY_SINGLE_LINE);
    }

    public static String legacyUnredactedStringFormat(String str, Object... objArr) {
        String[] strArr = new String[1];
        LegacyUnredactedTextFormat$$ExternalSyntheticLambda3 legacyUnredactedTextFormat$$ExternalSyntheticLambda3 = new LegacyUnredactedTextFormat$$ExternalSyntheticLambda3();
        legacyUnredactedTextFormat$$ExternalSyntheticLambda3.f$0 = strArr;
        legacyUnredactedTextFormat$$ExternalSyntheticLambda3.f$1 = str;
        legacyUnredactedTextFormat$$ExternalSyntheticLambda3.f$2 = objArr;
        VarHandle.storeStoreFence();
        ProtobufToStringOutput.callWithTextFormat(legacyUnredactedTextFormat$$ExternalSyntheticLambda3);
        return strArr[0];
    }

    public static String legacyUnredactedStringValueOf(Object obj) {
        return obj == null ? String.valueOf(obj) : legacyUnredactedToString(obj);
    }

    public static String legacyUnredactedToString(Object obj) {
        String[] strArr = new String[1];
        LegacyUnredactedTextFormat$$ExternalSyntheticLambda2 legacyUnredactedTextFormat$$ExternalSyntheticLambda2 = new LegacyUnredactedTextFormat$$ExternalSyntheticLambda2();
        legacyUnredactedTextFormat$$ExternalSyntheticLambda2.f$0 = strArr;
        legacyUnredactedTextFormat$$ExternalSyntheticLambda2.f$1 = obj;
        VarHandle.storeStoreFence();
        ProtobufToStringOutput.callWithTextFormat(legacyUnredactedTextFormat$$ExternalSyntheticLambda2);
        return strArr[0];
    }

    @Deprecated
    public static String[] legacyUnredactedToStringArray(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        return (String[]) Arrays.stream(objArr).map(new LegacyUnredactedTextFormat$$ExternalSyntheticLambda0()).toArray(new LegacyUnredactedTextFormat$$ExternalSyntheticLambda1());
    }

    @Deprecated
    public static Iterable<String> legacyUnredactedToStringList(Iterable<?> iterable) {
        if (iterable == null) {
            return null;
        }
        return (Iterable) StreamSupport.stream(iterable.spliterator(), false).map(new LegacyUnredactedTextFormat$$ExternalSyntheticLambda0()).collect(Collectors.toList());
    }

    public static String legacyUnredactedMultilineString(UnknownFieldSet unknownFieldSet) {
        return TextFormat.printer().printToString(unknownFieldSet);
    }

    public static String legacyUnredactedSingleLineString(UnknownFieldSet unknownFieldSet) {
        return TextFormat.printer().emittingSingleLine(true).printToString(unknownFieldSet);
    }
}
