package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes5.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new AnonymousClass1(0);
    public long mActions;
    public long mActiveItemId;
    public long mBufferedPosition;
    public List mCustomActions;
    public int mErrorCode;
    public CharSequence mErrorMessage;
    public Bundle mExtras;
    public long mPosition;
    public float mSpeed;
    public int mState;
    public PlaybackState mStateFwk;
    public long mUpdateTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            switch (this.$r8$classId) {
                case 0:
                    PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat();
                    playbackStateCompat.mState = parcel.readInt();
                    playbackStateCompat.mPosition = parcel.readLong();
                    playbackStateCompat.mSpeed = parcel.readFloat();
                    playbackStateCompat.mUpdateTime = parcel.readLong();
                    playbackStateCompat.mBufferedPosition = parcel.readLong();
                    playbackStateCompat.mActions = parcel.readLong();
                    playbackStateCompat.mErrorMessage = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                    playbackStateCompat.mCustomActions = parcel.createTypedArrayList(CustomAction.CREATOR);
                    playbackStateCompat.mActiveItemId = parcel.readLong();
                    playbackStateCompat.mExtras = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
                    playbackStateCompat.mErrorCode = parcel.readInt();
                    VarHandle.storeStoreFence();
                    return playbackStateCompat;
                default:
                    CustomAction customAction = new CustomAction();
                    customAction.mAction = parcel.readString();
                    customAction.mName = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                    customAction.mIcon = parcel.readInt();
                    customAction.mExtras = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
                    VarHandle.storeStoreFence();
                    return customAction;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return new PlaybackStateCompat[i];
                default:
                    return new CustomAction[i];
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Api22Impl {
        public static Bundle getExtras(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        public static void setExtras(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new AnonymousClass1(1);
        public String mAction;
        public Bundle mExtras;
        public int mIcon;
        public CharSequence mName;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public String getAction() {
            return this.mAction;
        }

        public Object getCustomAction() {
            PlaybackState.CustomAction.Builder builderCreateCustomActionBuilder = Api21Impl.createCustomActionBuilder(this.mAction, this.mName, this.mIcon);
            Api21Impl.setExtras(builderCreateCustomActionBuilder, this.mExtras);
            return Api21Impl.build(builderCreateCustomActionBuilder);
        }

        public Bundle getExtras() {
            return this.mExtras;
        }

        public int getIcon() {
            return this.mIcon;
        }

        public CharSequence getName() {
            return this.mName;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.mName) + ", mIcon=" + this.mIcon + ", mExtras=" + this.mExtras;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mAction);
            TextUtils.writeToParcel(this.mName, parcel, i);
            parcel.writeInt(this.mIcon);
            parcel.writeBundle(this.mExtras);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public long getActions() {
        return this.mActions;
    }

    public long getActiveQueueItemId() {
        return this.mActiveItemId;
    }

    public long getBufferedPosition() {
        return this.mBufferedPosition;
    }

    public List<CustomAction> getCustomActions() {
        return this.mCustomActions;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public CharSequence getErrorMessage() {
        return this.mErrorMessage;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public long getLastPositionUpdateTime() {
        return this.mUpdateTime;
    }

    public float getPlaybackSpeed() {
        return this.mSpeed;
    }

    public Object getPlaybackState() {
        if (this.mStateFwk == null) {
            PlaybackState.Builder builderCreateBuilder = Api21Impl.createBuilder();
            Api21Impl.setState(builderCreateBuilder, this.mState, this.mPosition, this.mSpeed, this.mUpdateTime);
            Api21Impl.setBufferedPosition(builderCreateBuilder, this.mBufferedPosition);
            Api21Impl.setActions(builderCreateBuilder, this.mActions);
            Api21Impl.setErrorMessage(builderCreateBuilder, this.mErrorMessage);
            Iterator it = this.mCustomActions.iterator();
            while (it.hasNext()) {
                Api21Impl.addCustomAction(builderCreateBuilder, (PlaybackState.CustomAction) ((CustomAction) it.next()).getCustomAction());
            }
            Api21Impl.setActiveQueueItemId(builderCreateBuilder, this.mActiveItemId);
            Api22Impl.setExtras(builderCreateBuilder, this.mExtras);
            this.mStateFwk = Api21Impl.build(builderCreateBuilder);
        }
        return this.mStateFwk;
    }

    public long getPosition() {
        return this.mPosition;
    }

    public int getState() {
        return this.mState;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.mState);
        sb.append(", position=");
        sb.append(this.mPosition);
        sb.append(", buffered position=");
        sb.append(this.mBufferedPosition);
        sb.append(", speed=");
        sb.append(this.mSpeed);
        sb.append(", updated=");
        sb.append(this.mUpdateTime);
        sb.append(", actions=");
        sb.append(this.mActions);
        sb.append(", error code=");
        sb.append(this.mErrorCode);
        sb.append(", error message=");
        sb.append(this.mErrorMessage);
        sb.append(", custom actions=");
        sb.append(this.mCustomActions);
        sb.append(", active item id=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.mActiveItemId, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mState);
        parcel.writeLong(this.mPosition);
        parcel.writeFloat(this.mSpeed);
        parcel.writeLong(this.mUpdateTime);
        parcel.writeLong(this.mBufferedPosition);
        parcel.writeLong(this.mActions);
        TextUtils.writeToParcel(this.mErrorMessage, parcel, i);
        parcel.writeTypedList(this.mCustomActions);
        parcel.writeLong(this.mActiveItemId);
        parcel.writeBundle(this.mExtras);
        parcel.writeInt(this.mErrorCode);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Api21Impl {
        public static void addCustomAction(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        public static PlaybackState build(PlaybackState.Builder builder) {
            return builder.build();
        }

        public static PlaybackState.Builder createBuilder() {
            return new PlaybackState.Builder();
        }

        public static PlaybackState.CustomAction.Builder createCustomActionBuilder(String str, CharSequence charSequence, int i) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i);
        }

        public static String getAction(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        public static long getActions(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        public static long getActiveQueueItemId(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        public static long getBufferedPosition(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        public static List<PlaybackState.CustomAction> getCustomActions(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        public static CharSequence getErrorMessage(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        public static Bundle getExtras(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        public static int getIcon(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        public static long getLastPositionUpdateTime(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        public static CharSequence getName(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        public static float getPlaybackSpeed(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        public static long getPosition(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        public static int getState(PlaybackState playbackState) {
            return playbackState.getState();
        }

        public static void setActions(PlaybackState.Builder builder, long j) {
            builder.setActions(j);
        }

        public static void setActiveQueueItemId(PlaybackState.Builder builder, long j) {
            builder.setActiveQueueItemId(j);
        }

        public static void setBufferedPosition(PlaybackState.Builder builder, long j) {
            builder.setBufferedPosition(j);
        }

        public static void setErrorMessage(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        public static void setExtras(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        public static void setState(PlaybackState.Builder builder, int i, long j, float f, long j2) {
            builder.setState(i, j, f, j2);
        }

        public static PlaybackState.CustomAction build(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }
    }
}
