package com.coui.appcompat.spotlight;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.RuntimeShader;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.animation.OplusMediaPanelAnimator;
import com.coui.appcompat.COUIDarkModeUtil;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class COUISpotLightEffect {
    private static final SpotLightParams CAPSULE_PARAMS_1_DARK;
    private static final SpotLightParams CAPSULE_PARAMS_1_LIGHT;
    private static final SpotLightParams CAPSULE_PARAMS_2_DARK;
    private static final SpotLightParams CAPSULE_PARAMS_2_LIGHT;
    private static final SpotLightParams CHIP_TAB_PARAMS_DARK;
    private static final SpotLightParams CHIP_TAB_PARAMS_LIGHT;
    private static final SpotLightParams CIRCLE_PARAMS_1_DARK;
    private static final SpotLightParams CIRCLE_PARAMS_1_LIGHT;
    public static final Companion Companion = new Companion();
    private static final SpotLightParams ROUNDRECT_PARAMS_1_DARK;
    private static final SpotLightParams ROUNDRECT_PARAMS_1_LIGHT;
    private static final SpotLightParams SWITCH_PARAMS_DARK;
    private static final SpotLightParams SWITCH_PARAMS_LIGHT;
    private static final SpotLightParams TYPE_OPAQUE_LARGE_1_DARK;
    private static final SpotLightParams TYPE_OPAQUE_LARGE_1_LIGHT;
    private static final SpotLightParams TYPE_OPAQUE_LARGE_2_DARK;
    private static final SpotLightParams TYPE_OPAQUE_LARGE_2_LIGHT;
    private static final SpotLightParams TYPE_OPAQUE_MEDIUM_1_DARK;
    private static final SpotLightParams TYPE_OPAQUE_MEDIUM_1_LIGHT;
    private static final SpotLightParams TYPE_OPAQUE_MEDIUM_2_DARK;
    private static final SpotLightParams TYPE_OPAQUE_MEDIUM_2_LIGHT;
    private static final SpotLightParams TYPE_OPAQUE_SMALL_1_DARK;
    private static final SpotLightParams TYPE_OPAQUE_SMALL_1_LIGHT;
    private static final SpotLightParams TYPE_OPAQUE_SMALL_2_DARK;
    private static final SpotLightParams TYPE_OPAQUE_SMALL_2_LIGHT;
    private static final SpotLightParams TYPE_TRANSLUCENT_LARGE_1_DARK;
    private static final SpotLightParams TYPE_TRANSLUCENT_LARGE_1_LIGHT;
    private static final SpotLightParams TYPE_TRANSLUCENT_LARGE_2_DARK;
    private static final SpotLightParams TYPE_TRANSLUCENT_LARGE_2_LIGHT;
    private static final SpotLightParams TYPE_TRANSLUCENT_MEDIUM_2_DARK;
    private static final SpotLightParams TYPE_TRANSLUCENT_MEDIUM_2_LIGHT;
    private static final SpotLightParams TYPE_TRANSLUCENT_SMALL_1_DARK;
    private static final SpotLightParams TYPE_TRANSLUCENT_SMALL_1_LIGHT;
    private static final SpotLightParams TYPE_TRANSLUCENT_SMALL_2_DARK;
    private static final SpotLightParams TYPE_TRANSLUCENT_SMALL_2_LIGHT;
    private static final SpotLightParams TYPE_TRANSPARENT_LARGE_1_DARK;
    private static final SpotLightParams TYPE_TRANSPARENT_LARGE_1_LIGHT;
    private static final SpotLightParams TYPE_TRANSPARENT_MEDIUM_1_DARK;
    private static final SpotLightParams TYPE_TRANSPARENT_MEDIUM_1_LIGHT;
    private static final SpotLightParams TYPE_TRANSPARENT_MEDIUM_2_DARK;
    private static final SpotLightParams TYPE_TRANSPARENT_MEDIUM_2_LIGHT;
    private static final SpotLightParams TYPE_TRANSPARENT_SMALL_1_LIGHT;
    private static final SpotLightParams TYPE_TRANSPARENT_SMALL_2_LIGHT;
    private static final SpotLightParams TYPE_TRANSPARENT_WINDOW_MEDIUM_1;
    private static final SpotLightParams TYPE_TRANSPARENT_WINDOW_SMALL_1;
    private BlendMode blendMode;
    public float mCurrentRadius;
    private COUISpringAnimation mFollowHandXAnimation;
    private COUISpringAnimation mFollowHandYAnimation;
    private COUISpringAnimation mGlowAnimation;
    public float mHeight;
    public boolean mIsExtinguishAnimation;
    private final OnSpotLightIntensityChangedListener mListener;
    public float mPositionX;
    public float mPositionY;
    public float mProgress;
    private OnSpotLightProgressScopeListener mProgressScopeListener;
    public float mStartIntensity;
    public float mWidth;
    private final SpotLightShader mShader = new SpotLightShader();
    public boolean mMoveAnimation = true;
    public float mEndIntensity = 1.0f;
    public float mStartRadius = 100.0f;
    public float mEndRadius = 400.0f;
    public float mDiffuseExtinguishExtraRadius = 800.0f;
    private SpotLightParams mParams = CAPSULE_PARAMS_1_LIGHT;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnSpotLightIntensityChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnSpotLightProgressScopeListener {
        void onProgressScopeChanged(float f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SpotLightParams {
        public final float mAmbientStrength;
        private final BlendMode mBlendMode;
        public final float mDiffuseStrength;
        public final float mDitherN;
        public final float mEndIntensity;
        public final float mEndRadius;
        public final float mLightHeight;
        public final float mNoise;
        public final float mStartIntensity;
        public final float mStartRadius;

        public SpotLightParams(BlendMode blendMode, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            this.mBlendMode = blendMode;
            this.mStartIntensity = f;
            this.mEndIntensity = f2;
            this.mStartRadius = f3;
            this.mEndRadius = f4;
            this.mLightHeight = f5;
            this.mAmbientStrength = f6;
            this.mDiffuseStrength = f7;
            this.mDitherN = f8;
            this.mNoise = f9;
        }

        public final BlendMode component1() {
            return this.mBlendMode;
        }

        public final SpotLightParams copy(BlendMode blendMode, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            return new SpotLightParams(blendMode, f, f2, f3, f4, f5, f6, f7, f8, f9);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpotLightParams)) {
                return false;
            }
            SpotLightParams spotLightParams = (SpotLightParams) obj;
            return this.mBlendMode == spotLightParams.mBlendMode && Float.compare(this.mStartIntensity, spotLightParams.mStartIntensity) == 0 && Float.compare(this.mEndIntensity, spotLightParams.mEndIntensity) == 0 && Float.compare(this.mStartRadius, spotLightParams.mStartRadius) == 0 && Float.compare(this.mEndRadius, spotLightParams.mEndRadius) == 0 && Float.compare(this.mLightHeight, spotLightParams.mLightHeight) == 0 && Float.compare(this.mAmbientStrength, spotLightParams.mAmbientStrength) == 0 && Float.compare(this.mDiffuseStrength, spotLightParams.mDiffuseStrength) == 0 && Float.compare(this.mDitherN, spotLightParams.mDitherN) == 0 && Float.compare(this.mNoise, spotLightParams.mNoise) == 0;
        }

        public final float getMAmbientStrength() {
            return this.mAmbientStrength;
        }

        public final BlendMode getMBlendMode() {
            return this.mBlendMode;
        }

        public final float getMDiffuseStrength() {
            return this.mDiffuseStrength;
        }

        public final float getMDitherN() {
            return this.mDitherN;
        }

        public final float getMEndIntensity() {
            return this.mEndIntensity;
        }

        public final float getMEndRadius() {
            return this.mEndRadius;
        }

        public final float getMLightHeight() {
            return this.mLightHeight;
        }

        public final float getMNoise() {
            return this.mNoise;
        }

        public final float getMStartIntensity() {
            return this.mStartIntensity;
        }

        public final float getMStartRadius() {
            return this.mStartRadius;
        }

        public final int hashCode() {
            BlendMode blendMode = this.mBlendMode;
            return Float.hashCode(this.mNoise) + ChangeSize$$ExternalSyntheticOutline0.m(this.mDitherN, ChangeSize$$ExternalSyntheticOutline0.m(this.mDiffuseStrength, ChangeSize$$ExternalSyntheticOutline0.m(this.mAmbientStrength, ChangeSize$$ExternalSyntheticOutline0.m(this.mLightHeight, ChangeSize$$ExternalSyntheticOutline0.m(this.mEndRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.mStartRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.mEndIntensity, ChangeSize$$ExternalSyntheticOutline0.m(this.mStartIntensity, (blendMode == null ? 0 : blendMode.hashCode()) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SpotLightParams(mBlendMode=");
            sb.append(this.mBlendMode);
            sb.append(", mStartIntensity=");
            sb.append(this.mStartIntensity);
            sb.append(", mEndIntensity=");
            sb.append(this.mEndIntensity);
            sb.append(", mStartRadius=");
            sb.append(this.mStartRadius);
            sb.append(", mEndRadius=");
            sb.append(this.mEndRadius);
            sb.append(", mLightHeight=");
            sb.append(this.mLightHeight);
            sb.append(", mAmbientStrength=");
            sb.append(this.mAmbientStrength);
            sb.append(", mDiffuseStrength=");
            sb.append(this.mDiffuseStrength);
            sb.append(", mDitherN=");
            sb.append(this.mDitherN);
            sb.append(", mNoise=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.mNoise, ')');
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SpotLightType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SpotLightType[] $VALUES;
        public static final SpotLightType TYPE_CAPSULE_2;
        public static final SpotLightType TYPE_OPAQUE_MEDIUM_1;
        public static final SpotLightType TYPE_OPAQUE_MEDIUM_2;
        public static final SpotLightType TYPE_OPAQUE_SMALL_2;
        public static final SpotLightType TYPE_TRANSLUCENT_LARGE_1;
        public static final SpotLightType TYPE_TRANSLUCENT_LARGE_2;
        public static final SpotLightType TYPE_TRANSLUCENT_SMALL_1;
        public static final SpotLightType TYPE_TRANSLUCENT_SMALL_2;
        public static final SpotLightType TYPE_TRANSPARENT_LARGE_1;
        public static final SpotLightType TYPE_TRANSPARENT_MEDIUM_1;
        public static final SpotLightType TYPE_TRANSPARENT_MEDIUM_2;
        public static final SpotLightType TYPE_TRANSPARENT_SMALL_1;
        public static final SpotLightType TYPE_TRANSPARENT_SMALL_2;

        static {
            SpotLightType spotLightType = new SpotLightType("TYPE_TRANSPARENT_SMALL_1", 0);
            TYPE_TRANSPARENT_SMALL_1 = spotLightType;
            SpotLightType spotLightType2 = new SpotLightType("TYPE_TRANSPARENT_SMALL_2", 1);
            TYPE_TRANSPARENT_SMALL_2 = spotLightType2;
            SpotLightType spotLightType3 = new SpotLightType("TYPE_TRANSPARENT_MEDIUM_1", 2);
            TYPE_TRANSPARENT_MEDIUM_1 = spotLightType3;
            SpotLightType spotLightType4 = new SpotLightType("TYPE_TRANSPARENT_MEDIUM_2", 3);
            TYPE_TRANSPARENT_MEDIUM_2 = spotLightType4;
            SpotLightType spotLightType5 = new SpotLightType("TYPE_TRANSPARENT_LARGE_1", 4);
            TYPE_TRANSPARENT_LARGE_1 = spotLightType5;
            SpotLightType spotLightType6 = new SpotLightType("TYPE_TRANSPARENT_WINDOW_SMALL_1", 5);
            SpotLightType spotLightType7 = new SpotLightType("TYPE_TRANSPARENT_WINDOW_MEDIUM_1", 6);
            SpotLightType spotLightType8 = new SpotLightType("TYPE_TRANSLUCENT_SMALL_1", 7);
            TYPE_TRANSLUCENT_SMALL_1 = spotLightType8;
            SpotLightType spotLightType9 = new SpotLightType("TYPE_TRANSLUCENT_SMALL_2", 8);
            TYPE_TRANSLUCENT_SMALL_2 = spotLightType9;
            SpotLightType spotLightType10 = new SpotLightType("TYPE_TRANSLUCENT_MEDIUM_2", 9);
            SpotLightType spotLightType11 = new SpotLightType("TYPE_TRANSLUCENT_LARGE_1", 10);
            TYPE_TRANSLUCENT_LARGE_1 = spotLightType11;
            SpotLightType spotLightType12 = new SpotLightType("TYPE_TRANSLUCENT_LARGE_2", 11);
            TYPE_TRANSLUCENT_LARGE_2 = spotLightType12;
            SpotLightType spotLightType13 = new SpotLightType("TYPE_OPAQUE_SMALL_1", 12);
            SpotLightType spotLightType14 = new SpotLightType("TYPE_OPAQUE_SMALL_2", 13);
            TYPE_OPAQUE_SMALL_2 = spotLightType14;
            SpotLightType spotLightType15 = new SpotLightType("TYPE_OPAQUE_MEDIUM_1", 14);
            TYPE_OPAQUE_MEDIUM_1 = spotLightType15;
            SpotLightType spotLightType16 = new SpotLightType("TYPE_OPAQUE_MEDIUM_2", 15);
            TYPE_OPAQUE_MEDIUM_2 = spotLightType16;
            SpotLightType spotLightType17 = new SpotLightType("TYPE_OPAQUE_LARGE_1", 16);
            SpotLightType spotLightType18 = new SpotLightType("TYPE_OPAQUE_LARGE_2", 17);
            SpotLightType spotLightType19 = new SpotLightType("TYPE_SEGMENT_BUTTON", 18);
            SpotLightType spotLightType20 = new SpotLightType("TYPE_SWITCH", 19);
            SpotLightType spotLightType21 = new SpotLightType("TYPE_CHIP_TAB", 20);
            SpotLightType spotLightType22 = new SpotLightType("TYPE_CAPSULE_1", 21);
            SpotLightType spotLightType23 = new SpotLightType("TYPE_CAPSULE_2", 22);
            TYPE_CAPSULE_2 = spotLightType23;
            SpotLightType[] spotLightTypeArr = {spotLightType, spotLightType2, spotLightType3, spotLightType4, spotLightType5, spotLightType6, spotLightType7, spotLightType8, spotLightType9, spotLightType10, spotLightType11, spotLightType12, spotLightType13, spotLightType14, spotLightType15, spotLightType16, spotLightType17, spotLightType18, spotLightType19, spotLightType20, spotLightType21, spotLightType22, spotLightType23, new SpotLightType("TYPE_CIRCLE_1", 23), new SpotLightType("TYPE_ROUNDRECT_1", 24), new SpotLightType(OplusMediaPanelAnimator.TYPE_SEEKBAR, 25), new SpotLightType("TYPE_BOTTOM_NAVIGATION", 26), new SpotLightType("TYPE_FAB", 27)};
            $VALUES = spotLightTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(spotLightTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SpotLightType valueOf(String str) {
            return (SpotLightType) Enum.valueOf(SpotLightType.class, str);
        }

        public static SpotLightType[] values() {
            return (SpotLightType[]) $VALUES.clone();
        }
    }

    static {
        BlendMode blendMode = BlendMode.OVERLAY;
        CAPSULE_PARAMS_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 1.0f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        CAPSULE_PARAMS_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 1.0f, 0.3f);
        BlendMode blendMode2 = BlendMode.PLUS;
        CIRCLE_PARAMS_1_LIGHT = new SpotLightParams(blendMode2, 0.0f, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        ROUNDRECT_PARAMS_1_LIGHT = new SpotLightParams(blendMode2, 0.0f, 1.3f, 100.0f, 600.0f, 120.0f, 0.2f, 0.2f, 1.0f, 0.08f);
        SWITCH_PARAMS_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.8f, 100.0f, 200.0f, 100.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        CHIP_TAB_PARAMS_LIGHT = new SpotLightParams(blendMode2, 0.0f, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        CAPSULE_PARAMS_1_DARK = new SpotLightParams(blendMode, 0.0f, 1.0f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        CAPSULE_PARAMS_2_DARK = new SpotLightParams(blendMode2, 0.0f, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.1f);
        CIRCLE_PARAMS_1_DARK = new SpotLightParams(blendMode2, 0.0f, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        ROUNDRECT_PARAMS_1_DARK = new SpotLightParams(blendMode2, 0.0f, 0.4f, 0.0f, 600.0f, 100.0f, 0.1f, 0.5f, 1.0f, 0.02f);
        SWITCH_PARAMS_DARK = new SpotLightParams(blendMode, 0.0f, 0.8f, 100.0f, 200.0f, 100.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        BlendMode blendMode3 = BlendMode.SRC_OVER;
        CHIP_TAB_PARAMS_DARK = new SpotLightParams(blendMode3, 0.0f, 0.3f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        TYPE_TRANSPARENT_SMALL_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 1.0f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_SMALL_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.7f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_MEDIUM_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.5f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_MEDIUM_1_DARK = new SpotLightParams(blendMode, 0.0f, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_MEDIUM_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_MEDIUM_2_DARK = new SpotLightParams(blendMode, 0.0f, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_LARGE_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.3f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_LARGE_1_DARK = new SpotLightParams(blendMode, 0.0f, 0.2f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_SMALL_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_SMALL_1_DARK = new SpotLightParams(blendMode, 0.0f, 0.2f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_SMALL_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_SMALL_2_DARK = new SpotLightParams(blendMode, 0.0f, 0.2f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_MEDIUM_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_MEDIUM_2_DARK = new SpotLightParams(blendMode, 0.0f, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_LARGE_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_LARGE_1_DARK = new SpotLightParams(blendMode, 0.0f, 0.1f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_LARGE_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.4f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSLUCENT_LARGE_2_DARK = new SpotLightParams(blendMode, 0.0f, 0.1f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_SMALL_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.6f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_SMALL_1_DARK = new SpotLightParams(blendMode, 0.0f, 0.5f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_SMALL_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_SMALL_2_DARK = new SpotLightParams(blendMode2, 0.0f, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_MEDIUM_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.6f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_MEDIUM_1_DARK = new SpotLightParams(blendMode, 0.0f, 0.8f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_MEDIUM_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_MEDIUM_2_DARK = new SpotLightParams(blendMode2, 0.0f, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_LARGE_1_LIGHT = new SpotLightParams(blendMode, 0.0f, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_LARGE_1_DARK = new SpotLightParams(blendMode, 0.0f, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_LARGE_2_LIGHT = new SpotLightParams(blendMode, 0.0f, 1.0f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_OPAQUE_LARGE_2_DARK = new SpotLightParams(blendMode2, 0.0f, 0.15f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_WINDOW_SMALL_1 = new SpotLightParams(blendMode3, 0.0f, 0.32f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        TYPE_TRANSPARENT_WINDOW_MEDIUM_1 = new SpotLightParams(blendMode3, 0.0f, 0.32f, 200.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
    }

    public COUISpotLightEffect(OnSpotLightIntensityChangedListener onSpotLightIntensityChangedListener) {
        this.mListener = onSpotLightIntensityChangedListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getPositionX() {
        return this.mPositionX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getPositionY() {
        return this.mPositionY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getProgress() {
        return this.mProgress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPositionX(float f) {
        this.mPositionX = f;
        this.mShader.setLightPosition(f, this.mPositionY);
        OnSpotLightIntensityChangedListener onSpotLightIntensityChangedListener = this.mListener;
        if (onSpotLightIntensityChangedListener != null) {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = ((COUISpotLightEffectDrawable$$ExternalSyntheticLambda0) onSpotLightIntensityChangedListener).f$0;
            cOUISpotLightEffectDrawable.mIsDirty = true;
            cOUISpotLightEffectDrawable.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPositionY(float f) {
        this.mPositionY = f;
        this.mShader.setLightPosition(this.mPositionX, f);
        OnSpotLightIntensityChangedListener onSpotLightIntensityChangedListener = this.mListener;
        if (onSpotLightIntensityChangedListener != null) {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = ((COUISpotLightEffectDrawable$$ExternalSyntheticLambda0) onSpotLightIntensityChangedListener).f$0;
            cOUISpotLightEffectDrawable.mIsDirty = true;
            cOUISpotLightEffectDrawable.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProgress(float f) {
        this.mProgress = f;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f / 10000.0f, 0.0f, 1.0f);
        if (f == 0.0f) {
            this.mShader.setIntensity(0.0f);
            this.mShader.setLightRadius(0.0f);
            this.mIsExtinguishAnimation = false;
            COUISpringAnimation cOUISpringAnimation = this.mFollowHandXAnimation;
            if (cOUISpringAnimation != null && cOUISpringAnimation.canSkipToEnd()) {
                cOUISpringAnimation.skipToEnd();
            }
            COUISpringAnimation cOUISpringAnimation2 = this.mFollowHandYAnimation;
            if (cOUISpringAnimation2 != null && cOUISpringAnimation2.canSkipToEnd()) {
                cOUISpringAnimation2.skipToEnd();
            }
        } else {
            float f2 = this.mStartIntensity;
            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.mEndIntensity, f2, fCoerceIn, f2);
            float f3 = this.mStartRadius;
            float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.mEndRadius, f3, fCoerceIn, f3);
            if (this.mIsExtinguishAnimation && f > 0.0f) {
                fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, fCoerceIn, this.mDiffuseExtinguishExtraRadius, fM2);
            }
            this.mCurrentRadius = fM2;
            this.mShader.setIntensity(fM);
            this.mShader.setLightRadius(this.mCurrentRadius);
        }
        OnSpotLightIntensityChangedListener onSpotLightIntensityChangedListener = this.mListener;
        if (onSpotLightIntensityChangedListener != null) {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = ((COUISpotLightEffectDrawable$$ExternalSyntheticLambda0) onSpotLightIntensityChangedListener).f$0;
            cOUISpotLightEffectDrawable.mIsDirty = true;
            cOUISpotLightEffectDrawable.invalidateSelf();
        }
        OnSpotLightProgressScopeListener onSpotLightProgressScopeListener = this.mProgressScopeListener;
        if (onSpotLightProgressScopeListener != null) {
            float f4 = this.mEndIntensity;
            float f5 = this.mStartIntensity;
            float f6 = f4 - f5;
            if (f6 != 0.0f) {
                fCoerceIn = (((fCoerceIn * f6) + f5) - f5) / f6;
            }
            onSpotLightProgressScopeListener.onProgressScopeChanged(fCoerceIn);
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mGlowAnimation;
        if (cOUISpringAnimation3 != null) {
            float f7 = this.mPositionX;
            float f8 = this.mWidth;
            float f9 = f7 * f8;
            float f10 = this.mPositionY;
            float f11 = this.mHeight;
            float f12 = f10 * f11;
            float f13 = this.mCurrentRadius;
            boolean z = f9 - f13 > f8 || f9 + f13 < 0.0f;
            boolean z2 = f12 - f13 > f11 || f12 + f13 < 0.0f;
            if ((z || z2) && cOUISpringAnimation3.canSkipToEnd() && this.mProgress != 0.0f) {
                cOUISpringAnimation3.skipToEnd();
            }
        }
    }

    public final void animate(boolean z) {
        if (this.mGlowAnimation == null) {
            COUISpotLightEffect$ensureGlowAnimation$progress$1 cOUISpotLightEffect$ensureGlowAnimation$progress$1 = new COUISpotLightEffect$ensureGlowAnimation$progress$1(GradientCircularProgressIndicator.STATE_PROGRESS);
            COUISpringForce cOUISpringForceM = ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.15f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(cOUISpotLightEffect$ensureGlowAnimation$progress$1, this);
            cOUISpringAnimation.setSpring(cOUISpringForceM);
            this.mGlowAnimation = cOUISpringAnimation;
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mGlowAnimation;
        if (cOUISpringAnimation2 != null) {
            if (z) {
                this.mIsExtinguishAnimation = false;
                cOUISpringAnimation2.getSpring().setBounce(0.0f);
                cOUISpringAnimation2.getSpring().setResponse(0.15f);
                cOUISpringAnimation2.animateToFinalPosition(10000.0f);
                return;
            }
            this.mIsExtinguishAnimation = true;
            cOUISpringAnimation2.getSpring().setBounce(0.0f);
            cOUISpringAnimation2.getSpring().setResponse(0.4f);
            cOUISpringAnimation2.animateToFinalPosition(0.0f);
        }
    }

    public final void cancel() {
        COUISpringAnimation cOUISpringAnimation = this.mGlowAnimation;
        if (cOUISpringAnimation != null) {
            if (cOUISpringAnimation.mRunning) {
                cOUISpringAnimation.cancel();
            }
            cOUISpringAnimation.setStartValue(0.0f);
            setProgress(0.0f);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mFollowHandXAnimation;
        if (cOUISpringAnimation2 != null && cOUISpringAnimation2.mRunning && cOUISpringAnimation2.canSkipToEnd()) {
            cOUISpringAnimation2.skipToEnd();
            cOUISpringAnimation2.setStartValue(0.0f);
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mFollowHandYAnimation;
        if (cOUISpringAnimation3 != null && cOUISpringAnimation3.mRunning && cOUISpringAnimation3.canSkipToEnd()) {
            cOUISpringAnimation3.skipToEnd();
            cOUISpringAnimation3.setStartValue(0.0f);
        }
    }

    public final BlendMode getBlendMode() {
        return this.blendMode;
    }

    public final RuntimeShader getRuntimeShader() {
        return this.mShader.getRuntimeShader();
    }

    public final COUISpotLightEffect setAmbientStrength(float f) {
        this.mShader.setAmbientStrength(f);
        return this;
    }

    public final void setBlendMode(BlendMode blendMode) {
        this.blendMode = blendMode;
    }

    public final COUISpotLightEffect setDiffuseStrength(float f) {
        this.mShader.setDiffuseStrength(f);
        return this;
    }

    public final COUISpotLightEffect setDitherN(float f) {
        this.mShader.setDitherN(f);
        return this;
    }

    @Deprecated
    public final COUISpotLightEffect setEnableHDR(boolean z) {
        return this;
    }

    public final COUISpotLightEffect setEnableMovingAnimation(boolean z) {
        this.mMoveAnimation = z;
        return this;
    }

    public final COUISpotLightEffect setIntensityRange(float f, float f2) {
        this.mStartIntensity = f;
        this.mEndIntensity = f2;
        return this;
    }

    public final COUISpotLightEffect setLightColor(float f, float f2, float f3) {
        this.mShader.setLightColor(f, f2, f3);
        return this;
    }

    public final COUISpotLightEffect setLightHeight(float f) {
        this.mShader.setLightHeight(f);
        return this;
    }

    public final COUISpotLightEffect setLightPosition(float f, float f2) {
        if (!this.mMoveAnimation || this.mProgress == 0.0f) {
            this.mPositionX = f;
            this.mPositionY = f2;
            this.mShader.setLightPosition(f, f2);
            return this;
        }
        if (this.mFollowHandXAnimation == null) {
            COUISpotLightEffect$ensureFollowHandAnimation$followHandX$1 cOUISpotLightEffect$ensureFollowHandAnimation$followHandX$1 = new COUISpotLightEffect$ensureFollowHandAnimation$followHandX$1("follow hand X");
            COUISpringForce cOUISpringForceM = ChildHelper$$ExternalSyntheticOutline0.m(0.15f, 0.35f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(cOUISpotLightEffect$ensureFollowHandAnimation$followHandX$1, this);
            cOUISpringAnimation.setSpring(cOUISpringForceM);
            cOUISpringAnimation.setMinimumVisibleChange(1.0E-4f);
            this.mFollowHandXAnimation = cOUISpringAnimation;
        }
        if (this.mFollowHandYAnimation == null) {
            COUISpotLightEffect$ensureFollowHandAnimation$followHandY$1 cOUISpotLightEffect$ensureFollowHandAnimation$followHandY$1 = new COUISpotLightEffect$ensureFollowHandAnimation$followHandY$1("follow hand Y");
            COUISpringForce cOUISpringForceM2 = ChildHelper$$ExternalSyntheticOutline0.m(0.15f, 0.35f);
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(cOUISpotLightEffect$ensureFollowHandAnimation$followHandY$1, this);
            cOUISpringAnimation2.setSpring(cOUISpringForceM2);
            cOUISpringAnimation2.setMinimumVisibleChange(1.0E-4f);
            this.mFollowHandYAnimation = cOUISpringAnimation2;
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mFollowHandXAnimation;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.animateToFinalPosition(f);
        }
        COUISpringAnimation cOUISpringAnimation4 = this.mFollowHandYAnimation;
        if (cOUISpringAnimation4 != null) {
            cOUISpringAnimation4.animateToFinalPosition(f2);
        }
        return this;
    }

    public final COUISpotLightEffect setNoise(float f) {
        this.mShader.setNoiseExp(f);
        return this;
    }

    public final COUISpotLightEffect setRadiusRange(float f, float f2) {
        this.mStartRadius = f;
        this.mEndRadius = f2;
        this.mDiffuseExtinguishExtraRadius = f2 * 2.0f;
        return this;
    }

    public final COUISpotLightEffect setResolution(float f, float f2) {
        this.mShader.setResolution(f, f2);
        this.mWidth = f;
        this.mHeight = f2;
        return this;
    }

    public final void setSpotLightProgressScopeListener(OnSpotLightProgressScopeListener onSpotLightProgressScopeListener) {
        this.mProgressScopeListener = onSpotLightProgressScopeListener;
    }

    public final COUISpotLightEffect setSpotLightType(Context context, SpotLightType spotLightType) {
        SpotLightParams spotLightParams;
        switch (spotLightType.ordinal()) {
            case 0:
                COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context);
                spotLightParams = TYPE_TRANSPARENT_SMALL_1_LIGHT;
                break;
            case 1:
                COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context);
                spotLightParams = TYPE_TRANSPARENT_SMALL_2_LIGHT;
                break;
            case 2:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSPARENT_MEDIUM_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSPARENT_MEDIUM_1_DARK;
                    break;
                }
            case 3:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSPARENT_MEDIUM_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSPARENT_MEDIUM_2_DARK;
                    break;
                }
            case 4:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSPARENT_LARGE_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSPARENT_LARGE_1_DARK;
                    break;
                }
            case 5:
                spotLightParams = TYPE_TRANSPARENT_WINDOW_SMALL_1;
                break;
            case 6:
                spotLightParams = TYPE_TRANSPARENT_WINDOW_MEDIUM_1;
                break;
            case 7:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSLUCENT_SMALL_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSLUCENT_SMALL_1_DARK;
                    break;
                }
            case 8:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSLUCENT_SMALL_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSLUCENT_SMALL_2_DARK;
                    break;
                }
            case 9:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSLUCENT_MEDIUM_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSLUCENT_MEDIUM_2_DARK;
                    break;
                }
            case 10:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSLUCENT_LARGE_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSLUCENT_LARGE_1_DARK;
                    break;
                }
            case 11:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSLUCENT_LARGE_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSLUCENT_LARGE_2_DARK;
                    break;
                }
            case 12:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_SMALL_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_SMALL_1_DARK;
                    break;
                }
            case 13:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_SMALL_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_SMALL_2_DARK;
                    break;
                }
            case 14:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_MEDIUM_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_MEDIUM_1_DARK;
                    break;
                }
            case 15:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_MEDIUM_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_MEDIUM_2_DARK;
                    break;
                }
            case 16:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_LARGE_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_LARGE_1_DARK;
                    break;
                }
            case 17:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_LARGE_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_LARGE_2_DARK;
                    break;
                }
            case 18:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_TRANSLUCENT_MEDIUM_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_TRANSPARENT_MEDIUM_1_DARK;
                    break;
                }
            case 19:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = SWITCH_PARAMS_LIGHT;
                    break;
                } else {
                    spotLightParams = SWITCH_PARAMS_DARK;
                    break;
                }
            case 20:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = CHIP_TAB_PARAMS_LIGHT;
                    break;
                } else {
                    spotLightParams = CHIP_TAB_PARAMS_DARK;
                    break;
                }
            case 21:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = CAPSULE_PARAMS_1_LIGHT;
                    break;
                } else {
                    spotLightParams = CAPSULE_PARAMS_1_DARK;
                    break;
                }
            case 22:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = CAPSULE_PARAMS_2_LIGHT;
                    break;
                } else {
                    spotLightParams = CAPSULE_PARAMS_2_DARK;
                    break;
                }
            case 23:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = CIRCLE_PARAMS_1_LIGHT;
                    break;
                } else {
                    spotLightParams = CIRCLE_PARAMS_1_DARK;
                    break;
                }
            case 24:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = ROUNDRECT_PARAMS_1_LIGHT;
                    break;
                } else {
                    spotLightParams = ROUNDRECT_PARAMS_1_DARK;
                    break;
                }
            case 25:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_MEDIUM_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_MEDIUM_1_DARK;
                    break;
                }
            case 26:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_MEDIUM_2_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_MEDIUM_2_DARK;
                    break;
                }
            case 27:
                if (!COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context)) {
                    spotLightParams = TYPE_OPAQUE_SMALL_1_LIGHT;
                    break;
                } else {
                    spotLightParams = TYPE_OPAQUE_SMALL_1_DARK;
                    break;
                }
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
        this.mParams = spotLightParams;
        setIntensityRange(spotLightParams.getMStartIntensity(), this.mParams.getMEndIntensity());
        setRadiusRange(this.mParams.getMStartRadius(), this.mParams.getMEndRadius());
        setLightHeight(this.mParams.getMLightHeight());
        setAmbientStrength(this.mParams.getMAmbientStrength());
        setDiffuseStrength(this.mParams.getMDiffuseStrength());
        setDitherN(this.mParams.getMDitherN());
        setNoise(this.mParams.getMNoise());
        this.blendMode = this.mParams.getMBlendMode();
        return this;
    }
}
