package io.grpc;

import com.google.common.base.Charsets;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Throwables;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.pantanal.seedling.constants.Constants;
import io.grpc.Metadata;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Status {
    public static final Status ABORTED;
    public static final Status ALREADY_EXISTS;
    public static final Status CANCELLED;
    public static final Metadata.TrustedAsciiKey CODE_KEY = null;
    public static final Status DATA_LOSS;
    public static final Status DEADLINE_EXCEEDED;
    public static final Status FAILED_PRECONDITION;
    public static final Status INTERNAL;
    public static final Status INVALID_ARGUMENT;
    public static final Metadata.TrustedAsciiKey MESSAGE_KEY = null;
    public static final Status NOT_FOUND;
    public static final Status OK;
    public static final Status OUT_OF_RANGE;
    public static final Status PERMISSION_DENIED;
    public static final Status RESOURCE_EXHAUSTED;
    public static final List STATUS_LIST;
    public static final StatusCodeMarshaller STATUS_MESSAGE_MARSHALLER = null;
    public static final Status UNAUTHENTICATED;
    public static final Status UNAVAILABLE;
    public static final Status UNIMPLEMENTED;
    public static final Status UNKNOWN;
    public final Throwable cause;
    public final Code code;
    public final String description;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum Code {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        private final int value;
        private final byte[] valueAscii;

        Code(int i) {
            this.value = i;
            this.valueAscii = Integer.toString(i).getBytes(Charsets.US_ASCII);
        }

        public final Status toStatus() {
            return (Status) Status.STATUS_LIST.get(this.value);
        }

        public final int value() {
            return this.value;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StatusCodeMarshaller implements Metadata.TrustedAsciiMarshaller {
        public static final byte[] HEX = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ StatusCodeMarshaller(int i) {
            this.$r8$classId = i;
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        public final Object parseAsciiString(byte[] bArr) {
            int i;
            byte b;
            char c = 0;
            switch (this.$r8$classId) {
                case 0:
                    List list = Status.STATUS_LIST;
                    if (bArr.length == 1 && bArr[0] == 48) {
                        return Status.OK;
                    }
                    int length = bArr.length;
                    if (length != 1) {
                        if (length == 2 && (b = bArr[0]) >= 48 && b <= 57) {
                            i = (b - 48) * 10;
                            c = 1;
                        }
                        return Status.UNKNOWN.withDescription("Unknown code ".concat(new String(bArr, Charsets.US_ASCII)));
                    }
                    i = 0;
                    byte b2 = bArr[c];
                    if (b2 >= 48 && b2 <= 57) {
                        int i2 = (b2 - 48) + i;
                        List list2 = Status.STATUS_LIST;
                        if (i2 < list2.size()) {
                            return (Status) list2.get(i2);
                        }
                    }
                    return Status.UNKNOWN.withDescription("Unknown code ".concat(new String(bArr, Charsets.US_ASCII)));
                default:
                    for (int i3 = 0; i3 < bArr.length; i3++) {
                        byte b3 = bArr[i3];
                        if (b3 < 32 || b3 >= 126 || (b3 == 37 && i3 + 2 < bArr.length)) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                            int i4 = 0;
                            while (i4 < bArr.length) {
                                if (bArr[i4] == 37 && i4 + 2 < bArr.length) {
                                    try {
                                        byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i4 + 1, 2, Charsets.US_ASCII), 16));
                                        i4 += 3;
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                                byteBufferAllocate.put(bArr[i4]);
                                i4++;
                            }
                            return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), Charsets.UTF_8);
                        }
                    }
                    return new String(bArr, 0);
            }
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        /* renamed from: toAsciiString */
        public final byte[] mo10816toAsciiString(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return ((Status) obj).getCode().valueAscii;
                default:
                    byte[] bytes = ((String) obj).getBytes(Charsets.UTF_8);
                    int i = 0;
                    while (i < bytes.length) {
                        byte b = bytes[i];
                        if (b < 32 || b >= 126 || b == 37) {
                            byte[] bArr = new byte[((bytes.length - i) * 3) + i];
                            if (i != 0) {
                                System.arraycopy(bytes, 0, bArr, 0, i);
                            }
                            int i2 = i;
                            while (i < bytes.length) {
                                byte b2 = bytes[i];
                                if (b2 < 32 || b2 >= 126 || b2 == 37) {
                                    bArr[i2] = 37;
                                    byte[] bArr2 = HEX;
                                    bArr[i2 + 1] = bArr2[(b2 >> 4) & 15];
                                    bArr[i2 + 2] = bArr2[b2 & FastPairConstants.GO_INTENT_MAX];
                                    i2 += 3;
                                } else {
                                    bArr[i2] = b2;
                                    i2++;
                                }
                                i++;
                            }
                            return Arrays.copyOf(bArr, i2);
                        }
                        i++;
                    }
                    return bytes;
            }
        }
    }

    static {
        Boolean.parseBoolean(System.getProperty("io.grpc.Status.failOnEqualsForTest", "false"));
        TreeMap treeMap = new TreeMap();
        int i = 0;
        for (Code code : Code.values()) {
            Status status = (Status) treeMap.put(Integer.valueOf(code.value()), new Status(code, null, null));
            if (status != null) {
                Status$$ExternalSyntheticBUOutline0.m("Code value duplication between ", status.getCode().name(), " & ", code.name());
                return;
            }
        }
        STATUS_LIST = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        OK = Code.OK.toStatus();
        CANCELLED = Code.CANCELLED.toStatus();
        UNKNOWN = Code.UNKNOWN.toStatus();
        INVALID_ARGUMENT = Code.INVALID_ARGUMENT.toStatus();
        DEADLINE_EXCEEDED = Code.DEADLINE_EXCEEDED.toStatus();
        NOT_FOUND = Code.NOT_FOUND.toStatus();
        ALREADY_EXISTS = Code.ALREADY_EXISTS.toStatus();
        PERMISSION_DENIED = Code.PERMISSION_DENIED.toStatus();
        UNAUTHENTICATED = Code.UNAUTHENTICATED.toStatus();
        RESOURCE_EXHAUSTED = Code.RESOURCE_EXHAUSTED.toStatus();
        FAILED_PRECONDITION = Code.FAILED_PRECONDITION.toStatus();
        ABORTED = Code.ABORTED.toStatus();
        OUT_OF_RANGE = Code.OUT_OF_RANGE.toStatus();
        UNIMPLEMENTED = Code.UNIMPLEMENTED.toStatus();
        INTERNAL = Code.INTERNAL.toStatus();
        UNAVAILABLE = Code.UNAVAILABLE.toStatus();
        DATA_LOSS = Code.DATA_LOSS.toStatus();
        Metadata.Key.of("grpc-status", false, new StatusCodeMarshaller(i));
        Metadata.Key.of("grpc-message", false, new StatusCodeMarshaller(1));
    }

    public Status(Code code, String str, Throwable th) {
        this.code = code;
        this.description = str;
        this.cause = th;
    }

    public static Status fromCodeValue(int i) {
        if (i >= 0) {
            List list = STATUS_LIST;
            if (i < list.size()) {
                return (Status) list.get(i);
            }
        }
        return UNKNOWN.withDescription("Unknown code " + i);
    }

    public static Status fromThrowable(Throwable th) {
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof StatusRuntimeException) {
                return ((StatusRuntimeException) cause).getStatus();
            }
        }
        return UNKNOWN.withCause(th);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public Throwable getCause() {
        return this.cause;
    }

    public Code getCode() {
        return this.code;
    }

    public String getDescription() {
        return this.description;
    }

    public final boolean isOk() {
        return Code.OK == this.code;
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.code.name(), Constants.KEY_CODE);
        stringHelper.add(this.description, "description");
        Throwable th = this.cause;
        Object string = th;
        if (th != null) {
            Object obj = Throwables.jla;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        stringHelper.add(string, "cause");
        return stringHelper.toString();
    }

    public final Status withCause(Throwable th) {
        return Objects.equal(this.cause, th) ? this : new Status(this.code, this.description, th);
    }

    public final Status withDescription(String str) {
        return Objects.equal(this.description, str) ? this : new Status(this.code, str, this.cause);
    }
}
