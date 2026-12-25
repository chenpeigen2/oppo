package com.android.systemui.plugins.qs;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public interface QSFgs {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CallBack {
        void onNumberOfPackagesChanged(int i, boolean z);

        void onRunningAppsChanged(List<QSRunningApp> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class QSUIControl {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ QSUIControl[] $VALUES;
        public static final QSUIControl NORMAL = new QSUIControl(DumpHandler.PRIORITY_ARG_NORMAL, 0);
        public static final QSUIControl HIDE_BUTTON = new QSUIControl("HIDE_BUTTON", 1);
        public static final QSUIControl HIDE_ENTRY = new QSUIControl("HIDE_ENTRY", 2);

        private static final /* synthetic */ QSUIControl[] $values() {
            return new QSUIControl[]{NORMAL, HIDE_BUTTON, HIDE_ENTRY};
        }

        static {
            QSUIControl[] qSUIControlArr$values = $values();
            $VALUES = qSUIControlArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(qSUIControlArr$values);
        }

        private QSUIControl(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static QSUIControl valueOf(String str) {
            return (QSUIControl) Enum.valueOf(QSUIControl.class, str);
        }

        public static QSUIControl[] values() {
            return (QSUIControl[]) $VALUES.clone();
        }
    }

    void addCallBack(CallBack callBack);

    List<QSRunningApp> getRunningApps();

    void removeCallBack(CallBack callBack);

    void setHasDialog(boolean z);

    void setShowPoPWindows();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QSRunningApp {
        public static final int VERSION = 1;
        private CharSequence appLabel;
        private final StringBuilder builder;
        private Drawable icon;
        private final String packageName;
        private boolean stopped;
        private final long timeStarted;
        private final QSUIControl uiControl;
        private final int userId;
        public static final Companion Companion = new Companion(null);
        public static final int $stable = 8;

        public QSRunningApp(int i, String str, long j, QSUIControl qSUIControl, CharSequence charSequence, Drawable drawable, boolean z) {
            this.userId = i;
            this.packageName = str;
            this.timeStarted = j;
            this.uiControl = qSUIControl;
            this.appLabel = charSequence;
            this.icon = drawable;
            this.stopped = z;
            StringBuilder sb = new StringBuilder("QSRunningApp(");
            this.builder = sb;
            sb.append(", packageName=" + str);
            sb.append(", userId=" + i);
            sb.append(", timeStarted=" + j);
            sb.append(", uiControl=" + qSUIControl);
            sb.append(", icon=" + this.icon);
            sb.append(", stopped=" + this.stopped);
            sb.append(", appLabel=" + ((Object) this.appLabel) + ")");
        }

        public static /* synthetic */ QSRunningApp copy$default(QSRunningApp qSRunningApp, int i, String str, long j, QSUIControl qSUIControl, CharSequence charSequence, Drawable drawable, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = qSRunningApp.userId;
            }
            if ((i2 & 2) != 0) {
                str = qSRunningApp.packageName;
            }
            if ((i2 & 4) != 0) {
                j = qSRunningApp.timeStarted;
            }
            if ((i2 & 8) != 0) {
                qSUIControl = qSRunningApp.uiControl;
            }
            if ((i2 & 16) != 0) {
                charSequence = qSRunningApp.appLabel;
            }
            if ((i2 & 32) != 0) {
                drawable = qSRunningApp.icon;
            }
            if ((i2 & 64) != 0) {
                z = qSRunningApp.stopped;
            }
            long j2 = j;
            return qSRunningApp.copy(i, str, j2, qSUIControl, charSequence, drawable, z);
        }

        public final int component1() {
            return this.userId;
        }

        public final String component2() {
            return this.packageName;
        }

        public final long component3() {
            return this.timeStarted;
        }

        public final QSUIControl component4() {
            return this.uiControl;
        }

        public final CharSequence component5() {
            return this.appLabel;
        }

        public final Drawable component6() {
            return this.icon;
        }

        public final boolean component7() {
            return this.stopped;
        }

        public final QSRunningApp copy(int i, String str, long j, QSUIControl qSUIControl, CharSequence charSequence, Drawable drawable, boolean z) {
            return new QSRunningApp(i, str, j, qSUIControl, charSequence, drawable, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QSRunningApp)) {
                return false;
            }
            QSRunningApp qSRunningApp = (QSRunningApp) obj;
            return this.userId == qSRunningApp.userId && Intrinsics.areEqual(this.packageName, qSRunningApp.packageName) && this.timeStarted == qSRunningApp.timeStarted && this.uiControl == qSRunningApp.uiControl && Intrinsics.areEqual(this.appLabel, qSRunningApp.appLabel) && Intrinsics.areEqual(this.icon, qSRunningApp.icon) && this.stopped == qSRunningApp.stopped;
        }

        public final CharSequence getAppLabel() {
            return this.appLabel;
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final boolean getStopped() {
            return this.stopped;
        }

        public final long getTimeStarted() {
            return this.timeStarted;
        }

        public final QSUIControl getUiControl() {
            return this.uiControl;
        }

        public final int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iM = KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.appLabel, (this.uiControl.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.packageName), 31, this.timeStarted)) * 31, 31);
            Drawable drawable = this.icon;
            return Boolean.hashCode(this.stopped) + ((iM + (drawable == null ? 0 : drawable.hashCode())) * 31);
        }

        public final void setAppLabel(CharSequence charSequence) {
            this.appLabel = charSequence;
        }

        public final void setIcon(Drawable drawable) {
            this.icon = drawable;
        }

        public final void setStopped(boolean z) {
            this.stopped = z;
        }

        public String toString() {
            return this.builder.toString();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public /* synthetic */ QSRunningApp(int i, String str, long j, QSUIControl qSUIControl, CharSequence charSequence, Drawable drawable, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, j, qSUIControl, (i2 & 16) != 0 ? "" : charSequence, (i2 & 32) != 0 ? null : drawable, (i2 & 64) != 0 ? false : z);
        }
    }
}
