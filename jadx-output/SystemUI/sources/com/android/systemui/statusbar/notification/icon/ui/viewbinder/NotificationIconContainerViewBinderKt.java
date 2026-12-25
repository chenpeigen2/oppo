package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationIconContainerViewBinderKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinderKt$iconViewStoreBy$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements NotificationIconContainerViewBinder.IconViewStore {
        public /* synthetic */ Function1 $block;
        public /* synthetic */ NotifPipeline $this_iconViewStoreBy;

        @Override // com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore
        public final StatusBarIconView iconView(String str) {
            IconPack icons;
            IconPack icons2;
            Function1 function1 = this.$block;
            NotifPipeline notifPipeline = this.$this_iconViewStoreBy;
            if (notifPipeline.getBundleEntry(str) != null) {
                BundleEntry bundleEntry = notifPipeline.getBundleEntry(str);
                if (bundleEntry == null || (icons2 = bundleEntry.getIcons()) == null) {
                    return null;
                }
                return (StatusBarIconView) function1.invoke(icons2);
            }
            NotificationEntry entry = notifPipeline.getEntry(str);
            if (entry == null || (icons = entry.getIcons()) == null) {
                return null;
            }
            return (StatusBarIconView) function1.invoke(icons);
        }
    }

    public static final NotificationIconContainerViewBinder.IconViewStore iconViewStoreBy(NotifPipeline notifPipeline, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_iconViewStoreBy = notifPipeline;
        anonymousClass1.$block = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
