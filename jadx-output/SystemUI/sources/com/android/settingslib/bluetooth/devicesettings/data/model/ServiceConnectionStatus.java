package com.android.settingslib.bluetooth.devicesettings.data.model;

import android.os.IInterface;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ServiceConnectionStatus {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Connected implements ServiceConnectionStatus {
        private final IInterface service;

        public Connected(IInterface iInterface) {
            this.service = iInterface;
        }

        public final IInterface component1() {
            return this.service;
        }

        public final Connected copy(IInterface iInterface) {
            return new Connected(iInterface);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Connected) && Intrinsics.areEqual(this.service, ((Connected) obj).service);
        }

        public final IInterface getService() {
            return this.service;
        }

        public final int hashCode() {
            return this.service.hashCode();
        }

        public String toString() {
            return "Connected(service=" + this.service + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Connecting implements ServiceConnectionStatus {
        public static final Connecting INSTANCE = new Connecting();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Connecting);
        }

        public final int hashCode() {
            return 2018992845;
        }

        public String toString() {
            return "Connecting";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Failed implements ServiceConnectionStatus {
        public static final Failed INSTANCE = new Failed();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Failed);
        }

        public final int hashCode() {
            return -1644115246;
        }

        public String toString() {
            return "Failed";
        }
    }
}
