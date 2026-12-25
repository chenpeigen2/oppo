package com.oplus.flashbackmsgsdk;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.net.URISyntaxException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BasicMessage implements Parcelable {
    public Bundle data;
    public String extendJson;
    public byte[] icon;
    public long messageId;
    public String packageName;
    public int position;
    public String returnIntent;
    public int ringtone;
    public int status;
    public int tag;
    public int target;
    public int template;
    public String textContent;
    public int textContentColor;
    public long timestamp;
    public String title;
    public int titleColor;
    public int type;
    public int uid;
    public int vibration;
    public int windowBackgroundColor;

    public BasicMessage(Parcel parcel) {
        this.template = 1;
        this.type = 0;
        this.tag = 1;
        this.packageName = "";
        this.title = "";
        this.textContent = "";
        this.extendJson = "";
        this.target = Integer.MAX_VALUE;
        this.messageId = parcel.readLong();
        this.template = parcel.readInt();
        this.type = parcel.readInt();
        this.tag = parcel.readInt();
        this.position = parcel.readInt();
        this.packageName = parcel.readString();
        this.status = parcel.readInt();
        this.timestamp = parcel.readLong();
        this.icon = parcel.createByteArray();
        this.title = parcel.readString();
        this.titleColor = parcel.readInt();
        this.textContent = parcel.readString();
        this.textContentColor = parcel.readInt();
        this.windowBackgroundColor = parcel.readInt();
        this.vibration = parcel.readInt();
        this.ringtone = parcel.readInt();
        this.extendJson = parcel.readString();
    }

    public final void addTags(int i) {
        this.tag = i | this.tag;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle getData() {
        return this.data;
    }

    public String getExtendJson() {
        return this.extendJson;
    }

    public byte[] getIcon() {
        return this.icon;
    }

    public long getMessageId() {
        return this.messageId;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getPosition() {
        return this.position;
    }

    public Intent getReturnIntent() {
        try {
            return Intent.parseUri(this.returnIntent, 0);
        } catch (URISyntaxException e) {
            e.printStackTrace();
            return null;
        }
    }

    public int getRingtone() {
        return this.ringtone;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTag() {
        return this.tag;
    }

    public int getTarget() {
        return this.target;
    }

    public int getTemplate() {
        return this.template;
    }

    public String getTextContent() {
        return this.textContent;
    }

    public int getTextContentColor() {
        return this.textContentColor;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTitleColor() {
        return this.titleColor;
    }

    public int getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVibration() {
        return this.vibration;
    }

    public int getWindowBackgroundColor() {
        return this.windowBackgroundColor;
    }

    public final void readExternalFromParcel(Parcel parcel) {
        this.target = 0;
        try {
            this.target = parcel.readInt();
            this.uid = parcel.readInt();
            this.returnIntent = parcel.readString();
            this.data = parcel.readBundle(getClass().getClassLoader());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setData(Bundle bundle) {
        this.data = bundle;
    }

    public void setExtendJson(String str) {
        this.extendJson = str;
    }

    public void setIcon(byte[] bArr) {
        this.icon = bArr;
    }

    public void setMessageId(long j) {
        this.messageId = j;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setReturnIntent(String str) {
        this.returnIntent = str;
    }

    public void setRingtone(int i) {
        this.ringtone = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTag(int i) {
        this.tag = i;
    }

    public void setTarget(int i) {
        this.target = i;
    }

    public void setTemplate(int i) {
        this.template = i;
    }

    public void setTextContent(String str) {
        this.textContent = str;
    }

    public void setTextContentColor(int i) {
        this.textContentColor = i;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleColor(int i) {
        this.titleColor = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUid(int i) {
        this.uid = i;
    }

    public void setVibration(int i) {
        this.vibration = i;
    }

    public void setWindowBackgroundColor(int i) {
        this.windowBackgroundColor = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BasicMessage{messageId=");
        sb.append(this.messageId);
        sb.append(", template=");
        sb.append(this.template);
        sb.append(", packageName='");
        sb.append(this.packageName);
        sb.append("', type=");
        sb.append(this.type);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", icon=");
        sb.append(this.icon != null);
        sb.append(", title='");
        sb.append(this.title);
        sb.append("', titleColor=");
        sb.append(this.titleColor);
        sb.append(", textContent='");
        sb.append(this.textContent);
        sb.append("', textContentColor=");
        sb.append(this.textContentColor);
        sb.append(", windowBackgroundColor=");
        sb.append(this.windowBackgroundColor);
        sb.append(", vibration=");
        sb.append(this.vibration);
        sb.append(", ringtone=");
        sb.append(this.ringtone);
        sb.append(", extendJson='");
        sb.append(this.extendJson);
        sb.append("', target=");
        sb.append(this.target);
        sb.append(", returnIntent=");
        sb.append(this.returnIntent);
        sb.append(", data=");
        sb.append(this.data);
        sb.append('}');
        return sb.toString();
    }

    public final void writeExternalToParcel(Parcel parcel) {
        try {
            parcel.writeInt(this.target);
            parcel.writeInt(this.uid);
            parcel.writeString(this.returnIntent);
            parcel.writeBundle(this.data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.messageId);
        parcel.writeInt(this.template);
        parcel.writeInt(this.type);
        parcel.writeInt(this.tag);
        parcel.writeInt(this.position);
        parcel.writeString(this.packageName);
        parcel.writeInt(this.status);
        parcel.writeLong(this.timestamp);
        parcel.writeByteArray(this.icon);
        parcel.writeString(this.title);
        parcel.writeInt(this.titleColor);
        parcel.writeString(this.textContent);
        parcel.writeInt(this.textContentColor);
        parcel.writeInt(this.windowBackgroundColor);
        parcel.writeInt(this.vibration);
        parcel.writeInt(this.ringtone);
        parcel.writeString(this.extendJson);
    }

    public BasicMessage() {
        this.template = 1;
        this.type = 0;
        this.tag = 1;
        this.packageName = "";
        this.title = "";
        this.textContent = "";
        this.extendJson = "";
        this.target = Integer.MAX_VALUE;
    }
}
