package com.coui.appcompat;

import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.car.app.navigation.model.Maneuver;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.oplus.view.material.OplusMaterialEdgeParams;
import com.oplus.view.material.OplusMaterialShadowParams;
import com.oplus.view.material.OplusMaterialUtil;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class COUIMaterialStrokeEffect {
    public static final Companion Companion = new Companion();
    private static final Companion.StrokeEffectParams NO_EFFECT = new Companion.StrokeEffectParams(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    private static final Companion.StrokeEffectParams NO_EFFECT_BASE_1 = new Companion.StrokeEffectParams(1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    private static final Companion.StrokeEffectParams NO_EFFECT_BASE_2 = new Companion.StrokeEffectParams(2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_1_LIGHT = new Companion.StrokeEffectParams(1, 0.2f, 2.2f, 0.0f, 0.1f, 1.0f, 1.15f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_1_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.09f, 2.2f, 0.0f, 0.003f, 0.3f, 1.15f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_2_LIGHT = new Companion.StrokeEffectParams(1, 0.2f, 2.0f, 0.0f, 0.1f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_2_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.06f, 2.0f, 0.0f, 0.03f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_3_LIGHT = new Companion.StrokeEffectParams(1, 0.25f, 2.5f, 0.0f, 0.1f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_3_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.075f, 2.5f, 0.0f, 0.03f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_4_LIGHT = new Companion.StrokeEffectParams(1, 0.2f, 2.2f, 0.0f, 0.15f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_4_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.06f, 2.2f, 0.0f, 0.045f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_5_LIGHT = new Companion.StrokeEffectParams(1, 0.2f, 2.3f, 0.0f, 0.1f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_5_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.075f, 2.5f, 0.0f, 0.03f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_6_LIGHT = new Companion.StrokeEffectParams(1, 0.6f, 2.5f, 0.0f, 0.15f, 1.0f, 1.15f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_6_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.024f, 2.5f, 0.0f, 0.03f, 0.3f, 1.15f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_1_LIGHT = new Companion.StrokeEffectParams(2, 0.2f, 1.9f, 0.0f, 0.15f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_1_DISABLED_LIGHT = new Companion.StrokeEffectParams(2, 0.06f, 1.9f, 0.0f, 0.045f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_2_LIGHT = new Companion.StrokeEffectParams(2, 0.25f, 2.5f, 0.0f, 0.3f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_2_DISABLED_LIGHT = new Companion.StrokeEffectParams(2, 0.075f, 2.5f, 0.0f, 0.09f, 0.3f, 2.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_3 = new Companion.StrokeEffectParams(2, 0.5f, 2.0f, 0.0f, 0.01f, 1.0f, 1.15f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_4_LIGHT = new Companion.StrokeEffectParams(2, 0.8f, 1.8f, 0.0f, 0.1f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_5 = new Companion.StrokeEffectParams(2, 0.28f, 2.5f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_1_LIGHT = new Companion.StrokeEffectParams(1, 0.3f, 2.8f, 0.0f, 0.1f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_1_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.12f, 2.8f, 0.0f, 0.03f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_2_LIGHT = new Companion.StrokeEffectParams(1, 0.5f, 2.8f, 0.0f, 0.1f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_2_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.15f, 2.8f, 0.0f, 0.03f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_3_LIGHT = new Companion.StrokeEffectParams(1, 0.5f, 2.8f, 0.0f, 0.05f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_3_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.15f, 2.8f, 0.0f, 0.015f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_4_LIGHT = new Companion.StrokeEffectParams(1, 0.3f, 2.5f, 0.0f, 0.1f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_4_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.3f, 2.5f, 0.0f, 0.04f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_5_LIGHT = new Companion.StrokeEffectParams(1, 0.8f, 3.0f, 0.0f, 0.05f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_5_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.24f, 3.0f, 0.0f, 0.05f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_6_LIGHT = new Companion.StrokeEffectParams(1, 0.5f, 3.0f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_6_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.15f, 3.0f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_8_LIGHT = new Companion.StrokeEffectParams(1, 0.8f, 1.8f, 0.0f, 0.1f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_9 = new Companion.StrokeEffectParams(1, 0.18f, 2.5f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_10_LIGHT = new Companion.StrokeEffectParams(1, 0.8f, 1.8f, 0.0f, 0.05f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_11_LIGHT = new Companion.StrokeEffectParams(1, 0.45f, 2.5f, 0.0f, 0.15f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_12_LIGHT = new Companion.StrokeEffectParams(1, 0.8f, 2.0f, 0.0f, 0.1f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_13_LIGHT = new Companion.StrokeEffectParams(1, 0.8f, 2.3f, 0.0f, 0.1f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_13_DISABLED_LIGHT = new Companion.StrokeEffectParams(1, 0.24f, 2.3f, 0.0f, 0.03f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_1_DARK = new Companion.StrokeEffectParams(1, 0.6f, 2.2f, 0.0f, 0.01f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_1_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.18f, 2.2f, 0.0f, 0.003f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_2_DARK = new Companion.StrokeEffectParams(1, 0.6f, 2.0f, 0.0f, 0.02f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_2_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.18f, 2.0f, 0.0f, 0.006f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_3_DARK = new Companion.StrokeEffectParams(1, 0.8f, 2.5f, 0.0f, 0.03f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_3_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.24f, 2.5f, 0.0f, 0.009f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_4_DARK = new Companion.StrokeEffectParams(1, 0.6f, 2.2f, 0.0f, 0.1f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_4_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.18f, 2.2f, 0.0f, 0.03f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_5_DARK = new Companion.StrokeEffectParams(1, 0.8f, 2.5f, 0.0f, 0.03f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_5_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.24f, 2.5f, 0.0f, 0.09f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_6_DARK = new Companion.StrokeEffectParams(1, 0.8f, 2.5f, 0.0f, 0.05f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_6_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.18f, 2.5f, 0.0f, 0.015f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_7 = new Companion.StrokeEffectParams(1, 0.5f, 2.5f, 0.0f, 0.05f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_1_DARK = new Companion.StrokeEffectParams(2, 0.6f, 1.9f, 0.0f, 0.1f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_1_DISABLED_DARK = new Companion.StrokeEffectParams(2, 0.18f, 1.9f, 0.0f, 0.03f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_2_DARK = new Companion.StrokeEffectParams(2, 0.25f, 2.5f, 0.0f, 0.3f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_2_DISABLED_DARK = new Companion.StrokeEffectParams(2, 0.12f, 2.5f, 0.0f, 0.09f, 0.3f, 2.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CIRCLE_PARAMS_4_DARK = new Companion.StrokeEffectParams(2, 0.15f, 1.8f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_1_DARK = new Companion.StrokeEffectParams(1, 0.26f, 2.8f, 0.0f, 0.08f, 1.0f, 0.8f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_1_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.18f, 2.8f, 0.0f, 0.024f, 0.3f, 0.8f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_2_DARK = new Companion.StrokeEffectParams(1, 0.5f, 2.8f, 0.0f, 0.05f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_2_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.15f, 2.8f, 0.0f, 0.015f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_3_DARK = new Companion.StrokeEffectParams(1, 0.5f, 2.8f, 0.0f, 0.05f, 1.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_3_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.15f, 2.8f, 0.0f, 0.015f, 0.3f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_4_DARK = new Companion.StrokeEffectParams(1, 0.25f, 2.5f, 0.0f, 0.1f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_4_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.05f, 2.5f, 0.0f, 0.06f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_5_DARK = new Companion.StrokeEffectParams(1, 0.1f, 3.0f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_5_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.03f, 3.0f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_6_DARK = new Companion.StrokeEffectParams(1, 0.15f, 3.0f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_6_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.045f, 3.0f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_8_DARK = new Companion.StrokeEffectParams(1, 0.15f, 1.8f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_10_DARK = new Companion.StrokeEffectParams(1, 0.15f, 1.8f, 0.0f, 0.02f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_11_DARK = new Companion.StrokeEffectParams(1, 0.1f, 2.5f, 0.0f, 0.03f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_12_DARK = new Companion.StrokeEffectParams(1, 0.15f, 2.0f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_13_DARK = new Companion.StrokeEffectParams(1, 0.15f, 2.3f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams FRAMEWORK_CAPSULE_PARAMS_13_DISABLED_DARK = new Companion.StrokeEffectParams(1, 0.045f, 2.3f, 0.0f, 0.003f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_7 = new Companion.StrokeEffectParams(1, 0.25f, 1.8f, 0.0f, 0.03f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_7_DISABLED = new Companion.StrokeEffectParams(1, 0.08f, 1.8f, 0.0f, 0.01f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_8 = new Companion.StrokeEffectParams(1, 0.25f, 1.8f, 0.0f, 0.03f, 0.0f, 1.0f);
    private static final Companion.StrokeEffectParams CONTENT_CAPSULE_PARAMS_8_DISABLED = new Companion.StrokeEffectParams(1, 0.08f, 1.8f, 0.0f, 0.01f, 0.0f, 1.0f);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StrokeEffectType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StrokeEffectType[] $VALUES;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_1;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_2;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_3;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_4;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_5;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_6;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_DISABLED_1;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_DISABLED_2;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_DISABLED_3;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_DISABLED_4;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_DISABLED_5;
        public static final StrokeEffectType TYPE_CONTENT_CAPSULE_DISABLED_6;
        public static final StrokeEffectType TYPE_FRAMEWORK_CAPSULE_1;
        public static final StrokeEffectType TYPE_FRAMEWORK_CAPSULE_6;
        public static final StrokeEffectType TYPE_FRAMEWORK_CAPSULE_7;
        public static final StrokeEffectType TYPE_FRAMEWORK_CAPSULE_8;
        public static final StrokeEffectType TYPE_FRAMEWORK_CAPSULE_9;
        public static final StrokeEffectType TYPE_FRAMEWORK_CIRCLE_1;
        public static final StrokeEffectType TYPE_FRAMEWORK_CIRCLE_3;
        public static final StrokeEffectType TYPE_FRAMEWORK_CIRCLE_4;
        public static final StrokeEffectType TYPE_FRAMEWORK_CIRCLE_5;
        public static final StrokeEffectType TYPE_NO_EFFECT;
        public static final StrokeEffectType TYPE_NO_EFFECT_BASE_1;
        public static final StrokeEffectType TYPE_NO_EFFECT_BASE_2;

        static {
            StrokeEffectType strokeEffectType = new StrokeEffectType("TYPE_NO_EFFECT", 0);
            TYPE_NO_EFFECT = strokeEffectType;
            StrokeEffectType strokeEffectType2 = new StrokeEffectType("TYPE_NO_EFFECT_BASE_1", 1);
            TYPE_NO_EFFECT_BASE_1 = strokeEffectType2;
            StrokeEffectType strokeEffectType3 = new StrokeEffectType("TYPE_NO_EFFECT_BASE_2", 2);
            TYPE_NO_EFFECT_BASE_2 = strokeEffectType3;
            StrokeEffectType strokeEffectType4 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_1", 3);
            TYPE_FRAMEWORK_CAPSULE_1 = strokeEffectType4;
            StrokeEffectType strokeEffectType5 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_DISABLED_1", 4);
            StrokeEffectType strokeEffectType6 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_2", 5);
            StrokeEffectType strokeEffectType7 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_DISABLED_2", 6);
            StrokeEffectType strokeEffectType8 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_3", 7);
            StrokeEffectType strokeEffectType9 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_DISABLED_3", 8);
            StrokeEffectType strokeEffectType10 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_4", 9);
            StrokeEffectType strokeEffectType11 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_DISABLED_4", 10);
            StrokeEffectType strokeEffectType12 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_5", 11);
            StrokeEffectType strokeEffectType13 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_DISABLED_5", 12);
            StrokeEffectType strokeEffectType14 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_6", 13);
            TYPE_FRAMEWORK_CAPSULE_6 = strokeEffectType14;
            StrokeEffectType strokeEffectType15 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_DISABLED_6", 14);
            StrokeEffectType strokeEffectType16 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_7", 15);
            TYPE_FRAMEWORK_CAPSULE_7 = strokeEffectType16;
            StrokeEffectType strokeEffectType17 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_8", 16);
            TYPE_FRAMEWORK_CAPSULE_8 = strokeEffectType17;
            StrokeEffectType strokeEffectType18 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_9", 17);
            TYPE_FRAMEWORK_CAPSULE_9 = strokeEffectType18;
            StrokeEffectType strokeEffectType19 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_10", 18);
            StrokeEffectType strokeEffectType20 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_11", 19);
            StrokeEffectType strokeEffectType21 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_12", 20);
            StrokeEffectType strokeEffectType22 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_13", 21);
            StrokeEffectType strokeEffectType23 = new StrokeEffectType("TYPE_FRAMEWORK_CAPSULE_DISABLED_13", 22);
            StrokeEffectType strokeEffectType24 = new StrokeEffectType("TYPE_FRAMEWORK_CIRCLE_1", 23);
            TYPE_FRAMEWORK_CIRCLE_1 = strokeEffectType24;
            StrokeEffectType strokeEffectType25 = new StrokeEffectType("TYPE_FRAMEWORK_CIRCLE_DISABLED_1", 24);
            StrokeEffectType strokeEffectType26 = new StrokeEffectType("TYPE_FRAMEWORK_CIRCLE_2", 25);
            StrokeEffectType strokeEffectType27 = new StrokeEffectType("TYPE_FRAMEWORK_CIRCLE_DISABLED_2", 26);
            StrokeEffectType strokeEffectType28 = new StrokeEffectType("TYPE_FRAMEWORK_CIRCLE_3", 27);
            TYPE_FRAMEWORK_CIRCLE_3 = strokeEffectType28;
            StrokeEffectType strokeEffectType29 = new StrokeEffectType("TYPE_FRAMEWORK_CIRCLE_4", 28);
            TYPE_FRAMEWORK_CIRCLE_4 = strokeEffectType29;
            StrokeEffectType strokeEffectType30 = new StrokeEffectType("TYPE_FRAMEWORK_CIRCLE_5", 29);
            TYPE_FRAMEWORK_CIRCLE_5 = strokeEffectType30;
            StrokeEffectType strokeEffectType31 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_1", 30);
            TYPE_CONTENT_CAPSULE_1 = strokeEffectType31;
            StrokeEffectType strokeEffectType32 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_DISABLED_1", 31);
            TYPE_CONTENT_CAPSULE_DISABLED_1 = strokeEffectType32;
            StrokeEffectType strokeEffectType33 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_2", 32);
            TYPE_CONTENT_CAPSULE_2 = strokeEffectType33;
            StrokeEffectType strokeEffectType34 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_DISABLED_2", 33);
            TYPE_CONTENT_CAPSULE_DISABLED_2 = strokeEffectType34;
            StrokeEffectType strokeEffectType35 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_3", 34);
            TYPE_CONTENT_CAPSULE_3 = strokeEffectType35;
            StrokeEffectType strokeEffectType36 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_DISABLED_3", 35);
            TYPE_CONTENT_CAPSULE_DISABLED_3 = strokeEffectType36;
            StrokeEffectType strokeEffectType37 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_4", 36);
            TYPE_CONTENT_CAPSULE_4 = strokeEffectType37;
            StrokeEffectType strokeEffectType38 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_DISABLED_4", 37);
            TYPE_CONTENT_CAPSULE_DISABLED_4 = strokeEffectType38;
            StrokeEffectType strokeEffectType39 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_5", 38);
            TYPE_CONTENT_CAPSULE_5 = strokeEffectType39;
            StrokeEffectType strokeEffectType40 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_DISABLED_5", 39);
            TYPE_CONTENT_CAPSULE_DISABLED_5 = strokeEffectType40;
            StrokeEffectType strokeEffectType41 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_6", 40);
            TYPE_CONTENT_CAPSULE_6 = strokeEffectType41;
            StrokeEffectType strokeEffectType42 = new StrokeEffectType("TYPE_CONTENT_CAPSULE_DISABLED_6", 41);
            TYPE_CONTENT_CAPSULE_DISABLED_6 = strokeEffectType42;
            StrokeEffectType[] strokeEffectTypeArr = {strokeEffectType, strokeEffectType2, strokeEffectType3, strokeEffectType4, strokeEffectType5, strokeEffectType6, strokeEffectType7, strokeEffectType8, strokeEffectType9, strokeEffectType10, strokeEffectType11, strokeEffectType12, strokeEffectType13, strokeEffectType14, strokeEffectType15, strokeEffectType16, strokeEffectType17, strokeEffectType18, strokeEffectType19, strokeEffectType20, strokeEffectType21, strokeEffectType22, strokeEffectType23, strokeEffectType24, strokeEffectType25, strokeEffectType26, strokeEffectType27, strokeEffectType28, strokeEffectType29, strokeEffectType30, strokeEffectType31, strokeEffectType32, strokeEffectType33, strokeEffectType34, strokeEffectType35, strokeEffectType36, strokeEffectType37, strokeEffectType38, strokeEffectType39, strokeEffectType40, strokeEffectType41, strokeEffectType42, new StrokeEffectType("TYPE_CONTENT_CAPSULE_7", 42), new StrokeEffectType("TYPE_CONTENT_CAPSULE_DISABLED_7", 43), new StrokeEffectType("TYPE_CONTENT_CAPSULE_8", 44), new StrokeEffectType("TYPE_CONTENT_CAPSULE_DISABLED_8", 45)};
            $VALUES = strokeEffectTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(strokeEffectTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static StrokeEffectType valueOf(String str) {
            return (StrokeEffectType) Enum.valueOf(StrokeEffectType.class, str);
        }

        public static StrokeEffectType[] values() {
            return (StrokeEffectType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class StrokeEffectParams {
            public final float edgeAlpha;
            public final float edgeAngle;
            public final float edgeWidthDp;
            public final float shadowFadeIn;
            public final float shadowFadeOut;
            public final float shadowFadeScale;
            public final int strokeType;

            public StrokeEffectParams(int i, float f, float f2, float f3, float f4, float f5, float f6) {
                this.strokeType = i;
                this.edgeAlpha = f;
                this.edgeWidthDp = f2;
                this.edgeAngle = f3;
                this.shadowFadeIn = f4;
                this.shadowFadeOut = f5;
                this.shadowFadeScale = f6;
            }

            public final StrokeEffectParams copy(int i, float f, float f2, float f3, float f4, float f5, float f6) {
                return new StrokeEffectParams(i, f, f2, f3, f4, f5, f6);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StrokeEffectParams)) {
                    return false;
                }
                StrokeEffectParams strokeEffectParams = (StrokeEffectParams) obj;
                return this.strokeType == strokeEffectParams.strokeType && Float.compare(this.edgeAlpha, strokeEffectParams.edgeAlpha) == 0 && Float.compare(this.edgeWidthDp, strokeEffectParams.edgeWidthDp) == 0 && Float.compare(this.edgeAngle, strokeEffectParams.edgeAngle) == 0 && Float.compare(this.shadowFadeIn, strokeEffectParams.shadowFadeIn) == 0 && Float.compare(this.shadowFadeOut, strokeEffectParams.shadowFadeOut) == 0 && Float.compare(this.shadowFadeScale, strokeEffectParams.shadowFadeScale) == 0;
            }

            public final float getEdgeAlpha() {
                return this.edgeAlpha;
            }

            public final float getEdgeAngle() {
                return this.edgeAngle;
            }

            public final float getEdgeWidth(Context context) {
                return RowView$$ExternalSyntheticOutline0.m(context, 1, this.edgeWidthDp);
            }

            public final float getEdgeWidthDp() {
                return this.edgeWidthDp;
            }

            public final float getShadowFadeIn() {
                return this.shadowFadeIn;
            }

            public final float getShadowFadeOut() {
                return this.shadowFadeOut;
            }

            public final float getShadowFadeScale() {
                return this.shadowFadeScale;
            }

            public final int getStrokeType() {
                return this.strokeType;
            }

            public final int hashCode() {
                return Float.hashCode(this.shadowFadeScale) + ChangeSize$$ExternalSyntheticOutline0.m(this.shadowFadeOut, ChangeSize$$ExternalSyntheticOutline0.m(this.shadowFadeIn, ChangeSize$$ExternalSyntheticOutline0.m(this.edgeAngle, ChangeSize$$ExternalSyntheticOutline0.m(this.edgeWidthDp, ChangeSize$$ExternalSyntheticOutline0.m(this.edgeAlpha, Integer.hashCode(this.strokeType) * 31, 31), 31), 31), 31), 31);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("StrokeEffectParams(strokeType=");
                sb.append(this.strokeType);
                sb.append(", edgeAlpha=");
                sb.append(this.edgeAlpha);
                sb.append(", edgeWidthDp=");
                sb.append(this.edgeWidthDp);
                sb.append(", edgeAngle=");
                sb.append(this.edgeAngle);
                sb.append(", shadowFadeIn=");
                sb.append(this.shadowFadeIn);
                sb.append(", shadowFadeOut=");
                sb.append(this.shadowFadeOut);
                sb.append(", shadowFadeScale=");
                return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.shadowFadeScale, ')');
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class StrokeEffectParamsHolder {
            private final OplusMaterialEdgeParams edgeParams;
            private final OplusMaterialShadowParams shadowParams;

            public StrokeEffectParamsHolder(Context context, StrokeEffectParams strokeEffectParams) {
                COUIMaterialStrokeEffect.Companion.getClass();
                this.edgeParams = Companion.getEdgeParams(context, strokeEffectParams);
                this.shadowParams = Companion.getShadowParams(strokeEffectParams);
            }

            public final OplusMaterialEdgeParams getEdgeParams$coui_support_effect_release() {
                return this.edgeParams;
            }

            public final OplusMaterialShadowParams getShadowParams$coui_support_effect_release() {
                return this.shadowParams;
            }

            public final void updateParams(int i, float f, float f2, float f3, float f4, float f5, float f6) {
                this.edgeParams.setType(i);
                this.edgeParams.setLineAlpha(f);
                this.edgeParams.setLineWidth(f2);
                this.edgeParams.setLineAngle(f3);
                this.shadowParams.setType(i);
                this.shadowParams.setFadeInAlpha(f4);
                this.shadowParams.setFadeOutAlpha(f5);
                this.shadowParams.setFadeWidthScale(f6);
            }

            public final void updateParams$coui_support_effect_release(Context context, StrokeEffectParams strokeEffectParams) {
                this.edgeParams.setType(strokeEffectParams.getStrokeType());
                this.edgeParams.setLineAlpha(strokeEffectParams.getEdgeAlpha());
                this.edgeParams.setLineWidth(strokeEffectParams.getEdgeWidth(context));
                this.edgeParams.setLineAngle(strokeEffectParams.getEdgeAngle());
                this.shadowParams.setType(strokeEffectParams.getStrokeType());
                this.shadowParams.setFadeInAlpha(strokeEffectParams.getShadowFadeIn());
                this.shadowParams.setFadeOutAlpha(strokeEffectParams.getShadowFadeOut());
                this.shadowParams.setFadeWidthScale(strokeEffectParams.getShadowFadeScale());
            }
        }

        public static float floatEvaluator(float f, float f2, float f3) {
            return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, f3, f);
        }

        public static OplusMaterialEdgeParams getEdgeParams(Context context, StrokeEffectParams strokeEffectParams) {
            return new OplusMaterialEdgeParams(strokeEffectParams.getStrokeType(), strokeEffectParams.getEdgeWidth(context), strokeEffectParams.getEdgeAlpha(), strokeEffectParams.getEdgeAngle());
        }

        public static OplusMaterialShadowParams getShadowParams(StrokeEffectParams strokeEffectParams) {
            return new OplusMaterialShadowParams(strokeEffectParams.getStrokeType(), strokeEffectParams.getShadowFadeScale(), strokeEffectParams.getShadowFadeIn(), strokeEffectParams.getShadowFadeOut());
        }

        public final StrokeEffectParamsHolder getStrokeEffectParamsHolder$coui_support_effect_release(Context context, StrokeEffectType strokeEffectType) {
            return getStrokeEffectParamsHolder$coui_support_effect_release(context, getStrokeParamsByType$coui_support_effect_release(context, strokeEffectType));
        }

        public final StrokeEffectParams getStrokeParamsByType$coui_support_effect_release(Context context, StrokeEffectType strokeEffectType) {
            switch (strokeEffectType.ordinal()) {
                case 0:
                    return COUIMaterialStrokeEffect.NO_EFFECT;
                case 1:
                    return COUIMaterialStrokeEffect.NO_EFFECT_BASE_1;
                case 2:
                    return COUIMaterialStrokeEffect.NO_EFFECT_BASE_2;
                case 3:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_1_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_1_LIGHT;
                case 4:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_1_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_1_DISABLED_LIGHT;
                case 5:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_2_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_2_LIGHT;
                case 6:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_2_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_2_DISABLED_LIGHT;
                case 7:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_3_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_3_LIGHT;
                case 8:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_3_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_3_DISABLED_LIGHT;
                case 9:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_4_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_4_LIGHT;
                case 10:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_4_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_4_DISABLED_LIGHT;
                case 11:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_5_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_5_LIGHT;
                case 12:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_5_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_5_DISABLED_LIGHT;
                case 13:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_6_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_6_LIGHT;
                case 14:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_6_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_6_DISABLED_LIGHT;
                case 15:
                    return COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_7;
                case 16:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_8_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_8_LIGHT;
                case 17:
                    return COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_9;
                case 18:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_10_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_10_LIGHT;
                case 19:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_11_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_11_LIGHT;
                case 20:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_12_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_12_LIGHT;
                case 21:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_13_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_13_LIGHT;
                case 22:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_13_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CAPSULE_PARAMS_13_DISABLED_LIGHT;
                case 23:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_1_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_1_LIGHT;
                case 24:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_1_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_1_DISABLED_LIGHT;
                case 25:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_2_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_2_LIGHT;
                case 26:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_2_DISABLED_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_2_DISABLED_LIGHT;
                case 27:
                    return COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_3;
                case 28:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_4_DARK : COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_4_LIGHT;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    return COUIMaterialStrokeEffect.FRAMEWORK_CIRCLE_PARAMS_5;
                case 30:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_1_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_1_LIGHT;
                case 31:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_1_DISABLED_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_1_DISABLED_LIGHT;
                case 32:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_2_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_2_LIGHT;
                case 33:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_2_DISABLED_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_2_DISABLED_LIGHT;
                case 34:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_3_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_3_LIGHT;
                case 35:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_3_DISABLED_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_3_DISABLED_LIGHT;
                case 36:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_4_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_4_LIGHT;
                case 37:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_4_DISABLED_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_4_DISABLED_LIGHT;
                case 38:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_5_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_5_LIGHT;
                case 39:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_5_DISABLED_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_5_DISABLED_LIGHT;
                case 40:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_6_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_6_LIGHT;
                case 41:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_6_DISABLED_DARK : COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_6_DISABLED_LIGHT;
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    return COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_7;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    return COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_7_DISABLED;
                case 44:
                    return COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_8;
                case 45:
                    return COUIMaterialStrokeEffect.CONTENT_CAPSULE_PARAMS_8_DISABLED;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
            }
        }

        public final void setViewStrokeEffect$coui_support_effect_release(View view, StrokeEffectParams strokeEffectParams, StrokeEffectParams strokeEffectParams2, StrokeEffectParamsHolder strokeEffectParamsHolder, float f) {
            String message;
            String message2;
            if (COUIEffectVersionUtil.isMaterialVersion()) {
                Context context = view.getContext();
                float fFloatEvaluator = floatEvaluator(strokeEffectParams.getEdgeAlpha(), strokeEffectParams2.getEdgeAlpha(), f);
                context.getClass();
                float fFloatEvaluator2 = floatEvaluator(strokeEffectParams.getEdgeWidth(context), strokeEffectParams2.getEdgeWidth(context), f);
                float fFloatEvaluator3 = floatEvaluator(strokeEffectParams.getEdgeAngle(), strokeEffectParams2.getEdgeAngle(), f);
                float fFloatEvaluator4 = floatEvaluator(strokeEffectParams.getShadowFadeIn(), strokeEffectParams2.getShadowFadeIn(), f);
                float fFloatEvaluator5 = floatEvaluator(strokeEffectParams.getShadowFadeOut(), strokeEffectParams2.getShadowFadeOut(), f);
                float fFloatEvaluator6 = floatEvaluator(strokeEffectParams.getShadowFadeScale(), strokeEffectParams2.getShadowFadeScale(), f);
                StrokeEffectParamsHolder strokeEffectParamsHolder2 = strokeEffectParamsHolder == null ? new StrokeEffectParamsHolder(view.getContext(), strokeEffectParams) : strokeEffectParamsHolder;
                strokeEffectParamsHolder2.updateParams(strokeEffectParams.getStrokeType(), fFloatEvaluator, fFloatEvaluator2, fFloatEvaluator3, fFloatEvaluator4, fFloatEvaluator5, fFloatEvaluator6);
                try {
                    OplusMaterialUtil.setEdgeParams(view, strokeEffectParamsHolder2.getEdgeParams$coui_support_effect_release());
                    OplusMaterialUtil.setShadowParams(view, strokeEffectParamsHolder2.getShadowParams$coui_support_effect_release());
                } catch (NoClassDefFoundError e) {
                    if (!COUIMaterialEffect.INSTANCE.getDEBUG$coui_support_effect_release() || (message2 = e.getMessage()) == null) {
                        return;
                    }
                    Log.e(COUIMaterialEffect.TAG, message2);
                } catch (NoSuchMethodError e2) {
                    if (!COUIMaterialEffect.INSTANCE.getDEBUG$coui_support_effect_release() || (message = e2.getMessage()) == null) {
                        return;
                    }
                    Log.e(COUIMaterialEffect.TAG, message);
                }
            }
        }

        public final StrokeEffectParamsHolder getStrokeEffectParamsHolder$coui_support_effect_release(Context context, StrokeEffectParams strokeEffectParams) {
            return new StrokeEffectParamsHolder(context, strokeEffectParams);
        }

        public final void setViewStrokeEffect$coui_support_effect_release(View view, StrokeEffectParams strokeEffectParams) {
            String message;
            String message2;
            if (COUIEffectVersionUtil.isMaterialVersion()) {
                try {
                    OplusMaterialUtil.setEdgeParams(view, getEdgeParams(view.getContext(), strokeEffectParams));
                    view.getContext();
                    OplusMaterialUtil.setShadowParams(view, getShadowParams(strokeEffectParams));
                } catch (NoClassDefFoundError e) {
                    if (!COUIMaterialEffect.INSTANCE.getDEBUG$coui_support_effect_release() || (message2 = e.getMessage()) == null) {
                        return;
                    }
                    Log.e(COUIMaterialEffect.TAG, message2);
                } catch (NoSuchMethodError e2) {
                    if (!COUIMaterialEffect.INSTANCE.getDEBUG$coui_support_effect_release() || (message = e2.getMessage()) == null) {
                        return;
                    }
                    Log.e(COUIMaterialEffect.TAG, message);
                }
            }
        }

        public final void setViewStrokeEffect$coui_support_effect_release(View view, StrokeEffectType strokeEffectType) {
            String message;
            String message2;
            if (COUIEffectVersionUtil.isMaterialVersion()) {
                try {
                    Context context = view.getContext();
                    OplusMaterialUtil.setEdgeParams(view, getEdgeParams(context, getStrokeParamsByType$coui_support_effect_release(context, strokeEffectType)));
                    OplusMaterialUtil.setShadowParams(view, getShadowParams(getStrokeParamsByType$coui_support_effect_release(view.getContext(), strokeEffectType)));
                } catch (NoClassDefFoundError e) {
                    if (!COUIMaterialEffect.INSTANCE.getDEBUG$coui_support_effect_release() || (message2 = e.getMessage()) == null) {
                        return;
                    }
                    Log.e(COUIMaterialEffect.TAG, message2);
                } catch (NoSuchMethodError e2) {
                    if (!COUIMaterialEffect.INSTANCE.getDEBUG$coui_support_effect_release() || (message = e2.getMessage()) == null) {
                        return;
                    }
                    Log.e(COUIMaterialEffect.TAG, message);
                }
            }
        }
    }
}
