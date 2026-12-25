package com.android.systemui.media.controls.ui.controller;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.R;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.media.controls.ui.MediaViewControllerExt;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.animation.MeasurementInput;
import com.android.systemui.util.animation.MeasurementOutput;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.systemui.util.animation.TransitionLayoutController;
import com.android.systemui.util.animation.TransitionViewState;
import com.android.systemui.util.animation.WidgetState;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MediaViewController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaViewController";
    public boolean animateNextStateChange;
    public long animationDelay;
    public long animationDuration;
    private ConstraintSet collapsedLayout;
    private final ConfigurationController configurationController;
    private final MediaViewController$configurationListener$1 configurationListener;
    private final Context context;
    public int currentEndLocation;
    public int currentHeight;
    public int currentStartLocation;
    public float currentTransitionProgress;
    public int currentWidth;
    private ConstraintSet expandedLayout;
    private final MediaViewControllerExt ext;
    public boolean firstRefresh = true;
    public boolean isFontUpdateAllowed;
    public boolean isGutsVisible;
    private final TransitionLayoutController layoutController;
    private final MediaViewLogger logger;
    private final MeasurementOutput measurement;
    private final MediaHostStatesManager mediaHostStatesManager;
    private final ScreenLifecycle.Observer screenObserver;
    private final SeekBarViewModel seekBarViewModel;
    public Function0 sizeChangedListener;
    private final MediaHostStatesManager.Callback stateCallback;
    private final CacheKey tmpKey;
    private final TransitionViewState tmpState;
    private final TransitionViewState tmpState2;
    private final TransitionViewState tmpState3;
    private TransitionLayout transitionLayout;
    private final Map<CacheKey, TransitionViewState> viewStates;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaViewController$1, reason: invalid class name */
    public final class AnonymousClass1 implements Callable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(0);
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1);
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.concurrent.Callable
        public final /* bridge */ /* synthetic */ Object call() {
            switch (this.$r8$classId) {
                case 0:
                    return "normal: mediaViewController init";
                default:
                    return "normal: mediaViewController onDestroy";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaViewController(Context context, ConfigurationController configurationController, MediaHostStatesManager mediaHostStatesManager, MediaViewLogger mediaViewLogger, SeekBarViewModel seekBarViewModel, MediaViewControllerExt mediaViewControllerExt) {
        this.context = context;
        this.configurationController = configurationController;
        this.mediaHostStatesManager = mediaHostStatesManager;
        this.logger = mediaViewLogger;
        this.seekBarViewModel = seekBarViewModel;
        this.ext = mediaViewControllerExt;
        TransitionLayoutController transitionLayoutController = new TransitionLayoutController();
        this.layoutController = transitionLayoutController;
        this.measurement = new MeasurementOutput(0, 0);
        this.viewStates = new LinkedHashMap();
        this.currentEndLocation = -1;
        this.currentStartLocation = -1;
        this.currentTransitionProgress = 1.0f;
        this.tmpState = new TransitionViewState();
        this.tmpState2 = new TransitionViewState();
        this.tmpState3 = new TransitionViewState();
        this.tmpKey = new CacheKey(-1, -1, 0.0f, false);
        this.isFontUpdateAllowed = true;
        MediaViewController$screenObserver$1 mediaViewController$screenObserver$1 = new MediaViewController$screenObserver$1();
        mediaViewController$screenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenObserver = mediaViewController$screenObserver$1;
        MediaViewController$configurationListener$1 mediaViewController$configurationListener$1 = new MediaViewController$configurationListener$1();
        mediaViewController$configurationListener$1.this$0 = this;
        mediaViewController$configurationListener$1.lastOrientation = -1;
        VarHandle.storeStoreFence();
        this.configurationListener = mediaViewController$configurationListener$1;
        MediaViewController$stateCallback$1 mediaViewController$stateCallback$1 = new MediaViewController$stateCallback$1();
        mediaViewController$stateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateCallback = mediaViewController$stateCallback$1;
        this.collapsedLayout = new ConstraintSet();
        this.expandedLayout = new ConstraintSet();
        OplusNotificationLogger.logMediaPanelDebug(TAG, AnonymousClass1.INSTANCE);
        mediaHostStatesManager.addController(this);
        MediaViewController$$ExternalSyntheticLambda0 mediaViewController$$ExternalSyntheticLambda0 = new MediaViewController$$ExternalSyntheticLambda0();
        mediaViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        transitionLayoutController.setSizeChangedListener(mediaViewController$$ExternalSyntheticLambda0);
        configurationController.addCallback(mediaViewController$configurationListener$1);
    }

    public static void calculateWidgetGroupAlphaForSquishiness(Set set, float f, TransitionViewState transitionViewState, float f2) {
        int measureHeight = transitionViewState.getMeasureHeight();
        float measureHeight2 = transitionViewState.getMeasureHeight();
        Set set2 = set;
        Iterator it = set2.iterator();
        float fMax = 0.0f;
        while (it.hasNext()) {
            WidgetState widgetState = transitionViewState.getWidgetStates().get(Integer.valueOf(((Number) it.next()).intValue()));
            if (widgetState != null) {
                measureHeight2 = Float.min(measureHeight2, widgetState.getY());
                fMax = Float.max(fMax, widgetState.getY() + widgetState.getHeight());
            }
        }
        if (fMax == f) {
            fMax = (float) (f - ((fMax - measureHeight2) * 0.2d));
        }
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            WidgetState widgetState2 = transitionViewState.getWidgetStates().get(Integer.valueOf(((Number) it2.next()).intValue()));
            if (widgetState2 != null && widgetState2.getAlpha() != 0.0f) {
                float f3 = measureHeight;
                MediaCarouselController.Companion.getClass();
                widgetState2.setAlpha(MediaCarouselController.Companion.calculateAlpha(f2, fMax / f3, f / f3));
            }
        }
    }

    public static /* synthetic */ void getCurrentEndLocation$annotations() {
    }

    private static /* synthetic */ void getCurrentStartLocation$annotations() {
    }

    private static /* synthetic */ void getTransitionLayout$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBackgroundHeights(int i) {
        Iterator<T> it = MediaViewHolder.Companion.getBackgroundIds().iterator();
        while (it.hasNext()) {
            this.expandedLayout.getConstraint(((Number) it.next()).intValue()).layout.mHeight = i;
        }
    }

    private final void setGutsViewState(TransitionViewState transitionViewState) {
        Set<Integer> controlsIds = MediaViewHolder.Companion.getControlsIds();
        Set<Integer> gutsViewHolderIds = this.ext.getGutsViewHolderIds();
        Iterator<T> it = controlsIds.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WidgetState widgetState = transitionViewState.getWidgetStates().get(Integer.valueOf(((Number) it.next()).intValue()));
            if (widgetState != null) {
                widgetState.setAlpha(this.isGutsVisible ? 0.0f : widgetState.getAlpha());
                widgetState.setGone(this.isGutsVisible ? true : widgetState.getGone());
            }
        }
        Iterator<T> it2 = gutsViewHolderIds.iterator();
        while (it2.hasNext()) {
            WidgetState widgetState2 = transitionViewState.getWidgetStates().get(Integer.valueOf(((Number) it2.next()).intValue()));
            if (widgetState2 != null) {
                widgetState2.setAlpha(this.isGutsVisible ? widgetState2.getAlpha() : 0.0f);
                widgetState2.setGone(this.isGutsVisible ? widgetState2.getGone() : true);
            }
        }
    }

    public static void updateFontFamily(MediaViewHolder mediaViewHolder, Typeface typeface, Typeface typeface2, Typeface typeface3) {
        mediaViewHolder.getGutsViewHolder().getGutsText().setTypeface(typeface3);
        mediaViewHolder.getGutsViewHolder().getDismissText().setTypeface(typeface3);
        mediaViewHolder.getGutsViewHolder().getCancelText().setTypeface(typeface3);
        mediaViewHolder.getTitleText().setTypeface(typeface);
        mediaViewHolder.getArtistText().setTypeface(typeface2);
        mediaViewHolder.getSeamlessText().setTypeface(typeface3);
    }

    public final void attach(TransitionLayout transitionLayout) {
        String str = Trace.isTagEnabled(4096L) ? "MediaViewController#attach" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            this.collapsedLayout.load(this.context, R.xml.media_session_collapsed);
            this.expandedLayout.load(this.context, R.xml.media_session_expanded);
            refreshState();
            this.logger.logMediaLocation("attach", this.currentStartLocation, this.currentEndLocation);
            this.transitionLayout = transitionLayout;
            this.layoutController.attach(transitionLayout);
            int i = this.currentEndLocation;
            if (i == -1) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } else {
                setCurrentState(this.currentStartLocation, i, this.currentTransitionProgress, true, false);
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        } finally {
        }
    }

    public final ConstraintSet getCollapsedLayout() {
        return this.collapsedLayout;
    }

    public final int getCurrentEndLocation() {
        return this.currentEndLocation;
    }

    public final int getCurrentHeight() {
        return this.currentHeight;
    }

    public final int getCurrentWidth() {
        return this.currentWidth;
    }

    public final ConstraintSet getExpandedLayout() {
        return this.expandedLayout;
    }

    public final MeasurementOutput getMeasurementsForState(MediaHostState mediaHostState) {
        String str = Trace.isTagEnabled(4096L) ? "MediaViewController#getMeasurementsForState" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            TransitionViewState transitionViewStateObtainViewState = obtainViewState(mediaHostState, false);
            if (transitionViewStateObtainViewState == null) {
                return null;
            }
            this.measurement.setMeasuredWidth(transitionViewStateObtainViewState.getMeasureWidth());
            this.measurement.setMeasuredHeight(transitionViewStateObtainViewState.getMeasureHeight());
            MeasurementOutput measurementOutput = this.measurement;
            if (z) {
                Trace.traceEnd(4096L);
            }
            return measurementOutput;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final Function0 getSizeChangedListener() {
        Function0 function0 = this.sizeChangedListener;
        if (function0 != null) {
            return function0;
        }
        return null;
    }

    public final MediaHostStatesManager.Callback getStateCallback() {
        return this.stateCallback;
    }

    public final float getTranslationX() {
        TransitionLayout transitionLayout = this.transitionLayout;
        if (transitionLayout != null) {
            return transitionLayout.getTranslationX();
        }
        return 0.0f;
    }

    public final float getTranslationY() {
        TransitionLayout transitionLayout = this.transitionLayout;
        if (transitionLayout != null) {
            return transitionLayout.getTranslationY();
        }
        return 0.0f;
    }

    public AnimatorSet loadAnimator(Context context, int i, Interpolator interpolator, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        for (View view : viewArr) {
            AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(context, i);
            animatorSet.getChildAnimations().get(0).setInterpolator(interpolator);
            animatorSet.setTarget(view);
            arrayList.add(animatorSet);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        return animatorSet2;
    }

    public final TransitionViewState obtainViewState(MediaHostState mediaHostState, boolean z) {
        TransitionViewState transitionViewStateCalculateViewState = null;
        if (mediaHostState != null && mediaHostState.getMeasurementInput() != null) {
            boolean z2 = this.isGutsVisible;
            CacheKey cacheKey = this.tmpKey;
            MeasurementInput measurementInput = mediaHostState.getMeasurementInput();
            cacheKey.setHeightMeasureSpec(measurementInput != null ? measurementInput.getHeightMeasureSpec() : 0);
            MeasurementInput measurementInput2 = mediaHostState.getMeasurementInput();
            cacheKey.setWidthMeasureSpec(measurementInput2 != null ? measurementInput2.getWidthMeasureSpec() : 0);
            cacheKey.setExpansion(mediaHostState.getExpansion());
            cacheKey.setGutsVisible(z2);
            TransitionViewState transitionViewState = this.viewStates.get(cacheKey);
            if (transitionViewState != null) {
                return (mediaHostState.getSquishFraction() > 1.0f || z) ? transitionViewState : squishViewState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(transitionViewState, mediaHostState.getSquishFraction());
            }
            CacheKey cacheKeyCopy = cacheKey.copy(cacheKey.widthMeasureSpec, cacheKey.heightMeasureSpec, cacheKey.expansion, cacheKey.gutsVisible);
            if (this.transitionLayout != null) {
                if (mediaHostState.getExpansion() == 0.0f || mediaHostState.getExpansion() == 1.0f) {
                    if (mediaHostState.getExpansion() == 1.0f) {
                        setBackgroundHeights(mediaHostState.getExpandedMatchesParentHeight() ? 0 : this.context.getResources().getDimensionPixelSize(R.dimen.qs_media_session_height_expanded));
                    }
                    TransitionLayout transitionLayout = this.transitionLayout;
                    transitionLayout.getClass();
                    MeasurementInput measurementInput3 = mediaHostState.getMeasurementInput();
                    measurementInput3.getClass();
                    transitionViewStateCalculateViewState = transitionLayout.calculateViewState(measurementInput3, mediaHostState.getExpansion() > 0.0f ? this.expandedLayout : this.collapsedLayout, new TransitionViewState());
                    setGutsViewState(transitionViewStateCalculateViewState);
                    this.viewStates.put(cacheKeyCopy, transitionViewStateCalculateViewState);
                } else {
                    MediaHostState mediaHostStateCopy = mediaHostState.copy();
                    mediaHostStateCopy.setExpansion(0.0f);
                    TransitionViewState transitionViewStateObtainViewState = obtainViewState(mediaHostStateCopy, z);
                    MediaHostState mediaHostStateCopy2 = mediaHostState.copy();
                    mediaHostStateCopy2.setExpansion(1.0f);
                    transitionViewStateCalculateViewState = this.layoutController.getInterpolatedState(transitionViewStateObtainViewState, obtainViewState(mediaHostStateCopy2, z), mediaHostState.getExpansion(), null);
                }
                if (mediaHostState.getSquishFraction() <= 1.0f && !z) {
                    return squishViewState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(transitionViewStateCalculateViewState, mediaHostState.getSquishFraction());
                }
            }
        }
        return transitionViewStateCalculateViewState;
    }

    public final void onDestroy() {
        OplusNotificationLogger.logMediaPanelDebug(TAG, AnonymousClass1.INSTANCE$1);
        this.mediaHostStatesManager.removeController(this);
        this.configurationController.removeCallback(this.configurationListener);
    }

    public final void onLocationPreChange(MediaViewHolder mediaViewHolder, int i, int i2) {
        TransitionViewState transitionViewStateObtainViewState;
        boolean z = this.isFontUpdateAllowed || 4 == i || 4 == i2;
        this.isFontUpdateAllowed = z;
        if (z) {
            if (i == 4) {
                if (mediaViewHolder != null) {
                    MediaViewHolder.Companion companion = MediaViewHolder.Companion;
                    updateFontFamily(mediaViewHolder, companion.getHeadlineSmallTF(), companion.getTitleMediumTF(), companion.getLabelMediumTF());
                }
            } else if (mediaViewHolder != null) {
                MediaViewHolder.Companion companion2 = MediaViewHolder.Companion;
                updateFontFamily(mediaViewHolder, companion2.getTitleMediumEmphasizedTF(), companion2.getBodyMediumTF(), companion2.getLabelMediumTF());
            }
            this.isFontUpdateAllowed = false;
        }
        MediaHostState mediaHostState = this.mediaHostStatesManager.getMediaHostStates().get(Integer.valueOf(i));
        if (mediaHostState == null) {
            transitionViewStateObtainViewState = null;
        } else {
            transitionViewStateObtainViewState = obtainViewState(mediaHostState, false);
            if (transitionViewStateObtainViewState != null) {
                updateViewStateSize(transitionViewStateObtainViewState, i, this.tmpState);
                transitionViewStateObtainViewState = this.tmpState;
            }
        }
        if (transitionViewStateObtainViewState != null) {
            this.layoutController.setMeasureState(transitionViewStateObtainViewState);
        }
    }

    public final void refreshState() {
        String str = Trace.isTagEnabled(4096L) ? "MediaViewController#refreshState" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            this.viewStates.clear();
            if (this.firstRefresh) {
                Iterator<Map.Entry<Integer, MediaHostState>> it = this.mediaHostStatesManager.getMediaHostStates().entrySet().iterator();
                while (it.hasNext()) {
                    obtainViewState(it.next().getValue(), false);
                }
                this.firstRefresh = false;
            }
            setCurrentState(this.currentStartLocation, this.currentEndLocation, this.currentTransitionProgress, true, false);
            if (z) {
                Trace.traceEnd(4096L);
            }
        } finally {
        }
    }

    public final void setCollapsedLayout(ConstraintSet constraintSet) {
        this.collapsedLayout = constraintSet;
    }

    public final void setCurrentEndLocation(int i) {
        if (this.currentEndLocation != i) {
            this.currentEndLocation = i;
        }
    }

    public final void setCurrentHeight(int i) {
        this.currentHeight = i;
    }

    public final void setCurrentState(int i, int i2, float f, boolean z, boolean z2) {
        String str = Trace.isTagEnabled(4096L) ? "MediaViewController#setCurrentState" : null;
        boolean z3 = true;
        boolean z4 = str != null;
        if (z4) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            setCurrentEndLocation(i2);
            this.currentStartLocation = i;
            this.currentTransitionProgress = f;
            if (!this.animateNextStateChange || z) {
                z3 = false;
            }
            MediaHostState mediaHostState = this.mediaHostStatesManager.getMediaHostStates().get(Integer.valueOf(i2));
            if (mediaHostState == null) {
                if (z4) {
                    return;
                } else {
                    return;
                }
            }
            MediaHostState mediaHostState2 = this.mediaHostStatesManager.getMediaHostStates().get(Integer.valueOf(i));
            TransitionViewState transitionViewStateObtainViewState = obtainViewState(mediaHostState, z2);
            if (transitionViewStateObtainViewState == null) {
                if (z4) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            TransitionViewState transitionViewStateUpdateViewStateSize = updateViewStateSize(transitionViewStateObtainViewState, i2, this.tmpState2);
            transitionViewStateUpdateViewStateSize.getClass();
            this.layoutController.setMeasureState(transitionViewStateUpdateViewStateSize);
            this.animateNextStateChange = false;
            if (this.transitionLayout == null) {
                this.logger.logMediaLocation("setCurrentState: view not bound", i, i2);
                if (z4) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            TransitionViewState transitionViewStateUpdateViewStateSize2 = updateViewStateSize(obtainViewState(mediaHostState2, z2), i, this.tmpState3);
            if (mediaHostState.getVisible()) {
                if (mediaHostState2 != null && !mediaHostState2.getVisible()) {
                    transitionViewStateUpdateViewStateSize = this.layoutController.getGoneState(transitionViewStateUpdateViewStateSize, mediaHostState.getDisappearParameters(), 1.0f - f, this.tmpState);
                } else if (f != 1.0f && transitionViewStateUpdateViewStateSize2 != null) {
                    transitionViewStateUpdateViewStateSize = f == 0.0f ? transitionViewStateUpdateViewStateSize2 : this.layoutController.getInterpolatedState(transitionViewStateUpdateViewStateSize2, transitionViewStateUpdateViewStateSize, f, this.tmpState);
                }
            } else if (transitionViewStateUpdateViewStateSize2 != null && mediaHostState2 != null && mediaHostState2.getVisible()) {
                transitionViewStateUpdateViewStateSize = this.layoutController.getGoneState(transitionViewStateUpdateViewStateSize2, mediaHostState2.getDisappearParameters(), f, this.tmpState);
            }
            this.logger.logMediaSize("setCurrentState " + i + " -> " + i2 + " (progress " + f + ")", transitionViewStateUpdateViewStateSize.getWidth(), transitionViewStateUpdateViewStateSize.getHeight());
            this.layoutController.setState(transitionViewStateUpdateViewStateSize, z, z3, this.animationDuration, this.animationDelay, z2);
            if (z4) {
                Trace.traceEnd(4096L);
            }
        } finally {
            if (z4) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void setCurrentWidth(int i) {
        this.currentWidth = i;
    }

    public final void setExpandedLayout(ConstraintSet constraintSet) {
        this.expandedLayout = constraintSet;
    }

    public final void setListening(boolean z) {
    }

    public final void setPanoramicAodState(boolean z) {
    }

    public final void setScreenState(boolean z) {
    }

    public final void setSizeChangedListener(Function0 function0) {
        this.sizeChangedListener = function0;
    }

    public final TransitionViewState squishViewState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(TransitionViewState transitionViewState, float f) {
        TransitionViewState transitionViewStateCopy = transitionViewState.copy(null);
        int measureHeight = (int) (transitionViewStateCopy.getMeasureHeight() * f);
        transitionViewStateCopy.setHeight(measureHeight);
        Iterator<T> it = this.ext.getBackgroundIds().iterator();
        while (it.hasNext()) {
            WidgetState widgetState = transitionViewStateCopy.getWidgetStates().get(Integer.valueOf(((Number) it.next()).intValue()));
            if (widgetState != null) {
                widgetState.setHeight(measureHeight);
            }
        }
        MediaViewHolder.Companion companion = MediaViewHolder.Companion;
        calculateWidgetGroupAlphaForSquishiness(companion.getExpandedBottomActionIds(), transitionViewStateCopy.getMeasureHeight(), transitionViewStateCopy, f);
        calculateWidgetGroupAlphaForSquishiness(companion.getDetailIds(), transitionViewStateCopy.getMeasureHeight(), transitionViewStateCopy, f);
        return transitionViewStateCopy;
    }

    public final TransitionViewState updateViewStateSize(TransitionViewState transitionViewState, int i, TransitionViewState transitionViewState2) {
        TransitionViewState transitionViewStateCopy;
        if (transitionViewState == null || (transitionViewStateCopy = transitionViewState.copy(transitionViewState2)) == null) {
            return null;
        }
        MediaHostState mediaHostState = this.mediaHostStatesManager.getMediaHostStates().get(Integer.valueOf(i));
        MeasurementOutput measurementOutput = this.mediaHostStatesManager.getCarouselSizes().get(Integer.valueOf(i));
        boolean z = false;
        if (measurementOutput != null) {
            if (transitionViewStateCopy.getMeasureHeight() != measurementOutput.getMeasuredHeight() || transitionViewStateCopy.getMeasureWidth() != measurementOutput.getMeasuredWidth()) {
                transitionViewStateCopy.setMeasureHeight(Math.max(measurementOutput.getMeasuredHeight(), transitionViewStateCopy.getMeasureHeight()));
                transitionViewStateCopy.setMeasureWidth(Math.max(measurementOutput.getMeasuredWidth(), transitionViewStateCopy.getMeasureWidth()));
                z = true;
            }
            if (z) {
                transitionViewStateCopy.setHeight(transitionViewStateCopy.getMeasureHeight());
                transitionViewStateCopy.setWidth(transitionViewStateCopy.getMeasureWidth());
                Iterator<T> it = this.ext.getBackgroundIds().iterator();
                while (it.hasNext()) {
                    WidgetState widgetState = transitionViewStateCopy.getWidgetStates().get(Integer.valueOf(((Number) it.next()).intValue()));
                    if (widgetState != null) {
                        widgetState.setHeight(transitionViewStateCopy.getHeight());
                        widgetState.setWidth(transitionViewStateCopy.getWidth());
                    }
                }
            }
        }
        if (z && mediaHostState != null && mediaHostState.getSquishFraction() <= 1.0f) {
            transitionViewStateCopy = squishViewState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(transitionViewStateCopy, mediaHostState.getSquishFraction());
        }
        this.logger.logMediaSize("update to carousel (squish " + (mediaHostState != null ? Float.valueOf(mediaHostState.getSquishFraction()) : null), transitionViewStateCopy.getWidth(), transitionViewStateCopy.getHeight());
        return transitionViewStateCopy;
    }
}
