package com.android.systemui.media.controls.ui.view;

import android.graphics.Rect;
import android.util.ArraySet;
import android.view.View;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.controller.MediaCarouselControllerLogger;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.util.animation.DisappearParameters;
import com.android.systemui.util.animation.MeasurementInput;
import com.android.systemui.util.animation.MeasurementOutput;
import com.android.systemui.util.animation.UniqueObjectHostView;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaHost implements MediaHostState {
    private final MediaCarouselControllerLogger debugLogger;
    public UniqueObjectHostView hostView;
    public boolean inited;
    private final MediaHost$listener$1 listener;
    public boolean listeningToMediaData;
    private final MediaCarouselController mediaCarouselController;
    private final MediaDataManager mediaDataManager;
    private final MediaHierarchyManager mediaHierarchyManager;
    private final MediaHostStatesManager mediaHostStatesManager;
    private final MediaHostStateHolder state;
    public int location = -1;
    private ArraySet<Function1> visibleChangedListeners = new ArraySet<>();
    private final int[] tmpLocationOnScreen = {0, 0};
    private final Rect currentBounds = new Rect();
    private final Rect currentClipping = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaHostStateHolder implements MediaHostState {
        private Function0 changedListener;
        public boolean disableScrolling;
        public boolean expandedMatchesParentHeight;
        public float expansion;
        public boolean falsingProtectionNeeded;
        private MeasurementInput measurementInput;
        public boolean showsOnlyActiveMedia;
        public float squishFraction = 1.0f;
        public boolean visible = true;
        private DisappearParameters disappearParameters = new DisappearParameters();
        public int lastDisappearHash = getDisappearParameters().hashCode();

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public MediaHostState copy() {
            MediaHostStateHolder mediaHostStateHolder = new MediaHostStateHolder();
            mediaHostStateHolder.setExpansion(getExpansion());
            mediaHostStateHolder.setExpandedMatchesParentHeight(getExpandedMatchesParentHeight());
            mediaHostStateHolder.setSquishFraction(getSquishFraction());
            mediaHostStateHolder.setShowsOnlyActiveMedia(getShowsOnlyActiveMedia());
            MeasurementInput measurementInput = getMeasurementInput();
            mediaHostStateHolder.setMeasurementInput(measurementInput != null ? measurementInput.copy(measurementInput.widthMeasureSpec, measurementInput.heightMeasureSpec) : null);
            mediaHostStateHolder.setVisible(getVisible());
            mediaHostStateHolder.setDisappearParameters(getDisappearParameters().deepCopy());
            mediaHostStateHolder.setFalsingProtectionNeeded(getFalsingProtectionNeeded());
            mediaHostStateHolder.setDisableScrolling(getDisableScrolling());
            return mediaHostStateHolder;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MediaHostState)) {
                return false;
            }
            MediaHostState mediaHostState = (MediaHostState) obj;
            return Objects.equals(getMeasurementInput(), mediaHostState.getMeasurementInput()) && getExpansion() == mediaHostState.getExpansion() && getSquishFraction() == mediaHostState.getSquishFraction() && getShowsOnlyActiveMedia() == mediaHostState.getShowsOnlyActiveMedia() && getVisible() == mediaHostState.getVisible() && getFalsingProtectionNeeded() == mediaHostState.getFalsingProtectionNeeded() && getDisappearParameters().equals(mediaHostState.getDisappearParameters()) && getDisableScrolling() == mediaHostState.getDisableScrolling();
        }

        public final Function0 getChangedListener() {
            return this.changedListener;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public boolean getDisableScrolling() {
            return this.disableScrolling;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public DisappearParameters getDisappearParameters() {
            return this.disappearParameters;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public boolean getExpandedMatchesParentHeight() {
            return this.expandedMatchesParentHeight;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public float getExpansion() {
            return this.expansion;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public boolean getFalsingProtectionNeeded() {
            return this.falsingProtectionNeeded;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public MeasurementInput getMeasurementInput() {
            return this.measurementInput;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public boolean getShowsOnlyActiveMedia() {
            return this.showsOnlyActiveMedia;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public float getSquishFraction() {
            return this.squishFraction;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public boolean getVisible() {
            return this.visible;
        }

        public final int hashCode() {
            MeasurementInput measurementInput = getMeasurementInput();
            return Boolean.hashCode(getDisableScrolling()) + ((getDisappearParameters().hashCode() + ((((Boolean.hashCode(getShowsOnlyActiveMedia()) + ((Boolean.hashCode(getFalsingProtectionNeeded()) + ((Float.hashCode(getSquishFraction()) + ((Float.hashCode(getExpansion()) + ((measurementInput != null ? measurementInput.hashCode() : 0) * 31)) * 31)) * 31)) * 31)) * 31) + (getVisible() ? 1 : 2)) * 31)) * 31);
        }

        public final void setChangedListener(Function0 function0) {
            this.changedListener = function0;
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public void setDisableScrolling(boolean z) {
            if (this.disableScrolling == z) {
                return;
            }
            this.disableScrolling = z;
            Function0 function0 = this.changedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public void setDisappearParameters(DisappearParameters disappearParameters) {
            int iHashCode = disappearParameters.hashCode();
            if (Integer.valueOf(this.lastDisappearHash).equals(Integer.valueOf(iHashCode))) {
                return;
            }
            this.disappearParameters = disappearParameters;
            this.lastDisappearHash = iHashCode;
            Function0 function0 = this.changedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public void setExpandedMatchesParentHeight(boolean z) {
            if (z != this.expandedMatchesParentHeight) {
                this.expandedMatchesParentHeight = z;
                Function0 function0 = this.changedListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public void setExpansion(float f) {
            if (Float.valueOf(f).equals(Float.valueOf(this.expansion))) {
                return;
            }
            this.expansion = f;
            Function0 function0 = this.changedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public void setFalsingProtectionNeeded(boolean z) {
            if (this.falsingProtectionNeeded == z) {
                return;
            }
            this.falsingProtectionNeeded = z;
            Function0 function0 = this.changedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public void setMeasurementInput(MeasurementInput measurementInput) {
            if (measurementInput == null || !measurementInput.equals(this.measurementInput)) {
                this.measurementInput = measurementInput;
                Function0 function0 = this.changedListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public void setShowsOnlyActiveMedia(boolean z) {
            if (Boolean.valueOf(z).equals(Boolean.valueOf(this.showsOnlyActiveMedia))) {
                return;
            }
            this.showsOnlyActiveMedia = z;
            Function0 function0 = this.changedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.android.systemui.media.controls.ui.view.MediaHostState
        public void setSquishFraction(float f) {
            if (Float.valueOf(f).equals(Float.valueOf(this.squishFraction))) {
                return;
            }
            this.squishFraction = f;
            Function0 function0 = this.changedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public void setVisible(boolean z) {
            if (this.visible == z) {
                return;
            }
            this.visible = z;
            Function0 function0 = this.changedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.view.MediaHost$init$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ MediaHost this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.setListeningToMediaData(true);
            this.this$0.updateViewVisibility();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.setListeningToMediaData(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.view.MediaHost$init$2, reason: invalid class name */
    public final class AnonymousClass2 implements UniqueObjectHostView.MeasurementManager {
        public /* synthetic */ int $location;
        public /* synthetic */ MediaHost this$0;

        @Override // com.android.systemui.util.animation.UniqueObjectHostView.MeasurementManager
        public final MeasurementOutput onMeasure(MeasurementInput measurementInput) {
            MediaHost mediaHost = this.this$0;
            if (View.MeasureSpec.getMode(measurementInput.getWidthMeasureSpec()) == Integer.MIN_VALUE) {
                measurementInput.setWidthMeasureSpec(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(measurementInput.getWidthMeasureSpec()), 1073741824));
            }
            mediaHost.state.setMeasurementInput(measurementInput);
            return mediaHost.mediaHostStatesManager.updateCarouselDimensions(this.$location, mediaHost.state);
        }
    }

    public static Unit $r8$lambda$NOU816zJ9rFnKWrj1MJytMyqQ7E(MediaHost mediaHost, int i) {
        mediaHost.mediaHostStatesManager.updateHostState(i, mediaHost.state);
        return Unit.INSTANCE;
    }

    public MediaHost(MediaHostStateHolder mediaHostStateHolder, MediaHierarchyManager mediaHierarchyManager, MediaDataManager mediaDataManager, MediaHostStatesManager mediaHostStatesManager, MediaCarouselController mediaCarouselController, MediaCarouselControllerLogger mediaCarouselControllerLogger) {
        this.state = mediaHostStateHolder;
        this.mediaHierarchyManager = mediaHierarchyManager;
        this.mediaDataManager = mediaDataManager;
        this.mediaHostStatesManager = mediaHostStatesManager;
        this.mediaCarouselController = mediaCarouselController;
        this.debugLogger = mediaCarouselControllerLogger;
        MediaHost$listener$1 mediaHost$listener$1 = new MediaHost$listener$1();
        mediaHost$listener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listener = mediaHost$listener$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setListeningToMediaData(boolean z) {
        if (z != this.listeningToMediaData) {
            this.listeningToMediaData = z;
            MediaDataManager mediaDataManager = this.mediaDataManager;
            if (z) {
                mediaDataManager.addListener(this.listener);
            } else {
                mediaDataManager.removeListener(this.listener);
            }
        }
    }

    public final void addVisibilityChangeListener(Function1 function1) {
        this.visibleChangedListeners.add(function1);
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public MediaHostState copy() {
        return this.state.copy();
    }

    public final Rect getCurrentBounds() {
        if (this.hostView == null) {
            return new Rect();
        }
        getHostView().getLocationOnScreen(this.tmpLocationOnScreen);
        int i = 0;
        int paddingLeft = getHostView().getPaddingLeft() + this.tmpLocationOnScreen[0];
        int paddingTop = getHostView().getPaddingTop() + this.tmpLocationOnScreen[1];
        int width = (getHostView().getWidth() + this.tmpLocationOnScreen[0]) - getHostView().getPaddingRight();
        int height = (getHostView().getHeight() + this.tmpLocationOnScreen[1]) - getHostView().getPaddingBottom();
        if (width < paddingLeft) {
            paddingLeft = 0;
            width = 0;
        }
        if (height < paddingTop) {
            height = 0;
        } else {
            i = paddingTop;
        }
        this.currentBounds.set(paddingLeft, i, width, height);
        return this.currentBounds;
    }

    public final Rect getCurrentClipping() {
        return this.currentClipping;
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public boolean getDisableScrolling() {
        return this.state.getDisableScrolling();
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public DisappearParameters getDisappearParameters() {
        return this.state.getDisappearParameters();
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public boolean getExpandedMatchesParentHeight() {
        return this.state.getExpandedMatchesParentHeight();
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public float getExpansion() {
        return this.state.getExpansion();
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public boolean getFalsingProtectionNeeded() {
        return this.state.getFalsingProtectionNeeded();
    }

    public final UniqueObjectHostView getHostView() {
        UniqueObjectHostView uniqueObjectHostView = this.hostView;
        if (uniqueObjectHostView != null) {
            return uniqueObjectHostView;
        }
        return null;
    }

    public final int getLocation() {
        return this.location;
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public MeasurementInput getMeasurementInput() {
        return this.state.getMeasurementInput();
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public boolean getShowsOnlyActiveMedia() {
        return this.state.getShowsOnlyActiveMedia();
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public float getSquishFraction() {
        return this.state.getSquishFraction();
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public boolean getVisible() {
        return this.state.getVisible();
    }

    public final void init(int i) {
        if (this.inited) {
            return;
        }
        this.inited = true;
        this.location = i;
        setHostView(this.mediaHierarchyManager.register(this));
        setListeningToMediaData(true);
        UniqueObjectHostView hostView = getHostView();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        hostView.addOnAttachStateChangeListener(anonymousClass1);
        UniqueObjectHostView hostView2 = getHostView();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$location = i;
        VarHandle.storeStoreFence();
        hostView2.setMeasurementManager(anonymousClass2);
        MediaHostStateHolder mediaHostStateHolder = this.state;
        MediaHost$$ExternalSyntheticLambda0 mediaHost$$ExternalSyntheticLambda0 = new MediaHost$$ExternalSyntheticLambda0();
        mediaHost$$ExternalSyntheticLambda0.f$0 = this;
        mediaHost$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        mediaHostStateHolder.setChangedListener(mediaHost$$ExternalSyntheticLambda0);
        updateViewVisibility();
    }

    public final void removeVisibilityChangeListener(Function1 function1) {
        this.visibleChangedListeners.remove(function1);
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public void setDisableScrolling(boolean z) {
        this.state.setDisableScrolling(z);
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public void setDisappearParameters(DisappearParameters disappearParameters) {
        this.state.setDisappearParameters(disappearParameters);
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public void setExpandedMatchesParentHeight(boolean z) {
        this.state.setExpandedMatchesParentHeight(z);
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public void setExpansion(float f) {
        this.state.setExpansion(f);
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public void setFalsingProtectionNeeded(boolean z) {
        this.state.setFalsingProtectionNeeded(z);
    }

    public final void setHostView(UniqueObjectHostView uniqueObjectHostView) {
        this.hostView = uniqueObjectHostView;
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public void setMeasurementInput(MeasurementInput measurementInput) {
        this.state.setMeasurementInput(measurementInput);
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public void setShowsOnlyActiveMedia(boolean z) {
        this.state.setShowsOnlyActiveMedia(z);
    }

    @Override // com.android.systemui.media.controls.ui.view.MediaHostState
    public void setSquishFraction(float f) {
        this.state.setSquishFraction(f);
    }

    public final void updateViewVisibility() {
        boolean zHasActiveMedia;
        int i;
        boolean visible = this.state.getVisible();
        MediaHostStateHolder mediaHostStateHolder = this.state;
        MediaHierarchyManager mediaHierarchyManager = this.mediaHierarchyManager;
        if (mediaHierarchyManager.allowMediaPlayerOnLockScreen || !((i = mediaHierarchyManager.statusbarState) == 2 || i == 1)) {
            boolean showsOnlyActiveMedia = getShowsOnlyActiveMedia();
            MediaDataManager mediaDataManager = this.mediaDataManager;
            zHasActiveMedia = showsOnlyActiveMedia ? mediaDataManager.hasActiveMedia() : mediaDataManager.hasAnyMedia();
        } else {
            zHasActiveMedia = false;
        }
        mediaHostStateHolder.setVisible(zHasActiveMedia);
        int i2 = getVisible() ? 0 : 8;
        if (visible == this.state.getVisible() && i2 == getHostView().getVisibility()) {
            return;
        }
        getHostView().setVisibility(i2);
        this.debugLogger.logMediaHostVisibility(this.location, getVisible(), visible);
        Iterator<Function1> it = this.visibleChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().invoke(Boolean.valueOf(getVisible()));
        }
    }
}
