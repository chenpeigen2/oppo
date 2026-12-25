package com.coui.appcompat.seekbar.effect;

import android.graphics.Canvas;
import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.seekbar.IntentSeekBarSize;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.effect.IEffectRenderer;
import com.coui.appcompat.seekbar.shader.ConicLightPaintHostDrawer;
import com.coui.appcompat.seekbar.shader.IConicLightDrawer;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConicLightEffectRenderer implements IEffectRenderer {
    public static final Companion Companion = new Companion();
    private final View hostView;
    public float mAlphaFromAlpha1;
    public float mAlphaFromAlpha2;
    private COUISpringAnimation mAlphaSpringAnim;
    public float mAlphaToAlpha1;
    public float mAlphaToAlpha2;
    public float mBaseConicHeightFalloff;
    public float mConicAlpha1;
    public float mConicAlpha2;
    public float mConicConeK;
    private IConicLightDrawer mConicLightDrawer;
    public float mConicSecondConeK;
    public float mConicW0;
    public float mShapeFromBaseHeight;
    public float mShapeFromBaseHeightFalloff;
    public float mShapeFromConeK;
    public float mShapeFromSecondConeK;
    public float mShapeFromW0;
    private COUISpringAnimation mShapeSpringAnim;
    public float mShapeToBaseHeight;
    public float mShapeToBaseHeightFalloff;
    public float mShapeToConeK;
    public float mShapeToSecondConeK;
    public float mShapeToW0;
    public boolean mTransitionDrawing;
    private ConicLightEffectParams mParams = new ConicLightEffectParams();
    private ConicLightMode mCurrentMode = ConicLightMode.OFF;
    private IntentSeekBarSize mSizeType = IntentSeekBarSize.DEFAULT;
    public int mConicLightColor = -493674;
    public final float mConicLightHeight = 450.0f;
    public final float mConicLightHorizontalPadding = 300.0f;
    public final float mBezierThreshold = 0.2f;
    public float mBaseConicHeight = 0.1f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConicLightMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConicLightMode[] $VALUES;
        public static final ConicLightMode DRAGGING;
        public static final ConicLightMode OFF;
        public static final ConicLightMode PLAYING;

        static {
            ConicLightMode conicLightMode = new ConicLightMode("OFF", 0);
            OFF = conicLightMode;
            ConicLightMode conicLightMode2 = new ConicLightMode("PLAYING", 1);
            PLAYING = conicLightMode2;
            ConicLightMode conicLightMode3 = new ConicLightMode("DRAGGING", 2);
            DRAGGING = conicLightMode3;
            ConicLightMode[] conicLightModeArr = {conicLightMode, conicLightMode2, conicLightMode3};
            $VALUES = conicLightModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(conicLightModeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ConicLightMode valueOf(String str) {
            return (ConicLightMode) Enum.valueOf(ConicLightMode.class, str);
        }

        public static ConicLightMode[] values() {
            return (ConicLightMode[]) $VALUES.clone();
        }
    }

    public static void $r8$lambda$j8_3buPSUiXtgoDnzYC4Q2lbUjs(ConicLightEffectRenderer conicLightEffectRenderer, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f / 10000.0f, 0.0f, 1.0f);
        float f2 = conicLightEffectRenderer.mShapeFromBaseHeight;
        conicLightEffectRenderer.mBaseConicHeight = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(conicLightEffectRenderer.mShapeToBaseHeight, f2, fCoerceIn, f2);
        float f3 = conicLightEffectRenderer.mShapeFromBaseHeightFalloff;
        conicLightEffectRenderer.mBaseConicHeightFalloff = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(conicLightEffectRenderer.mShapeToBaseHeightFalloff, f3, fCoerceIn, f3);
        float f4 = conicLightEffectRenderer.mShapeFromConeK;
        conicLightEffectRenderer.mConicConeK = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(conicLightEffectRenderer.mShapeToConeK, f4, fCoerceIn, f4);
        float f5 = conicLightEffectRenderer.mShapeFromSecondConeK;
        conicLightEffectRenderer.mConicSecondConeK = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(conicLightEffectRenderer.mShapeToSecondConeK, f5, fCoerceIn, f5);
        float f6 = conicLightEffectRenderer.mShapeFromW0;
        conicLightEffectRenderer.mConicW0 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(conicLightEffectRenderer.mShapeToW0, f6, fCoerceIn, f6);
        conicLightEffectRenderer.applyParamsToDrawer();
        conicLightEffectRenderer.hostView.invalidate();
    }

    /* renamed from: $r8$lambda$rybb_OcDvlIyrLqfh-chvEA77w4, reason: not valid java name */
    public static void m8925$r8$lambda$rybb_OcDvlIyrLqfhchvEA77w4(ConicLightEffectRenderer conicLightEffectRenderer, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f / 10000.0f, 0.0f, 1.0f);
        float f2 = conicLightEffectRenderer.mAlphaFromAlpha1;
        conicLightEffectRenderer.mConicAlpha1 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(conicLightEffectRenderer.mAlphaToAlpha1, f2, fCoerceIn, f2);
        float f3 = conicLightEffectRenderer.mAlphaFromAlpha2;
        conicLightEffectRenderer.mConicAlpha2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(conicLightEffectRenderer.mAlphaToAlpha2, f3, fCoerceIn, f3);
        conicLightEffectRenderer.applyParamsToDrawer();
        conicLightEffectRenderer.hostView.invalidate();
    }

    public ConicLightEffectRenderer(View view) {
        this.hostView = view;
    }

    private final float getDragHeight() {
        int iOrdinal = this.mSizeType.ordinal();
        return (iOrdinal == 1 || iOrdinal == 2) ? 0.4f : 0.2f;
    }

    private final float getDragW0() {
        int iOrdinal = this.mSizeType.ordinal();
        return (iOrdinal == 1 || iOrdinal == 2) ? 0.03f : 0.014f;
    }

    private final float getPlayW0() {
        int iOrdinal = this.mSizeType.ordinal();
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? 0.008f : 0.012f;
        }
        return 0.002f;
    }

    public final void applyParamsToDrawer() {
        IConicLightDrawer iConicLightDrawer = this.mConicLightDrawer;
        if (iConicLightDrawer == null) {
            return;
        }
        ConicLightPaintHostDrawer conicLightPaintHostDrawer = (ConicLightPaintHostDrawer) iConicLightDrawer;
        conicLightPaintHostDrawer.setConeK(this.mConicConeK);
        conicLightPaintHostDrawer.setSecondConeK(this.mConicSecondConeK);
        conicLightPaintHostDrawer.setAlpha1(this.mConicAlpha1);
        conicLightPaintHostDrawer.setAlpha2(this.mConicAlpha2);
        conicLightPaintHostDrawer.setW0(this.mConicW0);
    }

    public final void cancelAnimations() {
        COUISpringAnimation cOUISpringAnimation = this.mShapeSpringAnim;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mAlphaSpringAnim;
        if (cOUISpringAnimation2 == null || !cOUISpringAnimation2.mRunning) {
            return;
        }
        cOUISpringAnimation2.cancel();
    }

    public final void captureAnimFromValues() {
        this.mShapeFromBaseHeight = this.mBaseConicHeight;
        this.mShapeFromBaseHeightFalloff = this.mBaseConicHeightFalloff;
        this.mShapeFromConeK = this.mConicConeK;
        this.mShapeFromSecondConeK = this.mConicSecondConeK;
        this.mShapeFromW0 = this.mConicW0;
        this.mAlphaFromAlpha1 = this.mConicAlpha1;
        this.mAlphaFromAlpha2 = this.mConicAlpha2;
    }

    public final void checkTransitionEnd() {
        if (this.mTransitionDrawing) {
            COUISpringAnimation cOUISpringAnimation = this.mShapeSpringAnim;
            boolean z = cOUISpringAnimation != null && cOUISpringAnimation.mRunning;
            COUISpringAnimation cOUISpringAnimation2 = this.mAlphaSpringAnim;
            boolean z2 = cOUISpringAnimation2 != null && cOUISpringAnimation2.mRunning;
            if (z || z2) {
                return;
            }
            this.mTransitionDrawing = false;
            this.hostView.invalidate();
        }
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void drawEffect(Canvas canvas, SeekBarState seekBarState, float f) {
        IConicLightDrawer iConicLightDrawer;
        COUISeekBarCore view;
        float f2;
        Pair pair;
        if ((this.mCurrentMode != ConicLightMode.OFF || this.mTransitionDrawing) && (iConicLightDrawer = this.mConicLightDrawer) != null) {
            ConicLightPaintHostDrawer conicLightPaintHostDrawer = (ConicLightPaintHostDrawer) iConicLightDrawer;
            if (conicLightPaintHostDrawer.isSupported() && (view = seekBarState.getView()) != null) {
                float seekBarLength = view.getSeekBarLength();
                if (seekBarLength <= 0.0f) {
                    return;
                }
                float centerY = seekBarState.getCenterY();
                float progressStart = view.getProgressStart();
                canvas.save();
                float f3 = this.mConicLightHorizontalPadding;
                float f4 = progressStart - f3;
                float f5 = this.mConicLightHeight;
                float f6 = 2.0f;
                canvas.translate(f4, centerY - (f5 / 2.0f));
                view.ensureThumbPositionForEffects();
                float thumbPosition = seekBarLength > 0.0f ? (seekBarState.getThumbPosition() - progressStart) / seekBarLength : RangesKt___RangesKt.coerceIn(seekBarState.getDrawProgressScale(), 0.0f, 1.0f);
                conicLightPaintHostDrawer.setRtl(view.getLayoutDirection() == 1 ? 1.0f : 0.0f);
                float f7 = this.mBaseConicHeight;
                float f8 = this.mBaseConicHeightFalloff;
                float f9 = this.mBezierThreshold;
                if (thumbPosition > f9) {
                    pair = TuplesKt.to(Float.valueOf(f7), Float.valueOf(f8));
                    f2 = 2.0f;
                } else {
                    float fCoerceIn = RangesKt___RangesKt.coerceIn(thumbPosition / (f9 + 0.01f), 0.0f, 1.0f);
                    Companion.getClass();
                    float fCoerceIn2 = 0.5f;
                    int i = 0;
                    while (true) {
                        f2 = f6;
                        if (i >= 8) {
                            break;
                        }
                        fCoerceIn2 = RangesKt___RangesKt.coerceIn(fCoerceIn2 - (((((((((-2.0f) * fCoerceIn2) + 3.0f) * fCoerceIn2) + 0.0f) * fCoerceIn2) + 0.0f) - fCoerceIn) / Math.max(Math.abs(((((-6.0f) * fCoerceIn2) + 6.0f) * fCoerceIn2) + 0.0f), 1.0E-6f)), 0.0f, 1.0f);
                        i++;
                        f6 = f2;
                    }
                    float f10 = ((((((-2.0f) * fCoerceIn2) + 3.0f) * fCoerceIn2) + 0.0f) * fCoerceIn2) + 0.0f;
                    pair = TuplesKt.to(Float.valueOf(f7 * f10), Float.valueOf(f8 * f10));
                }
                float fFloatValue = ((Number) pair.component1()).floatValue();
                float fFloatValue2 = ((Number) pair.component2()).floatValue();
                conicLightPaintHostDrawer.setHeight(fFloatValue);
                conicLightPaintHostDrawer.setHeightFalloff(fFloatValue2);
                conicLightPaintHostDrawer.draw(canvas, (f3 * f2) + seekBarLength, f5, thumbPosition, seekBarLength);
                canvas.restore();
            }
        }
    }

    public final int getConicLightColor() {
        return this.mConicLightColor;
    }

    public final ConicLightMode getCurrentMode() {
        return this.mCurrentMode;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public DrawPhase getDrawPhase() {
        return IEffectRenderer.DefaultImpls.getDrawPhase(this);
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public EffectParams getEffectParams() {
        return this.mParams;
    }

    public final void initAlphaSpringAnim() {
        if (this.mAlphaSpringAnim != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setResponse(0.3f);
        cOUISpringForce.setBounce(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(cOUISpringForce);
        this.mAlphaSpringAnim = spring;
        int i = 1;
        if (spring != null) {
            ConicLightEffectRenderer$$ExternalSyntheticLambda0 conicLightEffectRenderer$$ExternalSyntheticLambda0 = new ConicLightEffectRenderer$$ExternalSyntheticLambda0(i);
            conicLightEffectRenderer$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            spring.addUpdateListener(conicLightEffectRenderer$$ExternalSyntheticLambda0);
        }
        COUISpringAnimation cOUISpringAnimation = this.mAlphaSpringAnim;
        if (cOUISpringAnimation != null) {
            ConicLightEffectRenderer$$ExternalSyntheticLambda1 conicLightEffectRenderer$$ExternalSyntheticLambda1 = new ConicLightEffectRenderer$$ExternalSyntheticLambda1(1);
            conicLightEffectRenderer$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(conicLightEffectRenderer$$ExternalSyntheticLambda1);
        }
    }

    public final void initShapeSpringAnim() {
        if (this.mShapeSpringAnim != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setResponse(0.9f);
        cOUISpringForce.setBounce(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(cOUISpringForce);
        this.mShapeSpringAnim = spring;
        int i = 0;
        if (spring != null) {
            ConicLightEffectRenderer$$ExternalSyntheticLambda0 conicLightEffectRenderer$$ExternalSyntheticLambda0 = new ConicLightEffectRenderer$$ExternalSyntheticLambda0(i);
            conicLightEffectRenderer$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            spring.addUpdateListener(conicLightEffectRenderer$$ExternalSyntheticLambda0);
        }
        COUISpringAnimation cOUISpringAnimation = this.mShapeSpringAnim;
        if (cOUISpringAnimation != null) {
            ConicLightEffectRenderer$$ExternalSyntheticLambda1 conicLightEffectRenderer$$ExternalSyntheticLambda1 = new ConicLightEffectRenderer$$ExternalSyntheticLambda1(0);
            conicLightEffectRenderer$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(conicLightEffectRenderer$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public final boolean isEnabled() {
        return true;
    }

    public final void release() {
        cancelAnimations();
        this.mShapeSpringAnim = null;
        this.mAlphaSpringAnim = null;
        this.mTransitionDrawing = false;
    }

    public final void resetToOff() {
        cancelAnimations();
        this.mCurrentMode = ConicLightMode.OFF;
        this.mTransitionDrawing = false;
        this.mBaseConicHeight = 0.1f;
        this.mBaseConicHeightFalloff = 0.0f;
        this.mConicConeK = 0.0f;
        this.mConicSecondConeK = 0.0f;
        this.mConicAlpha1 = 0.0f;
        this.mConicAlpha2 = 0.0f;
        this.mConicW0 = 0.0f;
        applyParamsToDrawer();
    }

    public final void setConicLightColor(int i) {
        if (this.mConicLightColor == i) {
            return;
        }
        this.mConicLightColor = i;
        IConicLightDrawer iConicLightDrawer = this.mConicLightDrawer;
        if (iConicLightDrawer != null) {
            ((ConicLightPaintHostDrawer) iConicLightDrawer).setConicLightColor(i);
        }
    }

    public final void setConicLightDrawer(IConicLightDrawer iConicLightDrawer) {
        this.mConicLightDrawer = iConicLightDrawer;
        if (iConicLightDrawer != null) {
            ((ConicLightPaintHostDrawer) iConicLightDrawer).setConicLightColor(this.mConicLightColor);
        }
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void setEffectParams(EffectParams effectParams) {
        if (effectParams instanceof ConicLightEffectParams) {
            this.mParams = (ConicLightEffectParams) effectParams;
        }
    }

    public final void setSizeType(IntentSeekBarSize intentSeekBarSize) {
        this.mSizeType = intentSeekBarSize;
    }

    public final void transitionTo(ConicLightMode conicLightMode) {
        COUISpringForce spring;
        COUISpringForce spring2;
        COUISpringForce spring3;
        COUISpringForce spring4;
        COUISpringForce spring5;
        COUISpringForce spring6;
        ConicLightMode conicLightMode2 = this.mCurrentMode;
        ConicLightMode conicLightMode3 = ConicLightMode.PLAYING;
        boolean z = conicLightMode2 == conicLightMode3 || conicLightMode2 == ConicLightMode.DRAGGING;
        boolean z2 = conicLightMode == conicLightMode3 || conicLightMode == ConicLightMode.DRAGGING;
        this.mCurrentMode = conicLightMode;
        if (conicLightMode == conicLightMode3) {
            this.mTransitionDrawing = false;
            captureAnimFromValues();
            this.mShapeToBaseHeight = 0.6f;
            this.mShapeToBaseHeightFalloff = 0.6f;
            this.mShapeToConeK = 0.2f;
            this.mShapeToSecondConeK = 0.2f;
            this.mShapeToW0 = getPlayW0();
            this.mAlphaToAlpha1 = 1.0f;
            this.mAlphaToAlpha2 = 0.6f;
            initShapeSpringAnim();
            COUISpringAnimation cOUISpringAnimation = this.mShapeSpringAnim;
            if (cOUISpringAnimation != null && (spring6 = cOUISpringAnimation.getSpring()) != null) {
                spring6.setResponse(0.9f);
                spring6.setBounce(0.0f);
            }
            COUISpringAnimation cOUISpringAnimation2 = this.mShapeSpringAnim;
            if (cOUISpringAnimation2 != null) {
            }
            COUISpringAnimation cOUISpringAnimation3 = this.mShapeSpringAnim;
            if (cOUISpringAnimation3 != null) {
                cOUISpringAnimation3.animateToFinalPosition(10000.0f);
            }
            initAlphaSpringAnim();
            COUISpringAnimation cOUISpringAnimation4 = this.mAlphaSpringAnim;
            if (cOUISpringAnimation4 != null && (spring5 = cOUISpringAnimation4.getSpring()) != null) {
                spring5.setResponse(0.3f);
                spring5.setBounce(0.0f);
            }
            COUISpringAnimation cOUISpringAnimation5 = this.mAlphaSpringAnim;
            if (cOUISpringAnimation5 != null) {
            }
            COUISpringAnimation cOUISpringAnimation6 = this.mAlphaSpringAnim;
            if (cOUISpringAnimation6 != null) {
                cOUISpringAnimation6.animateToFinalPosition(10000.0f);
                return;
            }
            return;
        }
        if (conicLightMode == ConicLightMode.DRAGGING) {
            this.mTransitionDrawing = false;
            captureAnimFromValues();
            this.mShapeToBaseHeight = getDragHeight();
            this.mShapeToBaseHeightFalloff = 2.0f;
            this.mShapeToConeK = 0.0f;
            this.mShapeToSecondConeK = 0.0f;
            this.mShapeToW0 = getDragW0();
            this.mAlphaToAlpha1 = 0.3f;
            this.mAlphaToAlpha2 = 0.3f;
            initShapeSpringAnim();
            COUISpringAnimation cOUISpringAnimation7 = this.mShapeSpringAnim;
            if (cOUISpringAnimation7 != null && (spring4 = cOUISpringAnimation7.getSpring()) != null) {
                spring4.setResponse(0.4f);
                spring4.setBounce(0.0f);
            }
            COUISpringAnimation cOUISpringAnimation8 = this.mShapeSpringAnim;
            if (cOUISpringAnimation8 != null) {
            }
            COUISpringAnimation cOUISpringAnimation9 = this.mShapeSpringAnim;
            if (cOUISpringAnimation9 != null) {
                cOUISpringAnimation9.animateToFinalPosition(10000.0f);
            }
            initAlphaSpringAnim();
            COUISpringAnimation cOUISpringAnimation10 = this.mAlphaSpringAnim;
            if (cOUISpringAnimation10 != null && (spring3 = cOUISpringAnimation10.getSpring()) != null) {
                spring3.setResponse(0.4f);
                spring3.setBounce(0.0f);
            }
            COUISpringAnimation cOUISpringAnimation11 = this.mAlphaSpringAnim;
            if (cOUISpringAnimation11 != null) {
            }
            COUISpringAnimation cOUISpringAnimation12 = this.mAlphaSpringAnim;
            if (cOUISpringAnimation12 != null) {
                cOUISpringAnimation12.animateToFinalPosition(10000.0f);
                return;
            }
            return;
        }
        if (!z || z2) {
            return;
        }
        cancelAnimations();
        this.mTransitionDrawing = true;
        captureAnimFromValues();
        this.mShapeToBaseHeight = 0.1f;
        this.mShapeToBaseHeightFalloff = 0.0f;
        this.mShapeToConeK = 0.0f;
        this.mShapeToSecondConeK = 0.0f;
        this.mShapeToW0 = 0.0f;
        this.mAlphaToAlpha1 = 0.0f;
        this.mAlphaToAlpha2 = 0.0f;
        initShapeSpringAnim();
        COUISpringAnimation cOUISpringAnimation13 = this.mShapeSpringAnim;
        if (cOUISpringAnimation13 != null && (spring2 = cOUISpringAnimation13.getSpring()) != null) {
            spring2.setResponse(0.4f);
            spring2.setBounce(0.0f);
        }
        COUISpringAnimation cOUISpringAnimation14 = this.mShapeSpringAnim;
        if (cOUISpringAnimation14 != null) {
        }
        COUISpringAnimation cOUISpringAnimation15 = this.mShapeSpringAnim;
        if (cOUISpringAnimation15 != null) {
            cOUISpringAnimation15.animateToFinalPosition(10000.0f);
        }
        initAlphaSpringAnim();
        COUISpringAnimation cOUISpringAnimation16 = this.mAlphaSpringAnim;
        if (cOUISpringAnimation16 != null && (spring = cOUISpringAnimation16.getSpring()) != null) {
            spring.setResponse(0.4f);
            spring.setBounce(0.0f);
        }
        COUISpringAnimation cOUISpringAnimation17 = this.mAlphaSpringAnim;
        if (cOUISpringAnimation17 != null) {
        }
        COUISpringAnimation cOUISpringAnimation18 = this.mAlphaSpringAnim;
        if (cOUISpringAnimation18 != null) {
            cOUISpringAnimation18.animateToFinalPosition(10000.0f);
        }
    }
}
