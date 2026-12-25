package com.android.wm.shell.shared.bubbles;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.drawable.Icon;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.users.UserType;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleInfo implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<BubbleInfo> CREATOR = new Parcelable.Creator<BubbleInfo>() { // from class: com.android.wm.shell.shared.bubbles.BubbleInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BubbleInfo createFromParcel(Parcel parcel) {
            return new BubbleInfo(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BubbleInfo[] newArray(int i) {
            return new BubbleInfo[i];
        }
    };

    @Nullable
    private final String mAppName;
    private int mFlags;

    @Nullable
    private final Icon mIcon;
    private final boolean mIsApp;
    private final boolean mIsChat;
    private final boolean mIsImportantConversation;
    private final String mKey;
    private final String mPackageName;

    @Nullable
    private final ParcelableFlyoutMessage mParcelableFlyoutMessage;

    @Nullable
    private final String mShortcutId;

    @Nullable
    private final String mTitle;
    private final int mUserId;
    private final UserType mUserType;

    private BubbleInfo(Parcel parcel) {
        this.mKey = parcel.readString();
        this.mFlags = parcel.readInt();
        this.mShortcutId = parcel.readString();
        this.mIcon = (Icon) parcel.readTypedObject(Icon.CREATOR);
        this.mUserId = parcel.readInt();
        this.mPackageName = parcel.readString();
        this.mTitle = parcel.readString();
        this.mAppName = parcel.readString();
        this.mIsImportantConversation = parcel.readBoolean();
        this.mParcelableFlyoutMessage = (ParcelableFlyoutMessage) parcel.readParcelable(ParcelableFlyoutMessage.class.getClassLoader(), ParcelableFlyoutMessage.class);
        this.mIsApp = parcel.readBoolean();
        this.mIsChat = parcel.readBoolean();
        this.mUserType = (UserType) parcel.readParcelable(UserType.class.getClassLoader(), UserType.class);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BubbleInfo) {
            return Objects.equals(this.mKey, ((BubbleInfo) obj).mKey);
        }
        return false;
    }

    @Nullable
    public String getAppName() {
        return this.mAppName;
    }

    public int getFlags() {
        return this.mFlags;
    }

    @Nullable
    public Icon getIcon() {
        return this.mIcon;
    }

    public String getKey() {
        return this.mKey;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    @Nullable
    public ParcelableFlyoutMessage getParcelableFlyoutMessage() {
        return this.mParcelableFlyoutMessage;
    }

    @Nullable
    public String getShortcutId() {
        return this.mShortcutId;
    }

    @Nullable
    public String getTitle() {
        return this.mTitle;
    }

    public int getUserId() {
        return this.mUserId;
    }

    public UserType getUserType() {
        return this.mUserType;
    }

    public int hashCode() {
        return this.mKey.hashCode();
    }

    public boolean isApp() {
        return this.mIsApp;
    }

    public boolean isBubbleSuppressable() {
        return (this.mFlags & 4) != 0;
    }

    public boolean isBubbleSuppressed() {
        return (this.mFlags & 8) != 0;
    }

    public boolean isChat() {
        return this.mIsChat;
    }

    public boolean isImportantConversation() {
        return this.mIsImportantConversation;
    }

    public boolean isNotificationSuppressed() {
        return (this.mFlags & 2) != 0;
    }

    public void setFlags(int i) {
        this.mFlags = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mKey);
        parcel.writeInt(this.mFlags);
        parcel.writeString(this.mShortcutId);
        parcel.writeTypedObject(this.mIcon, i);
        parcel.writeInt(this.mUserId);
        parcel.writeString(this.mPackageName);
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mAppName);
        parcel.writeBoolean(this.mIsImportantConversation);
        parcel.writeParcelable(this.mParcelableFlyoutMessage, i);
        parcel.writeBoolean(this.mIsApp);
        parcel.writeBoolean(this.mIsChat);
        parcel.writeParcelable(this.mUserType, i);
    }

    public BubbleInfo(String str, int i, @Nullable String str2, @Nullable Icon icon, int i2, String str3, @Nullable String str4, @Nullable String str5, boolean z, @Nullable ParcelableFlyoutMessage parcelableFlyoutMessage, boolean z2, boolean z3, UserType userType) {
        this.mKey = str;
        this.mFlags = i;
        this.mShortcutId = str2;
        this.mIcon = icon;
        this.mUserId = i2;
        this.mPackageName = str3;
        this.mTitle = str4;
        this.mAppName = str5;
        this.mIsImportantConversation = z;
        this.mParcelableFlyoutMessage = parcelableFlyoutMessage;
        this.mIsApp = z2;
        this.mIsChat = z3;
        this.mUserType = userType;
    }

    public /* synthetic */ BubbleInfo(Parcel parcel, int i) {
        this(parcel);
    }
}
