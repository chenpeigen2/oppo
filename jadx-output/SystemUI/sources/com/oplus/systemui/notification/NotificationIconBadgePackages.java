package com.oplus.systemui.notification;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.util.Set;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationIconBadgePackages extends AbstractObserver {
    public static final String SETTINGS_SYSTEMUI_ICON_BADGE_PACKAGES = "systemui_icon_badge_packages";
    private static final String TAG = "NotificationIconBadgePackages";
    private volatile Set<String> cachedPackages;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new NotificationIconBadgePackages$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final NotificationIconBadgePackages getInstance() {
            return (NotificationIconBadgePackages) NotificationIconBadgePackages.instance$delegate.getValue();
        }
    }

    public static NotificationIconBadgePackages $r8$lambda$9rcGgBXjabkAYpgJvnFGMmXbs2Q() {
        NotificationIconBadgePackages notificationIconBadgePackages = new NotificationIconBadgePackages();
        notificationIconBadgePackages.cachedPackages = SetsKt__SetsKt.emptySet();
        return notificationIconBadgePackages;
    }

    public static final NotificationIconBadgePackages getInstance() {
        return Companion.getInstance();
    }

    public final boolean contains(String str) {
        FeatureOption.INSTANCE.getClass();
        return (FeatureOption.isExpRegion() || str == null || !this.cachedPackages.contains(str)) ? false : true;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Handler getHandler() {
        return SystemUIThreadUtil.getWorkHandler();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return SETTINGS_SYSTEMUI_ICON_BADGE_PACKAGES;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Context context = getContext();
        if (context != null) {
            reloadFromSettings(context);
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        reloadFromSettings(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reloadFromSettings(android.content.Context r7) {
        /*
            r6 = this;
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r0 == 0) goto Lc
            return
        Lc:
            android.content.ContentResolver r7 = r7.getContentResolver()
            java.lang.String r0 = "systemui_icon_badge_packages"
            java.lang.String r7 = android.provider.Settings.Global.getString(r7, r0)
            r0 = 0
            if (r7 == 0) goto L83
            boolean r1 = kotlin.text.StringsKt__StringsKt.isBlank(r7)
            if (r1 == 0) goto L21
            goto L83
        L21:
            r1 = 1
            char[] r1 = new char[r1]
            r2 = 44
            r3 = 0
            r1[r3] = r2
            r2 = 6
            java.util.List r7 = kotlin.text.StringsKt__StringsKt.split$default(r7, r1, r2)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r7, r2)
            r1.<init>(r2)
            java.util.Iterator r7 = r7.iterator()
        L3f:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L57
            java.lang.Object r2 = r7.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.CharSequence r2 = kotlin.text.StringsKt__StringsKt.trim(r2)
            java.lang.String r2 = r2.toString()
            r1.add(r2)
            goto L3f
        L57:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r2 = r1.size()
        L60:
            if (r3 >= r2) goto L75
            java.lang.Object r4 = r1.get(r3)
            int r3 = r3 + 1
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 <= 0) goto L60
            r7.add(r4)
            goto L60
        L75:
            java.util.Set r7 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r7)
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L83
            goto L84
        L83:
            r7 = r0
        L84:
            if (r7 != 0) goto L8a
            java.util.Set r7 = kotlin.collections.SetsKt__SetsKt.emptySet()
        L8a:
            r6.cachedPackages = r7
            java.util.Set<java.lang.String> r6 = r6.cachedPackages
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "reloadFromSettings packages="
            r7.<init>(r1)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 8
            java.lang.String r1 = "Notification"
            java.lang.String r2 = "NotificationIconBadgePackages"
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r2, r6, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.NotificationIconBadgePackages.reloadFromSettings(android.content.Context):void");
    }
}
