package _COROUTINE;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CoroutineDebuggingKt {
    private static final String ARTIFICIAL_FRAME_PACKAGE_NAME = "_COROUTINE";

    public static final StackTraceElement access$artificialFrame(String str, Throwable th) {
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        return new StackTraceElement(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(ARTIFICIAL_FRAME_PACKAGE_NAME, ".", str), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static final String getARTIFICIAL_FRAME_PACKAGE_NAME() {
        return ARTIFICIAL_FRAME_PACKAGE_NAME;
    }
}
