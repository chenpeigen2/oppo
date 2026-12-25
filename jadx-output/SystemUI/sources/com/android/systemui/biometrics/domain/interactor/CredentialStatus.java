package com.android.systemui.biometrics.domain.interactor;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CredentialStatus {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Fail extends CredentialStatus {
        String getError();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Throttled implements Fail {
            private final String error;
            public final long timeOut;

            public Throttled(String str, long j) {
                this.error = str;
                this.timeOut = j;
            }

            public final String component1() {
                return this.error;
            }

            public final Throttled copy(String str, long j) {
                return new Throttled(str, j);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Throttled)) {
                    return false;
                }
                Throttled throttled = (Throttled) obj;
                return Intrinsics.areEqual(this.error, throttled.error) && this.timeOut == throttled.timeOut;
            }

            @Override // com.android.systemui.biometrics.domain.interactor.CredentialStatus.Fail
            public String getError() {
                return this.error;
            }

            public final long getTimeOut() {
                return this.timeOut;
            }

            public final int hashCode() {
                return Long.hashCode(this.timeOut) + (this.error.hashCode() * 31);
            }

            public String toString() {
                StringBuilder sbM = SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(this.timeOut, "Throttled(error=", this.error, ", timeOut=");
                sbM.append(")");
                return sbM.toString();
            }

            public /* synthetic */ Throttled(String str) {
                this(str, 0L);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Error implements Fail {
            private final String error;
            private final Integer remainingAttempts;
            private final String urgentMessage;

            public /* synthetic */ Error(String str, int i) {
                this((i & 1) != 0 ? null : str, null, null);
            }

            public final String component1() {
                return this.error;
            }

            public final Integer component2() {
                return this.remainingAttempts;
            }

            public final String component3() {
                return this.urgentMessage;
            }

            public final Error copy(String str, Integer num, String str2) {
                return new Error(str, num, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Error)) {
                    return false;
                }
                Error error = (Error) obj;
                return Intrinsics.areEqual(this.error, error.error) && Intrinsics.areEqual(this.remainingAttempts, error.remainingAttempts) && Intrinsics.areEqual(this.urgentMessage, error.urgentMessage);
            }

            @Override // com.android.systemui.biometrics.domain.interactor.CredentialStatus.Fail
            public String getError() {
                return this.error;
            }

            public final Integer getRemainingAttempts() {
                return this.remainingAttempts;
            }

            public final String getUrgentMessage() {
                return this.urgentMessage;
            }

            public final int hashCode() {
                String str = this.error;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Integer num = this.remainingAttempts;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                String str2 = this.urgentMessage;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                String str = this.error;
                Integer num = this.remainingAttempts;
                String str2 = this.urgentMessage;
                StringBuilder sb = new StringBuilder("Error(error=");
                sb.append(str);
                sb.append(", remainingAttempts=");
                sb.append(num);
                sb.append(", urgentMessage=");
                return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
            }

            public Error(String str, Integer num, String str2) {
                this.error = str;
                this.remainingAttempts = num;
                this.urgentMessage = str2;
            }
        }
    }
}
