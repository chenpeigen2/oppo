package com.android.systemui.common.shared.model;

import android.os.UserHandle;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface PackageChangeModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Changed implements PackageChangeModel {
        private final String packageName;
        public final int packageUid;
        public final long timeMillis;

        public Changed(String str, int i, long j) {
            this.packageName = str;
            this.packageUid = i;
            this.timeMillis = j;
        }

        public final String component1() {
            return this.packageName;
        }

        public final Changed copy(String str, int i, long j) {
            return new Changed(str, i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Changed)) {
                return false;
            }
            Changed changed = (Changed) obj;
            return Intrinsics.areEqual(this.packageName, changed.packageName) && this.packageUid == changed.packageUid && this.timeMillis == changed.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public int getPackageUid() {
            return this.packageUid;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public long getTimeMillis() {
            return this.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public UserHandle getUser() {
            return super.getUser();
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + MonoSpline$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public boolean isSamePackage(PackageChangeModel packageChangeModel) {
            return super.isSamePackage(packageChangeModel);
        }

        public String toString() {
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.packageUid, "Changed(packageName=", this.packageName, ", packageUid=", ", timeMillis="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Empty implements PackageChangeModel {
        public static final Empty INSTANCE = new Empty();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Empty);
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public String getPackageName() {
            return "";
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public int getPackageUid() {
            return 0;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public long getTimeMillis() {
            return 0L;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public UserHandle getUser() {
            return super.getUser();
        }

        public final int hashCode() {
            return 1254368764;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public boolean isSamePackage(PackageChangeModel packageChangeModel) {
            return super.isSamePackage(packageChangeModel);
        }

        public String toString() {
            return "Empty";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Installed implements PackageChangeModel {
        private final String packageName;
        public final int packageUid;
        public final long timeMillis;

        public Installed(String str, int i, long j) {
            this.packageName = str;
            this.packageUid = i;
            this.timeMillis = j;
        }

        public final String component1() {
            return this.packageName;
        }

        public final Installed copy(String str, int i, long j) {
            return new Installed(str, i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Installed)) {
                return false;
            }
            Installed installed = (Installed) obj;
            return Intrinsics.areEqual(this.packageName, installed.packageName) && this.packageUid == installed.packageUid && this.timeMillis == installed.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public int getPackageUid() {
            return this.packageUid;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public long getTimeMillis() {
            return this.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public UserHandle getUser() {
            return super.getUser();
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + MonoSpline$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public boolean isSamePackage(PackageChangeModel packageChangeModel) {
            return super.isSamePackage(packageChangeModel);
        }

        public String toString() {
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.packageUid, "Installed(packageName=", this.packageName, ", packageUid=", ", timeMillis="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Uninstalled implements PackageChangeModel {
        private final String packageName;
        public final int packageUid;
        public final long timeMillis;

        public Uninstalled(String str, int i, long j) {
            this.packageName = str;
            this.packageUid = i;
            this.timeMillis = j;
        }

        public final String component1() {
            return this.packageName;
        }

        public final Uninstalled copy(String str, int i, long j) {
            return new Uninstalled(str, i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Uninstalled)) {
                return false;
            }
            Uninstalled uninstalled = (Uninstalled) obj;
            return Intrinsics.areEqual(this.packageName, uninstalled.packageName) && this.packageUid == uninstalled.packageUid && this.timeMillis == uninstalled.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public int getPackageUid() {
            return this.packageUid;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public long getTimeMillis() {
            return this.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public UserHandle getUser() {
            return super.getUser();
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + MonoSpline$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public boolean isSamePackage(PackageChangeModel packageChangeModel) {
            return super.isSamePackage(packageChangeModel);
        }

        public String toString() {
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.packageUid, "Uninstalled(packageName=", this.packageName, ", packageUid=", ", timeMillis="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpdateFinished implements PackageChangeModel {
        private final String packageName;
        public final int packageUid;
        public final long timeMillis;

        public UpdateFinished(String str, int i, long j) {
            this.packageName = str;
            this.packageUid = i;
            this.timeMillis = j;
        }

        public final String component1() {
            return this.packageName;
        }

        public final UpdateFinished copy(String str, int i, long j) {
            return new UpdateFinished(str, i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateFinished)) {
                return false;
            }
            UpdateFinished updateFinished = (UpdateFinished) obj;
            return Intrinsics.areEqual(this.packageName, updateFinished.packageName) && this.packageUid == updateFinished.packageUid && this.timeMillis == updateFinished.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public int getPackageUid() {
            return this.packageUid;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public long getTimeMillis() {
            return this.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public UserHandle getUser() {
            return super.getUser();
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + MonoSpline$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public boolean isSamePackage(PackageChangeModel packageChangeModel) {
            return super.isSamePackage(packageChangeModel);
        }

        public String toString() {
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.packageUid, "UpdateFinished(packageName=", this.packageName, ", packageUid=", ", timeMillis="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpdateStarted implements PackageChangeModel {
        private final String packageName;
        public final int packageUid;
        public final long timeMillis;

        public UpdateStarted(String str, int i, long j) {
            this.packageName = str;
            this.packageUid = i;
            this.timeMillis = j;
        }

        public final String component1() {
            return this.packageName;
        }

        public final UpdateStarted copy(String str, int i, long j) {
            return new UpdateStarted(str, i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateStarted)) {
                return false;
            }
            UpdateStarted updateStarted = (UpdateStarted) obj;
            return Intrinsics.areEqual(this.packageName, updateStarted.packageName) && this.packageUid == updateStarted.packageUid && this.timeMillis == updateStarted.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public int getPackageUid() {
            return this.packageUid;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public long getTimeMillis() {
            return this.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public UserHandle getUser() {
            return super.getUser();
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + MonoSpline$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public boolean isSamePackage(PackageChangeModel packageChangeModel) {
            return super.isSamePackage(packageChangeModel);
        }

        public String toString() {
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.packageUid, "UpdateStarted(packageName=", this.packageName, ", packageUid=", ", timeMillis="));
        }
    }

    String getPackageName();

    int getPackageUid();

    long getTimeMillis();

    default UserHandle getUser() {
        return UserHandle.getUserHandleForUid(getPackageUid());
    }

    default boolean isSamePackage(PackageChangeModel packageChangeModel) {
        return Intrinsics.areEqual(getPackageName(), packageChangeModel.getPackageName()) && getPackageUid() == packageChangeModel.getPackageUid();
    }
}
