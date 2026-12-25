package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.internal.app.MediaRouteChooserContentManager;
import com.android.internal.app.MediaRouteControllerContentManager;
import com.android.internal.app.MediaRouteDialogPresenter;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CastDetailsViewModel implements MediaRouteChooserContentManager.Delegate, MediaRouteControllerContentManager.Delegate, TileDetailsViewModel {
    public static final String CHOOSER_VIEW_TEST_TAG = "CastChooserView";
    public static final String CONTROLLER_VIEW_TEST_TAG = "CastControllerView";
    public static final Companion Companion = new Companion();
    private final Context context;
    private final MutableState detailsViewSubTitle$delegate;
    private final MutableState detailsViewTitle$delegate;
    private final MutableState deviceIcon$delegate;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    public final int routeTypes;
    private final MutableState viewUpdateKey$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        CastDetailsViewModel create(Context context, int i);
    }

    public CastDetailsViewModel(QSTileIntentUserInputHandler qSTileIntentUserInputHandler, Context context, int i) {
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.context = context;
        this.routeTypes = i;
        this.detailsViewTitle$delegate = SnapshotStateKt.mutableStateOf(context.getString(R.string.quick_settings_cast_detail_title), SnapshotStateKt.structuralEqualityPolicy());
        this.detailsViewSubTitle$delegate = SnapshotStateKt.mutableStateOf(MediaRouteDialogPresenter.shouldShowChooserDialog(context, i) ? context.getString(R.string.quick_settings_cast_detail_subtitle) : "", SnapshotStateKt.structuralEqualityPolicy());
        this.deviceIcon$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.viewUpdateKey$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    }

    private final String getDetailsViewSubTitle() {
        return (String) this.detailsViewSubTitle$delegate.getValue();
    }

    private final String getDetailsViewTitle() {
        return (String) this.detailsViewTitle$delegate.getValue();
    }

    private final void setDetailsViewSubTitle(String str) {
        this.detailsViewSubTitle$delegate.setValue(str);
    }

    private final void setDetailsViewTitle(String str) {
        this.detailsViewTitle$delegate.setValue(str);
    }

    private final void setViewUpdateKey(boolean z) {
        this.viewUpdateKey$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final void clickOnSettingsButton() {
        this.qsTileIntentUserActionHandler.handle((Expandable) null, new Intent("android.settings.CAST_SETTINGS"), false);
    }

    public final MediaRouteChooserContentManager createChooserContentManager() {
        MediaRouteChooserContentManager mediaRouteChooserContentManager = new MediaRouteChooserContentManager(this.context, this);
        mediaRouteChooserContentManager.setRouteTypes(this.routeTypes);
        return mediaRouteChooserContentManager;
    }

    public final MediaRouteControllerContentManager createControllerContentManager() {
        return new MediaRouteControllerContentManager(this.context, this);
    }

    public final void dismissView() {
        setViewUpdateKey(!getViewUpdateKey());
    }

    public final Drawable getDeviceIcon() {
        return (Drawable) this.deviceIcon$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public String getSubTitle() {
        return getDetailsViewSubTitle();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public String getTitle() {
        return getDetailsViewTitle();
    }

    public final boolean getViewUpdateKey() {
        return ((Boolean) this.viewUpdateKey$delegate.getValue()).booleanValue();
    }

    public final void setDeviceIcon(Drawable drawable) {
        this.deviceIcon$delegate.setValue(drawable);
    }

    public void setMediaRouteDeviceIcon(Drawable drawable) {
        setDeviceIcon(drawable);
    }

    public final void setMediaRouteDeviceSubTitle(CharSequence charSequence) {
        setDetailsViewSubTitle(String.valueOf(charSequence));
    }

    public void setMediaRouteDeviceTitle(CharSequence charSequence) {
        setDetailsViewTitle(String.valueOf(charSequence));
    }

    public final boolean showProgressBarWhenEmpty() {
        return false;
    }
}
