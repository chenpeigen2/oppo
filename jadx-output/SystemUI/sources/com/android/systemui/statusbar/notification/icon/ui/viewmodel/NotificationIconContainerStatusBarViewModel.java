package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.content.res.Resources;
import android.graphics.Rect;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.icon.domain.interactor.StatusBarNotificationIconsInteractor;
import com.android.systemui.statusbar.phone.domain.interactor.DarkIconInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationIconContainerStatusBarViewModel extends FlowDumperImpl {
    private final Flow animationsEnabled;
    private final CoroutineContext bgContext;
    private final DarkIconInteractor darkIconInteractor;
    private final Flow icons;
    public final int maxIcons;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class IconColorsImpl implements NotificationIconColors {
        private final Collection<Rect> areas;
        public final int tint;

        public IconColorsImpl(int i, Collection<Rect> collection) {
            this.tint = i;
            this.areas = collection;
        }

        @Override // com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconColors
        public int getTint() {
            return this.tint;
        }

        @Override // com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconColors
        public int staticDrawableColor(Rect rect) {
            return DarkIconDispatcher.isInAreas(this.areas, rect) ? getTint() : DarkIconDispatcher.DEFAULT_ICON_TINT;
        }
    }

    public NotificationIconContainerStatusBarViewModel(CoroutineContext coroutineContext, DarkIconInteractor darkIconInteractor, DumpManager dumpManager, StatusBarNotificationIconsInteractor statusBarNotificationIconsInteractor, KeyguardInteractor keyguardInteractor, Resources resources, ShadeInteractor shadeInteractor) {
        super(dumpManager, null);
        this.bgContext = coroutineContext;
        this.darkIconInteractor = darkIconInteractor;
        this.maxIcons = resources.getInteger(R.integer.max_notif_static_icons);
        this.animationsEnabled = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.flowOn(FlowKt.combine(shadeInteractor.isShadeTouchable(), keyguardInteractor.isKeyguardShowing(), new NotificationIconContainerStatusBarViewModel$animationsEnabled$1(3, null)), coroutineContext)));
        Flow statusBarNotifs = statusBarNotificationIconsInteractor.getStatusBarNotifs();
        NotificationIconContainerStatusBarViewModel$special$$inlined$map$1 notificationIconContainerStatusBarViewModel$special$$inlined$map$1 = new NotificationIconContainerStatusBarViewModel$special$$inlined$map$1();
        notificationIconContainerStatusBarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = statusBarNotifs;
        notificationIconContainerStatusBarViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.icons = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.flowOn(notificationIconContainerStatusBarViewModel$special$$inlined$map$1, coroutineContext))), "icons");
    }

    public final Flow getAnimationsEnabled() {
        return this.animationsEnabled;
    }

    public final Flow getIcons() {
        return this.icons;
    }

    public final Flow iconColors(int i) {
        Flow flowDarkState = this.darkIconInteractor.darkState(i);
        NotificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1 notificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1 = new NotificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1();
        notificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1.$this_unsafeTransform$inlined = flowDarkState;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.flowOn(notificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1, this.bgContext)));
    }
}
