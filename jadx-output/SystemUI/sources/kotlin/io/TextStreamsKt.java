package kotlin.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.invoke.VarHandle;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TextStreamsKt {
    public static final long copyTo(Reader reader, Writer writer, int i) throws IOException {
        char[] cArr = new char[i];
        int i2 = reader.read(cArr);
        long j = 0;
        while (i2 >= 0) {
            writer.write(cArr, 0, i2);
            j += i2;
            i2 = reader.read(cArr);
        }
        return j;
    }

    public static final void forEachLine(Reader reader, Function1 function1) {
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator<Object> it = lineSequence(bufferedReader).iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
            CloseableKt.closeFinally(bufferedReader, null);
        } finally {
        }
    }

    public static final Sequence lineSequence(BufferedReader bufferedReader) {
        return SequencesKt__SequencesKt.constrainOnce(new LinesSequence(bufferedReader));
    }

    public static final byte[] readBytes(URL url) throws IOException {
        InputStream inputStreamOpenStream = url.openStream();
        try {
            inputStreamOpenStream.getClass();
            byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpenStream);
            CloseableKt.closeFinally(inputStreamOpenStream, null);
            return bytes;
        } finally {
        }
    }

    public static final List<String> readLines(Reader reader) {
        ArrayList arrayList = new ArrayList();
        TextStreamsKt$$ExternalSyntheticLambda0 textStreamsKt$$ExternalSyntheticLambda0 = new TextStreamsKt$$ExternalSyntheticLambda0();
        textStreamsKt$$ExternalSyntheticLambda0.f$0 = arrayList;
        VarHandle.storeStoreFence();
        forEachLine(reader, textStreamsKt$$ExternalSyntheticLambda0);
        return arrayList;
    }

    public static final String readText(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        copyTo(reader, stringWriter, 8192);
        return stringWriter.toString();
    }

    public static final <T> T useLines(Reader reader, Function1 function1) {
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            T t = (T) function1.invoke(lineSequence(bufferedReader));
            CloseableKt.closeFinally(bufferedReader, null);
            return t;
        } finally {
        }
    }
}
