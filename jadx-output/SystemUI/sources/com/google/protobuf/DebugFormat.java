package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.TextFormat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DebugFormat {
    private final boolean isSingleLine;

    private DebugFormat(boolean z) {
        this.isSingleLine = z;
    }

    private TextFormat.Printer getPrinter() {
        TextFormat.Printer printerDebugFormatPrinter = TextFormat.debugFormatPrinter();
        return this.isSingleLine ? printerDebugFormatPrinter.emittingSingleLine(true) : printerDebugFormatPrinter;
    }

    public static DebugFormat multiline() {
        return new DebugFormat(false);
    }

    public static DebugFormat singleLine() {
        return new DebugFormat(true);
    }

    public Object lazyToString(MessageOrBuilder messageOrBuilder) {
        return new LazyDebugOutput(messageOrBuilder, this);
    }

    public String toString(MessageOrBuilder messageOrBuilder) {
        return getPrinter().printToString(messageOrBuilder, this.isSingleLine ? TextFormat.Printer.FieldReporterLevel.DEBUG_SINGLE_LINE : TextFormat.Printer.FieldReporterLevel.DEBUG_MULTILINE);
    }

    public Object lazyToString(UnknownFieldSet unknownFieldSet) {
        return new LazyDebugOutput(unknownFieldSet, this);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class LazyDebugOutput {
        private final UnknownFieldSet fields;
        private final DebugFormat format;
        private final MessageOrBuilder message;

        public LazyDebugOutput(MessageOrBuilder messageOrBuilder, DebugFormat debugFormat) {
            this.message = messageOrBuilder;
            this.fields = null;
            this.format = debugFormat;
        }

        public String toString() {
            MessageOrBuilder messageOrBuilder = this.message;
            DebugFormat debugFormat = this.format;
            return messageOrBuilder != null ? debugFormat.toString(messageOrBuilder) : debugFormat.toString(this.fields);
        }

        public LazyDebugOutput(UnknownFieldSet unknownFieldSet, DebugFormat debugFormat) {
            this.message = null;
            this.fields = unknownFieldSet;
            this.format = debugFormat;
        }
    }

    public String toString(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        return getPrinter().printFieldToString(fieldDescriptor, obj);
    }

    public String toString(UnknownFieldSet unknownFieldSet) {
        return getPrinter().printToString(unknownFieldSet);
    }
}
