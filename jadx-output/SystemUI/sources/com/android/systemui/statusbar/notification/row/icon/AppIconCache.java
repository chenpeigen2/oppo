package com.android.systemui.statusbar.notification.row.icon;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.launcher3.icons.BitmapInfo;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.notification.collection.NotifCollectionCache;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AppIconCache implements Dumpable {
    private final NotifCollectionCache bitmapInfoCache;
    private final NotifCollectionCache drawableCache;

    /* renamed from: $r8$lambda$Z8-L1i3os9Gzs1mx_sxxP1i_KPE, reason: not valid java name */
    public static Drawable m6756$r8$lambda$Z8L1i3os9Gzs1mx_sxxP1i_KPE(AppIconCache appIconCache, String str, UserHandle userHandle, Function1 function1, Function0 function0) {
        String strCreateKey = createKey(str, userHandle, "SHARED");
        NotifCollectionCache notifCollectionCache = appIconCache.bitmapInfoCache;
        AppIconCache$$ExternalSyntheticLambda3 appIconCache$$ExternalSyntheticLambda3 = new AppIconCache$$ExternalSyntheticLambda3();
        appIconCache$$ExternalSyntheticLambda3.f$0 = function0;
        VarHandle.storeStoreFence();
        return (Drawable) function1.invoke((BitmapInfo) notifCollectionCache.getOrFetch(strCreateKey, appIconCache$$ExternalSyntheticLambda3));
    }

    public AppIconCache(SystemClock systemClock) {
        this.bitmapInfoCache = new NotifCollectionCache(systemClock);
        this.drawableCache = new NotifCollectionCache(systemClock);
    }

    public static String createKey(String str, UserHandle userHandle, String str2) {
        return str + "|" + (userHandle != null ? Integer.valueOf(userHandle.getIdentifier()) : null) + "|" + str2;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.append("BitmapInfo cache information").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        printWriterAsIndenting.increaseIndent();
        try {
            this.bitmapInfoCache.dump(printWriterAsIndenting, strArr);
            printWriterAsIndenting.decreaseIndent();
            printWriterAsIndenting.append("Drawable cache information").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            printWriterAsIndenting.increaseIndent();
            try {
                this.drawableCache.dump(printWriterAsIndenting, strArr);
            } finally {
            }
        } finally {
        }
    }

    public final Drawable getOrFetchAppIcon(String str, UserHandle userHandle, String str2, Function1 function1, Function0 function0) {
        String strCreateKey = createKey(str, userHandle, str2);
        NotifCollectionCache notifCollectionCache = this.drawableCache;
        AppIconCache$$ExternalSyntheticLambda0 appIconCache$$ExternalSyntheticLambda0 = new AppIconCache$$ExternalSyntheticLambda0();
        appIconCache$$ExternalSyntheticLambda0.f$0 = this;
        appIconCache$$ExternalSyntheticLambda0.f$1 = str;
        appIconCache$$ExternalSyntheticLambda0.f$2 = userHandle;
        appIconCache$$ExternalSyntheticLambda0.f$3 = function1;
        appIconCache$$ExternalSyntheticLambda0.f$4 = function0;
        VarHandle.storeStoreFence();
        return (Drawable) notifCollectionCache.getOrFetch(strCreateKey, appIconCache$$ExternalSyntheticLambda0);
    }

    public final void purgeCache(Collection<String> collection) {
        NotifCollectionCache notifCollectionCache = this.bitmapInfoCache;
        AppIconCache$$ExternalSyntheticLambda1 appIconCache$$ExternalSyntheticLambda1 = new AppIconCache$$ExternalSyntheticLambda1(0);
        appIconCache$$ExternalSyntheticLambda1.f$0 = collection;
        appIconCache$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        notifCollectionCache.purgeUnless(appIconCache$$ExternalSyntheticLambda1);
        NotifCollectionCache notifCollectionCache2 = this.drawableCache;
        AppIconCache$$ExternalSyntheticLambda1 appIconCache$$ExternalSyntheticLambda12 = new AppIconCache$$ExternalSyntheticLambda1(1);
        appIconCache$$ExternalSyntheticLambda12.f$0 = collection;
        appIconCache$$ExternalSyntheticLambda12.f$1 = this;
        VarHandle.storeStoreFence();
        notifCollectionCache2.purgeUnless(appIconCache$$ExternalSyntheticLambda12);
    }
}
