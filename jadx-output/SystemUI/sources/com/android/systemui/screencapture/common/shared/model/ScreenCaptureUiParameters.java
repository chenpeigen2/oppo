package com.android.systemui.screencapture.common.shared.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.UserHandle;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenCaptureUiParameters extends Parcelable {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final Parcelable.Creator<ScreenCaptureUiParameters> CREATOR = new ScreenCaptureUiParameters$Companion$CREATOR$1(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Cast implements ScreenCaptureUiParameters {
        public static final Cast INSTANCE = new Cast();
        private static final ScreenCaptureType screenCaptureType = ScreenCaptureType.CAST;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Cast)) {
                return false;
            }
            return true;
        }

        @Override // com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters
        public ScreenCaptureType getScreenCaptureType() {
            return screenCaptureType;
        }

        public final int hashCode() {
            return -1673780685;
        }

        public String toString() {
            return "Cast";
        }

        @Override // com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters, android.os.Parcelable
        public /* bridge */ /* synthetic */ void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    @Override // android.os.Parcelable
    default int describeContents() {
        return 0;
    }

    ScreenCaptureType getScreenCaptureType();

    @Override // android.os.Parcelable
    default void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(getScreenCaptureType());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Record implements ScreenCaptureUiParameters {
        private final LargeScreenCaptureUiParameters largeScreenParameters;
        private final ScreenCaptureType screenCaptureType;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class LargeScreenCaptureUiParameters implements Parcelable {
            private final ScreenCaptureRegion defaultCaptureRegion;
            private final com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType defaultCaptureType;
            public static final Companion Companion = new Companion();
            public static final Parcelable.Creator<LargeScreenCaptureUiParameters> CREATOR = new ScreenCaptureUiParameters$Companion$CREATOR$1(1);

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Companion {
            }

            public LargeScreenCaptureUiParameters(com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType screenCaptureType, ScreenCaptureRegion screenCaptureRegion) {
                this.defaultCaptureType = screenCaptureType;
                this.defaultCaptureRegion = screenCaptureRegion;
            }

            public final com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType component1() {
                return this.defaultCaptureType;
            }

            public final ScreenCaptureRegion component2() {
                return this.defaultCaptureRegion;
            }

            public final LargeScreenCaptureUiParameters copy(com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType screenCaptureType, ScreenCaptureRegion screenCaptureRegion) {
                return new LargeScreenCaptureUiParameters(screenCaptureType, screenCaptureRegion);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LargeScreenCaptureUiParameters)) {
                    return false;
                }
                LargeScreenCaptureUiParameters largeScreenCaptureUiParameters = (LargeScreenCaptureUiParameters) obj;
                return this.defaultCaptureType == largeScreenCaptureUiParameters.defaultCaptureType && this.defaultCaptureRegion == largeScreenCaptureUiParameters.defaultCaptureRegion;
            }

            public final ScreenCaptureRegion getDefaultCaptureRegion() {
                return this.defaultCaptureRegion;
            }

            public final com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType getDefaultCaptureType() {
                return this.defaultCaptureType;
            }

            public final int hashCode() {
                com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType screenCaptureType = this.defaultCaptureType;
                int iHashCode = (screenCaptureType == null ? 0 : screenCaptureType.hashCode()) * 31;
                ScreenCaptureRegion screenCaptureRegion = this.defaultCaptureRegion;
                return iHashCode + (screenCaptureRegion != null ? screenCaptureRegion.hashCode() : 0);
            }

            public String toString() {
                return "LargeScreenCaptureUiParameters(defaultCaptureType=" + this.defaultCaptureType + ", defaultCaptureRegion=" + this.defaultCaptureRegion + ")";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeSerializable(this.defaultCaptureType);
                parcel.writeSerializable(this.defaultCaptureRegion);
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Record(Parcel parcel) {
            ClassLoader classLoader = LargeScreenCaptureUiParameters.class.getClassLoader();
            classLoader.getClass();
            this((LargeScreenCaptureUiParameters) parcel.readParcelable(classLoader, LargeScreenCaptureUiParameters.class));
        }

        public final LargeScreenCaptureUiParameters component1() {
            return this.largeScreenParameters;
        }

        public final Record copy(LargeScreenCaptureUiParameters largeScreenCaptureUiParameters) {
            return new Record(largeScreenCaptureUiParameters);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Record) && Intrinsics.areEqual(this.largeScreenParameters, ((Record) obj).largeScreenParameters);
        }

        public final LargeScreenCaptureUiParameters getLargeScreenParameters() {
            return this.largeScreenParameters;
        }

        @Override // com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters
        public ScreenCaptureType getScreenCaptureType() {
            return this.screenCaptureType;
        }

        public final int hashCode() {
            LargeScreenCaptureUiParameters largeScreenCaptureUiParameters = this.largeScreenParameters;
            if (largeScreenCaptureUiParameters == null) {
                return 0;
            }
            return largeScreenCaptureUiParameters.hashCode();
        }

        public String toString() {
            return "Record(largeScreenParameters=" + this.largeScreenParameters + ")";
        }

        @Override // com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.largeScreenParameters, i);
        }

        public Record(LargeScreenCaptureUiParameters largeScreenCaptureUiParameters) {
            this.largeScreenParameters = largeScreenCaptureUiParameters;
            this.screenCaptureType = ScreenCaptureType.RECORD;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShareScreen implements ScreenCaptureUiParameters {
        private final UserHandle hostAppUserHandle;
        private final ScreenCaptureType screenCaptureType;

        /* JADX WARN: Illegal instructions before constructor call */
        public ShareScreen(Parcel parcel) {
            ClassLoader classLoader = UserHandle.class.getClassLoader();
            classLoader.getClass();
            Object parcelable = parcel.readParcelable(classLoader, UserHandle.class);
            parcelable.getClass();
            this((UserHandle) parcelable);
        }

        public final UserHandle component1() {
            return this.hostAppUserHandle;
        }

        public final ShareScreen copy(UserHandle userHandle) {
            return new ShareScreen(userHandle);
        }

        @Override // com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShareScreen) && Intrinsics.areEqual(this.hostAppUserHandle, ((ShareScreen) obj).hostAppUserHandle);
        }

        public final UserHandle getHostAppUserHandle() {
            return this.hostAppUserHandle;
        }

        @Override // com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters
        public ScreenCaptureType getScreenCaptureType() {
            return this.screenCaptureType;
        }

        public final int hashCode() {
            return this.hostAppUserHandle.hashCode();
        }

        public String toString() {
            return "ShareScreen(hostAppUserHandle=" + this.hostAppUserHandle + ")";
        }

        @Override // com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.hostAppUserHandle, i);
        }

        public ShareScreen(UserHandle userHandle) {
            this.hostAppUserHandle = userHandle;
            this.screenCaptureType = ScreenCaptureType.SHARE_SCREEN;
        }
    }
}
