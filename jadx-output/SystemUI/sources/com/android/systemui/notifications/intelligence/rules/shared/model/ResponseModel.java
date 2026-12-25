package com.android.systemui.notifications.intelligence.rules.shared.model;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ResponseModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Error implements ResponseModel {
        public static final Error INSTANCE = new Error();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Error);
        }

        public final int hashCode() {
            return 317817749;
        }

        public String toString() {
            return "Error";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Loading implements ResponseModel {
        public static final Loading INSTANCE = new Loading();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public final int hashCode() {
            return -1999150199;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Success implements ResponseModel {
        public final Object draftRule;

        public Success(Object obj) {
            this.draftRule = obj;
        }

        public final Success copy(Object obj) {
            return new Success(obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.draftRule, ((Success) obj).draftRule);
        }

        public final Object getDraftRule() {
            return this.draftRule;
        }

        public final int hashCode() {
            Object obj = this.draftRule;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return Ripple_androidKt$$ExternalSyntheticOutline0.m(this.draftRule, "Success(draftRule=", ")");
        }
    }
}
