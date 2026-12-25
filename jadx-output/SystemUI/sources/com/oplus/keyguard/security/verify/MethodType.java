package com.oplus.keyguard.security.verify;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public enum MethodType {
    /* JADX INFO: Fake field, exist only in values array */
    CE_CMD_PMS_FIRST_CMD(4000),
    /* JADX INFO: Fake field, exist only in values array */
    CE_CMD_PMS_ENROLL(4001),
    CE_CMD_PMS_VERIFY(4002),
    CE_CMD_PMS_MODIFY(4003),
    /* JADX INFO: Fake field, exist only in values array */
    CE_CMD_PMS_DELETE(4004),
    CE_CMD_PMS_GET_INFO(4005),
    /* JADX INFO: Fake field, exist only in values array */
    CE_CMD_PMS_REQUEST_ENCRYPT_DATA(4006),
    /* JADX INFO: Fake field, exist only in values array */
    CE_CMD_PMS_RESET_ALL_DATA(4007),
    /* JADX INFO: Fake field, exist only in values array */
    CE_CMD_PMS_MAX_CMD(4008),
    CE_CMD_PMS_SAVE_SP(4010),
    CE_CMD_PMS_GET_SP(4011),
    CE_CMD_PASSWORD_RETRIEVE_VALIDITY(13003);

    private int mCode;

    MethodType(int i) {
        this.mCode = i;
    }

    public int getCode() {
        return this.mCode;
    }
}
