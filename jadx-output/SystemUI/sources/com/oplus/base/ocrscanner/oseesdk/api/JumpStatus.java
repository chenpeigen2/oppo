package com.oplus.base.ocrscanner.oseesdk.api;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class JumpStatus {
    public static final JumpStatus INSTANCE = new JumpStatus();
    public static final int JUMP_TO_SCANNER = 3001;
    public static final int JUMP_TO_SCANNER_BASE = 3002;
    public static final int JUMP_TO_SCANNER_BASE_FAILED = 3004;
    public static final int JUMP_TO_SCANNER_FAILED = 3003;
    public static final int NOT_SUPPORTED_AND_NOT_JUMP = 3000;

    private JumpStatus() {
    }
}
