package com.coui.appcompat.seekbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.seekbar.animation.LoadingDragReturnHandler;
import com.coui.appcompat.seekbar.animation.ThumbStateAnimationHandler;
import com.coui.appcompat.seekbar.core.COUISeekBarAdvanced;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.effect.BlurBlendEffectRenderer;
import com.coui.appcompat.seekbar.effect.ConicLightEffectRenderer;
import com.coui.appcompat.seekbar.effect.LoadingEffectRenderer;
import com.coui.appcompat.seekbar.effect.TouchMotionEffectRenderer;
import com.coui.appcompat.seekbar.handler.HorizontalOrientationHandler;
import com.coui.appcompat.seekbar.handler.IOrientationHandler;
import com.coui.appcompat.seekbar.renderer.IProgressRenderer;
import com.coui.appcompat.seekbar.renderer.IThumbRenderer;
import com.coui.appcompat.seekbar.renderer.IntentConicProgressRenderer;
import com.coui.appcompat.seekbar.renderer.IntentThumbRenderer;
import com.coui.appcompat.seekbar.renderer.SecondaryProgressRenderer;
import com.coui.appcompat.seekbar.shader.ConicLightPaintHostDrawer;
import com.coui.appcompat.seekbar.shader.IConicLightDrawer;
import com.support.seekbar.R$styleable;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class COUIIntentSeekBar extends COUISeekBarAdvanced {
    public static final Companion Companion = new Companion();
    private static final String TAG = "COUIIntentSeekBar";
    public final BlurBlendEffectRenderer mBlurBlendRenderer;
    private final int[] mColorResult;
    public boolean mColorsDirty;
    public int mConicLightColor;
    private IConicLightDrawer mConicLightDrawer;
    public boolean mConicLightEnabled;
    public final ConicLightEffectRenderer mConicLightRenderer;
    private VisualState mCurrentVisualState;
    public boolean mFollowSystemTheme;
    public boolean mHoldToSpeedUpConeLightActive;
    public int mLastDrawnSecondaryProgressForSnap;
    private final LoadingDragReturnHandler mLoadingDragReturnHandler;
    public final LoadingEffectRenderer mLoadingRenderer;
    private OnLoadingDragReturnCompleteListener mOnLoadingDragReturnCompleteListener;
    private PlaybackState mPlaybackState;
    public final int mPrimaryAttrId;
    private final Path mProgressClipPath;
    public final int mQuaternaryAttrId;
    private COUISpringAnimation mSecondaryProgressAnim;
    public final SecondaryProgressRenderer mSecondaryProgressRenderer;
    private IntentSeekBarSize mSize;
    private final COUIIntentSeekBar$mThumbStateCallback$1 mThumbStateCallback;
    private final Lazy mThumbStateHandler$delegate;
    public final TouchMotionEffectRenderer mTouchMotionEffectRenderer;
    public int mUseMaterialEffect;
    private Integer mUserBackgroundColor;
    private Integer mUserProgressColor;
    private Integer mUserSecondaryProgressColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnLoadingDragReturnCompleteListener {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    final class VisualState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VisualState[] $VALUES;
        public static final VisualState DRAGGING_CONE_LIGHT;
        public static final VisualState LOADING_FULL;
        public static final VisualState LOADING_PARTIAL;
        public static final VisualState PLAYING_CONE_LIGHT;
        public static final VisualState STATIC;

        static {
            VisualState visualState = new VisualState("STATIC", 0);
            STATIC = visualState;
            VisualState visualState2 = new VisualState("PLAYING_CONE_LIGHT", 1);
            PLAYING_CONE_LIGHT = visualState2;
            VisualState visualState3 = new VisualState("DRAGGING_CONE_LIGHT", 2);
            DRAGGING_CONE_LIGHT = visualState3;
            VisualState visualState4 = new VisualState("LOADING_FULL", 3);
            LOADING_FULL = visualState4;
            VisualState visualState5 = new VisualState("LOADING_PARTIAL", 4);
            LOADING_PARTIAL = visualState5;
            VisualState[] visualStateArr = {visualState, visualState2, visualState3, visualState4, visualState5};
            $VALUES = visualStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(visualStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static VisualState valueOf(String str) {
            return (VisualState) Enum.valueOf(VisualState.class, str);
        }

        public static VisualState[] values() {
            return (VisualState[]) $VALUES.clone();
        }
    }

    public COUIIntentSeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        super(context, attributeSet, i, i2);
        this.mProgressClipPath = new Path();
        this.mQuaternaryAttrId = R.attr.couiColorLabelQuaternary;
        this.mPrimaryAttrId = R.attr.couiColorLabelPrimary;
        this.mColorsDirty = true;
        PlaybackState playbackState = PlaybackState.IDLE;
        this.mPlaybackState = playbackState;
        this.mCurrentVisualState = VisualState.STATIC;
        this.mThumbStateHandler$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.seekbar.COUIIntentSeekBar$mThumbStateHandler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ThumbStateAnimationHandler invoke() {
                return new ThumbStateAnimationHandler(this.this$0.getState(), this.this$0.mThumbStateCallback);
            }
        });
        COUIIntentSeekBar$mThumbStateCallback$1 cOUIIntentSeekBar$mThumbStateCallback$1 = new COUIIntentSeekBar$mThumbStateCallback$1();
        cOUIIntentSeekBar$mThumbStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mThumbStateCallback = cOUIIntentSeekBar$mThumbStateCallback$1;
        this.mSize = IntentSeekBarSize.DEFAULT;
        this.mFollowSystemTheme = true;
        int i3 = -1;
        this.mUseMaterialEffect = -1;
        this.mConicLightColor = -493674;
        COUIIntentSeekBar$mLoadingDragReturnHandler$1 cOUIIntentSeekBar$mLoadingDragReturnHandler$1 = new COUIIntentSeekBar$mLoadingDragReturnHandler$1();
        cOUIIntentSeekBar$mLoadingDragReturnHandler$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLoadingDragReturnHandler = new LoadingDragReturnHandler(cOUIIntentSeekBar$mLoadingDragReturnHandler$1);
        this.mColorResult = new int[3];
        this.mLastDrawnSecondaryProgressForSnap = Integer.MIN_VALUE;
        setInvalidatePixelThreshold(1.0f);
        this.mSecondaryProgressRenderer = new SecondaryProgressRenderer();
        ConicLightEffectRenderer conicLightEffectRenderer = new ConicLightEffectRenderer(this);
        this.mConicLightRenderer = conicLightEffectRenderer;
        addEffect(conicLightEffectRenderer);
        this.mLoadingRenderer = new LoadingEffectRenderer(this);
        this.mBlurBlendRenderer = new BlurBlendEffectRenderer(this);
        TouchMotionEffectRenderer touchMotionEffectRenderer = new TouchMotionEffectRenderer(context, this);
        this.mTouchMotionEffectRenderer = touchMotionEffectRenderer;
        addEffect(touchMotionEffectRenderer);
        int[] iArr = R$styleable.COUIIntentSeekBar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        int[] iArr2 = R$styleable.COUISeekBar;
        typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr2, i, i2);
        try {
            this.mSize = IntentSeekBarSize.Companion.fromInt(typedArrayObtainStyledAttributes.getInt(6, 0));
            applySizeHeight();
            this.mFollowSystemTheme = typedArrayObtainStyledAttributes.getBoolean(2, true);
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, iArr2, 0, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes3.hasValue(2);
            boolean zHasValue2 = typedArrayObtainStyledAttributes3.hasValue(14);
            boolean zHasValue3 = typedArrayObtainStyledAttributes2.hasValue(9);
            typedArrayObtainStyledAttributes2.recycle();
            typedArrayObtainStyledAttributes3.recycle();
            if (zHasValue && (colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(2)) != null) {
                this.mUserBackgroundColor = Integer.valueOf(getColor(this, colorStateList3, context.getColor(R.color.coui_seekbar_background_selector)));
                this.mFollowSystemTheme = false;
            }
            if (zHasValue2 && (colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(14)) != null) {
                this.mUserProgressColor = Integer.valueOf(getColor(this, colorStateList2, context.getColor(R.color.coui_seekbar_progress_selector)));
                this.mFollowSystemTheme = false;
            }
            if (zHasValue3 && (colorStateList = typedArrayObtainStyledAttributes.getColorStateList(9)) != null) {
                this.mUserSecondaryProgressColor = Integer.valueOf(getColor(this, colorStateList, context.getColor(R.color.coui_seekbar_progress_color_normal)));
                this.mFollowSystemTheme = false;
            }
            getState().setShowThumb(typedArrayObtainStyledAttributes.getBoolean(5, false));
            getState().setShowSecondaryProgress(typedArrayObtainStyledAttributes.getBoolean(4, true));
            this.mConicLightEnabled = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.mConicLightColor = typedArrayObtainStyledAttributes.getColor(1, -493674);
            int i4 = typedArrayObtainStyledAttributes.getInt(7, -1);
            if (i4 == -1 || i4 == 0 || i4 == 1) {
                i3 = i4;
            }
            this.mUseMaterialEffect = i3;
            int i5 = typedArrayObtainStyledAttributes.getInt(3, 0);
            PlaybackState[] playbackStateArrValues = PlaybackState.values();
            PlaybackState playbackState2 = (PlaybackState) ArraysKt___ArraysKt.getOrNull(playbackStateArrValues, RangesKt___RangesKt.coerceIn(i5, 0, playbackStateArrValues.length - 1));
            if (playbackState2 != null) {
                playbackState = playbackState2;
            }
            this.mPlaybackState = playbackState;
            this.mCurrentVisualState = resolveVisualState();
            boolean z = typedArrayObtainStyledAttributes.getBoolean(8, false);
            getResources().getDimensionPixelSize(R.dimen.coui_seekbar_intent_thumb_out_shade_radius);
            getState().setMoveType(z ? 0 : 2);
            typedArrayObtainStyledAttributes.recycle();
            applyIntentColors();
            this.mColorsDirty = false;
            try {
                getState().setProgressEnlargeScale(typedArrayObtainStyledAttributes.getFloat(15, 4.0f));
                getState().setPaddingHorizontal(typedArrayObtainStyledAttributes.getDimension(18, getResources().getDimension(R.dimen.coui_seekbar_progress_padding_horizontal)));
                typedArrayObtainStyledAttributes.recycle();
                initEnlargeAnim();
                getState().setExtendProgressRectForRoundCorner(false);
                getState().setSupportDeformation(false);
                updateBlurBlendRendererState();
                conicLightEffectRenderer.setSizeType(this.mSize);
                conicLightEffectRenderer.setConicLightColor(this.mConicLightColor);
                refreshConicLightActivation();
                IProgressRenderer mProgressRenderer = getMProgressRenderer();
                IntentConicProgressRenderer intentConicProgressRenderer = mProgressRenderer instanceof IntentConicProgressRenderer ? (IntentConicProgressRenderer) mProgressRenderer : null;
                if (intentConicProgressRenderer != null) {
                    intentConicProgressRenderer.setProgressColorA(this.mConicLightColor);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final ThumbStateAnimationHandler getMThumbStateHandler() {
        return (ThumbStateAnimationHandler) this.mThumbStateHandler$delegate.getValue();
    }

    public static boolean isConicLightCapabilitySupported() {
        return (COUIMaterialStateManager.INSTANCE.isLowAnimationLevel() || !COUIMaterialStateManager.materialVersionCheck() || !COUIMaterialStateManager.MATERIAL_FEATURE_ENABLE || COUIMaterialStateManager.IS_LOW_POWER_MODE || COUIMaterialStateManager.IS_SUPER_POWER_SAVE_MODE) ? false : true;
    }

    public final void applyConicLightModeForVisualState(VisualState visualState) {
        if (isConicLightProgressStyle()) {
            int iOrdinal = visualState.ordinal();
            ConicLightEffectRenderer.ConicLightMode conicLightMode = iOrdinal != 1 ? iOrdinal != 2 ? ConicLightEffectRenderer.ConicLightMode.OFF : ConicLightEffectRenderer.ConicLightMode.DRAGGING : ConicLightEffectRenderer.ConicLightMode.PLAYING;
            ConicLightEffectRenderer conicLightEffectRenderer = this.mConicLightRenderer;
            if (conicLightEffectRenderer == null) {
                conicLightEffectRenderer = null;
            }
            conicLightEffectRenderer.transitionTo(conicLightMode);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyIntentColors() {
        /*
            r7 = this;
            boolean r0 = r7.mFollowSystemTheme
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L51
            int r0 = r7.mQuaternaryAttrId
            if (r0 == 0) goto L43
            int r0 = r7.mPrimaryAttrId
            if (r0 == 0) goto L43
            android.content.Context r0 = r7.getContext()
            int r4 = r7.mQuaternaryAttrId
            int r0 = com.coui.appcompat.contextutil.COUIContextUtil.getAttrColor(r4, r3, r0)
            android.content.Context r4 = r7.getContext()
            int r5 = r7.mPrimaryAttrId
            int r4 = com.coui.appcompat.contextutil.COUIContextUtil.getAttrColor(r5, r3, r4)
            android.content.Context r5 = r7.getContext()
            int r6 = r7.mQuaternaryAttrId
            int r5 = com.coui.appcompat.contextutil.COUIContextUtil.getAttrColor(r6, r3, r5)
            if (r0 == 0) goto L34
            if (r4 == 0) goto L34
            if (r5 == 0) goto L34
            goto L83
        L34:
            int[] r0 = r7.mColorResult
            r7.getThemeFallbackColors(r0)
            int[] r0 = r7.mColorResult
            r3 = r0[r3]
            r4 = r0[r2]
            r5 = r0[r1]
        L41:
            r0 = r3
            goto L83
        L43:
            int[] r0 = r7.mColorResult
            r7.getThemeFallbackColors(r0)
            int[] r0 = r7.mColorResult
            r3 = r0[r3]
            r4 = r0[r2]
            r5 = r0[r1]
            goto L41
        L51:
            int[] r0 = r7.mColorResult
            android.content.Context r4 = r7.getContext()
            r5 = 2131101336(0x7f060698, float:1.7815079E38)
            int r4 = r4.getColor(r5)
            r0[r3] = r4
            android.content.Context r4 = r7.getContext()
            r5 = 2131101337(0x7f060699, float:1.781508E38)
            int r4 = r4.getColor(r5)
            r0[r2] = r4
            android.content.Context r4 = r7.getContext()
            r5 = 2131101338(0x7f06069a, float:1.7815083E38)
            int r4 = r4.getColor(r5)
            r0[r1] = r4
            int[] r0 = r7.mColorResult
            r3 = r0[r3]
            r4 = r0[r2]
            r5 = r0[r1]
            goto L41
        L83:
            com.coui.appcompat.seekbar.core.SeekBarState r1 = r7.getState()
            java.lang.Integer r2 = r7.mUserBackgroundColor
            if (r2 == 0) goto L8f
            int r0 = r2.intValue()
        L8f:
            r1.setBackgroundColor(r0)
            com.coui.appcompat.seekbar.core.SeekBarState r0 = r7.getState()
            java.lang.Integer r1 = r7.mUserProgressColor
            if (r1 == 0) goto L9f
            int r1 = r1.intValue()
            goto La0
        L9f:
            r1 = r4
        La0:
            r0.setProgressColor(r1)
            com.coui.appcompat.seekbar.core.SeekBarState r0 = r7.getState()
            java.lang.Integer r1 = r7.mUserSecondaryProgressColor
            if (r1 == 0) goto Lb0
            int r1 = r1.intValue()
            goto Lb1
        Lb0:
            r1 = r5
        Lb1:
            r0.setSecondaryProgressColor(r1)
            com.coui.appcompat.seekbar.renderer.IProgressRenderer r0 = r7.getMProgressRenderer()
            if (r0 == 0) goto Lbd
            r0.setProgressColor(r4)
        Lbd:
            com.coui.appcompat.seekbar.renderer.SecondaryProgressRenderer r0 = r7.mSecondaryProgressRenderer
            if (r0 != 0) goto Lc2
            r0 = 0
        Lc2:
            r0.setSecondaryProgressColor(r5)
            boolean r0 = r7.mFollowSystemTheme
            if (r0 == 0) goto Ld5
            android.content.Context r0 = r7.getContext()
            r1 = 2131101339(0x7f06069b, float:1.7815085E38)
            int r0 = r0.getColor(r1)
            goto Le0
        Ld5:
            android.content.Context r0 = r7.getContext()
            r1 = 2131101340(0x7f06069c, float:1.7815087E38)
            int r0 = r0.getColor(r1)
        Le0:
            com.coui.appcompat.seekbar.core.SeekBarState r1 = r7.getState()
            r1.setThumbColor(r0)
            com.coui.appcompat.seekbar.renderer.IThumbRenderer r7 = r7.getMThumbRenderer()
            if (r7 == 0) goto Lf0
            r7.setThumbColor(r0)
        Lf0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.COUIIntentSeekBar.applyIntentColors():void");
    }

    public final void applySizeHeight() throws Resources.NotFoundException {
        Pair pair;
        Pair pair2;
        int iOrdinal = this.mSize.ordinal();
        if (iOrdinal == 0) {
            pair = TuplesKt.to(Integer.valueOf(R.dimen.coui_seekbar_intent_height_default), Integer.valueOf(R.dimen.coui_seekbar_intent_max_background_height_default));
        } else if (iOrdinal == 1) {
            pair = TuplesKt.to(Integer.valueOf(R.dimen.coui_seekbar_intent_height_small), Integer.valueOf(R.dimen.coui_seekbar_intent_max_background_height_small));
        } else {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            pair = TuplesKt.to(Integer.valueOf(R.dimen.coui_seekbar_intent_height_large), Integer.valueOf(R.dimen.coui_seekbar_intent_max_background_height_large));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        float dimension = getResources().getDimension(iIntValue);
        float dimension2 = getResources().getDimension(iIntValue2);
        getState().setProgressHeight(dimension);
        getState().setBackgroundHeight(dimension);
        getState().setCurProgressHeight(dimension);
        getState().setCurBackgroundHeight(dimension);
        setMMaxBackgroundHeight(dimension2);
        int iOrdinal2 = this.mSize.ordinal();
        if (iOrdinal2 == 0) {
            pair2 = TuplesKt.to(Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_radius_default), Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_max_radius_default));
        } else if (iOrdinal2 == 1) {
            pair2 = TuplesKt.to(Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_radius_small), Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_max_radius_small));
        } else {
            if (iOrdinal2 != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            pair2 = TuplesKt.to(Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_radius_large), Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_max_radius_large));
        }
        int iIntValue3 = ((Number) pair2.component1()).intValue();
        int iIntValue4 = ((Number) pair2.component2()).intValue();
        getState().setThumbRadius(getResources().getDimension(iIntValue3));
        getState().setThumbMaxRadius(getResources().getDimension(iIntValue4));
        getState().setThumbOutRadius(getState().getThumbRadius());
        getState().setCurThumbRadius(getState().getThumbRadius());
    }

    public final void applyVisualState() {
        VisualState visualStateResolveVisualState = resolveVisualState();
        VisualState visualState = this.mCurrentVisualState;
        if (visualState != visualStateResolveVisualState) {
            this.mCurrentVisualState = visualStateResolveVisualState;
            applyConicLightModeForVisualState(visualStateResolveVisualState);
            int iOrdinal = visualState.ordinal();
            if (iOrdinal == 3) {
                LoadingEffectRenderer loadingEffectRenderer = this.mLoadingRenderer;
                if (loadingEffectRenderer == null) {
                    loadingEffectRenderer = null;
                }
                loadingEffectRenderer.stopInitialLoading(visualStateResolveVisualState == VisualState.DRAGGING_CONE_LIGHT);
            } else if (iOrdinal == 4) {
                LoadingEffectRenderer loadingEffectRenderer2 = this.mLoadingRenderer;
                if (loadingEffectRenderer2 == null) {
                    loadingEffectRenderer2 = null;
                }
                loadingEffectRenderer2.stopBuffering();
            }
            int iOrdinal2 = visualStateResolveVisualState.ordinal();
            if (iOrdinal2 == 3) {
                LoadingEffectRenderer loadingEffectRenderer3 = this.mLoadingRenderer;
                (loadingEffectRenderer3 != null ? loadingEffectRenderer3 : null).startInitialLoading();
            } else {
                if (iOrdinal2 != 4) {
                    return;
                }
                LoadingEffectRenderer loadingEffectRenderer4 = this.mLoadingRenderer;
                (loadingEffectRenderer4 != null ? loadingEffectRenderer4 : null).startBuffering();
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public IProgressRenderer createProgressRenderer() {
        return new IntentConicProgressRenderer(this);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public IThumbRenderer createThumbRenderer() {
        return new IntentThumbRenderer();
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced, com.coui.appcompat.seekbar.core.COUISeekBarCore, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TouchMotionEffectRenderer touchMotionEffectRenderer = this.mTouchMotionEffectRenderer;
        if (touchMotionEffectRenderer == null) {
            touchMotionEffectRenderer = null;
        }
        touchMotionEffectRenderer.handleTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public void drawActiveTrack(Canvas canvas) {
        IThumbRenderer mThumbRenderer;
        IOrientationHandler mOrientationHandler;
        IProgressRenderer mProgressRenderer;
        IOrientationHandler mOrientationHandler2;
        IProgressRenderer mProgressRenderer2;
        SeekBarState state = getState();
        if (this.mCurrentVisualState == VisualState.LOADING_FULL) {
            drawBackground(canvas);
            LoadingEffectRenderer loadingEffectRenderer = this.mLoadingRenderer;
            (loadingEffectRenderer != null ? loadingEffectRenderer : null).drawInitialLoading(canvas, state);
            return;
        }
        float backgroundRadiusForDraw = getBackgroundRadiusForDraw();
        this.mProgressClipPath.reset();
        this.mProgressClipPath.addRoundRect(getMBackgroundRect(), backgroundRadiusForDraw, backgroundRadiusForDraw, Path.Direction.CW);
        if (this.mCurrentVisualState == VisualState.LOADING_PARTIAL) {
            canvas.save();
            canvas.clipPath(this.mProgressClipPath);
            LoadingEffectRenderer loadingEffectRenderer2 = this.mLoadingRenderer;
            if (loadingEffectRenderer2 == null) {
                loadingEffectRenderer2 = null;
            }
            loadingEffectRenderer2.drawBufferingLoading(canvas, state);
            if (state.getShowProgress() && getMProgressRenderer() != null && (mProgressRenderer2 = getMProgressRenderer()) != null) {
                mProgressRenderer2.drawProgress(canvas, state);
            }
            canvas.restore();
            LoadingEffectRenderer loadingEffectRenderer3 = this.mLoadingRenderer;
            if ((loadingEffectRenderer3 == null ? null : loadingEffectRenderer3).mInitialTailActive) {
                (loadingEffectRenderer3 != null ? loadingEffectRenderer3 : null).drawInitialLoading(canvas, state);
            }
            if (!state.getShowThumb() || !shouldDrawThumbNow() || getMOrientationHandler() == null || getMThumbRenderer() == null) {
                return;
            }
            if ((!state.getShowProgress() || state.getProgress() <= state.getMin()) && (mOrientationHandler2 = getMOrientationHandler()) != null) {
                ((HorizontalOrientationHandler) mOrientationHandler2).calculateProgressRect(getMTempRect(), state);
            }
            IThumbRenderer mThumbRenderer2 = getMThumbRenderer();
            if (mThumbRenderer2 != null) {
                mThumbRenderer2.drawThumb(canvas, state);
                return;
            }
            return;
        }
        canvas.save();
        canvas.clipPath(this.mProgressClipPath);
        if (state.getShowProgress()) {
            SecondaryProgressRenderer secondaryProgressRenderer = this.mSecondaryProgressRenderer;
            if (secondaryProgressRenderer == null) {
                secondaryProgressRenderer = null;
            }
            secondaryProgressRenderer.drawProgress(canvas, state);
        }
        if (state.getShowProgress() && getMProgressRenderer() != null && (mProgressRenderer = getMProgressRenderer()) != null) {
            mProgressRenderer.drawProgress(canvas, state);
        }
        canvas.restore();
        LoadingEffectRenderer loadingEffectRenderer4 = this.mLoadingRenderer;
        if ((loadingEffectRenderer4 == null ? null : loadingEffectRenderer4).mInitialTailActive) {
            (loadingEffectRenderer4 != null ? loadingEffectRenderer4 : null).drawInitialLoading(canvas, state);
        }
        if (state.getShowThumb() && getMOrientationHandler() != null && ((!state.getShowProgress() || state.getProgress() <= state.getMin()) && (mOrientationHandler = getMOrientationHandler()) != null)) {
            ((HorizontalOrientationHandler) mOrientationHandler).calculateProgressRect(getMTempRect(), state);
        }
        boolean showThumb = state.getShowThumb();
        if (state.getShowThumb()) {
            state.setShowThumb(shouldDrawThumbNow());
        }
        if (state.getShowThumb() && getMThumbRenderer() != null && (mThumbRenderer = getMThumbRenderer()) != null) {
            mThumbRenderer.drawThumb(canvas, state);
        }
        state.setShowThumb(showThumb);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public void drawBackground(Canvas canvas) {
        if (getMOrientationHandler() == null) {
            return;
        }
        IOrientationHandler mOrientationHandler = getMOrientationHandler();
        if (mOrientationHandler != null) {
            ((HorizontalOrientationHandler) mOrientationHandler).calculateBackgroundRect(getMBackgroundRect(), this, getMState());
        }
        BlurBlendEffectRenderer blurBlendEffectRenderer = this.mBlurBlendRenderer;
        if (!(blurBlendEffectRenderer == null ? null : blurBlendEffectRenderer).mEnabled) {
            drawInactiveTrack(canvas);
            return;
        }
        if (blurBlendEffectRenderer == null) {
            blurBlendEffectRenderer = null;
        }
        blurBlendEffectRenderer.updateBaseParams(getMBackgroundRect(), getBackgroundRadiusForDraw());
    }

    public final void executeThumbReleaseAfterDrag() {
        if (!getState().getShowThumb()) {
            super.releaseThumbScaleAnim();
        } else if (this.mPlaybackState == PlaybackState.PAUSED) {
            super.releaseThumbScaleAnim();
        } else {
            getMThumbStateHandler().startTransition(getState().getCurThumbRadius(), 0.0f, false);
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public float getBackgroundHorizontalInset(SeekBarState seekBarState) {
        return 0.0f;
    }

    public final int getConicLightColor() {
        return this.mConicLightColor;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public float getDefaultBackgroundEnlargeScale() {
        return 6.0f;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public float getMinEnlargeHeight() {
        return getContext().getResources().getDisplayMetrics().density * 2.0f;
    }

    public final PlaybackState getPlaybackState() {
        return this.mPlaybackState;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public float getProgressRectHeight(SeekBarState seekBarState) {
        return seekBarState.getCurBackgroundHeight();
    }

    @Override // android.widget.ProgressBar
    public int getSecondaryProgress() {
        return getState().getSecondaryProgress();
    }

    public final IntentSeekBarSize getSize() {
        return this.mSize;
    }

    public final void getThemeFallbackColors(int[] iArr) {
        iArr[0] = getContext().getColor(R.color.coui_seekbar_background_color_normal);
        iArr[1] = getContext().getColor(R.color.coui_seekbar_progress_color_normal);
        iArr[2] = getContext().getColor(R.color.coui_seekbar_secondary_progress_color);
    }

    public final int getUseMaterialEffect() {
        return this.mUseMaterialEffect;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced
    public void initAdvancedFeatures(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISeekBar, i, i2);
        try {
            getState().setEnableVibrator(typedArrayObtainStyledAttributes.getBoolean(8, true));
            getState().setEnableAdaptiveVibrator(typedArrayObtainStyledAttributes.getBoolean(0, false));
            getState().setPhysicalEnabled(typedArrayObtainStyledAttributes.getBoolean(13, true));
            getState().setStartFromMiddle(typedArrayObtainStyledAttributes.getBoolean(28, false));
            typedArrayObtainStyledAttributes.recycle();
            initPhysicsAnimation(context);
            initFlexibleFollowHand();
            initClickAnimation();
            initVibrationFeedback(context);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final boolean isConicLightProgressStyle() {
        int i = this.mUseMaterialEffect;
        if (i != 0) {
            return i == 1 || (this.mConicLightEnabled && !this.mFollowSystemTheme && isConicLightCapabilitySupported());
        }
        return false;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced, com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        this.mHoldToSpeedUpConeLightActive = false;
        ConicLightEffectRenderer conicLightEffectRenderer = this.mConicLightRenderer;
        if (conicLightEffectRenderer == null) {
            conicLightEffectRenderer = null;
        }
        conicLightEffectRenderer.release();
        LoadingEffectRenderer loadingEffectRenderer = this.mLoadingRenderer;
        if (loadingEffectRenderer == null) {
            loadingEffectRenderer = null;
        }
        loadingEffectRenderer.release();
        this.mLoadingDragReturnHandler.cancel();
        getMThumbStateHandler().cancel();
        BlurBlendEffectRenderer blurBlendEffectRenderer = this.mBlurBlendRenderer;
        if (blurBlendEffectRenderer == null) {
            blurBlendEffectRenderer = null;
        }
        blurBlendEffectRenderer.clearOnDetach();
        TouchMotionEffectRenderer touchMotionEffectRenderer = this.mTouchMotionEffectRenderer;
        if (touchMotionEffectRenderer == null) {
            touchMotionEffectRenderer = null;
        }
        touchMotionEffectRenderer.release();
        IProgressRenderer mProgressRenderer = getMProgressRenderer();
        IntentConicProgressRenderer intentConicProgressRenderer = mProgressRenderer instanceof IntentConicProgressRenderer ? (IntentConicProgressRenderer) mProgressRenderer : null;
        if (intentConicProgressRenderer != null) {
            intentConicProgressRenderer.release();
        }
        COUISpringAnimation cOUISpringAnimation = this.mSecondaryProgressAnim;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void onHeightSpringUpdate(float f) throws Resources.NotFoundException {
        super.onHeightSpringUpdate(f);
        float progressEnlargeScale = getState().getProgressEnlargeScale();
        if (progressEnlargeScale <= 0.0f) {
            getState().setProgressEnlargeScale(4.0f);
            progressEnlargeScale = 4.0f;
        }
        float progressHeight = getState().getProgressHeight();
        if (progressHeight <= 0.0f) {
            progressHeight = getContext().getResources().getDimension(R.dimen.coui_seekbar_progress_height);
            getState().setProgressHeight(progressHeight);
        }
        getState().setCurProgressHeight((((progressHeight * progressEnlargeScale) - progressHeight) * f) + progressHeight);
        float progressRadius = getState().getProgressRadius();
        getState().setCurProgressRadius((((progressEnlargeScale * progressRadius) - progressRadius) * f) + progressRadius);
        getMThumbStateHandler().checkPendingShrink(f);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        float mMaxBackgroundHeight;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (getState().getShowThumb()) {
            mMaxBackgroundHeight = Math.max(getMMaxBackgroundHeight(), getState().getThumbMaxRadius() * 2.0f);
        } else {
            mMaxBackgroundHeight = getMMaxBackgroundHeight();
        }
        int iMax = (int) (Math.max(mMaxBackgroundHeight, getContext().getResources().getDisplayMetrics().density * 24.0f) + getPaddingTop() + getPaddingBottom());
        if (1073741824 != mode || size < iMax) {
            size = iMax;
        }
        setMeasuredDimension(size2, size);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced
    public final void onPhysicsFlingEnd() {
        if (this.mLoadingDragReturnHandler.isReturning) {
            return;
        }
        super.onPhysicsFlingEnd();
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced, com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        TouchMotionEffectRenderer touchMotionEffectRenderer = this.mTouchMotionEffectRenderer;
        if (touchMotionEffectRenderer == null) {
            touchMotionEffectRenderer = null;
        }
        touchMotionEffectRenderer.onViewSizeChanged(i, i2);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced, com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        LoadingDragReturnHandler loadingDragReturnHandler = this.mLoadingDragReturnHandler;
        if (motionEvent.getAction() == 0) {
            loadingDragReturnHandler.cancel();
            if (loadingDragReturnHandler.isEnabled && this.mPlaybackState == PlaybackState.LOADING_INITIAL) {
                loadingDragReturnHandler.setDraggingDuringLoading(true);
                applyVisualState();
            }
        }
        boolean z2 = getState().isDragging || getMStartDragging();
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        boolean z3 = getState().isDragging || getMStartDragging();
        if (loadingDragReturnHandler.isEnabled && loadingDragReturnHandler.isDraggingDuringLoading && z2 && !z3) {
            loadingDragReturnHandler.setDraggingDuringLoading(false);
            loadingDragReturnHandler.setReturning(true);
            z = true;
        } else {
            z = false;
        }
        if (loadingDragReturnHandler.isDraggingDuringLoading && !z2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            loadingDragReturnHandler.setDraggingDuringLoading(false);
            applyVisualState();
        }
        if (z2 != z3) {
            applyVisualState();
        }
        if (z) {
            loadingDragReturnHandler.startReturnAnimation();
        }
        return zOnTouchEvent;
    }

    public final void refreshConicLightActivation() {
        int i = this.mUseMaterialEffect;
        if (i == 0 || !(i == 1 || (this.mConicLightEnabled && isConicLightCapabilitySupported()))) {
            ConicLightEffectRenderer conicLightEffectRenderer = this.mConicLightRenderer;
            (conicLightEffectRenderer != null ? conicLightEffectRenderer : null).resetToOff();
        } else if (this.mConicLightDrawer == null) {
            ConicLightPaintHostDrawer conicLightPaintHostDrawer = new ConicLightPaintHostDrawer();
            this.mConicLightDrawer = conicLightPaintHostDrawer;
            ConicLightEffectRenderer conicLightEffectRenderer2 = this.mConicLightRenderer;
            (conicLightEffectRenderer2 != null ? conicLightEffectRenderer2 : null).setConicLightDrawer(conicLightPaintHostDrawer);
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced
    public final void releaseThumbScaleAnim() {
        COUISpringAnimation mHeightSpringAnim = getMHeightSpringAnim();
        if (mHeightSpringAnim != null && mHeightSpringAnim.mRunning && getEnlargeFraction() < 1.0f) {
            getMThumbStateHandler().setPendingShrink(true);
        } else {
            getMThumbStateHandler().setPendingShrink(false);
            executeThumbReleaseAfterDrag();
        }
    }

    public final VisualState resolveVisualState() {
        PlaybackState playbackState;
        if ((getState().isDragging || getMStartDragging()) && ((playbackState = this.mPlaybackState) == PlaybackState.PLAYING || playbackState == PlaybackState.LOADING_BUFFERING)) {
            return VisualState.DRAGGING_CONE_LIGHT;
        }
        LoadingDragReturnHandler loadingDragReturnHandler = this.mLoadingDragReturnHandler;
        if (loadingDragReturnHandler.isReturning || loadingDragReturnHandler.isDraggingDuringLoading) {
            return VisualState.STATIC;
        }
        if (this.mHoldToSpeedUpConeLightActive && this.mPlaybackState == PlaybackState.PLAYING && isConicLightProgressStyle()) {
            return VisualState.DRAGGING_CONE_LIGHT;
        }
        int iOrdinal = this.mPlaybackState.ordinal();
        if (iOrdinal == 0) {
            return VisualState.STATIC;
        }
        if (iOrdinal == 1) {
            return VisualState.LOADING_FULL;
        }
        if (iOrdinal == 2) {
            return VisualState.PLAYING_CONE_LIGHT;
        }
        if (iOrdinal == 3) {
            return VisualState.STATIC;
        }
        if (iOrdinal == 4) {
            return VisualState.LOADING_PARTIAL;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final void setConicLightColor(int i) {
        if (this.mConicLightColor == i) {
            return;
        }
        this.mConicLightColor = i;
        ConicLightEffectRenderer conicLightEffectRenderer = this.mConicLightRenderer;
        if (conicLightEffectRenderer == null) {
            conicLightEffectRenderer = null;
        }
        conicLightEffectRenderer.setConicLightColor(i);
        IProgressRenderer mProgressRenderer = getMProgressRenderer();
        IntentConicProgressRenderer intentConicProgressRenderer = mProgressRenderer instanceof IntentConicProgressRenderer ? (IntentConicProgressRenderer) mProgressRenderer : null;
        if (intentConicProgressRenderer != null) {
            intentConicProgressRenderer.setProgressColorA(i);
        }
        invalidate();
    }

    public final void setConicLightEnabled(boolean z) {
        if (this.mConicLightEnabled == z) {
            return;
        }
        this.mConicLightEnabled = z;
        refreshConicLightActivation();
        applyConicLightModeForVisualState(resolveVisualState());
        invalidate();
    }

    public final void setFollowSystemTheme(boolean z) {
        if (this.mFollowSystemTheme == z) {
            return;
        }
        this.mFollowSystemTheme = z;
        applyIntentColors();
        this.mColorsDirty = false;
        updateBlurBlendRendererState();
        if (z && this.mUseMaterialEffect != 1) {
            ConicLightEffectRenderer conicLightEffectRenderer = this.mConicLightRenderer;
            if (conicLightEffectRenderer == null) {
                conicLightEffectRenderer = null;
            }
            conicLightEffectRenderer.resetToOff();
        }
        applyConicLightModeForVisualState(resolveVisualState());
        invalidate();
    }

    public final void setFollowThumb(boolean z) {
        int i = z ? 0 : 2;
        if (getState().getMoveType() != i) {
            setMoveType(i);
            invalidate();
        }
    }

    public final void setHoldToSpeedUpConeLightActive(boolean z) {
        if (this.mHoldToSpeedUpConeLightActive == z) {
            return;
        }
        this.mHoldToSpeedUpConeLightActive = z;
        applyVisualState();
        invalidate();
    }

    public final void setLoadingDragReturnEnabled(boolean z) {
        this.mLoadingDragReturnHandler.setEnabled(z);
    }

    public final void setOnLoadingDragReturnCompleteListener(OnLoadingDragReturnCompleteListener onLoadingDragReturnCompleteListener) {
    }

    public final void setPlaybackState(PlaybackState playbackState) {
        PlaybackState playbackState2 = this.mPlaybackState;
        if (playbackState2 != playbackState) {
            this.mPlaybackState = playbackState;
            if (playbackState != PlaybackState.PLAYING && this.mHoldToSpeedUpConeLightActive) {
                this.mHoldToSpeedUpConeLightActive = false;
            }
            if (getState().getShowThumb()) {
                PlaybackState playbackState3 = PlaybackState.PAUSED;
                boolean z = playbackState2 == playbackState3;
                boolean z2 = playbackState == playbackState3;
                if (!z && z2) {
                    getMThumbStateHandler().startTransition((getMStartDragging() || getState().isDragging || getEnlargeFraction() > 0.0f) ? getState().getCurThumbRadius() : 0.0f, getState().getThumbRadius(), true);
                } else if (z && !z2 && !getMStartDragging() && !getState().isDragging) {
                    getMThumbStateHandler().setPendingShrink(false);
                    getMThumbStateHandler().startTransition(getState().getCurThumbRadius(), 0.0f, false);
                }
            }
            applyVisualState();
            invalidate();
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public void setProgressColor(ColorStateList colorStateList) {
    }

    @Override // android.widget.ProgressBar
    public void setSecondaryProgress(int i) {
        if (i < 0) {
            return;
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i, getMin(), getMax());
        SeekBarState state = getState();
        if (state.getSecondaryProgress() == iCoerceIn) {
            return;
        }
        state.setSecondaryProgress(iCoerceIn);
        SeekBarState state2 = getState();
        int max = state2.getMax() - state2.getMin();
        state2.setSecondaryProgressScale(max > 0 ? (state2.getSecondaryProgress() - state2.getMin()) / max : 0.0f);
        state2.setSecondaryProgressScale(RangesKt___RangesKt.coerceIn(state2.getSecondaryProgressScale(), 0.0f, 1.0f));
        if (shouldThrottleInvalidate(iCoerceIn, this.mLastDrawnSecondaryProgressForSnap, false)) {
            return;
        }
        this.mLastDrawnSecondaryProgressForSnap = iCoerceIn;
        invalidate();
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public void setSeekBarBackgroundColor(ColorStateList colorStateList) {
    }

    public final void setSeekBarColors(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3) {
        boolean z;
        boolean z2 = true;
        if (colorStateList != null) {
            this.mUserBackgroundColor = Integer.valueOf(getColor(this, colorStateList, getContext().getColor(R.color.coui_seekbar_background_selector)));
            z = true;
        } else {
            z = false;
        }
        if (colorStateList2 != null) {
            this.mUserProgressColor = Integer.valueOf(getColor(this, colorStateList2, getContext().getColor(R.color.coui_seekbar_progress_selector)));
            z = true;
        }
        if (colorStateList3 != null) {
            this.mUserSecondaryProgressColor = Integer.valueOf(getColor(this, colorStateList3, getContext().getColor(R.color.coui_seekbar_secondary_progress_color)));
        } else {
            z2 = z;
        }
        if (z2) {
            this.mFollowSystemTheme = false;
            applyIntentColors();
            this.mColorsDirty = false;
            updateBlurBlendRendererState();
            invalidate();
        }
    }

    public final void setShowSecondaryProgress(boolean z) {
        if (getState().getShowSecondaryProgress() == z) {
            return;
        }
        getState().setShowSecondaryProgress(z);
        invalidate();
    }

    public final void setShowThumb(boolean z) {
        if (getState().getShowThumb() == z) {
            return;
        }
        getState().setShowThumb(z);
        invalidate();
    }

    public final void setSize(IntentSeekBarSize intentSeekBarSize) throws Resources.NotFoundException {
        if (this.mSize == intentSeekBarSize) {
            return;
        }
        this.mSize = intentSeekBarSize;
        ConicLightEffectRenderer conicLightEffectRenderer = this.mConicLightRenderer;
        if (conicLightEffectRenderer == null) {
            conicLightEffectRenderer = null;
        }
        conicLightEffectRenderer.setSizeType(intentSeekBarSize);
        applySizeHeight();
        requestLayout();
        invalidate();
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void setTouchScale(float f, boolean z) {
        super.setTouchScale(f, true);
    }

    public final void setUseMaterialEffect(int i) {
        if (i != -1 && i != 0 && i != 1) {
            i = -1;
        }
        if (this.mUseMaterialEffect == i) {
            return;
        }
        this.mUseMaterialEffect = i;
        refreshConicLightActivation();
        if (isConicLightProgressStyle()) {
            int iOrdinal = this.mCurrentVisualState.ordinal();
            ConicLightEffectRenderer.ConicLightMode conicLightMode = iOrdinal != 1 ? iOrdinal != 2 ? ConicLightEffectRenderer.ConicLightMode.OFF : ConicLightEffectRenderer.ConicLightMode.DRAGGING : ConicLightEffectRenderer.ConicLightMode.PLAYING;
            ConicLightEffectRenderer conicLightEffectRenderer = this.mConicLightRenderer;
            if (conicLightEffectRenderer == null) {
                conicLightEffectRenderer = null;
            }
            conicLightEffectRenderer.transitionTo(conicLightMode);
        }
        invalidate();
    }

    public final boolean shouldDrawThumbNow() {
        return this.mPlaybackState == PlaybackState.PAUSED || getMStartDragging() || getState().isDragging || getEnlargeFraction() > 0.0f || getMThumbStateHandler().isRunning();
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void stopTrackingTouch(boolean z, boolean z2) {
        boolean z3 = true;
        boolean z4 = getState().isDragging || getMStartDragging();
        super.stopTrackingTouch(z, z2);
        if (!getState().isDragging && !getMStartDragging()) {
            z3 = false;
        }
        if (z4 != z3) {
            applyVisualState();
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void touchAnim() {
        getMThumbStateHandler().cancel();
        getMThumbStateHandler().setPendingShrink(false);
        super.touchAnim();
    }

    public final void updateBlurBlendRendererState() {
        BlurBlendEffectRenderer blurBlendEffectRenderer = this.mBlurBlendRenderer;
        if (blurBlendEffectRenderer == null) {
            return;
        }
        blurBlendEffectRenderer.updateState(this.mFollowSystemTheme, (this.mUserBackgroundColor == null && this.mUserProgressColor == null && this.mUserSecondaryProgressColor == null) ? false : true);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void updateColors$1() {
        super.updateColors$1();
        if (this.mSecondaryProgressRenderer != null) {
            this.mColorsDirty = true;
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void updateState() {
        super.updateState();
        if (!this.mColorsDirty || this.mSecondaryProgressRenderer == null) {
            return;
        }
        this.mColorsDirty = false;
        applyIntentColors();
    }

    public COUIIntentSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public COUIIntentSeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ COUIIntentSeekBar(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.couiIntentSeekBarStyle : i, (i3 & 8) != 0 ? COUIContextUtil.isCOUIDarkTheme(context) ? R.style.COUIIntentSeekBar_Dark : R.style.COUIIntentSeekBar : i2);
    }

    public COUIIntentSeekBar(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
