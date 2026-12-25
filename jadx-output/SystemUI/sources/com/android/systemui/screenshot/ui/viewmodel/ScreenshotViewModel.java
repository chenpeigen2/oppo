package com.android.systemui.screenshot.ui.viewmodel;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotViewModel {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ScreenshotViewModel";
    private final MutableStateFlow _actions;
    private final MutableStateFlow _animationState;
    private final MutableStateFlow _badge;
    private final MutableStateFlow _isAnimating;
    private final MutableStateFlow _preview;
    private final MutableStateFlow _previewAction;
    private final MutableStateFlow _scrollableRect;
    private final MutableStateFlow _scrollingScrim;
    private final StateFlow actions;
    private final StateFlow animationState;
    private final StateFlow badge;
    private final StateFlow isAnimating;
    private final StateFlow preview;
    private final StateFlow previewAction;
    private final StateFlow scrollableRect;
    private final StateFlow scrollingScrim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenshotViewModel() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._preview = MutableStateFlow;
        this.preview = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._scrollingScrim = MutableStateFlow2;
        this.scrollingScrim = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._badge = MutableStateFlow3;
        this.badge = MutableStateFlow3;
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        this._previewAction = MutableStateFlow4;
        this.previewAction = MutableStateFlow4;
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._actions = MutableStateFlow5;
        this.actions = MutableStateFlow5;
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(AnimationState.NOT_STARTED);
        this._animationState = MutableStateFlow6;
        this.animationState = MutableStateFlow6;
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isAnimating = MutableStateFlow7;
        this.isAnimating = MutableStateFlow7;
        MutableStateFlow MutableStateFlow8 = StateFlowKt.MutableStateFlow(null);
        this._scrollableRect = MutableStateFlow8;
        this.scrollableRect = MutableStateFlow8;
    }

    public final int addAction(ActionButtonAppearance actionButtonAppearance, boolean z, Function0 function0) {
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this._actions.getValue());
        ActionButtonViewModel actionButtonViewModelWithNextId = ActionButtonViewModel.Companion.withNextId(actionButtonAppearance, z, function0);
        mutableList.add(actionButtonViewModelWithNextId);
        this._actions.setValue(mutableList);
        return actionButtonViewModelWithNextId.getId();
    }

    public final StateFlow getActions() {
        return this.actions;
    }

    public final StateFlow getAnimationState() {
        return this.animationState;
    }

    public final StateFlow getBadge() {
        return this.badge;
    }

    public final StateFlow getPreview() {
        return this.preview;
    }

    public final StateFlow getPreviewAction() {
        return this.previewAction;
    }

    public final StateFlow getScrollableRect() {
        return this.scrollableRect;
    }

    public final StateFlow getScrollingScrim() {
        return this.scrollingScrim;
    }

    public final StateFlow isAnimating() {
        return this.isAnimating;
    }

    public final void reset() {
        this._preview.setValue(null);
        this._scrollingScrim.setValue(null);
        this._badge.setValue(null);
        this._previewAction.setValue(null);
        this._actions.setValue(CollectionsKt__CollectionsKt.emptyList());
        this._animationState.setValue(AnimationState.NOT_STARTED);
        this._isAnimating.setValue(Boolean.FALSE);
        this._scrollableRect.setValue(null);
    }

    public final void setAnimationState(AnimationState animationState) {
        this._animationState.setValue(animationState);
    }

    public final void setIsAnimating(boolean z) {
        this._isAnimating.setValue(Boolean.valueOf(z));
    }

    public final void setPreviewAction(PreviewAction previewAction) {
        this._previewAction.setValue(previewAction);
    }

    public final void setScreenshotBadge(Drawable drawable) {
        this._badge.setValue(drawable);
    }

    public final void setScreenshotBitmap(Bitmap bitmap) {
        this._preview.setValue(bitmap);
    }

    public final void setScrollableRect(Rect rect) {
        this._scrollableRect.setValue(rect);
    }

    public final void setScrollingScrimBitmap(Bitmap bitmap) {
        this._scrollingScrim.setValue(bitmap);
    }

    public final void updateActionAppearance(int i, ActionButtonAppearance actionButtonAppearance) {
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this._actions.getValue());
        Iterator it = mutableList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((ActionButtonViewModel) it.next()).getId() == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Attempted to update unknown action id ", TAG);
        } else {
            mutableList.set(i2, new ActionButtonViewModel(actionButtonAppearance, i, ((ActionButtonViewModel) mutableList.get(i2)).getVisible(), ((ActionButtonViewModel) mutableList.get(i2)).getShowDuringEntrance(), ((ActionButtonViewModel) mutableList.get(i2)).getOnClicked()));
            this._actions.setValue(mutableList);
        }
    }
}
