package com.android.systemui.statusbar.notification.promoted;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.os.Trace;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import com.android.systemui.statusbar.notification.row.shared.SkeletonImageTransform;
import com.android.systemui.util.time.SystemClock;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PromotedNotificationContentExtractorImpl implements PromotedNotificationContentExtractor {
    public static final Companion Companion = new Companion();
    private final AppIconProvider appIconProvider;
    private final PromotedNotificationLogger logger;
    private final NotificationIconStyleProvider notificationIconStyleProvider;
    private final SkeletonImageTransform skeletonImageTransform;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class InflationIdentity {
        public final float density;
        public final int layout;
        public final float scale;

        public InflationIdentity(float f, float f2, int i) {
            this.layout = i;
            this.density = f;
            this.scale = f2;
        }

        public final InflationIdentity copy(int i, float f, float f2) {
            return new InflationIdentity(f, f2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InflationIdentity)) {
                return false;
            }
            InflationIdentity inflationIdentity = (InflationIdentity) obj;
            return this.layout == inflationIdentity.layout && Float.compare(this.density, inflationIdentity.density) == 0 && Float.compare(this.scale, inflationIdentity.scale) == 0;
        }

        public final float getDensity() {
            return this.density;
        }

        public final int getLayout() {
            return this.layout;
        }

        public final float getScale() {
            return this.scale;
        }

        public final int hashCode() {
            return Float.hashCode(this.scale) + ChangeSize$$ExternalSyntheticOutline0.m(this.density, Integer.hashCode(this.layout) * 31, 31);
        }

        public String toString() {
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.scale, ")", NormalizedTouchData$$ExternalSyntheticOutline0.m(this.density, this.layout, "InflationIdentity(layout=", ", density=", ", scale="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractorImpl$extractContent$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Notification.SemanticColors {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public final int getSemanticColor(int i) {
            return 0;
        }
    }

    public PromotedNotificationContentExtractorImpl(NotificationIconStyleProvider notificationIconStyleProvider, AppIconProvider appIconProvider, SkeletonImageTransform skeletonImageTransform, SystemClock systemClock, PromotedNotificationLogger promotedNotificationLogger) {
        this.notificationIconStyleProvider = notificationIconStyleProvider;
        this.appIconProvider = appIconProvider;
        this.skeletonImageTransform = skeletonImageTransform;
        this.systemClock = systemClock;
        this.logger = promotedNotificationLogger;
    }

    public static void copyNonSensitiveFields(PromotedNotificationContentModel promotedNotificationContentModel, PromotedNotificationContentModel.Builder builder) {
        builder.setPreferSmallIcon(promotedNotificationContentModel.getPreferSmallIcon());
        builder.setSkeletonNotifIcon(promotedNotificationContentModel.getSkeletonNotifIcon());
        builder.setIconLevel(promotedNotificationContentModel.getIconLevel());
        builder.setAppName(promotedNotificationContentModel.getAppName());
        builder.setTime(promotedNotificationContentModel.getTime());
        builder.setLastAudiblyAlertedMs(promotedNotificationContentModel.getLastAudiblyAlertedMs());
        builder.setProfileBadgeBitmap(promotedNotificationContentModel.getProfileBadgeBitmap());
        builder.setColors(promotedNotificationContentModel.getColors());
    }

    public static void inflateNotificationView(PromotedNotificationContentModel.Builder builder, Context context) {
        Integer numValueOf;
        PromotedNotificationContentModel.Style style = builder.getStyle();
        if (style == null) {
            return;
        }
        View viewInflate = null;
        switch (style.ordinal()) {
            case 0:
                numValueOf = Integer.valueOf(R.layout.notification_template_progressbar);
                break;
            case 1:
                numValueOf = Integer.valueOf(R.layout.notification_template_material_media);
                break;
            case 2:
                numValueOf = Integer.valueOf(R.layout.notification_template_smart_reply_container);
                break;
            case 3:
                numValueOf = Integer.valueOf(R.layout.notification_template_text);
                break;
            case 4:
                numValueOf = Integer.valueOf(R.layout.notification_template_material_messaging);
                break;
            case 5:
                numValueOf = Integer.valueOf(R.layout.popup_menu_item_layout);
                break;
            case 6:
                numValueOf = Integer.valueOf(R.layout.number_picker_with_selector_wheel);
                break;
            case 7:
                numValueOf = Integer.valueOf(R.layout.popup_menu_item_layout_material);
                break;
            case 8:
                numValueOf = null;
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Trace.beginSection("AODPromotedNotification#inflate");
            try {
                viewInflate = LayoutInflater.from(context).inflate(iIntValue, (ViewGroup) null);
            } catch (Throwable unused) {
            }
            try {
                builder.setNotificationView(viewInflate);
                View notificationView = builder.getNotificationView();
                if (notificationView != null) {
                    notificationView.setTag(com.android.systemui.R.id.aod_promoted_notification_inflation_identity, new InflationIdentity(context.getResources().getDisplayMetrics().density, context.getResources().getDisplayMetrics().scaledDensity, iIntValue));
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016e  */
    @Override // com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels extractContent(com.android.systemui.statusbar.notification.collection.NotificationEntry r14, android.app.Notification.Builder r15, int r16, com.android.systemui.statusbar.notification.row.shared.ImageModelProvider r17, android.content.Context r18, android.content.Context r19) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractorImpl.extractContent(com.android.systemui.statusbar.notification.collection.NotificationEntry, android.app.Notification$Builder, int, com.android.systemui.statusbar.notification.row.shared.ImageModelProvider, android.content.Context, android.content.Context):com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels");
    }
}
