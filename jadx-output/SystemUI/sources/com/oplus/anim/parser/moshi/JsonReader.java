package com.oplus.anim.parser.moshi;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import okio.BufferedSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class JsonReader implements Closeable {
    public static final String[] REPLACEMENT_CHARS = new String[128];
    public int[] pathIndices;
    public String[] pathNames;
    public int[] scopes;
    public int stackSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Options {
        public okio.Options doubleQuoteSuffix;
        public String[] strings;

        /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: IOException -> 0x0070, TryCatch #0 {IOException -> 0x0070, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x0059), top: B:30:0x0000 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.oplus.anim.parser.moshi.JsonReader.Options of(java.lang.String... r12) {
            /*
                int r0 = r12.length     // Catch: java.io.IOException -> L70
                okio.ByteString[] r0 = new okio.ByteString[r0]     // Catch: java.io.IOException -> L70
                okio.Buffer r1 = new okio.Buffer     // Catch: java.io.IOException -> L70
                r1.<init>()     // Catch: java.io.IOException -> L70
                r2 = 0
                r3 = r2
            La:
                int r4 = r12.length     // Catch: java.io.IOException -> L70
                if (r3 >= r4) goto L59
                r4 = r12[r3]     // Catch: java.io.IOException -> L70
                java.lang.String[] r5 = com.oplus.anim.parser.moshi.JsonReader.REPLACEMENT_CHARS     // Catch: java.io.IOException -> L70
                r6 = 34
                r1.writeByte(r6)     // Catch: java.io.IOException -> L70
                int r7 = r4.length()     // Catch: java.io.IOException -> L70
                r8 = r2
                r9 = r8
            L1c:
                if (r8 >= r7) goto L45
                char r10 = r4.charAt(r8)     // Catch: java.io.IOException -> L70
                r11 = 128(0x80, float:1.8E-43)
                if (r10 >= r11) goto L2b
                r10 = r5[r10]     // Catch: java.io.IOException -> L70
                if (r10 != 0) goto L38
                goto L42
            L2b:
                r11 = 8232(0x2028, float:1.1535E-41)
                if (r10 != r11) goto L32
                java.lang.String r10 = "\\u2028"
                goto L38
            L32:
                r11 = 8233(0x2029, float:1.1537E-41)
                if (r10 != r11) goto L42
                java.lang.String r10 = "\\u2029"
            L38:
                if (r9 >= r8) goto L3d
                r1.writeUtf8(r4, r9, r8)     // Catch: java.io.IOException -> L70
            L3d:
                r1.writeUtf8(r10)     // Catch: java.io.IOException -> L70
                int r9 = r8 + 1
            L42:
                int r8 = r8 + 1
                goto L1c
            L45:
                if (r9 >= r7) goto L4a
                r1.writeUtf8(r4, r9, r7)     // Catch: java.io.IOException -> L70
            L4a:
                r1.writeByte(r6)     // Catch: java.io.IOException -> L70
                r1.readByte()     // Catch: java.io.IOException -> L70
                okio.ByteString r4 = r1.readByteString()     // Catch: java.io.IOException -> L70
                r0[r3] = r4     // Catch: java.io.IOException -> L70
                int r3 = r3 + 1
                goto La
            L59:
                com.oplus.anim.parser.moshi.JsonReader$Options r1 = new com.oplus.anim.parser.moshi.JsonReader$Options     // Catch: java.io.IOException -> L70
                java.lang.Object r12 = r12.clone()     // Catch: java.io.IOException -> L70
                java.lang.String[] r12 = (java.lang.String[]) r12     // Catch: java.io.IOException -> L70
                okio.Options r0 = okio.Options.of(r0)     // Catch: java.io.IOException -> L70
                r1.<init>()     // Catch: java.io.IOException -> L70
                r1.strings = r12     // Catch: java.io.IOException -> L70
                r1.doubleQuoteSuffix = r0     // Catch: java.io.IOException -> L70
                java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.io.IOException -> L70
                return r1
            L70:
                r12 = move-exception
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>(r12)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.parser.moshi.JsonReader.Options.of(java.lang.String[]):com.oplus.anim.parser.moshi.JsonReader$Options");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Token {
        public static final /* synthetic */ Token[] $VALUES;
        public static final Token BEGIN_ARRAY;
        public static final Token BEGIN_OBJECT;
        public static final Token BOOLEAN;
        public static final Token END_ARRAY;
        public static final Token END_DOCUMENT;
        public static final Token END_OBJECT;
        public static final Token NAME;
        public static final Token NULL;
        public static final Token NUMBER;
        public static final Token STRING;

        static {
            Token token = new Token("BEGIN_ARRAY", 0);
            BEGIN_ARRAY = token;
            Token token2 = new Token("END_ARRAY", 1);
            END_ARRAY = token2;
            Token token3 = new Token("BEGIN_OBJECT", 2);
            BEGIN_OBJECT = token3;
            Token token4 = new Token("END_OBJECT", 3);
            END_OBJECT = token4;
            Token token5 = new Token("NAME", 4);
            NAME = token5;
            Token token6 = new Token("STRING", 5);
            STRING = token6;
            Token token7 = new Token("NUMBER", 6);
            NUMBER = token7;
            Token token8 = new Token("BOOLEAN", 7);
            BOOLEAN = token8;
            Token token9 = new Token(FlexibleUtils.DEFAULT_TAG, 8);
            NULL = token9;
            Token token10 = new Token("END_DOCUMENT", 9);
            END_DOCUMENT = token10;
            $VALUES = new Token[]{token, token2, token3, token4, token5, token6, token7, token8, token9, token10};
        }

        public static Token valueOf(String str) {
            return (Token) Enum.valueOf(Token.class, str);
        }

        public static Token[] values() {
            return (Token[]) $VALUES.clone();
        }
    }

    static {
        for (int i = 0; i <= 31; i++) {
            REPLACEMENT_CHARS[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static JsonUtf8Reader of(BufferedSource bufferedSource) {
        JsonUtf8Reader jsonUtf8Reader = new JsonUtf8Reader();
        jsonUtf8Reader.scopes = new int[32];
        jsonUtf8Reader.pathNames = new String[32];
        jsonUtf8Reader.pathIndices = new int[32];
        jsonUtf8Reader.peeked = 0;
        if (bufferedSource == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("source == null");
            return null;
        }
        jsonUtf8Reader.source = bufferedSource;
        jsonUtf8Reader.buffer = bufferedSource.buffer();
        jsonUtf8Reader.pushScope(6);
        VarHandle.storeStoreFence();
        return jsonUtf8Reader;
    }

    public abstract void beginArray();

    public abstract void beginObject();

    public abstract void endArray();

    public abstract void endObject();

    public final String getPath() {
        int i = this.stackSize;
        int[] iArr = this.scopes;
        String[] strArr = this.pathNames;
        int[] iArr2 = this.pathIndices;
        StringBuilder sb = new StringBuilder("$");
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(iArr2[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = strArr[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract boolean hasNext();

    public abstract boolean nextBoolean();

    public abstract double nextDouble();

    public abstract int nextInt();

    public abstract String nextString();

    public abstract Token peek();

    public final void pushScope(int i) {
        int i2 = this.stackSize;
        int[] iArr = this.scopes;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.scopes = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.pathNames;
            this.pathNames = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.pathIndices;
            this.pathIndices = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.scopes;
        int i3 = this.stackSize;
        this.stackSize = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int selectName(Options options);

    public abstract void skipName();

    public abstract void skipValue();

    public final void syntaxError(String str) throws JsonEncodingException {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " at path ");
        sbM16m.append(getPath());
        throw new JsonEncodingException(sbM16m.toString());
    }
}
