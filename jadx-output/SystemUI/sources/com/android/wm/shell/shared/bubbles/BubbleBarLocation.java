package com.android.wm.shell.shared.bubbles;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleBarLocation implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BubbleBarLocation[] $VALUES;
    public static final Parcelable.Creator<BubbleBarLocation> CREATOR;
    public static final Companion Companion;
    public static final BubbleBarLocation DEFAULT = new BubbleBarLocation("DEFAULT", 0);
    public static final BubbleBarLocation LEFT = new BubbleBarLocation("LEFT", 1);
    public static final BubbleBarLocation RIGHT = new BubbleBarLocation("RIGHT", 2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class UpdateLocationRequest {
        private final BubbleBarLocation location;
        private final int source;

        public UpdateLocationRequest(BubbleBarLocation bubbleBarLocation, int i) {
            this.location = bubbleBarLocation;
            this.source = i;
        }

        public static /* synthetic */ UpdateLocationRequest copy$default(UpdateLocationRequest updateLocationRequest, BubbleBarLocation bubbleBarLocation, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bubbleBarLocation = updateLocationRequest.location;
            }
            if ((i2 & 2) != 0) {
                i = updateLocationRequest.source;
            }
            return updateLocationRequest.copy(bubbleBarLocation, i);
        }

        public final BubbleBarLocation component1() {
            return this.location;
        }

        public final int component2() {
            return this.source;
        }

        public final UpdateLocationRequest copy(BubbleBarLocation bubbleBarLocation, int i) {
            return new UpdateLocationRequest(bubbleBarLocation, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateLocationRequest)) {
                return false;
            }
            UpdateLocationRequest updateLocationRequest = (UpdateLocationRequest) obj;
            return this.location == updateLocationRequest.location && this.source == updateLocationRequest.source;
        }

        public final BubbleBarLocation getLocation() {
            return this.location;
        }

        public final int getSource() {
            return this.source;
        }

        public int hashCode() {
            return Integer.hashCode(this.source) + (this.location.hashCode() * 31);
        }

        public String toString() {
            return "UpdateLocationRequest(location=" + this.location + ", source=" + this.source + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface UpdateSource {
        public static final int A11Y_ACTION_BAR = 4;
        public static final int A11Y_ACTION_BUBBLE = 5;
        public static final int A11Y_ACTION_EXP_VIEW = 6;
        public static final int APP_ICON_DRAG = 7;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int DRAG_BAR = 1;
        public static final int DRAG_BUBBLE = 2;
        public static final int DRAG_EXP_VIEW = 3;
        public static final int DRAG_TASK = 8;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int A11Y_ACTION_BAR = 4;
            public static final int A11Y_ACTION_BUBBLE = 5;
            public static final int A11Y_ACTION_EXP_VIEW = 6;
            public static final int APP_ICON_DRAG = 7;
            public static final int DRAG_BAR = 1;
            public static final int DRAG_BUBBLE = 2;
            public static final int DRAG_EXP_VIEW = 3;
            public static final int DRAG_TASK = 8;

            private Companion() {
            }
        }
    }

    private static final /* synthetic */ BubbleBarLocation[] $values() {
        return new BubbleBarLocation[]{DEFAULT, LEFT, RIGHT};
    }

    static {
        BubbleBarLocation[] bubbleBarLocationArr$values = $values();
        $VALUES = bubbleBarLocationArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bubbleBarLocationArr$values);
        Companion = new Companion(null);
        CREATOR = new Parcelable.Creator<BubbleBarLocation>() { // from class: com.android.wm.shell.shared.bubbles.BubbleBarLocation$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BubbleBarLocation createFromParcel(Parcel parcel) {
                BubbleBarLocation bubbleBarLocationValueOf;
                String string = parcel.readString();
                return (string == null || (bubbleBarLocationValueOf = BubbleBarLocation.valueOf(string)) == null) ? BubbleBarLocation.DEFAULT : bubbleBarLocationValueOf;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BubbleBarLocation[] newArray(int i) {
                return new BubbleBarLocation[i];
            }
        };
    }

    private BubbleBarLocation(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static final boolean isDifferentSides(BubbleBarLocation bubbleBarLocation, BubbleBarLocation bubbleBarLocation2, boolean z) {
        return Companion.isDifferentSides(bubbleBarLocation, bubbleBarLocation2, z);
    }

    public static BubbleBarLocation valueOf(String str) {
        return (BubbleBarLocation) Enum.valueOf(BubbleBarLocation.class, str);
    }

    public static BubbleBarLocation[] values() {
        return (BubbleBarLocation[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean isOnLeft(boolean z) {
        return this == DEFAULT ? z : this == LEFT;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isDifferentSides(BubbleBarLocation bubbleBarLocation, BubbleBarLocation bubbleBarLocation2, boolean z) {
            return (bubbleBarLocation == null || bubbleBarLocation2 == null || bubbleBarLocation.isOnLeft(z) == bubbleBarLocation2.isOnLeft(z)) ? false : true;
        }

        private Companion() {
        }
    }
}
