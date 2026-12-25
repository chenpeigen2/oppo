package com.android.systemui.qs.tiles.dialog;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsViewModel implements TileDetailsViewModel {
    private final AccessPointController accessPointController;
    private final InternetDetailsContentManager.Factory contentManagerFactory;
    private final Lazy internetDetailsContentManager$delegate;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    public final boolean requiresAsyncLoading;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        InternetDetailsViewModel create();
    }

    public InternetDetailsViewModel(AccessPointController accessPointController, InternetDetailsContentManager.Factory factory, QSTileIntentUserInputHandler qSTileIntentUserInputHandler) {
        this.accessPointController = accessPointController;
        this.contentManagerFactory = factory;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        InternetDetailsViewModel$$ExternalSyntheticLambda0 internetDetailsViewModel$$ExternalSyntheticLambda0 = new InternetDetailsViewModel$$ExternalSyntheticLambda0();
        internetDetailsViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.internetDetailsContentManager$delegate = LazyKt__LazyJVMKt.lazy(internetDetailsViewModel$$ExternalSyntheticLambda0);
        this.requiresAsyncLoading = true;
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final void clickOnSettingsButton() {
        this.qsTileIntentUserActionHandler.handle((Expandable) null, new Intent("android.settings.WIFI_SETTINGS"), false);
    }

    public final InternetDetailsContentManager getInternetDetailsContentManager() {
        return (InternetDetailsContentManager) this.internetDetailsContentManager$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public boolean getRequiresAsyncLoading() {
        return this.requiresAsyncLoading;
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public String getSubTitle() {
        return getInternetDetailsContentManager().getSubTitle();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public String getTitle() {
        return getInternetDetailsContentManager().getTitle();
    }
}
