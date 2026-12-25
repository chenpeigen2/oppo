package com.android.systemui.statusbar.chips.casttootherdevice.domain.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaRouterCastModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Casting implements MediaRouterCastModel {
        private final String deviceName;
        private final String packageName;

        public Casting(String str, String str2) {
            this.packageName = str;
            this.deviceName = str2;
        }

        public final String component1() {
            return this.packageName;
        }

        public final String component2() {
            return this.deviceName;
        }

        public final Casting copy(String str, String str2) {
            return new Casting(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Casting)) {
                return false;
            }
            Casting casting = (Casting) obj;
            return Intrinsics.areEqual(this.packageName, casting.packageName) && Intrinsics.areEqual(this.deviceName, casting.deviceName);
        }

        public final String getDeviceName() {
            return this.deviceName;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int hashCode() {
            String str = this.packageName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.deviceName;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("Casting(packageName=", this.packageName, ", deviceName=", this.deviceName, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DoingNothing implements MediaRouterCastModel {
        public static final DoingNothing INSTANCE = new DoingNothing();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DoingNothing);
        }

        public final int hashCode() {
            return 1316565069;
        }

        public String toString() {
            return "DoingNothing";
        }
    }
}
