package com.android.systemui.statusbar.quickactions.media.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.statusbar.quickactions.media.domain.interactor.MediaControlChipInteractor;
import com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel;
import com.android.systemui.statusbar.quickactions.media.ui.viewmodel.MediaControlPopupViewModel;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel;
import com.android.systemui.statusbar.quickactions.shared.model.ChipContent;
import com.android.systemui.statusbar.quickactions.shared.model.ChipIcon;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaControlChipViewModel extends HydratedActivatable implements StatusBarPopupChipViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Context applicationContext;
    private final ReadOnlyProperty chip$delegate;
    private final MediaControlPopupViewModel.Factory popupViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        MediaControlChipViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MediaControlChipViewModel.class, "chip", "getChip()Lcom/android/systemui/statusbar/quickactions/shared/model/QuickActionChipModel;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public MediaControlChipViewModel(Context context, MediaControlChipInteractor mediaControlChipInteractor, MediaControlPopupViewModel.Factory factory) {
        super(3, null, false);
        this.applicationContext = context;
        this.popupViewModelFactory = factory;
        StateFlow mediaControlChipModel = mediaControlChipInteractor.getMediaControlChipModel();
        MediaControlChipViewModel$special$$inlined$map$1 mediaControlChipViewModel$special$$inlined$map$1 = new MediaControlChipViewModel$special$$inlined$map$1();
        mediaControlChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = mediaControlChipModel;
        mediaControlChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chip$delegate = hydratedStateOf((Flow) mediaControlChipViewModel$special$$inlined$map$1, (MediaControlChipViewModel$special$$inlined$map$1) new QuickActionChipModel.Hidden(QuickActionChipId.MediaControl.INSTANCE, true)).provideDelegate(this, $$delegatedProperties[0]);
    }

    public static final QuickActionChipModel access$toPopupChipModel(MediaControlChipViewModel mediaControlChipViewModel, MediaControlChipModel mediaControlChipModel) {
        CharSequence songName;
        Drawable icon;
        Runnable action;
        ChipIcon chipIcon;
        Drawable drawableNewDrawable;
        Drawable drawableMutate;
        if (mediaControlChipModel == null || (songName = mediaControlChipModel.getSongName()) == null || songName.length() == 0) {
            return new QuickActionChipModel.Hidden(QuickActionChipId.MediaControl.INSTANCE, true);
        }
        String appName = mediaControlChipModel.getAppName();
        Icon.Resource resource = new Icon.Resource(R.drawable.ic_music_visualizer, appName != null ? new ContentDescription.Loaded(appName) : null);
        QuickActionChipId.MediaControl mediaControl = QuickActionChipId.MediaControl.INSTANCE;
        MediaAction playOrPause = mediaControlChipModel.getPlayOrPause();
        if (playOrPause == null || (icon = playOrPause.getIcon()) == null || (action = playOrPause.getAction()) == null) {
            chipIcon = mediaControlChipViewModel.getDefaultIcon(mediaControlChipModel);
        } else {
            Drawable.ConstantState constantState = icon.getConstantState();
            if (constantState != null && (drawableNewDrawable = constantState.newDrawable()) != null && (drawableMutate = drawableNewDrawable.mutate()) != null) {
                icon = drawableMutate;
            }
            Icon.Loaded loaded = new Icon.Loaded(icon, new ContentDescription.Loaded(String.valueOf(playOrPause.getContentDescription())), (Integer) null, 12);
            MediaControlChipViewModel$$ExternalSyntheticLambda0 mediaControlChipViewModel$$ExternalSyntheticLambda0 = new MediaControlChipViewModel$$ExternalSyntheticLambda0();
            mediaControlChipViewModel$$ExternalSyntheticLambda0.f$0 = action;
            VarHandle.storeStoreFence();
            chipIcon = new ChipIcon(loaded, mediaControlChipViewModel$$ExternalSyntheticLambda0, true);
        }
        return new QuickActionChipModel.PopupChip(mediaControl, CollectionsKt__CollectionsJVMKt.listOf(chipIcon), new ChipContent.IconOnly(resource), null, null, mediaControlChipViewModel.popupViewModelFactory, 120);
    }

    @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel
    public QuickActionChipModel getChip() {
        return (QuickActionChipModel) this.chip$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ChipIcon getDefaultIcon(MediaControlChipModel mediaControlChipModel) {
        Icon appIcon;
        Drawable drawableLoadDrawable;
        String appName = mediaControlChipModel.getAppName();
        ContentDescription.Loaded loaded = appName != null ? new ContentDescription.Loaded(appName) : null;
        if (mediaControlChipModel instanceof MediaControlChipModel.Legacy) {
            android.graphics.drawable.Icon appIcon2 = ((MediaControlChipModel.Legacy) mediaControlChipModel).getAppIcon();
            appIcon = (appIcon2 == null || (drawableLoadDrawable = appIcon2.loadDrawable(this.applicationContext)) == null) ? new Icon.Resource(android.R.drawable.ic_contact_picture_180_holo_light, loaded) : new Icon.Loaded(drawableLoadDrawable, loaded, (Integer) null, 12);
        } else {
            if (!(mediaControlChipModel instanceof MediaControlChipModel.Compose)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            appIcon = ((MediaControlChipModel.Compose) mediaControlChipModel).getAppIcon();
        }
        return new ChipIcon(appIcon);
    }
}
