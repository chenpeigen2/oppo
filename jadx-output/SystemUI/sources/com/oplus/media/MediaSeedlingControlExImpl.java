package com.oplus.media;

import android.content.Context;
import android.view.MotionEvent;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.MediaSeedlingControlEx;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.android.systemui.statusbar.notification.stack.OplusNotificationSectionsManagerEx;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowControllerManager;
import com.oplus.systemui.statusbar.seeding.Listener;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MediaSeedlingControlExImpl extends MediaSeedlingControlEx implements Listener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaSeedlingControlExImpl";
    private final Context ctx;
    private final OplusCustomRowControllerManager customRowManager;
    public boolean isFluidLoaded;
    private final Lazy isSupportFluidFeature$delegate;
    public volatile boolean mediaControllerSetting = true;
    private final OplusNotificationSectionsManagerEx notificationSectionsManagerEx;
    private SeedlingPlugin plugin;
    private final SeedlingPluginManager seedlingPluginManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public MediaSeedlingControlExImpl(Context context, SeedlingPluginManager seedlingPluginManager, OplusCustomRowControllerManager oplusCustomRowControllerManager, OplusNotificationSectionsManagerEx oplusNotificationSectionsManagerEx) {
        this.ctx = context;
        this.seedlingPluginManager = seedlingPluginManager;
        this.customRowManager = oplusCustomRowControllerManager;
        this.notificationSectionsManagerEx = oplusNotificationSectionsManagerEx;
        seedlingPluginManager.addCallback(this);
        this.isSupportFluidFeature$delegate = LazyKt__LazyJVMKt.lazy(new MediaSeedlingControlExImpl$$ExternalSyntheticLambda0());
    }

    @Override // com.android.systemui.media.MediaSeedlingControlEx
    public boolean hasVisibleOplusSeedlingCard(MediaHierarchyManager mediaHierarchyManager) {
        boolean zHasSeedlingCard = this.notificationSectionsManagerEx.hasSeedlingCard();
        boolean allowMediaPlayerOnLockScreen = mediaHierarchyManager.getAllowMediaPlayerOnLockScreen();
        OplusNotificationLogger.logMediaSeedling(TAG, "hasSeedlingCard: " + zHasSeedlingCard + ", allowMediaPlayerOnLockScreen: " + allowMediaPlayerOnLockScreen);
        return zHasSeedlingCard && allowMediaPlayerOnLockScreen;
    }

    @Override // com.android.systemui.media.MediaSeedlingControlEx
    public final boolean isSupportMediaSeedlingByFeature() {
        boolean zBooleanValue = ((Boolean) this.isSupportFluidFeature$delegate.getValue()).booleanValue();
        QSFeatureOption qSFeatureOption = QSFeatureOption.INSTANCE;
        OplusNotificationLogger.logMediaSeedling(TAG, "isSupportFluidFeature: " + zBooleanValue + ", disableMediaSeedlingFeature: " + qSFeatureOption.getDisableMediaSeedlingFeature());
        return !qSFeatureOption.getDisableMediaSeedlingFeature() && ((Boolean) this.isSupportFluidFeature$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.media.MediaSeedlingControlEx
    public final boolean isSupportMediaSeedlingOnNotification() {
        boolean z = FeatureOption.isFullLiveAlertDevice() ? this.isFluidLoaded : FeatureOption.isLiteLiveAlertDevice();
        boolean zBooleanValue = ((Boolean) this.isSupportFluidFeature$delegate.getValue()).booleanValue();
        boolean z2 = this.isFluidLoaded;
        QSFeatureOption qSFeatureOption = QSFeatureOption.INSTANCE;
        boolean disableMediaSeedlingFeature = qSFeatureOption.getDisableMediaSeedlingFeature();
        FeatureOption.INSTANCE.getClass();
        boolean zIsExpRegion = FeatureOption.isExpRegion();
        boolean z3 = this.mediaControllerSetting;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("isSupportFluidFeature: ", ", isFluidLoaded: ", ", isFluidReady: ", zBooleanValue, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", disableMediaSeedlingFeature: ", ", isExpRegion: ", sbM, z, disableMediaSeedlingFeature);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, zIsExpRegion, ", mediaControllerSetting: ", z3), null, 8);
        return !qSFeatureOption.getDisableMediaSeedlingFeature() && ((Boolean) this.isSupportFluidFeature$delegate.getValue()).booleanValue() && z && this.mediaControllerSetting && !qSFeatureOption.getDisableNotificationMediaSeedlingFeature();
    }

    @Override // com.oplus.systemui.statusbar.seeding.Listener
    public /* bridge */ /* synthetic */ void onDispatchTouchEvent(MotionEvent motionEvent) {
        super.onDispatchTouchEvent(motionEvent);
    }

    @Override // com.oplus.systemui.statusbar.seeding.Listener
    public void onPluginAdded(SeedlingPlugin seedlingPlugin, Context context) {
        this.plugin = seedlingPlugin;
        this.isFluidLoaded = seedlingPlugin != null;
    }

    @Override // com.oplus.systemui.statusbar.seeding.Listener
    public void onPluginRemove(SeedlingPlugin seedlingPlugin) {
        this.plugin = null;
    }

    @Override // com.android.systemui.media.MediaSeedlingControlEx
    public void setMediaControllerSetting(boolean z) {
        this.mediaControllerSetting = z;
    }

    @Override // com.android.systemui.media.MediaSeedlingControlEx
    public void setMediaSeedlingItemRowVisibility(boolean z) {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setMediaSeedlingItemRowVisibility: ", z), null, 8);
        this.customRowManager.setMediaControllerVisibility(z);
    }
}
