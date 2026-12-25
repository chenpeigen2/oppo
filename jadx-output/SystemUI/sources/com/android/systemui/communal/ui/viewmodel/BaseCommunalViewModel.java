package com.android.systemui.communal.ui.viewmodel;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.EditModeState;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import dagger.Lazy;
import java.util.Map;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BaseCommunalViewModel {
    private final MutableStateFlow _addingWidgetDragAction;
    private final MutableStateFlow _isNestedScrolling;
    private final MutableStateFlow _isTouchConsumed;
    private final StateFlow addingWidgetDragAction;
    private final CommunalInteractor communalInteractor;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final Flow currentPopup;
    private final StateFlow currentScene;
    public int currentScrollIndex;
    public int currentScrollOffset;
    private final Flow glanceableTouchAvailable;
    private final Flow isCommunalContentFlowFrozen;
    private final Flow isCommunalContentVisible;
    private final Flow isEmptyState;
    private final Flow isFocusable;
    private final Flow isNestedScrolling;
    private final Flow isTouchConsumed;
    private final MediaCarouselController mediaCarouselController;
    private final Lazy mediaCarouselInteractorLazy;
    private final MediaHost mediaHost;
    private final MediaViewModel.Factory mediaViewModelFactory;
    private final StateFlow reorderingWidgets;
    private final StateFlow selectedKey;

    public BaseCommunalViewModel(CommunalSceneInteractor communalSceneInteractor, CommunalInteractor communalInteractor, MediaHost mediaHost, MediaCarouselController mediaCarouselController, MediaViewModel.Factory factory, Lazy lazy) {
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalInteractor = communalInteractor;
        this.mediaHost = mediaHost;
        this.mediaCarouselController = mediaCarouselController;
        this.mediaViewModelFactory = factory;
        this.mediaCarouselInteractorLazy = lazy;
        this.currentScene = communalSceneInteractor.getCurrentScene();
        Boolean bool = Boolean.FALSE;
        this.isCommunalContentVisible = StateFlowKt.MutableStateFlow(bool);
        this.isFocusable = StateFlowKt.MutableStateFlow(bool);
        this.reorderingWidgets = StateFlowKt.MutableStateFlow(bool);
        this.selectedKey = communalInteractor.getSelectedKey();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isTouchConsumed = MutableStateFlow;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.isTouchConsumed = stateFlowAsStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isNestedScrolling = MutableStateFlow2;
        StateFlow stateFlowAsStateFlow2 = FlowKt.asStateFlow(MutableStateFlow2);
        this.isNestedScrolling = stateFlowAsStateFlow2;
        this.glanceableTouchAvailable = BooleanFlowOperators.anyOf(BooleanFlowOperators.not(stateFlowAsStateFlow), stateFlowAsStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._addingWidgetDragAction = MutableStateFlow3;
        this.addingWidgetDragAction = FlowKt.asStateFlow(MutableStateFlow3);
        this.isCommunalContentFlowFrozen = FlowKt.flowOf(bool);
        this.currentPopup = FlowKt.flowOf((Object) null);
        this.isEmptyState = FlowKt.flowOf(bool);
    }

    public static /* synthetic */ void changeScene$default(BaseCommunalViewModel baseCommunalViewModel, SceneKey sceneKey, String str, TransitionKey transitionKey, int i) {
        if ((i & 4) != 0) {
            transitionKey = null;
        }
        baseCommunalViewModel.changeScene(sceneKey, str, transitionKey, null);
    }

    public final void changeScene(SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState) {
        this.communalSceneInteractor.changeScene(sceneKey, str, transitionKey, keyguardState);
    }

    public void clearPersistedScrollPosition(String str) {
        this.communalInteractor.clearScrollPosition(str);
    }

    public StateFlow getAddingWidgetDragAction() {
        return this.addingWidgetDragAction;
    }

    public abstract Flow getCommunalContent();

    public final CommunalSceneInteractor getCommunalSceneInteractor() {
        return this.communalSceneInteractor;
    }

    public Flow getCurrentPopup() {
        return this.currentPopup;
    }

    public final StateFlow getCurrentScene() {
        return this.currentScene;
    }

    public final Flow getGlanceableTouchAvailable() {
        return this.glanceableTouchAvailable;
    }

    public final MediaCarouselController getMediaCarouselController() {
        return this.mediaCarouselController;
    }

    public final Lazy getMediaCarouselInteractorLazy() {
        return this.mediaCarouselInteractorLazy;
    }

    public final MediaHost getMediaHost() {
        return this.mediaHost;
    }

    public final MediaUiBehavior getMediaUiBehavior() {
        return new MediaUiBehavior(false, false, MediaCarouselVisibility.WhenAnyCardIsActive, null, 8);
    }

    public final MediaViewModel.Factory getMediaViewModelFactory() {
        return this.mediaViewModelFactory;
    }

    public StateFlow getReorderingWidgets() {
        return this.reorderingWidgets;
    }

    public final int getSavedFirstScrollIndex() {
        return this.communalInteractor.getFirstVisibleItemIndex();
    }

    public final int getSavedFirstScrollOffset() {
        return this.communalInteractor.getFirstVisibleItemOffset();
    }

    public final StateFlow getSelectedKey() {
        return this.selectedKey;
    }

    public abstract Flow getShouldShowEditModeLayout();

    public final MutableStateFlow get_addingWidgetDragAction() {
        return this._addingWidgetDragAction;
    }

    public Flow isCommunalContentFlowFrozen() {
        return this.isCommunalContentFlowFrozen;
    }

    public Flow isCommunalContentVisible() {
        return this.isCommunalContentVisible;
    }

    public boolean isEditMode() {
        return false;
    }

    public Flow isEmptyState() {
        return this.isEmptyState;
    }

    public Flow isFocusable() {
        return this.isFocusable;
    }

    public final Flow isNestedScrolling() {
        return this.isNestedScrolling;
    }

    public final Flow isTouchConsumed() {
        return this.isTouchConsumed;
    }

    public void onAddWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
    }

    public void onAddWidgetDragAndDropEnd() {
    }

    public void onAddWidgetDragAndDropStart() {
    }

    public void onDeleteWidget(int i, String str, ComponentName componentName, int i2) {
    }

    public void onDismissCtaTile() {
    }

    public final void onHubTouchConsumed() {
        if (((Boolean) this._isTouchConsumed.getValue()).booleanValue()) {
            return;
        }
        this._isTouchConsumed.setValue(Boolean.TRUE);
    }

    public void onLongClick() {
    }

    public final void onNestedScrolling() {
        if (((Boolean) this._isNestedScrolling.getValue()).booleanValue()) {
            return;
        }
        this._isNestedScrolling.setValue(Boolean.TRUE);
    }

    public void onOpenEnableWidgetDialog() {
    }

    public void onOpenEnableWorkProfileDialog() {
    }

    public void onOpenWidgetEditor(boolean z) {
    }

    public void onReorderWidgetCancel() {
    }

    public void onReorderWidgetEnd() {
    }

    public void onReorderWidgetStart(String str) {
    }

    public void onReorderWidgets(Map<Integer, Integer> map) {
    }

    public final void onResetTouchState() {
        MutableStateFlow mutableStateFlow = this._isTouchConsumed;
        Boolean bool = Boolean.FALSE;
        mutableStateFlow.setValue(bool);
        this._isNestedScrolling.setValue(bool);
    }

    public void onResizeWidget(int i, int i2, Map<Integer, Integer> map, ComponentName componentName, int i3) {
    }

    public void onScrollPositionUpdated(int i, int i2) {
        this.currentScrollIndex = i;
        this.currentScrollOffset = i2;
    }

    public void onShowNextMedia() {
    }

    public void onShowPreviousMedia() {
    }

    public void onTapWidget(ComponentName componentName, int i) {
    }

    public final void persistScrollPosition(String str) {
        this.communalInteractor.setScrollPosition(this.currentScrollIndex, this.currentScrollOffset, str);
    }

    public final void setEditModeState(EditModeState editModeState) {
        this.communalSceneInteractor.setEditModeState(editModeState);
    }

    public final void setSelectedKey(String str) {
        this.communalInteractor.setSelectedKey(str);
    }

    public final void setTransitionState(Flow flow) {
        this.communalSceneInteractor.setTransitionState(flow);
    }

    public final void signalUserInteraction() {
        this.communalInteractor.signalUserInteraction();
    }
}
