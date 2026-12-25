package com.google.android.setupcompat.portal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.setupcompat.internal.Preconditions;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProgressServiceComponent implements Parcelable {
    public static final Parcelable.Creator<ProgressServiceComponent> CREATOR = new AnonymousClass1();
    public boolean autoRebind;
    public int displayIconResId;
    public int displayNameResId;
    public boolean isSilent;
    public Intent itemClickIntent;
    public String packageName;
    public Intent serviceIntent;
    public String taskName;
    public long timeoutForReRegister;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.portal.ProgressServiceComponent$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Builder builder = new Builder();
            builder.isSilent = false;
            builder.autoRebind = true;
            builder.timeoutForReRegister = 0L;
            Builder timeoutForReRegister = builder.setPackageName(parcel.readString()).setTaskName(parcel.readString()).setSilentMode(parcel.readInt() == 1).setDisplayName(parcel.readInt()).setDisplayIcon(parcel.readInt()).setServiceIntent((Intent) parcel.readParcelable(Intent.class.getClassLoader())).setItemClickIntent((Intent) parcel.readParcelable(Intent.class.getClassLoader())).setAutoRebind(parcel.readInt() == 1).setTimeoutForReRegister(parcel.readLong());
            Preconditions.checkNotNull(timeoutForReRegister.packageName, "packageName cannot be null.");
            Preconditions.checkNotNull(timeoutForReRegister.taskName, "serviceClass cannot be null.");
            Preconditions.checkNotNull(timeoutForReRegister.serviceIntent, "Service intent cannot be null.");
            Preconditions.checkNotNull(timeoutForReRegister.itemClickIntent, "Item click intent cannot be null");
            if (!timeoutForReRegister.isSilent) {
                Preconditions.checkArgument("Invalidate resource id of display name", timeoutForReRegister.displayNameResId != 0);
                Preconditions.checkArgument("Invalidate resource id of display icon", timeoutForReRegister.displayIconResId != 0);
            }
            String str = timeoutForReRegister.packageName;
            String str2 = timeoutForReRegister.taskName;
            boolean z = timeoutForReRegister.isSilent;
            boolean z2 = timeoutForReRegister.autoRebind;
            long j = timeoutForReRegister.timeoutForReRegister;
            int i = timeoutForReRegister.displayNameResId;
            int i2 = timeoutForReRegister.displayIconResId;
            Intent intent = timeoutForReRegister.serviceIntent;
            Intent intent2 = timeoutForReRegister.itemClickIntent;
            ProgressServiceComponent progressServiceComponent = new ProgressServiceComponent();
            progressServiceComponent.packageName = str;
            progressServiceComponent.taskName = str2;
            progressServiceComponent.isSilent = z;
            progressServiceComponent.autoRebind = z2;
            progressServiceComponent.timeoutForReRegister = j;
            progressServiceComponent.displayNameResId = i;
            progressServiceComponent.displayIconResId = i2;
            progressServiceComponent.serviceIntent = intent;
            progressServiceComponent.itemClickIntent = intent2;
            VarHandle.storeStoreFence();
            return progressServiceComponent;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ProgressServiceComponent[i];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public boolean autoRebind;
        public int displayIconResId;
        public int displayNameResId;
        public boolean isSilent;
        public Intent itemClickIntent;
        public String packageName;
        public Intent serviceIntent;
        public String taskName;
        public long timeoutForReRegister;

        public Builder setAutoRebind(boolean z) {
            this.autoRebind = z;
            return this;
        }

        public Builder setDisplayIcon(int i) {
            this.displayIconResId = i;
            return this;
        }

        public Builder setDisplayName(int i) {
            this.displayNameResId = i;
            return this;
        }

        public Builder setItemClickIntent(Intent intent) {
            this.itemClickIntent = intent;
            return this;
        }

        public Builder setPackageName(String str) {
            this.packageName = str;
            return this;
        }

        public Builder setServiceIntent(Intent intent) {
            this.serviceIntent = intent;
            return this;
        }

        public Builder setSilentMode(boolean z) {
            this.isSilent = z;
            return this;
        }

        public Builder setTaskName(String str) {
            this.taskName = str;
            return this;
        }

        public Builder setTimeoutForReRegister(long j) {
            this.timeoutForReRegister = j;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public int getDisplayIcon() {
        return this.displayIconResId;
    }

    public int getDisplayName() {
        return this.displayNameResId;
    }

    public Intent getItemClickIntent() {
        return this.itemClickIntent;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public Intent getServiceIntent() {
        return this.serviceIntent;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public long getTimeoutForReRegister() {
        return this.timeoutForReRegister;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getPackageName());
        parcel.writeString(getTaskName());
        parcel.writeInt(this.isSilent ? 1 : 0);
        parcel.writeInt(getDisplayName());
        parcel.writeInt(getDisplayIcon());
        parcel.writeParcelable(getServiceIntent(), 0);
        parcel.writeParcelable(getItemClickIntent(), 0);
        parcel.writeInt(this.autoRebind ? 1 : 0);
        parcel.writeLong(getTimeoutForReRegister());
    }
}
