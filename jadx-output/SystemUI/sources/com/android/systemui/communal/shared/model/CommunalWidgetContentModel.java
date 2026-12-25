package com.android.systemui.communal.shared.model;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.UserHandle;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CommunalWidgetContentModel extends Parcelable {
    public static final CREATOR CREATOR = CREATOR.$$INSTANCE;

    int getAppWidgetId();

    int getRank();

    int getSpanY();

    int getType();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Available implements CommunalWidgetContentModel {
        public static final CREATOR CREATOR = new CREATOR();
        public final int appWidgetId;
        private final AppWidgetProviderInfo providerInfo;
        public final int rank;
        public final int spanY;

        /* JADX WARN: Illegal instructions before constructor call */
        public Available(Parcel parcel) {
            int i = parcel.readInt();
            Object typedObject = parcel.readTypedObject(AppWidgetProviderInfo.CREATOR);
            if (typedObject != null) {
                this(i, (AppWidgetProviderInfo) typedObject, parcel.readInt(), parcel.readInt());
            } else {
                Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
                throw null;
            }
        }

        public final AppWidgetProviderInfo component2() {
            return this.providerInfo;
        }

        public final Available copy(int i, AppWidgetProviderInfo appWidgetProviderInfo, int i2, int i3) {
            return new Available(i, appWidgetProviderInfo, i2, i3);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Available)) {
                return false;
            }
            Available available = (Available) obj;
            return this.appWidgetId == available.appWidgetId && Intrinsics.areEqual(this.providerInfo, available.providerInfo) && this.rank == available.rank && this.spanY == available.spanY;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalWidgetContentModel
        public int getAppWidgetId() {
            return this.appWidgetId;
        }

        public final AppWidgetProviderInfo getProviderInfo() {
            return this.providerInfo;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalWidgetContentModel
        public int getRank() {
            return this.rank;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalWidgetContentModel
        public int getSpanY() {
            return this.spanY;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalWidgetContentModel
        public int getType() {
            return 0;
        }

        public final int hashCode() {
            return Integer.hashCode(this.spanY) + MonoSpline$$ExternalSyntheticOutline0.m(this.rank, (this.providerInfo.hashCode() + (Integer.hashCode(this.appWidgetId) * 31)) * 31, 31);
        }

        public String toString() {
            int i = this.appWidgetId;
            AppWidgetProviderInfo appWidgetProviderInfo = this.providerInfo;
            int i2 = this.rank;
            int i3 = this.spanY;
            StringBuilder sb = new StringBuilder("Available(appWidgetId=");
            sb.append(i);
            sb.append(", providerInfo=");
            sb.append(appWidgetProviderInfo);
            sb.append(", rank=");
            return TimerSpan$$ExternalSyntheticOutline0.m(i2, i3, ", spanY=", ")", sb);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getType());
            parcel.writeInt(getAppWidgetId());
            parcel.writeTypedObject(this.providerInfo, i);
            parcel.writeInt(getRank());
            parcel.writeInt(getSpanY());
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public Available createFromParcel(Parcel parcel) {
                return new Available(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public Available[] newArray(int i) {
                return new Available[i];
            }
        }

        public Available(int i, AppWidgetProviderInfo appWidgetProviderInfo, int i2, int i3) {
            this.appWidgetId = i;
            this.providerInfo = appWidgetProviderInfo;
            this.rank = i2;
            this.spanY = i3;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Pending implements CommunalWidgetContentModel {
        public static final CREATOR CREATOR = new CREATOR();
        public final int appWidgetId;
        private final ComponentName componentName;
        private final Bitmap icon;
        public final int rank;
        public final int spanY;
        public final int type;
        private final UserHandle user;

        /* JADX WARN: Illegal instructions before constructor call */
        public Pending(Parcel parcel) {
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            Object typedObject = parcel.readTypedObject(ComponentName.CREATOR);
            if (typedObject == null) {
                Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
                throw null;
            }
            ComponentName componentName = (ComponentName) typedObject;
            Bitmap bitmap = (Bitmap) parcel.readTypedObject(Bitmap.CREATOR);
            Object typedObject2 = parcel.readTypedObject(UserHandle.CREATOR);
            if (typedObject2 != null) {
                this(i, i2, componentName, bitmap, (UserHandle) typedObject2, parcel.readInt());
            } else {
                Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
                throw null;
            }
        }

        public final ComponentName component3() {
            return this.componentName;
        }

        public final Bitmap component4() {
            return this.icon;
        }

        public final UserHandle component5() {
            return this.user;
        }

        public final Pending copy(int i, int i2, ComponentName componentName, Bitmap bitmap, UserHandle userHandle, int i3) {
            return new Pending(i, i2, componentName, bitmap, userHandle, i3);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pending)) {
                return false;
            }
            Pending pending = (Pending) obj;
            return this.appWidgetId == pending.appWidgetId && this.rank == pending.rank && Intrinsics.areEqual(this.componentName, pending.componentName) && Intrinsics.areEqual(this.icon, pending.icon) && Intrinsics.areEqual(this.user, pending.user) && this.spanY == pending.spanY;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalWidgetContentModel
        public int getAppWidgetId() {
            return this.appWidgetId;
        }

        public final ComponentName getComponentName() {
            return this.componentName;
        }

        public final Bitmap getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalWidgetContentModel
        public int getRank() {
            return this.rank;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalWidgetContentModel
        public int getSpanY() {
            return this.spanY;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalWidgetContentModel
        public int getType() {
            return this.type;
        }

        public final UserHandle getUser() {
            return this.user;
        }

        public final int hashCode() {
            int iHashCode = (this.componentName.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.rank, Integer.hashCode(this.appWidgetId) * 31, 31)) * 31;
            Bitmap bitmap = this.icon;
            return Integer.hashCode(this.spanY) + ((this.user.hashCode() + ((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31)) * 31);
        }

        public String toString() {
            int i = this.appWidgetId;
            int i2 = this.rank;
            ComponentName componentName = this.componentName;
            Bitmap bitmap = this.icon;
            UserHandle userHandle = this.user;
            int i3 = this.spanY;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Pending(appWidgetId=", i, i2, ", rank=", ", componentName=");
            sbM.append(componentName);
            sbM.append(", icon=");
            sbM.append(bitmap);
            sbM.append(", user=");
            sbM.append(userHandle);
            sbM.append(", spanY=");
            sbM.append(i3);
            sbM.append(")");
            return sbM.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getType());
            parcel.writeInt(getAppWidgetId());
            parcel.writeInt(getRank());
            parcel.writeTypedObject(this.componentName, i);
            parcel.writeTypedObject(this.icon, i);
            parcel.writeTypedObject(this.user, i);
            parcel.writeInt(getSpanY());
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public Pending createFromParcel(Parcel parcel) {
                return new Pending(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public Pending[] newArray(int i) {
                return new Pending[i];
            }
        }

        public Pending(int i, int i2, ComponentName componentName, Bitmap bitmap, UserHandle userHandle, int i3) {
            this.appWidgetId = i;
            this.rank = i2;
            this.componentName = componentName;
            this.icon = bitmap;
            this.user = userHandle;
            this.spanY = i3;
            this.type = 1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator {
        public static final /* synthetic */ CREATOR $$INSTANCE = new CREATOR();

        @Override // android.os.Parcelable.Creator
        public CommunalWidgetContentModel createFromParcel(Parcel parcel) {
            int i = parcel.readInt();
            if (i == 0) {
                return new Available(parcel);
            }
            if (i == 1) {
                return new Pending(parcel);
            }
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown type: "));
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public CommunalWidgetContentModel[] newArray(int i) {
            return new CommunalWidgetContentModel[i];
        }
    }
}
