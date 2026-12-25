package com.android.systemui.media.controls.ui.view;

import android.content.res.Resources;
import android.graphics.Outline;
import android.util.MathUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.android.app.tracing.TraceStateLogger;
import com.android.settingslib.Utils;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.MediaCarouselScrollHandlerExt;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.PageIndicator;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaCarouselScrollHandler {
    public int carouselHeight;
    public int carouselWidth;
    private final Function1 closeGuts;
    public float contentTranslation;
    public int cornerRadius;
    private final Function0 dismissCallback;
    public final MediaCarouselScrollHandlerExt ext;
    private final FalsingManager falsingManager;
    public boolean falsingProtectionNeeded;
    private final GestureDetector gestureDetector;
    private final MediaCarouselScrollHandler$gestureListener$1 gestureListener;
    private final MediaUiEventLogger logger;
    private final DelayableExecutor mainExecutor;
    private ViewGroup mediaContent;
    private final Function0 onVisibleCardChanged;
    private final PageIndicator pageIndicator;
    public int playerWidthPlusPadding;
    public boolean qsExpanded;
    private final View.OnScrollChangeListener scrollChangedListener;
    public int scrollIntoCurrentMedia;
    private final MediaScrollView scrollView;
    public boolean scrollingDisabled;
    private Function1 seekBarUpdateListener;
    public View settingsButton;
    public boolean showsSettingsButton;
    private final Gefingerpoken touchListener;
    private Function0 translationChangedListener;
    public int visibleMediaIndex;
    private final TraceStateLogger visibleStateLogger = new TraceStateLogger("MediaCarouselScrollHandler#visibleToUser", false, false, false, 14);
    public boolean visibleToUser;
    public static final Companion Companion = new Companion();
    private static final MediaCarouselScrollHandler$Companion$CONTENT_TRANSLATION$1 CONTENT_TRANSLATION = new MediaCarouselScrollHandler$Companion$CONTENT_TRANSLATION$1("contentTranslation");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.GestureDetector$OnGestureListener, com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler$gestureListener$1] */
    public MediaCarouselScrollHandler(MediaScrollView mediaScrollView, PageIndicator pageIndicator, DelayableExecutor delayableExecutor, Function0 function0, Function0 function02, Function1 function1, Function1 function12, FalsingManager falsingManager, Function0 function03, MediaUiEventLogger mediaUiEventLogger, Provider provider) {
        this.scrollView = mediaScrollView;
        this.pageIndicator = pageIndicator;
        this.mainExecutor = delayableExecutor;
        this.dismissCallback = function0;
        this.translationChangedListener = function02;
        this.seekBarUpdateListener = function1;
        this.closeGuts = function12;
        this.falsingManager = falsingManager;
        this.onVisibleCardChanged = function03;
        this.logger = mediaUiEventLogger;
        ?? r2 = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler$gestureListener$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return MediaCarouselScrollHandler.access$onFling(this.this$0, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                MediaCarouselScrollHandler mediaCarouselScrollHandler = this.this$0;
                motionEvent.getClass();
                return mediaCarouselScrollHandler.onScroll(motionEvent, motionEvent2, f);
            }
        };
        this.gestureListener = r2;
        MediaCarouselScrollHandler$touchListener$1 mediaCarouselScrollHandler$touchListener$1 = new MediaCarouselScrollHandler$touchListener$1();
        mediaCarouselScrollHandler$touchListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.touchListener = mediaCarouselScrollHandler$touchListener$1;
        MediaCarouselScrollHandler$scrollChangedListener$1 mediaCarouselScrollHandler$scrollChangedListener$1 = new MediaCarouselScrollHandler$scrollChangedListener$1();
        mediaCarouselScrollHandler$scrollChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrollChangedListener = mediaCarouselScrollHandler$scrollChangedListener$1;
        MediaCarouselScrollHandlerExt mediaCarouselScrollHandlerExt = (MediaCarouselScrollHandlerExt) provider.get();
        this.ext = mediaCarouselScrollHandlerExt;
        mediaCarouselScrollHandlerExt.bind(this);
        this.gestureDetector = new GestureDetector(mediaScrollView.getContext(), (GestureDetector.OnGestureListener) r2);
        this.mediaContent = mediaScrollView.getContentContainer();
        mediaScrollView.setTouchListener(mediaCarouselScrollHandler$touchListener$1);
        mediaScrollView.setOverScrollMode(2);
        mediaScrollView.setOnScrollChangeListener(mediaCarouselScrollHandler$scrollChangedListener$1);
        mediaScrollView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (outline != null) {
                    MediaCarouselScrollHandler mediaCarouselScrollHandler = MediaCarouselScrollHandler.this;
                    outline.setRoundRect(0, 0, mediaCarouselScrollHandler.carouselWidth, mediaCarouselScrollHandler.carouselHeight, mediaCarouselScrollHandler.cornerRadius);
                }
            }
        });
    }

    public static final boolean access$onFling(MediaCarouselScrollHandler mediaCarouselScrollHandler, float f, float f2) {
        int i = 0;
        if (!mediaCarouselScrollHandler.scrollingDisabled) {
            float f3 = f * f;
            double d = f2;
            if (f3 >= 0.5d * d * d && f3 >= 1000000.0f) {
                float contentTranslation = mediaCarouselScrollHandler.scrollView.getContentTranslation();
                float maxTranslation = 0.0f;
                if (contentTranslation != 0.0f) {
                    if (Math.signum(f) == Math.signum(contentTranslation) && (!mediaCarouselScrollHandler.falsingProtectionNeeded || !mediaCarouselScrollHandler.falsingManager.isFalseTouch(21))) {
                        maxTranslation = mediaCarouselScrollHandler.getMaxTranslation() * Math.signum(contentTranslation);
                        if (!mediaCarouselScrollHandler.showsSettingsButton) {
                            DelayableExecutor delayableExecutor = mediaCarouselScrollHandler.mainExecutor;
                            MediaCarouselScrollHandler$onFling$1 mediaCarouselScrollHandler$onFling$1 = new MediaCarouselScrollHandler$onFling$1(0);
                            mediaCarouselScrollHandler$onFling$1.this$0 = mediaCarouselScrollHandler;
                            VarHandle.storeStoreFence();
                            delayableExecutor.executeDelayed(mediaCarouselScrollHandler$onFling$1, 100L);
                        }
                    }
                    PhysicsAnimator.Companion.getInstance(mediaCarouselScrollHandler).spring(CONTENT_TRANSLATION, maxTranslation, f, MediaCarouselScrollHandlerKt.translationConfig).start();
                    mediaCarouselScrollHandler.scrollView.setAnimationTargetX(maxTranslation);
                    return true;
                }
                int relativeScrollX = mediaCarouselScrollHandler.scrollView.getRelativeScrollX();
                int i2 = mediaCarouselScrollHandler.playerWidthPlusPadding;
                int i3 = i2 > 0 ? relativeScrollX / i2 : 0;
                if (!mediaCarouselScrollHandler.scrollView.isLayoutRtl() ? f < 0.0f : f > 0.0f) {
                    i3++;
                }
                View childAt = mediaCarouselScrollHandler.mediaContent.getChildAt(Math.min(mediaCarouselScrollHandler.mediaContent.getChildCount() - 1, Math.max(0, i3)));
                DelayableExecutor delayableExecutor2 = mediaCarouselScrollHandler.mainExecutor;
                MediaCarouselScrollHandler$onFling$2 mediaCarouselScrollHandler$onFling$2 = new MediaCarouselScrollHandler$onFling$2(i);
                mediaCarouselScrollHandler$onFling$2.this$0 = mediaCarouselScrollHandler;
                mediaCarouselScrollHandler$onFling$2.$view = childAt;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor2).execute(mediaCarouselScrollHandler$onFling$2);
                return true;
            }
        }
        return false;
    }

    public static final boolean access$onTouch(MediaCarouselScrollHandler mediaCarouselScrollHandler, MotionEvent motionEvent) {
        float fSignum;
        if (!mediaCarouselScrollHandler.scrollingDisabled) {
            boolean z = motionEvent.getAction() == 1;
            if (mediaCarouselScrollHandler.gestureDetector.onTouchEvent(motionEvent)) {
                if (z) {
                    mediaCarouselScrollHandler.scrollView.cancelCurrentScroll();
                    return true;
                }
            } else {
                if (motionEvent.getAction() == 2) {
                    PhysicsAnimator.Companion.getInstance(mediaCarouselScrollHandler).cancel();
                    return false;
                }
                if (z || motionEvent.getAction() == 3) {
                    int relativeScrollX = mediaCarouselScrollHandler.scrollView.getRelativeScrollX();
                    int i = mediaCarouselScrollHandler.playerWidthPlusPadding;
                    int i2 = relativeScrollX % i;
                    int i3 = i2 > i / 2 ? i - i2 : i2 * (-1);
                    if (i3 != 0) {
                        if (mediaCarouselScrollHandler.scrollView.isLayoutRtl()) {
                            i3 = -i3;
                        }
                        int scrollX = mediaCarouselScrollHandler.scrollView.getScrollX() + i3;
                        DelayableExecutor delayableExecutor = mediaCarouselScrollHandler.mainExecutor;
                        MediaCarouselScrollHandler$onTouch$1 mediaCarouselScrollHandler$onTouch$1 = new MediaCarouselScrollHandler$onTouch$1();
                        mediaCarouselScrollHandler$onTouch$1.this$0 = mediaCarouselScrollHandler;
                        mediaCarouselScrollHandler$onTouch$1.$newScrollX = scrollX;
                        VarHandle.storeStoreFence();
                        ((ExecutorImpl) delayableExecutor).execute(mediaCarouselScrollHandler$onTouch$1);
                    }
                    float contentTranslation = mediaCarouselScrollHandler.scrollView.getContentTranslation();
                    if (contentTranslation != 0.0f) {
                        if (Math.abs(contentTranslation) < mediaCarouselScrollHandler.getMaxTranslation() / 2 || (mediaCarouselScrollHandler.falsingProtectionNeeded && mediaCarouselScrollHandler.falsingManager.isFalseTouch(21))) {
                            fSignum = 0.0f;
                        } else {
                            fSignum = Math.signum(contentTranslation) * mediaCarouselScrollHandler.getMaxTranslation();
                            if (!mediaCarouselScrollHandler.showsSettingsButton) {
                                DelayableExecutor delayableExecutor2 = mediaCarouselScrollHandler.mainExecutor;
                                MediaCarouselScrollHandler$onFling$1 mediaCarouselScrollHandler$onFling$1 = new MediaCarouselScrollHandler$onFling$1(1);
                                mediaCarouselScrollHandler$onFling$1.this$0 = mediaCarouselScrollHandler;
                                VarHandle.storeStoreFence();
                                delayableExecutor2.executeDelayed(mediaCarouselScrollHandler$onFling$1, 100L);
                            }
                        }
                        PhysicsAnimator.Companion.getInstance(mediaCarouselScrollHandler).spring(CONTENT_TRANSLATION, fSignum, 0.0f, MediaCarouselScrollHandlerKt.translationConfig).start();
                        mediaCarouselScrollHandler.scrollView.setAnimationTargetX(fSignum);
                        return false;
                    }
                }
            }
        }
        return false;
    }

    private final int getMaxTranslation() {
        if (!this.showsSettingsButton) {
            return this.playerWidthPlusPadding;
        }
        View view = this.settingsButton;
        if (view == null) {
            view = null;
        }
        return view.getWidth();
    }

    public static /* synthetic */ void getScrollChangedListener$annotations() {
    }

    public static /* synthetic */ void getTouchListener$annotations() {
    }

    public static void scrollToPlayer$default(MediaCarouselScrollHandler mediaCarouselScrollHandler, int i) {
        if (mediaCarouselScrollHandler.scrollingDisabled) {
            return;
        }
        View childAt = mediaCarouselScrollHandler.mediaContent.getChildAt(Math.min(mediaCarouselScrollHandler.mediaContent.getChildCount() - 1, i));
        DelayableExecutor delayableExecutor = mediaCarouselScrollHandler.mainExecutor;
        MediaCarouselScrollHandler$onFling$2 mediaCarouselScrollHandler$onFling$2 = new MediaCarouselScrollHandler$onFling$2(1);
        mediaCarouselScrollHandler$onFling$2.this$0 = mediaCarouselScrollHandler;
        mediaCarouselScrollHandler$onFling$2.$view = childAt;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(mediaCarouselScrollHandler$onFling$2, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setContentTranslation(float f) {
        this.contentTranslation = f;
        this.mediaContent.setTranslationX(f);
        updateSettingsPresentation();
        this.translationChangedListener.invoke();
        updateClipToOutline();
        this.ext.onContentTranslation(this.contentTranslation);
    }

    public final float getContentTranslation() {
        return this.contentTranslation;
    }

    public final Function0 getDismissCallback() {
        return this.dismissCallback;
    }

    public final MediaCarouselScrollHandlerExt getExt() {
        return this.ext;
    }

    public final boolean getFalsingProtectionNeeded() {
        return this.falsingProtectionNeeded;
    }

    public final ViewGroup getMediaContent() {
        return this.mediaContent;
    }

    public final int getPlayerWidthPlusPadding() {
        return this.playerWidthPlusPadding;
    }

    public final boolean getQsExpanded() {
        return this.qsExpanded;
    }

    public final View.OnScrollChangeListener getScrollChangedListener() {
        return this.scrollChangedListener;
    }

    public final int getScrollIntoCurrentMedia() {
        return this.scrollIntoCurrentMedia;
    }

    public final boolean getScrollingDisabled() {
        return this.scrollingDisabled;
    }

    public final boolean getShowsSettingsButton() {
        return this.showsSettingsButton;
    }

    public final Gefingerpoken getTouchListener() {
        return this.touchListener;
    }

    public final int getVisibleMediaIndex() {
        return this.visibleMediaIndex;
    }

    public final boolean getVisibleToUser() {
        return this.visibleToUser;
    }

    public final boolean isRtl() {
        return this.scrollView.isLayoutRtl();
    }

    public final void onMediaScrollingChanged(int i, int i2) {
        boolean z = this.scrollIntoCurrentMedia != 0;
        this.scrollIntoCurrentMedia = i2;
        boolean z2 = i2 != 0;
        int i3 = this.visibleMediaIndex;
        if (i != i3 || z != z2) {
            this.visibleMediaIndex = i;
            if (i3 != i && this.visibleToUser) {
                this.logger.logMediaCarouselPage(i);
            }
            this.closeGuts.invoke(Boolean.FALSE);
            updatePlayerVisibilities();
        }
        float f = this.visibleMediaIndex;
        int i4 = this.playerWidthPlusPadding;
        float childCount = f + (i4 > 0 ? i2 / i4 : 0.0f);
        if (this.scrollView.isLayoutRtl()) {
            childCount = (this.mediaContent.getChildCount() - childCount) - 1.0f;
        }
        this.pageIndicator.setLocation(childCount);
        updateClipToOutline();
    }

    public final void onPlayersChanged() throws Resources.NotFoundException {
        updatePlayerVisibilities();
        int dimensionPixelSize = this.scrollView.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_padding);
        int childCount = this.mediaContent.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = this.mediaContent.getChildAt(i);
            int i2 = i == childCount + (-1) ? 0 : dimensionPixelSize;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            if (marginLayoutParams.getMarginEnd() != i2) {
                marginLayoutParams.setMarginEnd(i2);
                childAt.setLayoutParams(marginLayoutParams);
            }
            i++;
        }
    }

    public final void onPrePlayerRemoved(TransitionLayout transitionLayout) {
        int iIndexOfChild = this.mediaContent.indexOfChild(transitionLayout);
        int i = this.visibleMediaIndex;
        boolean z = true;
        boolean z2 = iIndexOfChild <= i;
        if (z2) {
            this.visibleMediaIndex = Math.max(0, i - 1);
        }
        if (!this.scrollView.isLayoutRtl() || this.visibleMediaIndex == 0) {
            z = z2;
        } else if (z2) {
            z = false;
        }
        if (z) {
            MediaScrollView mediaScrollView = this.scrollView;
            mediaScrollView.setScrollX(Math.max(mediaScrollView.getScrollX() - this.playerWidthPlusPadding, 0));
        }
    }

    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
        if (this.scrollingDisabled) {
            return false;
        }
        float x = motionEvent2.getX() - motionEvent.getX();
        float contentTranslation = this.scrollView.getContentTranslation();
        if (contentTranslation == 0.0f && this.scrollView.canScrollHorizontally((int) (-x))) {
            return false;
        }
        float fSignum = contentTranslation - f;
        float fAbs = Math.abs(fSignum);
        if (fAbs > getMaxTranslation() && Math.signum(f) != Math.signum(contentTranslation)) {
            if (Math.abs(contentTranslation) > getMaxTranslation()) {
                fSignum = contentTranslation - (f * 0.2f);
            } else {
                fSignum = Math.signum(fSignum) * (((fAbs - getMaxTranslation()) * 0.2f) + getMaxTranslation());
            }
        }
        if (Math.signum(fSignum) != Math.signum(contentTranslation) && contentTranslation != 0.0f && this.scrollView.canScrollHorizontally(-((int) fSignum))) {
            fSignum = 0.0f;
        }
        PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(this);
        if (companion.isRunning()) {
            companion.spring(CONTENT_TRANSLATION, fSignum, 0.0f, MediaCarouselScrollHandlerKt.translationConfig).start();
        } else {
            setContentTranslation(fSignum);
        }
        this.scrollView.setAnimationTargetX(fSignum);
        return true;
    }

    public final void onSettingsButtonUpdated(View view) {
        this.settingsButton = view;
        if (view == null) {
            view = null;
        }
        Resources resources = view.getResources();
        View view2 = this.settingsButton;
        this.cornerRadius = resources.getDimensionPixelSize(Utils.getThemeAttr(android.R.attr.dialogCornerRadius, (view2 != null ? view2 : null).getContext()));
        updateSettingsPresentation();
        this.scrollView.invalidateOutline();
    }

    public final void resetTranslation(boolean z) {
        if (this.scrollView.getContentTranslation() == 0.0f) {
            return;
        }
        if (z) {
            PhysicsAnimator.Companion.getInstance(this).spring(CONTENT_TRANSLATION, 0.0f, MediaCarouselScrollHandlerKt.translationConfig).start();
            this.scrollView.setAnimationTargetX(0.0f);
        } else {
            PhysicsAnimator.Companion.getInstance(this).cancel();
            setContentTranslation(0.0f);
        }
    }

    public final void scrollByStep(int i) {
        if (this.scrollingDisabled) {
            return;
        }
        int i2 = this.visibleMediaIndex + i;
        if (i2 < this.mediaContent.getChildCount() && i2 >= 0) {
            if (this.scrollView.getContentTranslation() == 0.0f) {
                scrollToPlayer$default(this, i2);
                return;
            } else {
                resetTranslation(true);
                return;
            }
        }
        if (this.showsSettingsButton) {
            float fSignum = Math.signum(-i) * getMaxTranslation();
            if (this.scrollView.isLayoutRtl()) {
                fSignum = -fSignum;
            }
            PhysicsAnimator.Companion.getInstance(this).spring(CONTENT_TRANSLATION, fSignum, MediaCarouselScrollHandlerKt.translationConfig).start();
            this.scrollView.setAnimationTargetX(fSignum);
        }
    }

    public final void scrollToStart() {
        this.scrollView.setRelativeScrollX(0);
    }

    public final void setCarouselBounds(int i, int i2) {
        int i3 = this.carouselHeight;
        if (i2 == i3 && i == i3) {
            return;
        }
        this.carouselWidth = i;
        this.carouselHeight = i2;
        this.scrollView.invalidateOutline();
    }

    public final void setFalsingProtectionNeeded(boolean z) {
        this.falsingProtectionNeeded = z;
    }

    public final void setMediaContent(ViewGroup viewGroup) {
        this.mediaContent = viewGroup;
    }

    public final void setPlayerWidthPlusPadding(int i) {
        this.playerWidthPlusPadding = i;
        int i2 = this.visibleMediaIndex * i;
        int i3 = this.scrollIntoCurrentMedia;
        this.scrollView.setRelativeScrollX(i3 > i ? (i - (i3 - i)) + i2 : i2 + i3);
    }

    public final void setQsExpanded(boolean z) {
        this.qsExpanded = z;
    }

    public final void setScrollIntoCurrentMedia(int i) {
        this.scrollIntoCurrentMedia = i;
    }

    public final void setScrollingDisabled(boolean z) {
        this.scrollingDisabled = z;
    }

    public final void setShowsSettingsButton(boolean z) {
        this.showsSettingsButton = z;
    }

    public final void setVisibleMediaIndex(int i) {
        this.visibleMediaIndex = i;
    }

    public final void setVisibleToUser(boolean z) {
        if (this.visibleToUser != z) {
            this.visibleToUser = z;
            this.seekBarUpdateListener.invoke(Boolean.valueOf(z));
            this.visibleStateLogger.log(String.valueOf(this.visibleToUser));
        }
    }

    public final void updateClipToOutline() {
        this.scrollView.setClipToOutline((this.contentTranslation == 0.0f && this.scrollIntoCurrentMedia == 0) ? false : true);
    }

    public final void updatePlayerVisibilities() {
        boolean z = this.scrollIntoCurrentMedia != 0;
        int childCount = this.mediaContent.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = this.mediaContent.getChildAt(i);
            int i2 = this.visibleMediaIndex;
            childAt.setVisibility((i == i2 || (i == i2 + 1 && z)) ? 0 : 4);
            i++;
        }
        if (z) {
            return;
        }
        this.onVisibleCardChanged.invoke();
    }

    public final void updateSettingsPresentation() {
        if (this.showsSettingsButton) {
            View view = this.settingsButton;
            if (view == null) {
                view = null;
            }
            if (view.getWidth() > 0) {
                float map = MathUtils.map(0.0f, getMaxTranslation(), 0.0f, 1.0f, Math.abs(this.contentTranslation));
                float f = 1.0f - map;
                View view2 = this.settingsButton;
                if (view2 == null) {
                    view2 = null;
                }
                float width = (-view2.getWidth()) * f * 0.3f;
                boolean zIsLayoutRtl = this.scrollView.isLayoutRtl();
                float f2 = this.contentTranslation;
                if (zIsLayoutRtl) {
                    if (f2 > 0.0f) {
                        float width2 = this.scrollView.getWidth() - width;
                        View view3 = this.settingsButton;
                        if (view3 == null) {
                            view3 = null;
                        }
                        width = -(width2 - view3.getWidth());
                    } else {
                        width = -width;
                    }
                } else if (f2 <= 0.0f) {
                    float width3 = this.scrollView.getWidth() - width;
                    View view4 = this.settingsButton;
                    if (view4 == null) {
                        view4 = null;
                    }
                    width = width3 - view4.getWidth();
                }
                float f3 = f * 50.0f;
                View view5 = this.settingsButton;
                if (view5 == null) {
                    view5 = null;
                }
                view5.setRotation(f3 * (-Math.signum(this.contentTranslation)));
                float fSaturate = MathUtils.saturate(MathUtils.map(0.5f, 1.0f, 0.0f, 1.0f, map));
                View view6 = this.settingsButton;
                if (view6 == null) {
                    view6 = null;
                }
                view6.setAlpha(fSaturate);
                View view7 = this.settingsButton;
                if (view7 == null) {
                    view7 = null;
                }
                view7.setVisibility(fSaturate != 0.0f ? 0 : 4);
                View view8 = this.settingsButton;
                if (view8 == null) {
                    view8 = null;
                }
                view8.setTranslationX(width);
                View view9 = this.settingsButton;
                if (view9 == null) {
                    view9 = null;
                }
                int height = this.scrollView.getHeight();
                view9.setTranslationY((height - (this.settingsButton != null ? r9 : null).getHeight()) / 2.0f);
                return;
            }
        }
        View view10 = this.settingsButton;
        (view10 != null ? view10 : null).setVisibility(4);
    }
}
