package com.oplus.systemui.statusbar.notification.collection.render;

import android.content.Context;
import android.os.Handler;
import android.util.ArraySet;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.util.time.SystemClock;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeViewDifferExImpl extends ShadeViewDifferEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VisualStabilityHelperImpl";
    private final SystemClock clock;
    private final Context context;
    private final Lazy lockScreenExtStateController;
    private final Set<Runnable> mAppUpdateListeners = new ArraySet();
    private final Lazy mMainHandler;
    private final VisualStabilityProvider mVisualStabilityProvider;
    private final NotificationPanelViewController panel;
    private final kotlin.Lazy pkgList$delegate;
    private final Lazy statusBarStateController;
    private final kotlin.Lazy windowManager$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.collection.render.ShadeViewDifferExImpl$notifyAppUpdateListener$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ShadeViewDifferExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = this.this$0.mAppUpdateListeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }

    public static WindowManager $r8$lambda$TZEg0eD0nvqMSxWwvZzCxMWFuyI(ShadeViewDifferExImpl shadeViewDifferExImpl) {
        return (WindowManager) shadeViewDifferExImpl.context.getSystemService("window");
    }

    public ShadeViewDifferExImpl(VisualStabilityProvider visualStabilityProvider, Lazy lazy, SystemClock systemClock, Context context, NotificationPanelViewController notificationPanelViewController, Lazy lazy2, Lazy lazy3) {
        this.mVisualStabilityProvider = visualStabilityProvider;
        this.mMainHandler = lazy;
        this.clock = systemClock;
        this.context = context;
        this.panel = notificationPanelViewController;
        this.lockScreenExtStateController = lazy2;
        this.statusBarStateController = lazy3;
        ShadeViewDifferExImpl$$ExternalSyntheticLambda0 shadeViewDifferExImpl$$ExternalSyntheticLambda0 = new ShadeViewDifferExImpl$$ExternalSyntheticLambda0(0);
        shadeViewDifferExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.pkgList$delegate = LazyKt__LazyJVMKt.lazy(shadeViewDifferExImpl$$ExternalSyntheticLambda0);
        ShadeViewDifferExImpl$$ExternalSyntheticLambda0 shadeViewDifferExImpl$$ExternalSyntheticLambda02 = new ShadeViewDifferExImpl$$ExternalSyntheticLambda0(1);
        shadeViewDifferExImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowManager$delegate = LazyKt__LazyJVMKt.lazy(shadeViewDifferExImpl$$ExternalSyntheticLambda02);
    }

    private final String[] getPkgList() {
        return (String[]) this.pkgList$delegate.getValue();
    }

    private final WindowManager getWindowManager() {
        return (WindowManager) this.windowManager$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx
    public void addAppUpdateListener(Runnable runnable) {
        this.mAppUpdateListeners.add(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    @Override // com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void checkNodeVisibility(boolean r19, android.view.View r20) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.collection.render.ShadeViewDifferExImpl.checkNodeVisibility(boolean, android.view.View):void");
    }

    public final int expectKeepGoneVisibility(boolean z) {
        if (z) {
            return 8;
        }
        return (((StatusBarStateController) this.statusBarStateController.get()).getState() == 0 || ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).isStackState() || ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).isLockScreenNtfCenterState()) ? 0 : 4;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx
    public final boolean isReorderingAllowed() {
        return this.mVisualStabilityProvider.isReorderingAllowed;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx
    public boolean isSupportToFirst(View view) {
        if (view instanceof ExpandableNotificationRow) {
            return ArraysKt___ArraysKt.contains(getPkgList(), ((ExpandableNotificationRow) view).getEntry().getSbn().getPackageName());
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx
    public final void notifyAppUpdateListener() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "VisualStabilityHelperImpl-->updateNotifyView");
        }
        Handler handler = (Handler) this.mMainHandler.get();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx
    public void removeAppUpdateListener(Runnable runnable) {
        this.mAppUpdateListeners.remove(runnable);
    }
}
