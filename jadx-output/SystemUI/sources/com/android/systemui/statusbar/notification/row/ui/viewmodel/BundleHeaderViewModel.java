package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.notifications.ui.composable.row.BundleHeader$Scenes;
import com.android.systemui.statusbar.notification.row.domain.interactor.BundleInteractor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BundleHeaderViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final String TAG = "BundleHeaderViewModel";
    private final MutableState backgroundDrawable$delegate;
    private final BundleInteractor interactor;
    private final ReadOnlyProperty previewIcons$delegate;
    private final String summaryText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        BundleHeaderViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BundleHeaderViewModel.class, "previewIcons", "getPreviewIcons()Ljava/util/List;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public BundleHeaderViewModel(BundleInteractor bundleInteractor) {
        super(3, null, false);
        this.interactor = bundleInteractor;
        this.summaryText = bundleInteractor.getSummaryText();
        this.previewIcons$delegate = hydratedStateOf(bundleInteractor.getPreviewIcons(), (Flow) CollectionsKt__CollectionsKt.emptyList()).provideDelegate(this, $$delegatedProperties[0]);
        this.backgroundDrawable$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    }

    public final Drawable getBackgroundDrawable() {
        return (Drawable) this.backgroundDrawable$delegate.getValue();
    }

    public final int getBundleIcon() {
        return this.interactor.getBundleIcon();
    }

    public final CoroutineScope getComposeScope() {
        return this.interactor.getComposeScope();
    }

    public final String getHeaderContentDescription() {
        return this.interactor.getHeaderContentDescription();
    }

    public final Integer getNumberOfChildren() {
        return this.interactor.getNumberOfChildren();
    }

    public final String getNumberOfChildrenContentDescription() {
        return this.interactor.getNumberOfChildrenContentDescription();
    }

    public final List<Drawable> getPreviewIcons() {
        return (List) this.previewIcons$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final MutableSceneTransitionLayoutState getState() {
        return this.interactor.getState();
    }

    public final String getSummaryText() {
        return this.summaryText;
    }

    public final int getTitleText() {
        return this.interactor.getTitleText();
    }

    public final void onHeaderClicked() {
        SceneKey collapsed;
        MutableSceneTransitionLayoutState state = getState();
        SceneKey currentScene = state != null ? state.getCurrentScene() : null;
        BundleHeader$Scenes bundleHeader$Scenes = BundleHeader$Scenes.INSTANCE;
        if (Intrinsics.areEqual(currentScene, bundleHeader$Scenes.getCollapsed())) {
            collapsed = bundleHeader$Scenes.getExpanded();
        } else {
            if (!Intrinsics.areEqual(currentScene, bundleHeader$Scenes.getExpanded())) {
                if (currentScene != null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Unknown Scene.");
                    return;
                }
                MutableSceneTransitionLayoutState state2 = getState();
                Log.e(TAG, "Unexpected scene: " + (state2 != null ? state2.getCurrentScene() : null));
                return;
            }
            collapsed = bundleHeader$Scenes.getCollapsed();
        }
        this.interactor.setTargetScene(collapsed);
    }

    public final void setBackgroundDrawable(Drawable drawable) {
        this.backgroundDrawable$delegate.setValue(drawable);
    }

    public final void setComposeScope(CoroutineScope coroutineScope) {
        this.interactor.setComposeScope(coroutineScope);
    }

    public final void setExpansionState(boolean z) {
        this.interactor.setExpansionState(z);
    }

    public final void setState(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState) {
        this.interactor.setState(mutableSceneTransitionLayoutState);
    }
}
