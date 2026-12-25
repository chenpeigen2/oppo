package com.oplus.systemui.plugins.qs.customize.data.exception;

import android.os.Bundle;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExceptionInfo {
    public static final Companion Companion = new Companion();
    public static final String KEY_SPEC = "key_spec";
    public final long exceptionId;
    public final int exceptionType;
    private final Bundle extra;
    private final String msg;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ExceptionInfo buildError(String str, long j, Bundle bundle) {
            return new ExceptionInfo(0, j, str, bundle);
        }

        public final ExceptionInfo buildInfo(String str, long j, Bundle bundle) {
            return new ExceptionInfo(2, j, str, bundle);
        }

        public final ExceptionInfo buildWarning(String str, long j, Bundle bundle) {
            return new ExceptionInfo(1, j, str, bundle);
        }
    }

    public ExceptionInfo(int i, long j, String str, Bundle bundle) {
        this.exceptionType = i;
        this.exceptionId = j;
        this.msg = str;
        this.extra = bundle;
    }

    public final String component3() {
        return this.msg;
    }

    public final Bundle component4() {
        return this.extra;
    }

    public final ExceptionInfo copy(int i, long j, String str, Bundle bundle) {
        return new ExceptionInfo(i, j, str, bundle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExceptionInfo)) {
            return false;
        }
        ExceptionInfo exceptionInfo = (ExceptionInfo) obj;
        return this.exceptionType == exceptionInfo.exceptionType && this.exceptionId == exceptionInfo.exceptionId && Intrinsics.areEqual(this.msg, exceptionInfo.msg) && Intrinsics.areEqual(this.extra, exceptionInfo.extra);
    }

    public final long getExceptionId() {
        return this.exceptionId;
    }

    public final int getExceptionType() {
        return this.exceptionType;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.exceptionType) * 31, 31, this.exceptionId), 31, this.msg);
        Bundle bundle = this.extra;
        return iM + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "ExceptionInfo(exceptionType=" + this.exceptionType + ", exceptionId=" + this.exceptionId + ", msg=" + this.msg + ", extra=" + this.extra + ")";
    }
}
