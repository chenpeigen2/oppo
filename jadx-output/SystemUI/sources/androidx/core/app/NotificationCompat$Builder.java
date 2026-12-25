package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.content.LocusIdCompat;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.graphics.drawable.IconCompat;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NotificationCompat$Builder {
    public final ArrayList mActions;
    public boolean mAllowSystemGeneratedContextualActions;
    public int mBadgeIcon;
    public RemoteViews mBigContentView;
    public String mCategory;
    public String mChannelId;
    public int mColor;
    public boolean mColorized;
    public boolean mColorizedSet;
    public CharSequence mContentInfo;
    public PendingIntent mContentIntent;
    public CharSequence mContentText;
    public CharSequence mContentTitle;
    public RemoteViews mContentView;
    public final Context mContext;
    public Bundle mExtras;
    public int mFgsDeferBehavior;
    public int mGroupAlertBehavior;
    public String mGroupKey;
    public boolean mGroupSummary;
    public RemoteViews mHeadsUpContentView;
    public final ArrayList mInvisibleActions;
    public IconCompat mLargeIcon;
    public boolean mLocalOnly;
    public final Notification mNotification;
    public int mNumber;
    public final ArrayList mPeople;
    public final ArrayList mPersonList;
    public int mPriority;
    public Notification mPublicVersion;
    public CharSequence[] mRemoteInputHistory;
    public CharSequence mSettingsText;
    public String mShortCriticalText;
    public String mShortcutId;
    public boolean mShowWhen;
    public boolean mSilent;
    public Object mSmallIcon;
    public String mSortKey;
    public CharSequence mSubText;
    public long mTimeout;
    public boolean mUseChronometer;
    public int mVisibility;

    public NotificationCompat$Builder(Context context, String str) {
        this.mActions = new ArrayList();
        this.mPersonList = new ArrayList();
        this.mInvisibleActions = new ArrayList();
        this.mShowWhen = true;
        this.mLocalOnly = false;
        this.mColor = 0;
        this.mVisibility = 0;
        this.mBadgeIcon = 0;
        this.mGroupAlertBehavior = 0;
        this.mFgsDeferBehavior = 0;
        Notification notification = new Notification();
        this.mNotification = notification;
        this.mContext = context;
        this.mChannelId = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.mPriority = 0;
        this.mPeople = new ArrayList();
        this.mAllowSystemGeneratedContextualActions = true;
    }

    public static CharSequence limitCharSequenceLength(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification build() {
        Bundle bundle = new Bundle();
        Notification.Builder builder = new Notification.Builder(this.mContext, this.mChannelId);
        Notification notification = this.mNotification;
        int i = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.mContentTitle).setContentText(this.mContentText).setContentInfo(this.mContentInfo).setContentIntent(this.mContentIntent).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(this.mNumber).setProgress(0, 0, false);
        IconCompat iconCompat = this.mLargeIcon;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.toIcon$1());
        builder.setSubText(this.mSubText).setUsesChronometer(this.mUseChronometer).setPriority(this.mPriority);
        Iterator it = this.mActions.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        Bundle bundle2 = this.mExtras;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        builder.setShowWhen(this.mShowWhen);
        builder.setLocalOnly(this.mLocalOnly);
        builder.setGroup(this.mGroupKey);
        builder.setSortKey(this.mSortKey);
        builder.setGroupSummary(this.mGroupSummary);
        builder.setCategory(this.mCategory);
        builder.setColor(this.mColor);
        builder.setVisibility(this.mVisibility);
        builder.setPublicVersion(this.mPublicVersion);
        builder.setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList = this.mPeople;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                builder.addPerson((String) obj);
            }
        }
        if (this.mInvisibleActions.size() > 0) {
            Bundle bundle3 = getExtras().getBundle("android.car.EXTENSIONS");
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            if (this.mInvisibleActions.size() > 0) {
                Integer.toString(0);
                if (this.mInvisibleActions.get(0) != null) {
                    Status$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                new Bundle();
                throw null;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            getExtras().putBundle("android.car.EXTENSIONS", bundle3);
            bundle.putBundle("android.car.EXTENSIONS", bundle4);
        }
        Object obj2 = this.mSmallIcon;
        if (obj2 != null) {
            builder.setSmallIcon((Icon) obj2);
        }
        builder.setExtras(this.mExtras);
        builder.setRemoteInputHistory(this.mRemoteInputHistory);
        RemoteViews remoteViews = this.mContentView;
        if (remoteViews != null) {
            builder.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = this.mBigContentView;
        if (remoteViews2 != null) {
            builder.setCustomBigContentView(remoteViews2);
        }
        RemoteViews remoteViews3 = this.mHeadsUpContentView;
        if (remoteViews3 != null) {
            builder.setCustomHeadsUpContentView(remoteViews3);
        }
        builder.setBadgeIconType(this.mBadgeIcon);
        builder.setSettingsText(this.mSettingsText);
        builder.setShortcutId(this.mShortcutId);
        builder.setTimeoutAfter(this.mTimeout);
        builder.setGroupAlertBehavior(this.mGroupAlertBehavior);
        if (this.mColorizedSet) {
            builder.setColorized(this.mColorized);
        }
        if (!TextUtils.isEmpty(this.mChannelId)) {
            builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        ArrayList arrayList2 = this.mPersonList;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            Person person = (Person) obj3;
            person.getClass();
            builder.addPerson(new Person.Builder().setName(person.getName()).setIcon(person.getIcon() != null ? person.getIcon().toIcon$1() : null).setUri(person.getUri()).setKey(person.getKey()).setBot(person.mIsBot).setImportant(person.mIsImportant).build());
        }
        builder.setAllowSystemGeneratedContextualActions(this.mAllowSystemGeneratedContextualActions);
        builder.setBubbleMetadata(null);
        int i3 = this.mFgsDeferBehavior;
        if (i3 != 0) {
            builder.setForegroundServiceBehavior(i3);
        }
        builder.setShortCriticalText(this.mShortCriticalText);
        if (this.mSilent) {
            int i4 = this.mGroupSummary ? 2 : 1;
            builder.setVibrate(null);
            builder.setSound(null);
            int i5 = notification.defaults & (-4);
            notification.defaults = i5;
            builder.setDefaults(i5);
            if (TextUtils.isEmpty(this.mGroupKey)) {
                builder.setGroup("silent");
            }
            builder.setGroupAlertBehavior(i4);
        }
        Notification notificationBuild = builder.build();
        RemoteViews remoteViews4 = this.mContentView;
        if (remoteViews4 != null) {
            notificationBuild.contentView = remoteViews4;
        }
        return notificationBuild;
    }

    public RemoteViews getBigContentView() {
        return this.mBigContentView;
    }

    public NotificationCompat$BubbleMetadata getBubbleMetadata() {
        return null;
    }

    public int getColor() {
        return this.mColor;
    }

    public RemoteViews getContentView() {
        return this.mContentView;
    }

    public Bundle getExtras() {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        return this.mExtras;
    }

    public int getForegroundServiceBehavior() {
        return this.mFgsDeferBehavior;
    }

    public RemoteViews getHeadsUpContentView() {
        return this.mHeadsUpContentView;
    }

    @Deprecated
    public Notification getNotification() {
        return build();
    }

    public int getPriority() {
        return this.mPriority;
    }

    public long getWhenIfShowing() {
        if (this.mShowWhen) {
            return this.mNotification.when;
        }
        return 0L;
    }

    public NotificationCompat$Builder setAllowSystemGeneratedContextualActions(boolean z) {
        this.mAllowSystemGeneratedContextualActions = z;
        return this;
    }

    public NotificationCompat$Builder setAutoCancel(boolean z) {
        setFlag(16, z);
        return this;
    }

    public NotificationCompat$Builder setBadgeIconType(int i) {
        this.mBadgeIcon = i;
        return this;
    }

    public NotificationCompat$Builder setBubbleMetadata(NotificationCompat$BubbleMetadata notificationCompat$BubbleMetadata) {
        return this;
    }

    public NotificationCompat$Builder setCategory(String str) {
        this.mCategory = str;
        return this;
    }

    public NotificationCompat$Builder setChannelId(String str) {
        this.mChannelId = str;
        return this;
    }

    public NotificationCompat$Builder setChronometerCountDown(boolean z) {
        getExtras().putBoolean("android.chronometerCountDown", z);
        return this;
    }

    public NotificationCompat$Builder setColor(int i) {
        this.mColor = i;
        return this;
    }

    public NotificationCompat$Builder setColorized(boolean z) {
        this.mColorized = z;
        this.mColorizedSet = true;
        return this;
    }

    public NotificationCompat$Builder setContent(RemoteViews remoteViews) {
        this.mNotification.contentView = remoteViews;
        return this;
    }

    public NotificationCompat$Builder setContentInfo(CharSequence charSequence) {
        this.mContentInfo = limitCharSequenceLength(charSequence);
        return this;
    }

    public NotificationCompat$Builder setContentIntent(PendingIntent pendingIntent) {
        this.mContentIntent = pendingIntent;
        return this;
    }

    public NotificationCompat$Builder setContentText(CharSequence charSequence) {
        this.mContentText = limitCharSequenceLength(charSequence);
        return this;
    }

    public NotificationCompat$Builder setContentTitle(CharSequence charSequence) {
        this.mContentTitle = limitCharSequenceLength(charSequence);
        return this;
    }

    public NotificationCompat$Builder setCustomBigContentView(RemoteViews remoteViews) {
        this.mBigContentView = remoteViews;
        return this;
    }

    public NotificationCompat$Builder setCustomContentView(RemoteViews remoteViews) {
        this.mContentView = remoteViews;
        return this;
    }

    public NotificationCompat$Builder setCustomHeadsUpContentView(RemoteViews remoteViews) {
        this.mHeadsUpContentView = remoteViews;
        return this;
    }

    public NotificationCompat$Builder setDefaults(int i) {
        Notification notification = this.mNotification;
        notification.defaults = i;
        if ((i & 4) != 0) {
            notification.flags |= 1;
        }
        return this;
    }

    public NotificationCompat$Builder setDeleteIntent(PendingIntent pendingIntent) {
        this.mNotification.deleteIntent = pendingIntent;
        return this;
    }

    public NotificationCompat$Builder setExtras(Bundle bundle) {
        this.mExtras = bundle;
        return this;
    }

    public final void setFlag(int i, boolean z) {
        Notification notification = this.mNotification;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public NotificationCompat$Builder setForegroundServiceBehavior(int i) {
        this.mFgsDeferBehavior = i;
        return this;
    }

    public NotificationCompat$Builder setGroup(String str) {
        this.mGroupKey = str;
        return this;
    }

    public NotificationCompat$Builder setGroupAlertBehavior(int i) {
        this.mGroupAlertBehavior = i;
        return this;
    }

    public NotificationCompat$Builder setGroupSummary(boolean z) {
        this.mGroupSummary = z;
        return this;
    }

    public NotificationCompat$Builder setLargeIcon(Bitmap bitmap) {
        this.mLargeIcon = bitmap == null ? null : IconCompat.createWithBitmap(bitmap);
        return this;
    }

    public NotificationCompat$Builder setLocalOnly(boolean z) {
        this.mLocalOnly = z;
        return this;
    }

    public NotificationCompat$Builder setLocusId(LocusIdCompat locusIdCompat) {
        return this;
    }

    public NotificationCompat$Builder setNumber(int i) {
        this.mNumber = i;
        return this;
    }

    public NotificationCompat$Builder setOngoing(boolean z) {
        setFlag(2, z);
        return this;
    }

    public NotificationCompat$Builder setOnlyAlertOnce(boolean z) {
        setFlag(8, z);
        return this;
    }

    public NotificationCompat$Builder setPriority(int i) {
        this.mPriority = i;
        return this;
    }

    public NotificationCompat$Builder setPublicVersion(Notification notification) {
        this.mPublicVersion = notification;
        return this;
    }

    public NotificationCompat$Builder setRemoteInputHistory(CharSequence[] charSequenceArr) {
        this.mRemoteInputHistory = charSequenceArr;
        return this;
    }

    public NotificationCompat$Builder setRequestPromotedOngoing(boolean z) {
        getExtras().putBoolean("android.requestPromotedOngoing", z);
        return this;
    }

    public NotificationCompat$Builder setSettingsText(CharSequence charSequence) {
        this.mSettingsText = limitCharSequenceLength(charSequence);
        return this;
    }

    public NotificationCompat$Builder setShortCriticalText(String str) {
        this.mShortCriticalText = str;
        return this;
    }

    public NotificationCompat$Builder setShortcutId(String str) {
        this.mShortcutId = str;
        return this;
    }

    public NotificationCompat$Builder setShortcutInfo(ShortcutInfoCompat shortcutInfoCompat) {
        return this;
    }

    public NotificationCompat$Builder setShowWhen(boolean z) {
        this.mShowWhen = z;
        return this;
    }

    public NotificationCompat$Builder setSilent(boolean z) {
        this.mSilent = z;
        return this;
    }

    public NotificationCompat$Builder setSmallIcon(IconCompat iconCompat) {
        this.mSmallIcon = iconCompat.toIcon$1();
        return this;
    }

    public NotificationCompat$Builder setSortKey(String str) {
        this.mSortKey = str;
        return this;
    }

    public NotificationCompat$Builder setSound(Uri uri) {
        Notification notification = this.mNotification;
        notification.sound = uri;
        notification.audioStreamType = -1;
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(4).setUsage(5);
        this.mNotification.audioAttributes = usage.build();
        return this;
    }

    public NotificationCompat$Builder setStyle(NotificationCompat$Style notificationCompat$Style) {
        return this;
    }

    public NotificationCompat$Builder setSubText(CharSequence charSequence) {
        this.mSubText = limitCharSequenceLength(charSequence);
        return this;
    }

    public NotificationCompat$Builder setTicker(CharSequence charSequence) {
        this.mNotification.tickerText = limitCharSequenceLength(charSequence);
        return this;
    }

    public NotificationCompat$Builder setTimeoutAfter(long j) {
        this.mTimeout = j;
        return this;
    }

    public NotificationCompat$Builder setUsesChronometer(boolean z) {
        this.mUseChronometer = z;
        return this;
    }

    public NotificationCompat$Builder setVibrate(long[] jArr) {
        this.mNotification.vibrate = jArr;
        return this;
    }

    public NotificationCompat$Builder setVisibility(int i) {
        this.mVisibility = i;
        return this;
    }

    public NotificationCompat$Builder setWhen(long j) {
        this.mNotification.when = j;
        return this;
    }

    public NotificationCompat$Builder setSmallIcon(int i) {
        this.mNotification.icon = i;
        return this;
    }

    public NotificationCompat$Builder setLargeIcon(Icon icon) {
        this.mLargeIcon = icon == null ? null : IconCompat.createFromIcon(icon);
        return this;
    }

    @Deprecated
    public NotificationCompat$Builder(Context context) {
        this(context, null);
    }
}
