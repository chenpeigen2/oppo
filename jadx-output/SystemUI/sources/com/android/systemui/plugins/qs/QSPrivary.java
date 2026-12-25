package com.android.systemui.plugins.qs;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.sqlite.SQLite__SQLiteKt$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public interface QSPrivary {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CallBack {
        void onPrivacyItemsChanged(Context context, QSPrivacyInfo qSPrivacyInfo);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
    }

    static /* synthetic */ void startActivity$default(QSPrivary qSPrivary, String str, int i, Intent intent, View view, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: startActivity");
            return;
        }
        if ((i2 & 8) != 0) {
            view = null;
        }
        qSPrivary.startActivity(str, i, intent, view);
    }

    void addCallBack(CallBack callBack);

    CharSequence getFinalText(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3);

    String getManageBtnText();

    List<QSPrivacyElement> getPrivacyElementList();

    boolean getSafetyCenterEnabled();

    Flow getScenarioPreviewInfo();

    String getUsageText(QSPrivacyElement qSPrivacyElement);

    boolean isFeatureFlagsEnable();

    String permGroupToPrivacyType(String str);

    void removeCallBack(CallBack callBack);

    void showDialog(View view);

    void showPrivacyDialog();

    void showSafetyCenter();

    void showV2PrivacyDialog();

    void startActivity(String str, int i, Intent intent, View view);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 1)
    public final class QSPrivacyElement {
        public static final int VERSION = 1;
        private final boolean active;
        private final CharSequence applicationName;
        private final CharSequence attributionLabel;
        private final CharSequence attributionTag;
        private final StringBuilder builder;
        private final Intent navigationIntent;
        private final String packageName;
        private final CharSequence permGroupName;
        private final CharSequence proxyLabel;
        private final int userId;
        public static final Companion Companion = new Companion(null);
        public static final int $stable = 8;

        public QSPrivacyElement(String str, int i, CharSequence charSequence, CharSequence charSequence2, Intent intent, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, boolean z) {
            this.packageName = str;
            this.userId = i;
            this.applicationName = charSequence;
            this.permGroupName = charSequence2;
            this.navigationIntent = intent;
            this.attributionTag = charSequence3;
            this.attributionLabel = charSequence4;
            this.proxyLabel = charSequence5;
            this.active = z;
            StringBuilder sb = new StringBuilder("QSPrivacyElement(");
            this.builder = sb;
            sb.append(", packageName=" + str);
            sb.append(", userId=" + i);
            sb.append(", appName=" + ((Object) charSequence));
            sb.append(", permGroupName=" + ((Object) charSequence2) + ")");
            if (intent != null) {
                sb.append(", navigationIntent=" + intent);
            }
        }

        public static /* synthetic */ QSPrivacyElement copy$default(QSPrivacyElement qSPrivacyElement, String str, int i, CharSequence charSequence, CharSequence charSequence2, Intent intent, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = qSPrivacyElement.packageName;
            }
            if ((i2 & 2) != 0) {
                i = qSPrivacyElement.userId;
            }
            if ((i2 & 4) != 0) {
                charSequence = qSPrivacyElement.applicationName;
            }
            if ((i2 & 8) != 0) {
                charSequence2 = qSPrivacyElement.permGroupName;
            }
            if ((i2 & 16) != 0) {
                intent = qSPrivacyElement.navigationIntent;
            }
            if ((i2 & 32) != 0) {
                charSequence3 = qSPrivacyElement.attributionTag;
            }
            if ((i2 & 64) != 0) {
                charSequence4 = qSPrivacyElement.attributionLabel;
            }
            if ((i2 & 128) != 0) {
                charSequence5 = qSPrivacyElement.proxyLabel;
            }
            if ((i2 & 256) != 0) {
                z = qSPrivacyElement.active;
            }
            CharSequence charSequence6 = charSequence5;
            boolean z2 = z;
            CharSequence charSequence7 = charSequence3;
            CharSequence charSequence8 = charSequence4;
            Intent intent2 = intent;
            CharSequence charSequence9 = charSequence;
            return qSPrivacyElement.copy(str, i, charSequence9, charSequence2, intent2, charSequence7, charSequence8, charSequence6, z2);
        }

        public final String component1() {
            return this.packageName;
        }

        public final int component2() {
            return this.userId;
        }

        public final CharSequence component3() {
            return this.applicationName;
        }

        public final CharSequence component4() {
            return this.permGroupName;
        }

        public final Intent component5() {
            return this.navigationIntent;
        }

        public final CharSequence component6() {
            return this.attributionTag;
        }

        public final CharSequence component7() {
            return this.attributionLabel;
        }

        public final CharSequence component8() {
            return this.proxyLabel;
        }

        public final boolean component9() {
            return this.active;
        }

        public final QSPrivacyElement copy(String str, int i, CharSequence charSequence, CharSequence charSequence2, Intent intent, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, boolean z) {
            return new QSPrivacyElement(str, i, charSequence, charSequence2, intent, charSequence3, charSequence4, charSequence5, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QSPrivacyElement)) {
                return false;
            }
            QSPrivacyElement qSPrivacyElement = (QSPrivacyElement) obj;
            return Intrinsics.areEqual(this.packageName, qSPrivacyElement.packageName) && this.userId == qSPrivacyElement.userId && Intrinsics.areEqual(this.applicationName, qSPrivacyElement.applicationName) && Intrinsics.areEqual(this.permGroupName, qSPrivacyElement.permGroupName) && Intrinsics.areEqual(this.navigationIntent, qSPrivacyElement.navigationIntent) && Intrinsics.areEqual(this.attributionTag, qSPrivacyElement.attributionTag) && Intrinsics.areEqual(this.attributionLabel, qSPrivacyElement.attributionLabel) && Intrinsics.areEqual(this.proxyLabel, qSPrivacyElement.proxyLabel) && this.active == qSPrivacyElement.active;
        }

        public final boolean getActive() {
            return this.active;
        }

        public final CharSequence getApplicationName() {
            return this.applicationName;
        }

        public final CharSequence getAttributionLabel() {
            return this.attributionLabel;
        }

        public final CharSequence getAttributionTag() {
            return this.attributionTag;
        }

        public final Intent getNavigationIntent() {
            return this.navigationIntent;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final CharSequence getPermGroupName() {
            return this.permGroupName;
        }

        public final CharSequence getProxyLabel() {
            return this.proxyLabel;
        }

        public final int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iM = KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.permGroupName, KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.applicationName, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, this.packageName.hashCode() * 31, 31), 31), 31);
            Intent intent = this.navigationIntent;
            int iHashCode = (iM + (intent == null ? 0 : intent.hashCode())) * 31;
            CharSequence charSequence = this.attributionTag;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.attributionLabel;
            int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.proxyLabel;
            return Boolean.hashCode(this.active) + ((iHashCode3 + (charSequence3 != null ? charSequence3.hashCode() : 0)) * 31);
        }

        public String toString() {
            return this.builder.toString();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 1)
    /* loaded from: classes2.dex */
    public final class QSPrivacyInfo {
        public static final int VERSION = 1;
        private final String appName;
        private final StringBuilder builder;
        private final String packageName;
        private final List<String> permGroupNameList;
        private final int userId;
        public static final Companion Companion = new Companion(null);
        public static final int $stable = 8;

        public QSPrivacyInfo(List<String> list, String str, int i, String str2) {
            this.permGroupNameList = list;
            this.packageName = str;
            this.userId = i;
            this.appName = str2;
            StringBuilder sb = new StringBuilder("QSPrivacyItem(");
            this.builder = sb;
            sb.append(", packageName=" + str);
            sb.append(", userId=" + i);
            sb.append(", appName=" + str2);
            SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(list.size(), ", size=", sb);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QSPrivacyInfo copy$default(QSPrivacyInfo qSPrivacyInfo, List list, String str, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = qSPrivacyInfo.permGroupNameList;
            }
            if ((i2 & 2) != 0) {
                str = qSPrivacyInfo.packageName;
            }
            if ((i2 & 4) != 0) {
                i = qSPrivacyInfo.userId;
            }
            if ((i2 & 8) != 0) {
                str2 = qSPrivacyInfo.appName;
            }
            return qSPrivacyInfo.copy(list, str, i, str2);
        }

        public final List<String> component1() {
            return this.permGroupNameList;
        }

        public final String component2() {
            return this.packageName;
        }

        public final int component3() {
            return this.userId;
        }

        public final String component4() {
            return this.appName;
        }

        public final QSPrivacyInfo copy(List<String> list, String str, int i, String str2) {
            return new QSPrivacyInfo(list, str, i, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QSPrivacyInfo)) {
                return false;
            }
            QSPrivacyInfo qSPrivacyInfo = (QSPrivacyInfo) obj;
            return Intrinsics.areEqual(this.permGroupNameList, qSPrivacyInfo.permGroupNameList) && Intrinsics.areEqual(this.packageName, qSPrivacyInfo.packageName) && this.userId == qSPrivacyInfo.userId && Intrinsics.areEqual(this.appName, qSPrivacyInfo.appName);
        }

        public final String getAppName() {
            return this.appName;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final List<String> getPermGroupNameList() {
            return this.permGroupNameList;
        }

        public final int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return this.appName.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.userId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.permGroupNameList.hashCode() * 31, 31, this.packageName), 31);
        }

        public String toString() {
            return this.builder.toString();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes3.dex */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }
}
