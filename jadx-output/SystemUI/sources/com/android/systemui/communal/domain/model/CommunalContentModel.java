package com.android.systemui.communal.domain.model;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.widget.RemoteViews;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalContentModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class CtaTileInViewMode implements CommunalContentModel {
        private final String key = KEY.CTA_TILE_IN_VIEW_MODE_KEY;

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public /* bridge */ /* synthetic */ CommunalContentSize getMinSize() {
            return super.getMinSize();
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public CommunalContentSize getSize() {
            return CommunalContentSize.Responsive.m5599boximpl(1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class KEY {
        public static final String CTA_TILE_IN_EDIT_MODE_KEY = "cta_tile_in_edit_mode";
        public static final String CTA_TILE_IN_VIEW_MODE_KEY = "cta_tile_in_view_mode";
        public static final Companion Companion = new Companion();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final String disabledWidget(int i) {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "disabled_widget_");
            }

            public final String pendingWidget(int i) {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "pending_widget_");
            }

            public final String smartspace(String str) {
                return FileProvider$$ExternalSyntheticOutline0.m("smartspace_", str);
            }

            public final String spacer() {
                return "spacer_" + UUID.randomUUID();
            }

            public final String tutorial(int i) {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "tutorial_");
            }

            public final String umo() {
                return "umo";
            }

            public final String widget(int i) {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "widget_");
            }

            public final String widgetPlaceholder() {
                return "widget_placeholder_" + UUID.randomUUID();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface Ongoing extends CommunalContentModel {
        long getCreatedTimestampMillis();

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        /* synthetic */ String getKey();

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        default CommunalContentSize getMinSize() {
            return CommunalContentSize.Responsive.m5599boximpl(1);
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        CommunalContentSize getSize();

        void setSize(CommunalContentSize communalContentSize);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Smartspace implements Ongoing {
        public final long createdTimestampMillis;
        private final String key;
        private final RemoteViews remoteViews;
        private CommunalContentSize size;

        public Smartspace(String str, RemoteViews remoteViews, long j, CommunalContentSize communalContentSize) {
            this.remoteViews = remoteViews;
            this.createdTimestampMillis = j;
            this.size = communalContentSize;
            this.key = KEY.Companion.smartspace(str);
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing
        public long getCreatedTimestampMillis() {
            return this.createdTimestampMillis;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing, com.android.systemui.communal.domain.model.CommunalContentModel
        public String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing, com.android.systemui.communal.domain.model.CommunalContentModel
        public /* bridge */ /* synthetic */ CommunalContentSize getMinSize() {
            return super.getMinSize();
        }

        public final RemoteViews getRemoteViews() {
            return this.remoteViews;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing, com.android.systemui.communal.domain.model.CommunalContentModel
        public CommunalContentSize getSize() {
            return this.size;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing
        public void setSize(CommunalContentSize communalContentSize) {
            this.size = communalContentSize;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Spacer implements CommunalContentModel {
        private final String key = KEY.Companion.spacer();
        private final CommunalContentSize size;

        public Spacer(CommunalContentSize communalContentSize) {
            this.size = communalContentSize;
        }

        public final CommunalContentSize component1() {
            return this.size;
        }

        public final Spacer copy(CommunalContentSize communalContentSize) {
            return new Spacer(communalContentSize);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Spacer) && Intrinsics.areEqual(this.size, ((Spacer) obj).size);
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public /* bridge */ /* synthetic */ CommunalContentSize getMinSize() {
            return super.getMinSize();
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public CommunalContentSize getSize() {
            return this.size;
        }

        public final int hashCode() {
            return this.size.hashCode();
        }

        public String toString() {
            return "Spacer(size=" + this.size + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Tutorial implements CommunalContentModel {
        private final String key;
        private CommunalContentSize size;

        public Tutorial(int i, CommunalContentSize communalContentSize) {
            this.size = communalContentSize;
            this.key = KEY.Companion.tutorial(i);
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public /* bridge */ /* synthetic */ CommunalContentSize getMinSize() {
            return super.getMinSize();
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public CommunalContentSize getSize() {
            return this.size;
        }

        public void setSize(CommunalContentSize communalContentSize) {
            this.size = communalContentSize;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Umo implements Ongoing {
        public final long createdTimestampMillis;
        private final String key = KEY.Companion.umo();
        private CommunalContentSize minSize;
        private CommunalContentSize size;

        public Umo(long j, CommunalContentSize communalContentSize, CommunalContentSize communalContentSize2) {
            this.createdTimestampMillis = j;
            this.size = communalContentSize;
            this.minSize = communalContentSize2;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing
        public long getCreatedTimestampMillis() {
            return this.createdTimestampMillis;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing, com.android.systemui.communal.domain.model.CommunalContentModel
        public String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing, com.android.systemui.communal.domain.model.CommunalContentModel
        public CommunalContentSize getMinSize() {
            return this.minSize;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing, com.android.systemui.communal.domain.model.CommunalContentModel
        public CommunalContentSize getSize() {
            return this.size;
        }

        public void setMinSize(CommunalContentSize communalContentSize) {
            this.minSize = communalContentSize;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing
        public void setSize(CommunalContentSize communalContentSize) {
            this.size = communalContentSize;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface WidgetContent extends CommunalContentModel {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DisabledWidget implements WidgetContent {
            public final int appWidgetId;
            private final ComponentName componentName;
            private final String key = KEY.Companion.disabledWidget(getAppWidgetId());
            private final AppWidgetProviderInfo providerInfo;
            public final int rank;
            private final CommunalContentSize size;

            public DisabledWidget(int i, int i2, AppWidgetProviderInfo appWidgetProviderInfo, CommunalContentSize communalContentSize) {
                this.appWidgetId = i;
                this.rank = i2;
                this.providerInfo = appWidgetProviderInfo;
                this.size = communalContentSize;
                this.componentName = appWidgetProviderInfo.provider;
            }

            public final AppWidgetProviderInfo component3() {
                return this.providerInfo;
            }

            public final CommunalContentSize component4() {
                return this.size;
            }

            public final DisabledWidget copy(int i, int i2, AppWidgetProviderInfo appWidgetProviderInfo, CommunalContentSize communalContentSize) {
                return new DisabledWidget(i, i2, appWidgetProviderInfo, communalContentSize);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DisabledWidget)) {
                    return false;
                }
                DisabledWidget disabledWidget = (DisabledWidget) obj;
                return this.appWidgetId == disabledWidget.appWidgetId && this.rank == disabledWidget.rank && Intrinsics.areEqual(this.providerInfo, disabledWidget.providerInfo) && Intrinsics.areEqual(this.size, disabledWidget.size);
            }

            public final ApplicationInfo getAppInfo() {
                ActivityInfo activityInfo = this.providerInfo.providerInfo;
                if (activityInfo != null) {
                    return activityInfo.applicationInfo;
                }
                return null;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public int getAppWidgetId() {
                return this.appWidgetId;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public ComponentName getComponentName() {
                return this.componentName;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public String getKey() {
                return this.key;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public /* bridge */ /* synthetic */ CommunalContentSize getMinSize() {
                return super.getMinSize();
            }

            public final AppWidgetProviderInfo getProviderInfo() {
                return this.providerInfo;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public int getRank() {
                return this.rank;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public CommunalContentSize getSize() {
                return this.size;
            }

            public final int hashCode() {
                return this.size.hashCode() + ((this.providerInfo.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.rank, Integer.hashCode(this.appWidgetId) * 31, 31)) * 31);
            }

            public String toString() {
                AppWidgetProviderInfo appWidgetProviderInfo = this.providerInfo;
                CommunalContentSize communalContentSize = this.size;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DisabledWidget(appWidgetId=", this.appWidgetId, this.rank, ", rank=", ", providerInfo=");
                sbM.append(appWidgetProviderInfo);
                sbM.append(", size=");
                sbM.append(communalContentSize);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PendingWidget implements WidgetContent {
            public final int appWidgetId;
            private final ComponentName componentName;
            private final Bitmap icon;
            private final String key = KEY.Companion.pendingWidget(getAppWidgetId());
            public final int rank;
            private final CommunalContentSize size;

            public PendingWidget(int i, int i2, ComponentName componentName, CommunalContentSize communalContentSize, Bitmap bitmap) {
                this.appWidgetId = i;
                this.rank = i2;
                this.componentName = componentName;
                this.size = communalContentSize;
                this.icon = bitmap;
            }

            public final ComponentName component3() {
                return this.componentName;
            }

            public final CommunalContentSize component4() {
                return this.size;
            }

            public final Bitmap component5() {
                return this.icon;
            }

            public final PendingWidget copy(int i, int i2, ComponentName componentName, CommunalContentSize communalContentSize, Bitmap bitmap) {
                return new PendingWidget(i, i2, componentName, communalContentSize, bitmap);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PendingWidget)) {
                    return false;
                }
                PendingWidget pendingWidget = (PendingWidget) obj;
                return this.appWidgetId == pendingWidget.appWidgetId && this.rank == pendingWidget.rank && Intrinsics.areEqual(this.componentName, pendingWidget.componentName) && Intrinsics.areEqual(this.size, pendingWidget.size) && Intrinsics.areEqual(this.icon, pendingWidget.icon);
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public int getAppWidgetId() {
                return this.appWidgetId;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public ComponentName getComponentName() {
                return this.componentName;
            }

            public final Bitmap getIcon() {
                return this.icon;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public String getKey() {
                return this.key;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public /* bridge */ /* synthetic */ CommunalContentSize getMinSize() {
                return super.getMinSize();
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public int getRank() {
                return this.rank;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public CommunalContentSize getSize() {
                return this.size;
            }

            public final int hashCode() {
                int iHashCode = (this.size.hashCode() + ((this.componentName.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.rank, Integer.hashCode(this.appWidgetId) * 31, 31)) * 31)) * 31;
                Bitmap bitmap = this.icon;
                return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
            }

            public String toString() {
                ComponentName componentName = this.componentName;
                CommunalContentSize communalContentSize = this.size;
                Bitmap bitmap = this.icon;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("PendingWidget(appWidgetId=", this.appWidgetId, this.rank, ", rank=", ", componentName=");
                sbM.append(componentName);
                sbM.append(", size=");
                sbM.append(communalContentSize);
                sbM.append(", icon=");
                sbM.append(bitmap);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Widget implements WidgetContent {
            public final int appWidgetId;
            private final ComponentName componentName;
            public final boolean inQuietMode;
            private final String key = KEY.Companion.widget(getAppWidgetId());
            private final AppWidgetProviderInfo providerInfo;
            public final int rank;
            private final CommunalContentSize size;

            public Widget(int i, int i2, AppWidgetProviderInfo appWidgetProviderInfo, boolean z, CommunalContentSize communalContentSize) {
                this.appWidgetId = i;
                this.rank = i2;
                this.providerInfo = appWidgetProviderInfo;
                this.inQuietMode = z;
                this.size = communalContentSize;
                this.componentName = appWidgetProviderInfo.provider;
            }

            public final AppWidgetProviderInfo component3() {
                return this.providerInfo;
            }

            public final CommunalContentSize component5() {
                return this.size;
            }

            public final Widget copy(int i, int i2, AppWidgetProviderInfo appWidgetProviderInfo, boolean z, CommunalContentSize communalContentSize) {
                return new Widget(i, i2, appWidgetProviderInfo, z, communalContentSize);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Widget)) {
                    return false;
                }
                Widget widget = (Widget) obj;
                return this.appWidgetId == widget.appWidgetId && this.rank == widget.rank && Intrinsics.areEqual(this.providerInfo, widget.providerInfo) && this.inQuietMode == widget.inQuietMode && Intrinsics.areEqual(this.size, widget.size);
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public int getAppWidgetId() {
                return this.appWidgetId;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public ComponentName getComponentName() {
                return this.componentName;
            }

            public final boolean getInQuietMode() {
                return this.inQuietMode;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public String getKey() {
                return this.key;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public /* bridge */ /* synthetic */ CommunalContentSize getMinSize() {
                return super.getMinSize();
            }

            public final AppWidgetProviderInfo getProviderInfo() {
                return this.providerInfo;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public int getRank() {
                return this.rank;
            }

            public final boolean getReconfigurable() {
                AppWidgetProviderInfo appWidgetProviderInfo = this.providerInfo;
                return ((appWidgetProviderInfo.widgetFeatures & 1) == 0 || appWidgetProviderInfo.configure == null) ? false : true;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent, com.android.systemui.communal.domain.model.CommunalContentModel
            public CommunalContentSize getSize() {
                return this.size;
            }

            public final int hashCode() {
                return this.size.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.providerInfo.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.rank, Integer.hashCode(this.appWidgetId) * 31, 31)) * 31, 31, this.inQuietMode);
            }

            public String toString() {
                AppWidgetProviderInfo appWidgetProviderInfo = this.providerInfo;
                CommunalContentSize communalContentSize = this.size;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Widget(appWidgetId=", this.appWidgetId, this.rank, ", rank=", ", providerInfo=");
                sbM.append(appWidgetProviderInfo);
                sbM.append(", inQuietMode=");
                sbM.append(this.inQuietMode);
                sbM.append(", size=");
                sbM.append(communalContentSize);
                sbM.append(")");
                return sbM.toString();
            }
        }

        int getAppWidgetId();

        ComponentName getComponentName();

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        /* synthetic */ String getKey();

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        /* bridge */ /* synthetic */ default CommunalContentSize getMinSize() {
            return super.getMinSize();
        }

        int getRank();

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        /* synthetic */ CommunalContentSize getSize();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class WidgetPlaceholder implements CommunalContentModel {
        private final String key = KEY.Companion.widgetPlaceholder();

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public /* bridge */ /* synthetic */ CommunalContentSize getMinSize() {
            return super.getMinSize();
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public CommunalContentSize getSize() {
            return CommunalContentSize.Responsive.m5599boximpl(1);
        }
    }

    String getKey();

    default CommunalContentSize getMinSize() {
        return CommunalContentSize.Responsive.m5599boximpl(1);
    }

    CommunalContentSize getSize();
}
