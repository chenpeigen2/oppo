package com.oplus.systemui.notification.row.oplusgroup;

import android.app.Notification;
import android.app.WallpaperColors;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.materialsdk.uxcolor.UxWallpaperColors;
import com.oplus.materialsdk.uxcolor.color.Material3ColorManager;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl;
import com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GroupIconManager {
    public static final Companion Companion = new Companion();
    public static final String KEY_SMALL_ICON = "small_icon";
    private static final String TAG = "GroupIconManager";
    private final AppIconGroupColorManager appIconGroupColorManager;
    private final CoroutineDispatcher bgDispatcher;
    private IconInfo cacheInfo;
    private final Context context;
    private final Map<String, IconInfo> iconInfoMap = new LinkedHashMap();
    private final Map<String, Deferred> iconInfoTask = new LinkedHashMap();
    private Job lastJob;
    private final Lazy notificationMaterialColorEx;
    private final OplusContrastColorUtil oplusContrastColorUtil;
    private Integer originalIconColor;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Triple<Integer, Integer, Integer> getExpandedPillBgColor(Context context, Drawable drawable) {
            int argb = WallpaperColors.fromDrawable(drawable).getPrimaryColor().toArgb();
            int i = UxWallpaperColors.COLOR_MIDDLE_GRAY;
            Material3ColorManager material3ColorManager = new Material3ColorManager();
            MaterialStyle materialStyle = MaterialStyle.CONTENT;
            return new Triple<>(material3ColorManager.getUxSn(context, argb, false, 95.0d, materialStyle), new Material3ColorManager().getUxSn(context, argb, true, 20.0d, materialStyle), Integer.valueOf(argb));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconInfo {
        public final int darkColor;
        private final Boolean isGraysIcon;
        public final int lightColor;
        public final int seedColor;

        public IconInfo(int i, int i2, int i3, Boolean bool) {
            this.lightColor = i;
            this.darkColor = i2;
            this.seedColor = i3;
            this.isGraysIcon = bool;
        }

        public final Boolean component4() {
            return this.isGraysIcon;
        }

        public final IconInfo copy(int i, int i2, int i3, Boolean bool) {
            return new IconInfo(i, i2, i3, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IconInfo)) {
                return false;
            }
            IconInfo iconInfo = (IconInfo) obj;
            return this.lightColor == iconInfo.lightColor && this.darkColor == iconInfo.darkColor && this.seedColor == iconInfo.seedColor && Intrinsics.areEqual(this.isGraysIcon, iconInfo.isGraysIcon);
        }

        public final int getDarkColor() {
            return this.darkColor;
        }

        public final int getLightColor() {
            return this.lightColor;
        }

        public final int getSeedColor() {
            return this.seedColor;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.seedColor, MonoSpline$$ExternalSyntheticOutline0.m(this.darkColor, Integer.hashCode(this.lightColor) * 31, 31), 31);
            Boolean bool = this.isGraysIcon;
            return iM + (bool == null ? 0 : bool.hashCode());
        }

        public final Boolean isGraysIcon() {
            return this.isGraysIcon;
        }

        public String toString() {
            Boolean bool = this.isGraysIcon;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("IconInfo(lightColor=", this.lightColor, this.darkColor, ", darkColor=", ", seedColor=");
            sbM.append(this.seedColor);
            sbM.append(", isGraysIcon=");
            sbM.append(bool);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$initEntryIconDrawable$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ NotificationEntry $entry;
        final /* synthetic */ FrameLayout $expandedPill;
        final /* synthetic */ Function1 $finishCallback;
        final /* synthetic */ CachingIconView $iconView;
        final /* synthetic */ boolean $isCapsule;
        final /* synthetic */ TextView $numberView;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ GroupIconManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NotificationEntry notificationEntry, boolean z, CachingIconView cachingIconView, GroupIconManager groupIconManager, FrameLayout frameLayout, TextView textView, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$entry = notificationEntry;
            this.$isCapsule = z;
            this.$iconView = cachingIconView;
            this.this$0 = groupIconManager;
            this.$expandedPill = frameLayout;
            this.$numberView = textView;
            this.$finishCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$entry, this.$isCapsule, this.$iconView, this.this$0, this.$expandedPill, this.$numberView, this.$finishCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IconInfo iconInfo;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                OplusNotificationEntryEx ex = this.$entry.getEx();
                int i3 = (ex == null || !((OplusNotificationEntryExImpl) ex).useAppIconForSmallIcon()) ? 0 : 1;
                Drawable drawable = this.$isCapsule ? null : this.$iconView.getDrawable();
                GroupIconManager groupIconManager = this.this$0;
                NotificationEntry notificationEntry = this.$entry;
                if (i3 != 0) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(drawable);
                    this.I$0 = i3;
                    this.label = 1;
                    Object objAccess$loadUseAppIconInfo = GroupIconManager.access$loadUseAppIconInfo(groupIconManager, notificationEntry, drawable, this);
                    if (objAccess$loadUseAppIconInfo != coroutine_suspended) {
                        i = i3;
                        obj = objAccess$loadUseAppIconInfo;
                        iconInfo = (IconInfo) obj;
                    }
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(drawable);
                    this.I$0 = i3;
                    this.label = 2;
                    Object objAccess$loadSmallIconInfo = GroupIconManager.access$loadSmallIconInfo(groupIconManager, notificationEntry, drawable, this);
                    if (objAccess$loadSmallIconInfo != coroutine_suspended) {
                        i = i3;
                        obj = objAccess$loadSmallIconInfo;
                        iconInfo = (IconInfo) obj;
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
                iconInfo = (IconInfo) obj;
            } else {
                if (i2 != 2) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
                iconInfo = (IconInfo) obj;
            }
            if (iconInfo != null) {
                GroupIconManager groupIconManager2 = this.this$0;
                FrameLayout frameLayout = this.$expandedPill;
                TextView textView = this.$numberView;
                boolean z = this.$isCapsule;
                Function1 function1 = this.$finishCallback;
                groupIconManager2.cacheInfo = iconInfo;
                groupIconManager2.initPillBgAndNumberColor(frameLayout, iconInfo, textView);
                groupIconManager2.updateGroupBadgePillShadow(frameLayout, z, true, 1.0f);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    String hexString = Integer.toHexString(iconInfo.getLightColor());
                    String hexString2 = Integer.toHexString(iconInfo.getDarkColor());
                    String hexString3 = Integer.toHexString(iconInfo.getSeedColor());
                    boolean z2 = i != 0;
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("initEntryIconDrawable: set pill color:lightColor=", hexString, " darkColor=", hexString2, " seedColor=");
                    sbM.append(hexString3);
                    sbM.append(" useAppIcon=");
                    sbM.append(z2);
                    Log.d("SystemUi--Notification", "GroupIconManager-->".concat(sbM.toString()));
                }
                if (function1 != null) {
                    Boolean boolIsGraysIcon = iconInfo.isGraysIcon();
                    function1.invoke(Boxing.boxBoolean(boolIsGraysIcon != null ? boolIsGraysIcon.booleanValue() : false));
                }
            }
            return Unit.INSTANCE;
        }
    }

    public GroupIconManager(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, AppIconGroupColorManager appIconGroupColorManager, Lazy lazy) {
        this.context = context;
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.appIconGroupColorManager = appIconGroupColorManager;
        this.notificationMaterialColorEx = lazy;
        this.oplusContrastColorUtil = OplusContrastColorUtil.getInstance(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadSmallIconInfo(com.oplus.systemui.notification.row.oplusgroup.GroupIconManager r16, com.android.systemui.statusbar.notification.collection.NotificationEntry r17, android.graphics.drawable.Drawable r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.oplusgroup.GroupIconManager.access$loadSmallIconInfo(com.oplus.systemui.notification.row.oplusgroup.GroupIconManager, com.android.systemui.statusbar.notification.collection.NotificationEntry, android.graphics.drawable.Drawable, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadUseAppIconInfo(com.oplus.systemui.notification.row.oplusgroup.GroupIconManager r10, com.android.systemui.statusbar.notification.collection.NotificationEntry r11, android.graphics.drawable.Drawable r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r10.getClass()
            java.lang.String r0 = "initEntryIconDrawable: await appIcon task key="
            boolean r1 = r13 instanceof com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$loadUseAppIconInfo$1
            if (r1 == 0) goto L18
            r1 = r13
            com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$loadUseAppIconInfo$1 r1 = (com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$loadUseAppIconInfo$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.label = r2
            goto L1d
        L18:
            com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$loadUseAppIconInfo$1 r1 = new com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$loadUseAppIconInfo$1
            r1.<init>(r10, r13)
        L1d:
            java.lang.Object r13 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            java.lang.String r5 = "SystemUi--Notification"
            java.lang.String r6 = "Notification"
            r7 = 1
            java.lang.String r8 = "GroupIconManager-->"
            if (r3 == 0) goto L4b
            if (r3 != r7) goto L45
            java.lang.Object r10 = r1.L$3
            kotlinx.coroutines.Deferred r10 = (kotlinx.coroutines.Deferred) r10
            java.lang.Object r10 = r1.L$2
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r1.L$1
            android.graphics.drawable.Drawable r11 = (android.graphics.drawable.Drawable) r11
            java.lang.Object r11 = r1.L$0
            com.android.systemui.statusbar.notification.collection.NotificationEntry r11 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r11
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.util.concurrent.CancellationException -> Lb8
            goto L9c
        L45:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r4
        L4b:
            kotlin.ResultKt.throwOnFailure(r13)
            com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager r13 = r10.appIconGroupColorManager
            java.lang.String r13 = r13.buildKey(r11)
            com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager r10 = r10.appIconGroupColorManager     // Catch: java.util.concurrent.CancellationException -> L7a
            kotlinx.coroutines.Deferred r10 = r10.getOrCreateTask(r11, r12)     // Catch: java.util.concurrent.CancellationException -> L7a
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.util.concurrent.CancellationException -> L7a
            if (r3 == 0) goto L7c
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)     // Catch: java.util.concurrent.CancellationException -> L7a
            if (r3 == 0) goto L7c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> L7a
            r3.<init>(r0)     // Catch: java.util.concurrent.CancellationException -> L7a
            r3.append(r13)     // Catch: java.util.concurrent.CancellationException -> L7a
            java.lang.String r0 = r3.toString()     // Catch: java.util.concurrent.CancellationException -> L7a
            java.lang.String r0 = r8.concat(r0)     // Catch: java.util.concurrent.CancellationException -> L7a
            android.util.Log.d(r5, r0)     // Catch: java.util.concurrent.CancellationException -> L7a
            goto L7c
        L7a:
            r10 = r13
            goto Lb8
        L7c:
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.util.concurrent.CancellationException -> L7a
            r1.L$0 = r11     // Catch: java.util.concurrent.CancellationException -> L7a
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.util.concurrent.CancellationException -> L7a
            r1.L$1 = r11     // Catch: java.util.concurrent.CancellationException -> L7a
            r1.L$2 = r13     // Catch: java.util.concurrent.CancellationException -> L7a
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)     // Catch: java.util.concurrent.CancellationException -> L7a
            r1.L$3 = r11     // Catch: java.util.concurrent.CancellationException -> L7a
            r1.label = r7     // Catch: java.util.concurrent.CancellationException -> L7a
            java.lang.Object r10 = r10.await(r1)     // Catch: java.util.concurrent.CancellationException -> L7a
            if (r10 != r2) goto L99
            return r2
        L99:
            r9 = r13
            r13 = r10
            r10 = r9
        L9c:
            com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager$AppIconColorConfig r13 = (com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager.AppIconColorConfig) r13     // Catch: java.util.concurrent.CancellationException -> Lb8
            if (r13 != 0) goto La1
            goto Lc9
        La1:
            com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$IconInfo r11 = new com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$IconInfo     // Catch: java.util.concurrent.CancellationException -> Lb8
            int r12 = r13.getLightColor()     // Catch: java.util.concurrent.CancellationException -> Lb8
            int r0 = r13.getDarkColor()     // Catch: java.util.concurrent.CancellationException -> Lb8
            int r13 = r13.getSeedColor()     // Catch: java.util.concurrent.CancellationException -> Lb8
            r1 = 0
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)     // Catch: java.util.concurrent.CancellationException -> Lb8
            r11.<init>(r12, r0, r13, r1)     // Catch: java.util.concurrent.CancellationException -> Lb8
            return r11
        Lb8:
            boolean r11 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r11 == 0) goto Lc9
            boolean r11 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
            if (r11 == 0) goto Lc9
            java.lang.String r11 = "initEntryIconDrawable: cancel await appIcon task key="
            com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(r11, r10, r8, r5)
        Lc9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.oplusgroup.GroupIconManager.access$loadUseAppIconInfo(com.oplus.systemui.notification.row.oplusgroup.GroupIconManager, com.android.systemui.statusbar.notification.collection.NotificationEntry, android.graphics.drawable.Drawable, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static String getSmallIconKey(NotificationEntry notificationEntry) {
        String key = notificationEntry.getKey();
        Notification notification = notificationEntry.getSbn().getNotification();
        return key + ":small_icon:" + (notification != null ? notification.getSmallIcon() : null);
    }

    public final Integer getOriginalIconColor() {
        return this.originalIconColor;
    }

    public final void initEntryIconDrawable(NotificationEntry notificationEntry, CachingIconView cachingIconView, TextView textView, FrameLayout frameLayout, boolean z, Function1 function1) {
        Job job = this.lastJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.lastJob = BuildersKt.launch$default(this.scope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(notificationEntry, z, cachingIconView, this, frameLayout, textView, function1, null), 2);
    }

    public final void initPillBgAndNumberColor(FrameLayout frameLayout, IconInfo iconInfo, TextView textView) {
        NotificationBlurMode notificationBlurMode = (NotificationBlurMode) ((NotificationMaterialColorEx) this.notificationMaterialColorEx.get()).getBlurMode().getValue();
        boolean zIsNightMode = (notificationBlurMode == NotificationBlurMode.WALLPAPER_A || notificationBlurMode == NotificationBlurMode.WALLPAPER_B) ? false : OplusDarkModeUtil.isNightMode(this.context);
        Drawable background = frameLayout != null ? frameLayout.getBackground() : null;
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable == null) {
            return;
        }
        gradientDrawable.setColor(zIsNightMode ? iconInfo.getDarkColor() : iconInfo.getLightColor());
        if (textView != null) {
            if (zIsNightMode) {
                textView.setTextColor(-1);
                textView.setAlpha(0.9f);
            } else {
                textView.setTextColor(-16777216);
                textView.setAlpha(0.7f);
            }
        }
    }

    public final void setOriginalIconColor(Integer num) {
        this.originalIconColor = num;
    }

    public final void updateGroupBadgePillShadow(FrameLayout frameLayout, boolean z, boolean z2, float f) {
        if (frameLayout == null || z || !NotificationMaterialColorExImpl.Companion.isSupported(this.context) || ScrimUtil.isClassicAnimLevel()) {
            return;
        }
        if (!z2 && frameLayout.getElevation() > 0.0f) {
            ShadowUtils.clearShadow(frameLayout);
            return;
        }
        int i = (int) (12.0f * (f > 0.9f ? 1.0f : 0.0f));
        if (((int) frameLayout.getElevation()) == i) {
            return;
        }
        if (i == 0) {
            ShadowUtils.clearShadow(frameLayout);
        } else {
            ShadowUtils.setElevationToViewFromOPlusView(frameLayout, i, Color.argb(65, 0, 0, 0), 0, 0, 0, 20);
        }
    }

    public final void updatePillBgAndNumberColor(FrameLayout frameLayout, TextView textView, NotificationEntry notificationEntry) {
        OplusNotificationEntryEx ex = notificationEntry.getEx();
        if (ex == null || !((OplusNotificationEntryExImpl) ex).useAppIconForSmallIcon()) {
            IconInfo iconInfo = this.iconInfoMap.get(getSmallIconKey(notificationEntry));
            if (iconInfo != null) {
                initPillBgAndNumberColor(frameLayout, iconInfo, textView);
                return;
            }
            return;
        }
        AppIconGroupColorManager.AppIconColorConfig cached = this.appIconGroupColorManager.getCached(this.appIconGroupColorManager.buildKey(notificationEntry));
        IconInfo iconInfo2 = cached != null ? new IconInfo(cached.getLightColor(), cached.getDarkColor(), cached.getSeedColor(), Boolean.FALSE) : null;
        if (iconInfo2 == null) {
            iconInfo2 = this.cacheInfo;
        }
        if (iconInfo2 != null) {
            initPillBgAndNumberColor(frameLayout, iconInfo2, textView);
        }
    }
}
