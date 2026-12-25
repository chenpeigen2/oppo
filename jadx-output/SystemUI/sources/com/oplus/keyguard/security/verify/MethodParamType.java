package com.oplus.keyguard.security.verify;

import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.oplus.flexibletask.utils.FlexibleUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public enum MethodParamType {
    /* JADX INFO: Fake field, exist only in values array */
    PMS_TYPE_REMAINING_TIME(200),
    PMS_TYPE_T(201),
    PMS_PWD_INFO_T(202),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_SECURE_INFO_BUFFER_T(HierarchySnapshot.CHANGED_USER_PROFILES),
    PMS_VERIFY_TYPE_T(204),
    PMS_VERIFY_BUFFER_T(205),
    PMS_CHALLENGE_T(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_LEFT),
    PMS_INFO_TYPE_T(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_RIGHT),
    PMS_INFO_BUFFER_T(208),
    PMS_HANDLER_T(209),
    PMS_PWD_TYPE_T(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_VERTICAL),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_PWD_RETRY_COUNT_LEFT_T(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_HORIZONTAL),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_PWD_LOCK_TIME_LEFT_T(212),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_COMMON_BUFFER0_T(213),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_COMMON_BUFFER1_T(214),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_TYPE_OLD_PASS_TYPE(215),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_TYPE_REMAINING_TIME(216),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_TYPE_OLD_PASS_TYPE(217),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_TYPE_REMAINING_TIME(218),
    PMS_SP_CIPHER_DATA_T(222),
    PMS_SP_CIPHER_DATA_RSP_T(223),
    PMS_TYPE_USER_ID(500),
    PMS_TYPE_TIME(507),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_TYPE_OLD_PASS_TYPE(510),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_TYPE_REMAINING_TIME(511),
    /* JADX INFO: Fake field, exist only in values array */
    PMS_TYPE_OLD_PASS_TYPE(512),
    PMS_TYPE_DATA_VALIDITY(514);

    private int mCode;

    MethodParamType(int i) {
        this.mCode = i;
    }

    public int getCode() {
        return this.mCode;
    }
}
