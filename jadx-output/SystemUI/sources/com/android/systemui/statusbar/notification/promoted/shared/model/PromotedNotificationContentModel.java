package com.android.systemui.statusbar.notification.promoted.shared.model;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.internal.widget.NotificationProgressModel;
import com.android.systemui.statusbar.notification.row.ImageResult;
import com.android.systemui.statusbar.notification.row.LazyImage;
import com.android.systemui.statusbar.notification.row.shared.ImageModel;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider;
import com.android.systemui.statusbar.notification.shared.Metric;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PromotedNotificationContentModel {
    private final CharSequence appName;
    private final Colors colors;
    private final Notification.ResolvedCompactContent compactContent;
    public final int iconLevel;
    private final Identity identity;
    public final long lastAudiblyAlertedMs;
    private final List<Metric> metrics;
    private final NotificationProgressModel newProgress;
    private final View notificationView;
    private final OldProgress oldProgress;
    public final boolean preferSmallIcon;
    private final Bitmap profileBadgeBitmap;
    private final String shortCriticalText;
    private final ImageModel skeletonLargeIcon;
    private final NotifIcon skeletonNotifIcon;
    private final Style style;
    private final CharSequence subText;
    private final CharSequence text;
    private final When time;
    private final CharSequence title;
    private final ImageModel verificationIcon;
    private final CharSequence verificationText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Builder {
        private CharSequence appName;
        private Notification.ResolvedCompactContent compactContent;
        public int iconLevel;
        private final String key;
        public long lastAudiblyAlertedMs;
        private List<? extends Metric> metrics;
        private NotificationProgressModel newProgress;
        private View notificationView;
        private OldProgress oldProgress;
        public boolean preferSmallIcon;
        private Bitmap profileBadgeBitmap;
        private String shortCriticalText;
        private ImageModel skeletonLargeIcon;
        private NotifIcon skeletonNotifIcon;
        private CharSequence subText;
        private CharSequence text;
        private When time;
        private CharSequence title;
        private ImageModel verificationIcon;
        private CharSequence verificationText;
        private Style style = Style.Ineligible;
        private Colors colors = new Colors(0, 0);

        public Builder(String str) {
            this.key = str;
        }

        public final PromotedNotificationContentModel build() {
            return new PromotedNotificationContentModel(new Identity(this.key, this.style), this.preferSmallIcon, this.skeletonNotifIcon, this.iconLevel, this.appName, this.subText, this.shortCriticalText, this.compactContent, this.time, this.lastAudiblyAlertedMs, this.profileBadgeBitmap, this.title, this.text, this.skeletonLargeIcon, this.oldProgress, this.colors, this.style, this.verificationIcon, this.verificationText, this.newProgress, this.metrics, this.notificationView);
        }

        public final CharSequence getAppName() {
            return this.appName;
        }

        public final Colors getColors() {
            return this.colors;
        }

        public final Notification.ResolvedCompactContent getCompactContent() {
            return this.compactContent;
        }

        public final int getIconLevel() {
            return this.iconLevel;
        }

        public final String getKey() {
            return this.key;
        }

        public final long getLastAudiblyAlertedMs() {
            return this.lastAudiblyAlertedMs;
        }

        public final List<Metric> getMetrics() {
            return this.metrics;
        }

        public final NotificationProgressModel getNewProgress() {
            return this.newProgress;
        }

        public final View getNotificationView() {
            return this.notificationView;
        }

        public final OldProgress getOldProgress() {
            return this.oldProgress;
        }

        public final boolean getPreferSmallIcon() {
            return this.preferSmallIcon;
        }

        public final Bitmap getProfileBadgeBitmap() {
            return this.profileBadgeBitmap;
        }

        public final String getShortCriticalText() {
            return this.shortCriticalText;
        }

        public final ImageModel getSkeletonLargeIcon() {
            return this.skeletonLargeIcon;
        }

        public final NotifIcon getSkeletonNotifIcon() {
            return this.skeletonNotifIcon;
        }

        public final Style getStyle() {
            return this.style;
        }

        public final CharSequence getSubText() {
            return this.subText;
        }

        public final CharSequence getText() {
            return this.text;
        }

        public final When getTime() {
            return this.time;
        }

        public final CharSequence getTitle() {
            return this.title;
        }

        public final ImageModel getVerificationIcon() {
            return this.verificationIcon;
        }

        public final CharSequence getVerificationText() {
            return this.verificationText;
        }

        public final void setAppName(CharSequence charSequence) {
            this.appName = charSequence;
        }

        public final void setColors(Colors colors) {
            this.colors = colors;
        }

        public final void setCompactContent(Notification.ResolvedCompactContent resolvedCompactContent) {
            this.compactContent = resolvedCompactContent;
        }

        public final void setIconLevel(int i) {
            this.iconLevel = i;
        }

        public final void setLastAudiblyAlertedMs(long j) {
            this.lastAudiblyAlertedMs = j;
        }

        public final void setMetrics(List<? extends Metric> list) {
            this.metrics = list;
        }

        public final void setNewProgress(NotificationProgressModel notificationProgressModel) {
            this.newProgress = notificationProgressModel;
        }

        public final void setNotificationView(View view) {
            this.notificationView = view;
        }

        public final void setOldProgress(OldProgress oldProgress) {
            this.oldProgress = oldProgress;
        }

        public final void setPreferSmallIcon(boolean z) {
            this.preferSmallIcon = z;
        }

        public final void setProfileBadgeBitmap(Bitmap bitmap) {
            this.profileBadgeBitmap = bitmap;
        }

        public final void setShortCriticalText(String str) {
            this.shortCriticalText = str;
        }

        public final void setSkeletonLargeIcon(ImageModel imageModel) {
            this.skeletonLargeIcon = imageModel;
        }

        public final void setSkeletonNotifIcon(NotifIcon notifIcon) {
            this.skeletonNotifIcon = notifIcon;
        }

        public final void setStyle(Style style) {
            this.style = style;
        }

        public final void setSubText(CharSequence charSequence) {
            this.subText = charSequence;
        }

        public final void setText(CharSequence charSequence) {
            this.text = charSequence;
        }

        public final void setTime(When when) {
            this.time = when;
        }

        public final void setTitle(CharSequence charSequence) {
            this.title = charSequence;
        }

        public final void setVerificationIcon(ImageModel imageModel) {
            this.verificationIcon = imageModel;
        }

        public final void setVerificationText(CharSequence charSequence) {
            this.verificationText = charSequence;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Colors {
        public final int backgroundColor;
        public final int textColor;

        public Colors(int i, int i2) {
            this.backgroundColor = i;
            this.textColor = i2;
        }

        public final Colors copy(int i, int i2) {
            return new Colors(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Colors)) {
                return false;
            }
            Colors colors = (Colors) obj;
            return this.backgroundColor == colors.backgroundColor && this.textColor == colors.textColor;
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        public final int hashCode() {
            return Integer.hashCode(this.textColor) + (Integer.hashCode(this.backgroundColor) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("Colors(backgroundColor=", this.backgroundColor, this.textColor, ", textColor=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Identity {
        private final String key;
        private final Style style;

        public Identity(String str, Style style) {
            this.key = str;
            this.style = style;
        }

        public final String component1() {
            return this.key;
        }

        public final Style component2() {
            return this.style;
        }

        public final Identity copy(String str, Style style) {
            return new Identity(str, style);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Identity)) {
                return false;
            }
            Identity identity = (Identity) obj;
            return Intrinsics.areEqual(this.key, identity.key) && this.style == identity.style;
        }

        public final String getKey() {
            return this.key;
        }

        public final Style getStyle() {
            return this.style;
        }

        public final int hashCode() {
            return this.style.hashCode() + (this.key.hashCode() * 31);
        }

        public String toString() {
            return "Identity(key=" + this.key + ", style=" + this.style + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class NotifIcon {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AppIcon extends NotifIcon {
            private final Drawable drawable;

            public AppIcon(Drawable drawable) {
                this.drawable = drawable;
            }

            public final Drawable component1() {
                return this.drawable;
            }

            public final AppIcon copy(Drawable drawable) {
                return new AppIcon(drawable);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AppIcon) && Intrinsics.areEqual(this.drawable, ((AppIcon) obj).drawable);
            }

            public final Drawable getDrawable() {
                return this.drawable;
            }

            public final int hashCode() {
                return this.drawable.hashCode();
            }

            public String toString() {
                return "AppIcon(drawable=" + this.drawable + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SmallIcon extends NotifIcon {
            private final ImageModel imageModel;

            public SmallIcon(ImageModel imageModel) {
                this.imageModel = imageModel;
            }

            public final ImageModel component1() {
                return this.imageModel;
            }

            public final SmallIcon copy(ImageModel imageModel) {
                return new SmallIcon(imageModel);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SmallIcon) && Intrinsics.areEqual(this.imageModel, ((SmallIcon) obj).imageModel);
            }

            public final ImageModel getImageModel() {
                return this.imageModel;
            }

            public final int hashCode() {
                return this.imageModel.hashCode();
            }

            public String toString() {
                return "SmallIcon(imageModel=" + this.imageModel + ")";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OldProgress {
        public final boolean isIndeterminate;
        public final int max;
        public final int progress;

        public OldProgress(int i, int i2, boolean z) {
            this.progress = i;
            this.max = i2;
            this.isIndeterminate = z;
        }

        public final OldProgress copy(int i, int i2, boolean z) {
            return new OldProgress(i, i2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OldProgress)) {
                return false;
            }
            OldProgress oldProgress = (OldProgress) obj;
            return this.progress == oldProgress.progress && this.max == oldProgress.max && this.isIndeterminate == oldProgress.isIndeterminate;
        }

        public final int getMax() {
            return this.max;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isIndeterminate) + MonoSpline$$ExternalSyntheticOutline0.m(this.max, Integer.hashCode(this.progress) * 31, 31);
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", FloatList$$ExternalSyntheticOutline0.m("OldProgress(progress=", this.progress, this.max, ", max=", ", isIndeterminate="), this.isIndeterminate);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Style {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style Base;
        public static final Style BigText;
        public static final Style Call;
        public static final Style CollapsedBase;
        public static final Style CollapsedCall;
        public static final Style Ineligible;
        public static final Style Metric;
        public static final Style MetricSingle;
        public static final Style Progress;

        static {
            Style style = new Style("Base", 0);
            Base = style;
            Style style2 = new Style("CollapsedBase", 1);
            CollapsedBase = style2;
            Style style3 = new Style("BigText", 2);
            BigText = style3;
            Style style4 = new Style("Call", 3);
            Call = style4;
            Style style5 = new Style("CollapsedCall", 4);
            CollapsedCall = style5;
            Style style6 = new Style("Progress", 5);
            Progress = style6;
            Style style7 = new Style("Metric", 6);
            Metric = style7;
            Style style8 = new Style("MetricSingle", 7);
            MetricSingle = style8;
            Style style9 = new Style("Ineligible", 8);
            Ineligible = style9;
            Style[] styleArr = {style, style2, style3, style4, style5, style6, style7, style8, style9};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class When {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Chronometer extends When {
            public final long elapsedRealtimeMillis;
            public final boolean isCountDown;

            public Chronometer(long j, boolean z) {
                this.elapsedRealtimeMillis = j;
                this.isCountDown = z;
            }

            public final Chronometer copy(long j, boolean z) {
                return new Chronometer(j, z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Chronometer)) {
                    return false;
                }
                Chronometer chronometer = (Chronometer) obj;
                return this.elapsedRealtimeMillis == chronometer.elapsedRealtimeMillis && this.isCountDown == chronometer.isCountDown;
            }

            public final long getElapsedRealtimeMillis() {
                return this.elapsedRealtimeMillis;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.isCountDown) + (Long.hashCode(this.elapsedRealtimeMillis) * 31);
            }

            public String toString() {
                return "Chronometer(elapsedRealtimeMillis=" + this.elapsedRealtimeMillis + ", isCountDown=" + this.isCountDown + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Time extends When {
            public final long currentTimeMillis;

            public Time(long j) {
                this.currentTimeMillis = j;
            }

            public final Time copy(long j) {
                return new Time(j);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Time) && this.currentTimeMillis == ((Time) obj).currentTimeMillis;
            }

            public final long getCurrentTimeMillis() {
                return this.currentTimeMillis;
            }

            public final int hashCode() {
                return Long.hashCode(this.currentTimeMillis);
            }

            public String toString() {
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(this.currentTimeMillis, "Time(currentTimeMillis=", ")");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PromotedNotificationContentModel(Identity identity, boolean z, NotifIcon notifIcon, int i, CharSequence charSequence, CharSequence charSequence2, String str, Notification.ResolvedCompactContent resolvedCompactContent, When when, long j, Bitmap bitmap, CharSequence charSequence3, CharSequence charSequence4, ImageModel imageModel, OldProgress oldProgress, Colors colors, Style style, ImageModel imageModel2, CharSequence charSequence5, NotificationProgressModel notificationProgressModel, List<? extends Metric> list, View view) {
        this.identity = identity;
        this.preferSmallIcon = z;
        this.skeletonNotifIcon = notifIcon;
        this.iconLevel = i;
        this.appName = charSequence;
        this.subText = charSequence2;
        this.shortCriticalText = str;
        this.compactContent = resolvedCompactContent;
        this.time = when;
        this.lastAudiblyAlertedMs = j;
        this.profileBadgeBitmap = bitmap;
        this.title = charSequence3;
        this.text = charSequence4;
        this.skeletonLargeIcon = imageModel;
        this.oldProgress = oldProgress;
        this.colors = colors;
        this.style = style;
        this.verificationIcon = imageModel2;
        this.verificationText = charSequence5;
        this.newProgress = notificationProgressModel;
        this.metrics = list;
        this.notificationView = view;
    }

    public final Identity component1() {
        return this.identity;
    }

    public final Bitmap component11() {
        return this.profileBadgeBitmap;
    }

    public final CharSequence component12() {
        return this.title;
    }

    public final CharSequence component13() {
        return this.text;
    }

    public final ImageModel component14() {
        return this.skeletonLargeIcon;
    }

    public final OldProgress component15() {
        return this.oldProgress;
    }

    public final Colors component16() {
        return this.colors;
    }

    public final Style component17() {
        return this.style;
    }

    public final ImageModel component18() {
        return this.verificationIcon;
    }

    public final CharSequence component19() {
        return this.verificationText;
    }

    public final NotificationProgressModel component20() {
        return this.newProgress;
    }

    public final List<Metric> component21() {
        return this.metrics;
    }

    public final View component22() {
        return this.notificationView;
    }

    public final NotifIcon component3() {
        return this.skeletonNotifIcon;
    }

    public final CharSequence component5() {
        return this.appName;
    }

    public final CharSequence component6() {
        return this.subText;
    }

    public final String component7() {
        return this.shortCriticalText;
    }

    public final Notification.ResolvedCompactContent component8() {
        return this.compactContent;
    }

    public final When component9() {
        return this.time;
    }

    public final PromotedNotificationContentModel copy(Identity identity, boolean z, NotifIcon notifIcon, int i, CharSequence charSequence, CharSequence charSequence2, String str, Notification.ResolvedCompactContent resolvedCompactContent, When when, long j, Bitmap bitmap, CharSequence charSequence3, CharSequence charSequence4, ImageModel imageModel, OldProgress oldProgress, Colors colors, Style style, ImageModel imageModel2, CharSequence charSequence5, NotificationProgressModel notificationProgressModel, List<? extends Metric> list, View view) {
        return new PromotedNotificationContentModel(identity, z, notifIcon, i, charSequence, charSequence2, str, resolvedCompactContent, when, j, bitmap, charSequence3, charSequence4, imageModel, oldProgress, colors, style, imageModel2, charSequence5, notificationProgressModel, list, view);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotedNotificationContentModel)) {
            return false;
        }
        PromotedNotificationContentModel promotedNotificationContentModel = (PromotedNotificationContentModel) obj;
        return Intrinsics.areEqual(this.identity, promotedNotificationContentModel.identity) && this.preferSmallIcon == promotedNotificationContentModel.preferSmallIcon && Intrinsics.areEqual(this.skeletonNotifIcon, promotedNotificationContentModel.skeletonNotifIcon) && this.iconLevel == promotedNotificationContentModel.iconLevel && Intrinsics.areEqual(this.appName, promotedNotificationContentModel.appName) && Intrinsics.areEqual(this.subText, promotedNotificationContentModel.subText) && Intrinsics.areEqual(this.shortCriticalText, promotedNotificationContentModel.shortCriticalText) && Intrinsics.areEqual(this.compactContent, promotedNotificationContentModel.compactContent) && Intrinsics.areEqual(this.time, promotedNotificationContentModel.time) && this.lastAudiblyAlertedMs == promotedNotificationContentModel.lastAudiblyAlertedMs && Intrinsics.areEqual(this.profileBadgeBitmap, promotedNotificationContentModel.profileBadgeBitmap) && Intrinsics.areEqual(this.title, promotedNotificationContentModel.title) && Intrinsics.areEqual(this.text, promotedNotificationContentModel.text) && Intrinsics.areEqual(this.skeletonLargeIcon, promotedNotificationContentModel.skeletonLargeIcon) && Intrinsics.areEqual(this.oldProgress, promotedNotificationContentModel.oldProgress) && Intrinsics.areEqual(this.colors, promotedNotificationContentModel.colors) && this.style == promotedNotificationContentModel.style && Intrinsics.areEqual(this.verificationIcon, promotedNotificationContentModel.verificationIcon) && Intrinsics.areEqual(this.verificationText, promotedNotificationContentModel.verificationText) && Intrinsics.areEqual(this.newProgress, promotedNotificationContentModel.newProgress) && Intrinsics.areEqual(this.metrics, promotedNotificationContentModel.metrics) && Intrinsics.areEqual(this.notificationView, promotedNotificationContentModel.notificationView);
    }

    public final CharSequence getAppName() {
        return this.appName;
    }

    public final Colors getColors() {
        return this.colors;
    }

    public final Notification.ResolvedCompactContent getCompactContent() {
        return this.compactContent;
    }

    public final int getIconLevel() {
        return this.iconLevel;
    }

    public final Identity getIdentity() {
        return this.identity;
    }

    public final long getLastAudiblyAlertedMs() {
        return this.lastAudiblyAlertedMs;
    }

    public final List<Metric> getMetrics() {
        return this.metrics;
    }

    public final NotificationProgressModel getNewProgress() {
        return this.newProgress;
    }

    public final View getNotificationView() {
        return this.notificationView;
    }

    public final OldProgress getOldProgress() {
        return this.oldProgress;
    }

    public final boolean getPreferSmallIcon() {
        return this.preferSmallIcon;
    }

    public final Bitmap getProfileBadgeBitmap() {
        return this.profileBadgeBitmap;
    }

    public final String getShortCriticalText() {
        return this.shortCriticalText;
    }

    public final ImageModel getSkeletonLargeIcon() {
        return this.skeletonLargeIcon;
    }

    public final NotifIcon getSkeletonNotifIcon() {
        return this.skeletonNotifIcon;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final CharSequence getSubText() {
        return this.subText;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final When getTime() {
        return this.time;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final ImageModel getVerificationIcon() {
        return this.verificationIcon;
    }

    public final CharSequence getVerificationText() {
        return this.verificationText;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.identity.hashCode() * 31, 31, this.preferSmallIcon);
        NotifIcon notifIcon = this.skeletonNotifIcon;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.iconLevel, (iM + (notifIcon == null ? 0 : notifIcon.hashCode())) * 31, 31);
        CharSequence charSequence = this.appName;
        int iHashCode = (iM2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.subText;
        int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str = this.shortCriticalText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Notification.ResolvedCompactContent resolvedCompactContent = this.compactContent;
        int iHashCode4 = (iHashCode3 + (resolvedCompactContent == null ? 0 : resolvedCompactContent.hashCode())) * 31;
        When when = this.time;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode4 + (when == null ? 0 : when.hashCode())) * 31, 31, this.lastAudiblyAlertedMs);
        Bitmap bitmap = this.profileBadgeBitmap;
        int iHashCode5 = (iM3 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        CharSequence charSequence3 = this.title;
        int iHashCode6 = (iHashCode5 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        CharSequence charSequence4 = this.text;
        int iHashCode7 = (iHashCode6 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
        ImageModel imageModel = this.skeletonLargeIcon;
        int iHashCode8 = (iHashCode7 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        OldProgress oldProgress = this.oldProgress;
        int iHashCode9 = (this.style.hashCode() + ((this.colors.hashCode() + ((iHashCode8 + (oldProgress == null ? 0 : oldProgress.hashCode())) * 31)) * 31)) * 31;
        ImageModel imageModel2 = this.verificationIcon;
        int iHashCode10 = (iHashCode9 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        CharSequence charSequence5 = this.verificationText;
        int iHashCode11 = (iHashCode10 + (charSequence5 == null ? 0 : charSequence5.hashCode())) * 31;
        NotificationProgressModel notificationProgressModel = this.newProgress;
        int iHashCode12 = (iHashCode11 + (notificationProgressModel == null ? 0 : notificationProgressModel.hashCode())) * 31;
        List<Metric> list = this.metrics;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        View view = this.notificationView;
        return iHashCode13 + (view != null ? view.hashCode() : 0);
    }

    public final String toRedactedString() {
        String strM;
        String strM2;
        String simpleName;
        Identity identity = this.identity;
        NotifIcon notifIcon = this.skeletonNotifIcon;
        if (notifIcon == null) {
            strM = null;
        } else if (notifIcon instanceof NotifIcon.SmallIcon) {
            strM = Bundler$$ExternalSyntheticOutline0.m("SmallIcon(", toRedactedString(((NotifIcon.SmallIcon) notifIcon).getImageModel()), ")");
        } else {
            if (!(notifIcon instanceof NotifIcon.AppIcon)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            strM = Bundler$$ExternalSyntheticOutline0.m("AppIcon([", ((NotifIcon.AppIcon) notifIcon).getDrawable().getClass().getSimpleName(), "])");
        }
        CharSequence charSequence = this.appName;
        CharSequence charSequence2 = this.subText;
        String redactedString = charSequence2 != null ? toRedactedString(charSequence2) : null;
        String str = this.shortCriticalText;
        Notification.ResolvedBasicCompactContent resolvedBasicCompactContent = this.compactContent;
        if (resolvedBasicCompactContent == null) {
            strM2 = null;
        } else if (resolvedBasicCompactContent instanceof Notification.ResolvedBasicCompactContent) {
            Notification.ResolvedBasicCompactContent resolvedBasicCompactContent2 = resolvedBasicCompactContent;
            Notification.ResolvedCompactIcon icon = resolvedBasicCompactContent2.getIcon();
            Notification.Metric.MetricValue text = resolvedBasicCompactContent2.getText();
            if (text != null) {
                simpleName = Reflection.getOrCreateKotlinClass(text.getClass()).getSimpleName();
                simpleName.getClass();
            } else {
                simpleName = null;
            }
            strM2 = "ResolvedBasicCompactContent(icon=" + icon + ", text=" + simpleName + ")";
        } else {
            strM2 = Bundler$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(resolvedBasicCompactContent.getClass()).getQualifiedName(), " (missing toRedactedString)");
        }
        When when = this.time;
        Bitmap bitmap = this.profileBadgeBitmap;
        CharSequence charSequence3 = this.title;
        String redactedString2 = charSequence3 != null ? toRedactedString(charSequence3) : null;
        CharSequence charSequence4 = this.text;
        String redactedString3 = charSequence4 != null ? toRedactedString(charSequence4) : null;
        ImageModel imageModel = this.skeletonLargeIcon;
        String redactedString4 = imageModel != null ? toRedactedString(imageModel) : null;
        OldProgress oldProgress = this.oldProgress;
        Colors colors = this.colors;
        Style style = this.style;
        ImageModel imageModel2 = this.verificationIcon;
        CharSequence charSequence5 = this.verificationText;
        NotificationProgressModel notificationProgressModel = this.newProgress;
        StringBuilder sb = new StringBuilder("PromotedNotificationContentModel(identity=");
        sb.append(identity);
        sb.append(", skeletonNotifIcon=");
        sb.append(strM);
        sb.append(", appName=");
        sb.append((Object) charSequence);
        sb.append(", subText=");
        sb.append(redactedString);
        sb.append(", shortCriticalText=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, ", compactContent=", strM2, ", time=");
        sb.append(when);
        sb.append(", lastAudiblyAlertedMs=");
        sb.append(this.lastAudiblyAlertedMs);
        sb.append(", profileBadgeBitmap=");
        sb.append(bitmap);
        sb.append(", title=");
        sb.append(redactedString2);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, ", text=", redactedString3, ", skeletonLargeIcon=", redactedString4);
        sb.append(", oldProgress=");
        sb.append(oldProgress);
        sb.append(", colors=");
        sb.append(colors);
        sb.append(", style=");
        sb.append(style);
        sb.append(", verificationIcon=");
        sb.append(imageModel2);
        sb.append(", verificationText=");
        sb.append((Object) charSequence5);
        sb.append(", newProgress=");
        sb.append(notificationProgressModel);
        sb.append(")");
        return sb.toString();
    }

    public String toString() {
        Identity identity = this.identity;
        NotifIcon notifIcon = this.skeletonNotifIcon;
        CharSequence charSequence = this.appName;
        CharSequence charSequence2 = this.subText;
        String str = this.shortCriticalText;
        Notification.ResolvedCompactContent resolvedCompactContent = this.compactContent;
        When when = this.time;
        Bitmap bitmap = this.profileBadgeBitmap;
        CharSequence charSequence3 = this.title;
        CharSequence charSequence4 = this.text;
        ImageModel imageModel = this.skeletonLargeIcon;
        OldProgress oldProgress = this.oldProgress;
        Colors colors = this.colors;
        Style style = this.style;
        ImageModel imageModel2 = this.verificationIcon;
        CharSequence charSequence5 = this.verificationText;
        return "PromotedNotificationContentModel(identity=" + identity + ", preferSmallIcon=" + this.preferSmallIcon + ", skeletonNotifIcon=" + notifIcon + ", iconLevel=" + this.iconLevel + ", appName=" + ((Object) charSequence) + ", subText=" + ((Object) charSequence2) + ", shortCriticalText=" + str + ", compactContent=" + resolvedCompactContent + ", time=" + when + ", lastAudiblyAlertedMs=" + this.lastAudiblyAlertedMs + ", profileBadgeBitmap=" + bitmap + ", title=" + ((Object) charSequence3) + ", text=" + ((Object) charSequence4) + ", skeletonLargeIcon=" + imageModel + ", oldProgress=" + oldProgress + ", colors=" + colors + ", style=" + style + ", verificationIcon=" + imageModel2 + ", verificationText=" + ((Object) charSequence5) + ", newProgress=" + this.newProgress + ", metrics=" + this.metrics + ", notificationView=" + this.notificationView + ")";
    }

    public static String toRedactedString(CharSequence charSequence) {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(charSequence.length(), "[", "]");
    }

    public static String toRedactedString(ImageModel imageModel) {
        String strM;
        if (imageModel instanceof LazyImage) {
            LazyImage lazyImage = (LazyImage) imageModel;
            String simpleName = lazyImage.getIcon().getClass().getSimpleName();
            ImageModelProvider.ImageSizeClass sizeClass = lazyImage.getSizeClass();
            ImageModelProvider.ImageTransform transform = lazyImage.getTransform();
            ImageResult result = lazyImage.getResult();
            String str = null;
            if (result != null) {
                if (result instanceof ImageResult.Empty) {
                    strM = ((ImageResult.Empty) result).toString();
                } else if (result instanceof ImageResult.Image) {
                    strM = Bundler$$ExternalSyntheticOutline0.m("Image(drawable=[", ((ImageResult.Image) result).getDrawable().getClass().getSimpleName(), "])");
                } else {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                str = strM;
            }
            return "LazyImage(icon=[" + simpleName + "], sizeClass=" + sizeClass + ", transform=" + transform + ", result=" + str + ")";
        }
        return imageModel.toString();
    }
}
