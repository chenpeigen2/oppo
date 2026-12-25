package com.android.systemui.mediaprojection.data.model;

import android.app.ActivityManager;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaProjectionState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotProjecting implements MediaProjectionState {
        public static final NotProjecting INSTANCE = new NotProjecting();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NotProjecting);
        }

        public final int hashCode() {
            return -570342309;
        }

        public String toString() {
            return "NotProjecting";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Projecting implements MediaProjectionState {
        private final String hostDeviceName;
        private final String hostPackage;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AppContent extends Projecting {
            private final String hostDeviceName;
            private final String hostPackage;

            public AppContent(String str, String str2) {
                super(str, str2);
                this.hostPackage = str;
                this.hostDeviceName = str2;
            }

            public final String component1() {
                return this.hostPackage;
            }

            public final String component2() {
                return this.hostDeviceName;
            }

            public final AppContent copy(String str, String str2) {
                return new AppContent(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AppContent)) {
                    return false;
                }
                AppContent appContent = (AppContent) obj;
                return Intrinsics.areEqual(this.hostPackage, appContent.hostPackage) && Intrinsics.areEqual(this.hostDeviceName, appContent.hostDeviceName);
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public String getHostDeviceName() {
                return this.hostDeviceName;
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public String getHostPackage() {
                return this.hostPackage;
            }

            public final int hashCode() {
                int iHashCode = this.hostPackage.hashCode() * 31;
                String str = this.hostDeviceName;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return CarZone$$ExternalSyntheticOutline0.m("AppContent(hostPackage=", this.hostPackage, ", hostDeviceName=", this.hostDeviceName, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class EntireScreen extends Projecting {
            private final String hostDeviceName;
            private final String hostPackage;

            public EntireScreen(String str, String str2) {
                super(str, str2);
                this.hostPackage = str;
                this.hostDeviceName = str2;
            }

            public final String component1() {
                return this.hostPackage;
            }

            public final String component2() {
                return this.hostDeviceName;
            }

            public final EntireScreen copy(String str, String str2) {
                return new EntireScreen(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof EntireScreen)) {
                    return false;
                }
                EntireScreen entireScreen = (EntireScreen) obj;
                return Intrinsics.areEqual(this.hostPackage, entireScreen.hostPackage) && Intrinsics.areEqual(this.hostDeviceName, entireScreen.hostDeviceName);
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public String getHostDeviceName() {
                return this.hostDeviceName;
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public String getHostPackage() {
                return this.hostPackage;
            }

            public final int hashCode() {
                int iHashCode = this.hostPackage.hashCode() * 31;
                String str = this.hostDeviceName;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return CarZone$$ExternalSyntheticOutline0.m("EntireScreen(hostPackage=", this.hostPackage, ", hostDeviceName=", this.hostDeviceName, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class NoScreen extends Projecting {
            private final String hostDeviceName;
            private final String hostPackage;

            public NoScreen(String str, String str2) {
                super(str, str2);
                this.hostPackage = str;
                this.hostDeviceName = str2;
            }

            public final String component1() {
                return this.hostPackage;
            }

            public final String component2() {
                return this.hostDeviceName;
            }

            public final NoScreen copy(String str, String str2) {
                return new NoScreen(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof NoScreen)) {
                    return false;
                }
                NoScreen noScreen = (NoScreen) obj;
                return Intrinsics.areEqual(this.hostPackage, noScreen.hostPackage) && Intrinsics.areEqual(this.hostDeviceName, noScreen.hostDeviceName);
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public String getHostDeviceName() {
                return this.hostDeviceName;
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public String getHostPackage() {
                return this.hostPackage;
            }

            public final int hashCode() {
                int iHashCode = this.hostPackage.hashCode() * 31;
                String str = this.hostDeviceName;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return CarZone$$ExternalSyntheticOutline0.m("NoScreen(hostPackage=", this.hostPackage, ", hostDeviceName=", this.hostDeviceName, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class SingleTask extends Projecting {
            private final String hostDeviceName;
            private final String hostPackage;
            private final ActivityManager.RunningTaskInfo task;

            public SingleTask(String str, String str2, ActivityManager.RunningTaskInfo runningTaskInfo) {
                super(str, str2);
                this.hostPackage = str;
                this.hostDeviceName = str2;
                this.task = runningTaskInfo;
            }

            public final String component1() {
                return this.hostPackage;
            }

            public final String component2() {
                return this.hostDeviceName;
            }

            public final ActivityManager.RunningTaskInfo component3() {
                return this.task;
            }

            public final SingleTask copy(String str, String str2, ActivityManager.RunningTaskInfo runningTaskInfo) {
                return new SingleTask(str, str2, runningTaskInfo);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SingleTask)) {
                    return false;
                }
                SingleTask singleTask = (SingleTask) obj;
                return Intrinsics.areEqual(this.hostPackage, singleTask.hostPackage) && Intrinsics.areEqual(this.hostDeviceName, singleTask.hostDeviceName) && Intrinsics.areEqual(this.task, singleTask.task);
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public String getHostDeviceName() {
                return this.hostDeviceName;
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public String getHostPackage() {
                return this.hostPackage;
            }

            public final ActivityManager.RunningTaskInfo getTask() {
                return this.task;
            }

            public final int hashCode() {
                int iHashCode = this.hostPackage.hashCode() * 31;
                String str = this.hostDeviceName;
                return this.task.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
            }

            public String toString() {
                String str = this.hostPackage;
                String str2 = this.hostDeviceName;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.task;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("SingleTask(hostPackage=", str, ", hostDeviceName=", str2, ", task=");
                sbM.append(runningTaskInfo);
                sbM.append(")");
                return sbM.toString();
            }
        }

        public Projecting(String str, String str2) {
            this.hostPackage = str;
            this.hostDeviceName = str2;
        }

        public String getHostDeviceName() {
            return this.hostDeviceName;
        }

        public String getHostPackage() {
            return this.hostPackage;
        }
    }
}
