package com.oplus.systemui.statusbar.icon.domain;

import com.android.systemui.statusbar.notification.icon.domain.interactor.StatusBarNotificationIconsInteractor;
import com.oplus.systemui.statusbar.icon.data.OplusNotificationIconAreaRepository;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationIconAreaInteractor {
    public static final Companion Companion = new Companion();
    private MutableStateFlow maxIconSize;
    private final Flow notificationIconAreaType;
    private final Flow notificationNum;
    private final Flow oplusStatusBarNotifs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusNotificationIconAreaInteractor(StatusBarNotificationIconsInteractor statusBarNotificationIconsInteractor, OplusNotificationIconAreaRepository oplusNotificationIconAreaRepository) {
        Flow statusBarNotifs = statusBarNotificationIconsInteractor.getStatusBarNotifs();
        OplusNotificationIconAreaInteractor$special$$inlined$map$1 oplusNotificationIconAreaInteractor$special$$inlined$map$1 = new OplusNotificationIconAreaInteractor$special$$inlined$map$1();
        oplusNotificationIconAreaInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = statusBarNotifs;
        VarHandle.storeStoreFence();
        this.oplusStatusBarNotifs = oplusNotificationIconAreaInteractor$special$$inlined$map$1;
        Flow statusBarNotifs2 = statusBarNotificationIconsInteractor.getStatusBarNotifs();
        OplusNotificationIconAreaInteractor$special$$inlined$map$2 oplusNotificationIconAreaInteractor$special$$inlined$map$2 = new OplusNotificationIconAreaInteractor$special$$inlined$map$2();
        oplusNotificationIconAreaInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = statusBarNotifs2;
        oplusNotificationIconAreaInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.notificationNum = oplusNotificationIconAreaInteractor$special$$inlined$map$2;
        this.notificationIconAreaType = oplusNotificationIconAreaRepository.getNotificationIconAreaType();
        FlavorTwoFeatureOption.INSTANCE.getClass();
        this.maxIconSize = StateFlowKt.MutableStateFlow(Integer.valueOf(FlavorTwoFeatureOption.isFlavorTwoDevice() ? 999 : 5));
    }

    public final MutableStateFlow getMaxIconSize() {
        return this.maxIconSize;
    }

    public final Flow getNotificationIconAreaType() {
        return this.notificationIconAreaType;
    }

    public final Flow getNotificationNum() {
        return this.notificationNum;
    }

    public final Flow getOplusStatusBarNotifs() {
        return this.oplusStatusBarNotifs;
    }

    public final void setMaxIconSize(MutableStateFlow mutableStateFlow) {
        this.maxIconSize = mutableStateFlow;
    }
}
