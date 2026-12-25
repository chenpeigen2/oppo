package com.oplus.systemui.notification.row;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.util.LruCache;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowControllerManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationBackgroundCustomRowHandler {
    public static final NotificationBackgroundCustomRowHandler INSTANCE = new NotificationBackgroundCustomRowHandler();
    private static final LruCache<String, ContentBgColor> parseCache = new LruCache<>(50);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ContentBgColor {
        private final Float angle;
        private final List<Integer> colors;

        public ContentBgColor(Float f, List<Integer> list) {
            this.angle = f;
            this.colors = list;
        }

        public final Float component1() {
            return this.angle;
        }

        public final List<Integer> component2() {
            return this.colors;
        }

        public final ContentBgColor copy(Float f, List<Integer> list) {
            return new ContentBgColor(f, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ContentBgColor)) {
                return false;
            }
            ContentBgColor contentBgColor = (ContentBgColor) obj;
            return Intrinsics.areEqual((Object) this.angle, (Object) contentBgColor.angle) && Intrinsics.areEqual(this.colors, contentBgColor.colors);
        }

        public final Float getAngle() {
            return this.angle;
        }

        public final List<Integer> getColors() {
            return this.colors;
        }

        public final int hashCode() {
            Float f = this.angle;
            return this.colors.hashCode() + ((f == null ? 0 : f.hashCode()) * 31);
        }

        public String toString() {
            return "ContentBgColor(angle=" + this.angle + ", colors=" + this.colors + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ContentBgColorJson {
        private final Float angle;
        private final List<String> colors;

        public ContentBgColorJson(Float f, List<String> list) {
            this.angle = f;
            this.colors = list;
        }

        public final Float component1() {
            return this.angle;
        }

        public final List<String> component2() {
            return this.colors;
        }

        public final ContentBgColorJson copy(Float f, List<String> list) {
            return new ContentBgColorJson(f, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ContentBgColorJson)) {
                return false;
            }
            ContentBgColorJson contentBgColorJson = (ContentBgColorJson) obj;
            return Intrinsics.areEqual((Object) this.angle, (Object) contentBgColorJson.angle) && Intrinsics.areEqual(this.colors, contentBgColorJson.colors);
        }

        public final Float getAngle() {
            return this.angle;
        }

        public final List<String> getColors() {
            return this.colors;
        }

        public final int hashCode() {
            Float f = this.angle;
            int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
            List<String> list = this.colors;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0068 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x001c A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.oplus.systemui.notification.row.NotificationBackgroundCustomRowHandler.ContentBgColor toContentBgColor() {
            /*
                r11 = this;
                java.lang.String r0 = "NotificationMenuRowMetaBall-->"
                java.lang.String r1 = ", "
                java.lang.String r2 = "流体云背景: 解析颜色字符串失败 "
                java.lang.String r3 = "SystemUi--Notification"
                java.lang.String r4 = "Notification"
                java.util.List<java.lang.String> r5 = r11.colors
                r6 = 0
                if (r5 != 0) goto L11
                return r6
            L11:
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Iterator r5 = r5.iterator()
            L1c:
                boolean r8 = r5.hasNext()
                if (r8 == 0) goto L6c
                java.lang.Object r8 = r5.next()
                java.lang.String r8 = (java.lang.String) r8
                int r9 = android.graphics.Color.parseColor(r8)     // Catch: java.lang.IllegalArgumentException -> L31 java.lang.NumberFormatException -> L33
                java.lang.Integer r8 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.IllegalArgumentException -> L31 java.lang.NumberFormatException -> L33
                goto L66
            L31:
                r9 = move-exception
                goto L35
            L33:
                r9 = move-exception
                goto L4e
            L35:
                boolean r10 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r10 == 0) goto L4c
                boolean r10 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
                if (r10 == 0) goto L4c
                java.lang.String r9 = android.util.Log.getStackTraceString(r9)
                java.lang.String r8 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r2, r8, r1, r9, r0)
                android.util.Log.d(r3, r8)
            L4c:
                r8 = r6
                goto L66
            L4e:
                boolean r10 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r10 == 0) goto L4c
                boolean r10 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
                if (r10 == 0) goto L4c
                java.lang.String r9 = android.util.Log.getStackTraceString(r9)
                java.lang.String r8 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r2, r8, r1, r9, r0)
                android.util.Log.d(r3, r8)
                goto L4c
            L66:
                if (r8 == 0) goto L1c
                r7.add(r8)
                goto L1c
            L6c:
                boolean r0 = r7.isEmpty()
                if (r0 == 0) goto L73
                return r6
            L73:
                com.oplus.systemui.notification.row.NotificationBackgroundCustomRowHandler$ContentBgColor r0 = new com.oplus.systemui.notification.row.NotificationBackgroundCustomRowHandler$ContentBgColor
                java.lang.Float r11 = r11.angle
                r0.<init>(r11, r7)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.NotificationBackgroundCustomRowHandler.ContentBgColorJson.toContentBgColor():com.oplus.systemui.notification.row.NotificationBackgroundCustomRowHandler$ContentBgColor");
        }

        public String toString() {
            return "ContentBgColorJson(angle=" + this.angle + ", colors=" + this.colors + ")";
        }
    }

    public static GradientDrawable.Orientation convertAngelToOrientation(int i) {
        int i2 = (90 - i) % 360;
        if (i2 < 0) {
            i2 += 360;
        }
        int i3 = i2 - (i2 % 45);
        return i3 != 0 ? i3 != 45 ? i3 != 90 ? i3 != 135 ? i3 != 180 ? i3 != 225 ? i3 != 270 ? i3 != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR : GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.TR_BL : GradientDrawable.Orientation.RIGHT_LEFT : GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.BOTTOM_TOP : GradientDrawable.Orientation.BL_TR : GradientDrawable.Orientation.LEFT_RIGHT;
    }

    public final void applyGradientColorsWithFade(MetaBallBlurDrawable metaBallBlurDrawable, ContentBgColor contentBgColor, float f) {
        if (metaBallBlurDrawable == null || contentBgColor == null || contentBgColor.getColors().isEmpty()) {
            return;
        }
        float fCoerceIn = 1.0f - RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        List<Integer> colors = contentBgColor.getColors();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(colors, 10));
        Iterator<T> it = colors.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            INSTANCE.getClass();
            float fCoerceIn2 = RangesKt___RangesKt.coerceIn(fCoerceIn, 0.0f, 1.0f);
            arrayList.add(Integer.valueOf(((int) ((iIntValue & 255) * fCoerceIn2)) | (((int) ((iIntValue >>> 24) * fCoerceIn2)) << 24) | (((int) (((iIntValue >> 16) & 255) * fCoerceIn2)) << 16) | (((int) (((iIntValue >> 8) & 255) * fCoerceIn2)) << 8)));
        }
        if (contentBgColor.getAngle() == null || arrayList.size() == 1) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("流体云背景:沉浸淡出单色 setMetaColor --- ", arrayList.get(0), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
            }
            metaBallBlurDrawable.setMetaColor(((Number) arrayList.get(0)).intValue());
            return;
        }
        GradientDrawable.Orientation orientationConvertAngelToOrientation = convertAngelToOrientation((int) contentBgColor.getAngle().floatValue());
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->".concat("流体云背景:沉浸淡出渐变 setGradientColors --- " + orientationConvertAngelToOrientation.name() + " ," + intArray));
        }
        metaBallBlurDrawable.setGradientColors(orientationConvertAngelToOrientation, intArray);
    }

    public final String getContentBgColor(CustomRowEntry customRowEntry) {
        Bundle extras;
        if (customRowEntry == null || (extras = customRowEntry.getExtras()) == null) {
            return null;
        }
        return extras.getString(OplusCustomRowControllerManager.EXTRA_KEY_CONTENT_BG_COLOR);
    }

    public final String getGradientBgColors(CustomRowEntry customRowEntry) {
        Bundle extras;
        if (customRowEntry == null || (extras = customRowEntry.getExtras()) == null) {
            return null;
        }
        return extras.getString(OplusCustomRowControllerManager.EXTRA_KEY_GRADIENT_BG_COLOR);
    }

    public final void onPluginAdded(SeedlingPlugin seedlingPlugin, Context context) {
        if (seedlingPlugin == null || context == null || GaussBlurUtils.isGaussBlurDisabled()) {
            return;
        }
        ScrimControllerEx.Companion.getClass();
        if (ScrimControllerEx.isThirdTheme || !ScrimUtil.isMiddleOrHighAnimLevel(context, false)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("method", "updateCardConfig");
        bundle.putInt("disableNtfContentBgColor", 1);
        NotificationMenuRowLog.e("[流体云] " + NotificationMenuRowLog.simpleNameAndHash(seedlingPlugin) + ", call with param = " + bundle);
        seedlingPlugin.call(bundle);
    }

    public final ContentBgColor parseData(CustomRowEntry customRowEntry) {
        String gradientBgColors = getGradientBgColors(customRowEntry);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("流体云背景: colorJson = ", gradientBgColors, "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        if (gradientBgColors != null && gradientBgColors.length() != 0) {
            LruCache<String, ContentBgColor> lruCache = parseCache;
            ContentBgColor contentBgColor = lruCache.get(gradientBgColors);
            if (contentBgColor != null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->".concat("流体云背景: 使用缓存结果 " + contentBgColor));
                }
                return contentBgColor;
            }
            try {
                ContentBgColorJson contentBgColorJson = (ContentBgColorJson) new GsonBuilder().create().fromJson(ContentBgColorJson.class, gradientBgColors);
                ContentBgColor contentBgColor2 = contentBgColorJson != null ? contentBgColorJson.toContentBgColor() : null;
                if (contentBgColor2 != null) {
                    lruCache.put(gradientBgColors, contentBgColor2);
                }
                return contentBgColor2;
            } catch (JsonParseException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("流体云背景: 解析json出错 = ", Log.getStackTraceString(e), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                }
            }
        }
        return null;
    }

    public final ContentBgColor updateDrawableMetaColor(Context context, CustomRowEntry customRowEntry, MetaBallBlurDrawable metaBallBlurDrawable) {
        if (customRowEntry == null || context == null || GaussBlurUtils.isGaussBlurDisabled()) {
            return null;
        }
        ScrimControllerEx.Companion.getClass();
        if (ScrimControllerEx.isThirdTheme || !ScrimUtil.isMiddleOrHighAnimLevel(context, false)) {
            return null;
        }
        ContentBgColor data = parseData(customRowEntry);
        if (metaBallBlurDrawable != null) {
            if (data != null && !data.getColors().isEmpty()) {
                if (data.getAngle() == null || data.getColors().size() == 1) {
                    int iIntValue = data.getColors().get(0).intValue();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        KeyguardService$$ExternalSyntheticOutline0.m(iIntValue, "流体云背景:单色 setMetaColor --- ", "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                    }
                    metaBallBlurDrawable.setMetaColor(iIntValue);
                    return data;
                }
                GradientDrawable.Orientation orientationConvertAngelToOrientation = convertAngelToOrientation((int) data.getAngle().floatValue());
                int[] intArray = CollectionsKt___CollectionsKt.toIntArray(data.getColors());
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    String strName = orientationConvertAngelToOrientation.name();
                    String key = customRowEntry.getKey();
                    StringBuilder sb = new StringBuilder("流体云背景:渐变色 setGradientColors --- ");
                    sb.append(strName);
                    sb.append(" ,");
                    sb.append(intArray);
                    sb.append(", key=");
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(key, "NotificationMenuRowMetaBall-->", "SystemUi--Notification", sb);
                }
                metaBallBlurDrawable.setGradientColors(orientationConvertAngelToOrientation, intArray);
                return data;
            }
            metaBallBlurDrawable.setMetaColor(0);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->流体云背景: 无颜色，return");
            }
        }
        return data;
    }
}
