package androidx.window.embedding;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.util.Log;
import android.view.WindowMetrics;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.WindowSdkExtensions;
import androidx.window.core.Bounds;
import androidx.window.core.PredicateAdapter;
import androidx.window.embedding.DividerAttributes;
import androidx.window.embedding.EmbeddingAnimationBackground;
import androidx.window.embedding.EmbeddingAnimationParams;
import androidx.window.embedding.EmbeddingConfiguration;
import androidx.window.embedding.SplitAttributes;
import androidx.window.embedding.SplitRule;
import androidx.window.extensions.embedding.ActivityRule;
import androidx.window.extensions.embedding.AnimationBackground;
import androidx.window.extensions.embedding.AnimationParams;
import androidx.window.extensions.embedding.DividerAttributes;
import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitPairRule;
import androidx.window.extensions.embedding.SplitPinRule;
import androidx.window.extensions.embedding.SplitPlaceholderRule;
import androidx.window.extensions.embedding.WindowAttributes;
import androidx.window.layout.WindowMetricsCalculator;
import androidx.window.layout.adapter.extensions.ExtensionsWindowLayoutInfoAdapter;
import androidx.window.layout.util.DensityCompatHelper;
import androidx.window.reflection.JFunction2;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddingAdapter {
    private final VendorApiLevel1Impl api1Impl;
    private final VendorApiLevel2Impl api2Impl;
    private final VendorApiLevel3Impl api3Impl;
    private EmbeddingConfiguration embeddingConfiguration;
    private final PredicateAdapter predicateAdapter;
    public static final Companion Companion = new Companion(0);
    private static final String TAG = Reflection.getOrCreateKotlinClass(EmbeddingAdapter.class).getSimpleName();
    private static final String RULE_TAG_PREFIX = "ae-gen:";
    private static final Binder INVALID_SPLIT_INFO_TOKEN = new Binder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class VendorApiLevel2Impl {
        public /* synthetic */ EmbeddingAdapter this$0;

        public final SplitInfo translateCompat(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            EmbeddingAdapter embeddingAdapter = this.this$0;
            return new SplitInfo(embeddingAdapter.api1Impl.translateCompat(splitInfo.getPrimaryActivityStack()), embeddingAdapter.api1Impl.translateCompat(splitInfo.getSecondaryActivityStack()), embeddingAdapter.translate$window(splitInfo.getSplitAttributes()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class VendorApiLevel3Impl {
        public /* synthetic */ EmbeddingAdapter this$0;

        public final SplitInfo translateCompat(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            EmbeddingAdapter embeddingAdapter = this.this$0;
            return new SplitInfo(embeddingAdapter.api1Impl.translateCompat(splitInfo.getPrimaryActivityStack()), embeddingAdapter.api1Impl.translateCompat(splitInfo.getSecondaryActivityStack()), embeddingAdapter.translate$window(splitInfo.getSplitAttributes()), splitInfo.getToken());
        }
    }

    public EmbeddingAdapter(PredicateAdapter predicateAdapter) {
        this.predicateAdapter = predicateAdapter;
        this.api1Impl = new VendorApiLevel1Impl(predicateAdapter);
        VendorApiLevel2Impl vendorApiLevel2Impl = new VendorApiLevel2Impl();
        vendorApiLevel2Impl.this$0 = this;
        VarHandle.storeStoreFence();
        this.api2Impl = vendorApiLevel2Impl;
        VendorApiLevel3Impl vendorApiLevel3Impl = new VendorApiLevel3Impl();
        vendorApiLevel3Impl.this$0 = this;
        VarHandle.storeStoreFence();
        this.api3Impl = vendorApiLevel3Impl;
    }

    public static /* synthetic */ void getEmbeddingConfiguration$annotations() {
    }

    private final int getExtensionVersion() {
        return WindowSdkExtensions.Companion.getInstance().getExtensionVersion();
    }

    public static EmbeddingAnimationParams.AnimationSpec translateToJetpackAnimationSpec(int i) {
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(7);
        return i == 0 ? EmbeddingAnimationParams.AnimationSpec.JUMP_CUT : EmbeddingAnimationParams.AnimationSpec.DEFAULT;
    }

    public static AnimationBackground translateToOemAnimationBackground(EmbeddingAnimationBackground embeddingAnimationBackground) {
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(5);
        if (embeddingAnimationBackground instanceof EmbeddingAnimationBackground.ColorBackground) {
            AnimationBackground.ColorBackground colorBackgroundCreateColorBackground = AnimationBackground.createColorBackground(((EmbeddingAnimationBackground.ColorBackground) embeddingAnimationBackground).getColor());
            colorBackgroundCreateColorBackground.getClass();
            return colorBackgroundCreateColorBackground;
        }
        AnimationBackground animationBackground = AnimationBackground.ANIMATION_BACKGROUND_DEFAULT;
        animationBackground.getClass();
        return animationBackground;
    }

    public static int translateToOemAnimationResId(EmbeddingAnimationParams.AnimationSpec animationSpec) {
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(7);
        return Intrinsics.areEqual(animationSpec, EmbeddingAnimationParams.AnimationSpec.JUMP_CUT) ? 0 : -1;
    }

    public final EmbeddingConfiguration getEmbeddingConfiguration() {
        return this.embeddingConfiguration;
    }

    public final void setEmbeddingConfiguration(EmbeddingConfiguration embeddingConfiguration) {
        this.embeddingConfiguration = embeddingConfiguration;
    }

    public final Set<androidx.window.extensions.embedding.EmbeddingRule> translate(Context context, Set<? extends EmbeddingRule> set) throws NoSuchMethodException, SecurityException {
        androidx.window.extensions.embedding.SplitPairRule splitPairRuleBuild;
        Class<?> clsPredicateClassOrNull$window = this.predicateAdapter.predicateClassOrNull$window();
        if (clsPredicateClassOrNull$window == null) {
            return SetsKt__SetsKt.emptySet();
        }
        Set<? extends EmbeddingRule> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        for (EmbeddingRule embeddingRule : set2) {
            int i = 1;
            int i2 = 2;
            if (embeddingRule instanceof SplitPairRule) {
                SplitPairRule splitPairRule = (SplitPairRule) embeddingRule;
                if (getExtensionVersion() < 2) {
                    splitPairRuleBuild = this.api1Impl.translateSplitPairRuleCompat(context, splitPairRule, clsPredicateClassOrNull$window);
                } else {
                    EmbeddingAdapter$$ExternalSyntheticLambda5 embeddingAdapter$$ExternalSyntheticLambda5 = new EmbeddingAdapter$$ExternalSyntheticLambda5(0);
                    embeddingAdapter$$ExternalSyntheticLambda5.f$0 = splitPairRule;
                    VarHandle.storeStoreFence();
                    EmbeddingAdapter$$ExternalSyntheticLambda5 embeddingAdapter$$ExternalSyntheticLambda52 = new EmbeddingAdapter$$ExternalSyntheticLambda5(1);
                    embeddingAdapter$$ExternalSyntheticLambda52.f$0 = splitPairRule;
                    VarHandle.storeStoreFence();
                    EmbeddingAdapter$$ExternalSyntheticLambda0 embeddingAdapter$$ExternalSyntheticLambda0 = new EmbeddingAdapter$$ExternalSyntheticLambda0(i2);
                    embeddingAdapter$$ExternalSyntheticLambda0.f$0 = splitPairRule;
                    embeddingAdapter$$ExternalSyntheticLambda0.f$1 = context;
                    VarHandle.storeStoreFence();
                    String tag = splitPairRule.getTag();
                    SplitPairRule.Builder shouldClearTop = new SplitPairRule.Builder(embeddingAdapter$$ExternalSyntheticLambda5, embeddingAdapter$$ExternalSyntheticLambda52, embeddingAdapter$$ExternalSyntheticLambda0).setDefaultSplitAttributes(translateSplitAttributes(splitPairRule.getDefaultSplitAttributes())).setFinishPrimaryWithSecondary(translateFinishBehavior(splitPairRule.getFinishPrimaryWithSecondary())).setFinishSecondaryWithPrimary(translateFinishBehavior(splitPairRule.getFinishSecondaryWithPrimary())).setShouldClearTop(splitPairRule.getClearTop());
                    if (tag == null) {
                        tag = Companion.generateTag(splitPairRule);
                    }
                    shouldClearTop.setTag(tag);
                    splitPairRuleBuild = shouldClearTop.build();
                }
            } else if (embeddingRule instanceof SplitPlaceholderRule) {
                SplitPlaceholderRule splitPlaceholderRule = (SplitPlaceholderRule) embeddingRule;
                if (getExtensionVersion() < 2) {
                    splitPairRuleBuild = this.api1Impl.translateSplitPlaceholderRuleCompat(context, splitPlaceholderRule, clsPredicateClassOrNull$window);
                } else {
                    EmbeddingAdapter$$ExternalSyntheticLambda2 embeddingAdapter$$ExternalSyntheticLambda2 = new EmbeddingAdapter$$ExternalSyntheticLambda2(0);
                    embeddingAdapter$$ExternalSyntheticLambda2.f$0 = splitPlaceholderRule;
                    VarHandle.storeStoreFence();
                    EmbeddingAdapter$$ExternalSyntheticLambda2 embeddingAdapter$$ExternalSyntheticLambda22 = new EmbeddingAdapter$$ExternalSyntheticLambda2(1);
                    embeddingAdapter$$ExternalSyntheticLambda22.f$0 = splitPlaceholderRule;
                    VarHandle.storeStoreFence();
                    EmbeddingAdapter$$ExternalSyntheticLambda0 embeddingAdapter$$ExternalSyntheticLambda02 = new EmbeddingAdapter$$ExternalSyntheticLambda0(i);
                    embeddingAdapter$$ExternalSyntheticLambda02.f$0 = splitPlaceholderRule;
                    embeddingAdapter$$ExternalSyntheticLambda02.f$1 = context;
                    VarHandle.storeStoreFence();
                    String tag2 = splitPlaceholderRule.getTag();
                    SplitPlaceholderRule.Builder finishPrimaryWithPlaceholder = new SplitPlaceholderRule.Builder(splitPlaceholderRule.getPlaceholderIntent(), embeddingAdapter$$ExternalSyntheticLambda2, embeddingAdapter$$ExternalSyntheticLambda22, embeddingAdapter$$ExternalSyntheticLambda02).setSticky(splitPlaceholderRule.isSticky).setDefaultSplitAttributes(translateSplitAttributes(splitPlaceholderRule.getDefaultSplitAttributes())).setFinishPrimaryWithPlaceholder(translateFinishBehavior(splitPlaceholderRule.getFinishPrimaryWithPlaceholder()));
                    if (tag2 == null) {
                        tag2 = Companion.generateTag(splitPlaceholderRule);
                    }
                    finishPrimaryWithPlaceholder.setTag(tag2);
                    splitPairRuleBuild = finishPrimaryWithPlaceholder.build();
                }
            } else {
                if (!(embeddingRule instanceof ActivityRule)) {
                    Path$$ExternalSyntheticBUOutline0.m("Unsupported rule type");
                    return null;
                }
                ActivityRule activityRule = (ActivityRule) embeddingRule;
                if (getExtensionVersion() < 2) {
                    splitPairRuleBuild = this.api1Impl.translateActivityRuleCompat(activityRule, clsPredicateClassOrNull$window);
                } else {
                    EmbeddingAdapter$$ExternalSyntheticLambda8 embeddingAdapter$$ExternalSyntheticLambda8 = new EmbeddingAdapter$$ExternalSyntheticLambda8(0);
                    embeddingAdapter$$ExternalSyntheticLambda8.f$0 = activityRule;
                    VarHandle.storeStoreFence();
                    EmbeddingAdapter$$ExternalSyntheticLambda8 embeddingAdapter$$ExternalSyntheticLambda82 = new EmbeddingAdapter$$ExternalSyntheticLambda8(1);
                    embeddingAdapter$$ExternalSyntheticLambda82.f$0 = activityRule;
                    VarHandle.storeStoreFence();
                    ActivityRule.Builder shouldAlwaysExpand = new ActivityRule.Builder(embeddingAdapter$$ExternalSyntheticLambda8, embeddingAdapter$$ExternalSyntheticLambda82).setShouldAlwaysExpand(activityRule.getAlwaysExpand());
                    String tag3 = activityRule.getTag();
                    if (tag3 == null) {
                        tag3 = Companion.generateTag(activityRule);
                    }
                    shouldAlwaysExpand.setTag(tag3);
                    splitPairRuleBuild = shouldAlwaysExpand.build();
                }
            }
            arrayList.add(splitPairRuleBuild);
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public final SplitAttributes translate$window(androidx.window.extensions.embedding.SplitAttributes splitAttributes) {
        SplitAttributes.SplitType splitTypeRatio;
        SplitAttributes.LayoutDirection layoutDirection;
        SplitAttributes.Builder builder = new SplitAttributes.Builder();
        SplitAttributes.SplitType.RatioSplitType splitType = splitAttributes.getSplitType();
        if (splitType instanceof SplitAttributes.SplitType.HingeSplitType) {
            splitTypeRatio = SplitAttributes.SplitType.SPLIT_TYPE_HINGE;
        } else if (splitType instanceof SplitAttributes.SplitType.ExpandContainersSplitType) {
            splitTypeRatio = SplitAttributes.SplitType.SPLIT_TYPE_EXPAND;
        } else {
            if (!(splitType instanceof SplitAttributes.SplitType.RatioSplitType)) {
                Gson$$ExternalSyntheticBUOutline0.m(splitType, "Unknown split type: ");
                return null;
            }
            splitTypeRatio = SplitAttributes.SplitType.Companion.ratio(splitType.getRatio());
        }
        SplitAttributes.Builder splitType2 = builder.setSplitType(splitTypeRatio);
        int layoutDirection2 = splitAttributes.getLayoutDirection();
        if (layoutDirection2 == 0) {
            layoutDirection = SplitAttributes.LayoutDirection.LEFT_TO_RIGHT;
        } else if (layoutDirection2 == 1) {
            layoutDirection = SplitAttributes.LayoutDirection.RIGHT_TO_LEFT;
        } else if (layoutDirection2 == 3) {
            layoutDirection = SplitAttributes.LayoutDirection.LOCALE;
        } else if (layoutDirection2 == 4) {
            layoutDirection = SplitAttributes.LayoutDirection.TOP_TO_BOTTOM;
        } else {
            if (layoutDirection2 != 5) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(layoutDirection2, "Unknown layout direction: "));
                return null;
            }
            layoutDirection = SplitAttributes.LayoutDirection.BOTTOM_TO_TOP;
        }
        SplitAttributes.Builder layoutDirection3 = splitType2.setLayoutDirection(layoutDirection);
        int extensionVersion = getExtensionVersion();
        if (5 <= extensionVersion && extensionVersion < 7) {
            EmbeddingAnimationParams.Builder builder2 = new EmbeddingAnimationParams.Builder();
            AnimationBackground.ColorBackground animationBackground = splitAttributes.getAnimationBackground();
            WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(5);
            layoutDirection3.setAnimationParams(builder2.setAnimationBackground(animationBackground instanceof AnimationBackground.ColorBackground ? EmbeddingAnimationBackground.Companion.createColorBackground(animationBackground.getColor()) : EmbeddingAnimationBackground.DEFAULT).build());
        }
        if (getExtensionVersion() >= 7) {
            EmbeddingAnimationParams.Builder builder3 = new EmbeddingAnimationParams.Builder();
            AnimationBackground.ColorBackground animationBackground2 = splitAttributes.getAnimationParams().getAnimationBackground();
            WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(5);
            layoutDirection3.setAnimationParams(builder3.setAnimationBackground(animationBackground2 instanceof AnimationBackground.ColorBackground ? EmbeddingAnimationBackground.Companion.createColorBackground(animationBackground2.getColor()) : EmbeddingAnimationBackground.DEFAULT).setOpenAnimation(translateToJetpackAnimationSpec(splitAttributes.getAnimationParams().getOpenAnimationResId())).setCloseAnimation(translateToJetpackAnimationSpec(splitAttributes.getAnimationParams().getCloseAnimationResId())).setChangeAnimation(translateToJetpackAnimationSpec(splitAttributes.getAnimationParams().getChangeAnimationResId())).build());
        }
        if (getExtensionVersion() >= 6) {
            layoutDirection3.setDividerAttributes(translateToJetpackDividerAttributes(splitAttributes.getDividerAttributes()));
        }
        return layoutDirection3.build();
    }

    public final int translateFinishBehavior(SplitRule.FinishBehavior finishBehavior) {
        if (Intrinsics.areEqual(finishBehavior, SplitRule.FinishBehavior.NEVER)) {
            return 0;
        }
        if (Intrinsics.areEqual(finishBehavior, SplitRule.FinishBehavior.ALWAYS)) {
            return 1;
        }
        if (Intrinsics.areEqual(finishBehavior, SplitRule.FinishBehavior.ADJACENT)) {
            return 2;
        }
        Gson$$ExternalSyntheticBUOutline0.m(finishBehavior, "Unknown finish behavior:");
        return 0;
    }

    public final androidx.window.extensions.embedding.SplitAttributes translateSplitAttributes(SplitAttributes splitAttributes) {
        int i;
        if (getExtensionVersion() < 2) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        SplitAttributes.Builder splitType = new SplitAttributes.Builder().setSplitType(translateSplitType(splitAttributes.getSplitType()));
        SplitAttributes.LayoutDirection layoutDirection = splitAttributes.getLayoutDirection();
        if (Intrinsics.areEqual(layoutDirection, SplitAttributes.LayoutDirection.LOCALE)) {
            i = 3;
        } else if (Intrinsics.areEqual(layoutDirection, SplitAttributes.LayoutDirection.LEFT_TO_RIGHT)) {
            i = 0;
        } else if (Intrinsics.areEqual(layoutDirection, SplitAttributes.LayoutDirection.RIGHT_TO_LEFT)) {
            i = 1;
        } else if (Intrinsics.areEqual(layoutDirection, SplitAttributes.LayoutDirection.TOP_TO_BOTTOM)) {
            i = 4;
        } else {
            if (!Intrinsics.areEqual(layoutDirection, SplitAttributes.LayoutDirection.BOTTOM_TO_TOP)) {
                Internal$$ExternalSyntheticBUOutline0.m("Unsupported layoutDirection:", splitAttributes, ".layoutDirection");
                return null;
            }
            i = 5;
        }
        SplitAttributes.Builder layoutDirection2 = splitType.setLayoutDirection(i);
        if (getExtensionVersion() >= 5) {
            layoutDirection2.setWindowAttributes(translateWindowAttributes$window());
        }
        int extensionVersion = getExtensionVersion();
        if (5 <= extensionVersion && extensionVersion < 7) {
            layoutDirection2.setAnimationBackground(translateToOemAnimationBackground(splitAttributes.getAnimationParams().getAnimationBackground()));
        }
        if (getExtensionVersion() >= 7) {
            layoutDirection2.setAnimationParams(new AnimationParams.Builder().setAnimationBackground(translateToOemAnimationBackground(splitAttributes.getAnimationParams().getAnimationBackground())).setOpenAnimationResId(translateToOemAnimationResId(splitAttributes.getAnimationParams().getOpenAnimation())).setCloseAnimationResId(translateToOemAnimationResId(splitAttributes.getAnimationParams().getCloseAnimation())).setChangeAnimationResId(translateToOemAnimationResId(splitAttributes.getAnimationParams().getChangeAnimation())).build());
        }
        if (getExtensionVersion() >= 6) {
            layoutDirection2.setDividerAttributes(translateToOemDividerAttributes(splitAttributes.getDividerAttributes()));
        }
        return layoutDirection2.build();
    }

    public final JFunction2<androidx.window.extensions.embedding.SplitAttributesCalculatorParams, androidx.window.extensions.embedding.SplitAttributes> translateSplitAttributesCalculator(Function1 function1) {
        EmbeddingAdapter$$ExternalSyntheticLambda1 embeddingAdapter$$ExternalSyntheticLambda1 = new EmbeddingAdapter$$ExternalSyntheticLambda1();
        embeddingAdapter$$ExternalSyntheticLambda1.f$0 = this;
        embeddingAdapter$$ExternalSyntheticLambda1.f$1 = function1;
        VarHandle.storeStoreFence();
        return embeddingAdapter$$ExternalSyntheticLambda1;
    }

    public final androidx.window.extensions.embedding.SplitPinRule translateSplitPinRule(Context context, SplitPinRule splitPinRule) {
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(5);
        EmbeddingAdapter$$ExternalSyntheticLambda0 embeddingAdapter$$ExternalSyntheticLambda0 = new EmbeddingAdapter$$ExternalSyntheticLambda0(0);
        embeddingAdapter$$ExternalSyntheticLambda0.f$0 = splitPinRule;
        embeddingAdapter$$ExternalSyntheticLambda0.f$1 = context;
        VarHandle.storeStoreFence();
        SplitPinRule.Builder builder = new SplitPinRule.Builder(translateSplitAttributes(splitPinRule.getDefaultSplitAttributes()), embeddingAdapter$$ExternalSyntheticLambda0);
        builder.setSticky(splitPinRule.isSticky);
        String tag = splitPinRule.getTag();
        if (tag == null) {
            tag = Companion.generateTag(splitPinRule);
        }
        builder.setTag(tag);
        return builder.build();
    }

    public final SplitAttributes.SplitType translateSplitType(SplitAttributes.SplitType splitType) {
        if (getExtensionVersion() < 2) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        if (Intrinsics.areEqual(splitType, SplitAttributes.SplitType.SPLIT_TYPE_HINGE)) {
            return new SplitAttributes.SplitType.HingeSplitType(translateSplitType(SplitAttributes.SplitType.SPLIT_TYPE_EQUAL));
        }
        if (Intrinsics.areEqual(splitType, SplitAttributes.SplitType.SPLIT_TYPE_EXPAND)) {
            return new SplitAttributes.SplitType.ExpandContainersSplitType();
        }
        float value$window = splitType.getValue$window();
        double d = value$window;
        if (d > 0.0d && d < 1.0d) {
            return new SplitAttributes.SplitType.RatioSplitType(value$window);
        }
        StringBuilder sb = new StringBuilder("Unsupported SplitType: ");
        sb.append(splitType);
        float value$window2 = splitType.getValue$window();
        sb.append(" with value: ");
        sb.append(value$window2);
        throw new IllegalArgumentException(sb.toString());
    }

    @RequiresWindowSdkExtension
    public final DividerAttributes translateToJetpackDividerAttributes(androidx.window.extensions.embedding.DividerAttributes dividerAttributes) {
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(6);
        if (dividerAttributes == null) {
            return DividerAttributes.NO_DIVIDER;
        }
        int dividerType = dividerAttributes.getDividerType();
        if (dividerType == 1) {
            return new DividerAttributes.FixedDividerAttributes.Builder().setWidthDp(dividerAttributes.getWidthDp()).setColor(dividerAttributes.getDividerColor()).build();
        }
        if (dividerType == 2) {
            return new DividerAttributes.DraggableDividerAttributes.Builder().setWidthDp(dividerAttributes.getWidthDp()).setColor(dividerAttributes.getDividerColor()).setDragRange((dividerAttributes.getPrimaryMinRatio() == -1.0f && dividerAttributes.getPrimaryMaxRatio() == -1.0f) ? DividerAttributes.DragRange.DRAG_RANGE_SYSTEM_DEFAULT : new DividerAttributes.DragRange.SplitRatioDragRange(dividerAttributes.getPrimaryMinRatio(), dividerAttributes.getPrimaryMaxRatio())).setDraggingToFullscreenAllowed(getExtensionVersion() >= 7 && dividerAttributes.isDraggingToFullscreenAllowed()).build();
        }
        Log.w(TAG, "Unknown divider type " + dividerAttributes + ".dividerType, default to fixed divider type");
        return new DividerAttributes.FixedDividerAttributes.Builder().setWidthDp(dividerAttributes.getWidthDp()).setColor(dividerAttributes.getDividerColor()).build();
    }

    @RequiresWindowSdkExtension
    public final androidx.window.extensions.embedding.DividerAttributes translateToOemDividerAttributes(DividerAttributes dividerAttributes) {
        int i;
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(6);
        if (dividerAttributes == DividerAttributes.NO_DIVIDER) {
            return null;
        }
        if (dividerAttributes instanceof DividerAttributes.FixedDividerAttributes) {
            i = 1;
        } else {
            if (!(dividerAttributes instanceof DividerAttributes.DraggableDividerAttributes)) {
                Gson$$ExternalSyntheticBUOutline0.m(dividerAttributes, "Unknown divider attributes ");
                return null;
            }
            i = 2;
        }
        DividerAttributes.Builder widthDp = new DividerAttributes.Builder(i).setDividerColor(dividerAttributes.getColor()).setWidthDp(dividerAttributes.getWidthDp());
        if (dividerAttributes instanceof DividerAttributes.DraggableDividerAttributes) {
            DividerAttributes.DraggableDividerAttributes draggableDividerAttributes = (DividerAttributes.DraggableDividerAttributes) dividerAttributes;
            if (draggableDividerAttributes.getDragRange() instanceof DividerAttributes.DragRange.SplitRatioDragRange) {
                widthDp.setPrimaryMinRatio(((DividerAttributes.DragRange.SplitRatioDragRange) draggableDividerAttributes.getDragRange()).getMinRatio()).setPrimaryMaxRatio(((DividerAttributes.DragRange.SplitRatioDragRange) draggableDividerAttributes.getDragRange()).getMaxRatio());
            }
            if (getExtensionVersion() >= 7) {
                widthDp.setDraggingToFullscreenAllowed(draggableDividerAttributes.isDraggingToFullscreenAllowed);
            }
        }
        if (getExtensionVersion() == 7 && dividerAttributes.getWidthDp() == 0) {
            widthDp.setWidthDp(1);
        }
        return widthDp.build();
    }

    public final WindowAttributes translateWindowAttributes$window() {
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(5);
        EmbeddingConfiguration embeddingConfiguration = this.embeddingConfiguration;
        return new WindowAttributes(Intrinsics.areEqual(embeddingConfiguration != null ? embeddingConfiguration.getDimAreaBehavior() : null, EmbeddingConfiguration.DimAreaBehavior.ON_ACTIVITY_STACK) ? 1 : 2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final String generateTag(EmbeddingRule embeddingRule) {
            return getRULE_TAG_PREFIX() + Integer.toHexString(embeddingRule.hashCode());
        }

        public final Binder getINVALID_SPLIT_INFO_TOKEN() {
            return EmbeddingAdapter.INVALID_SPLIT_INFO_TOKEN;
        }

        public final String getRULE_TAG_PREFIX() {
            return EmbeddingAdapter.RULE_TAG_PREFIX;
        }

        public final boolean isTagGenerated(String str) {
            String strRemovePrefix = StringsKt__StringsKt.removePrefix(str, (CharSequence) getRULE_TAG_PREFIX());
            return (Intrinsics.areEqual(strRemovePrefix, str) || StringsKt__StringNumberConversionsKt.toIntOrNull(strRemovePrefix, 16) == null) ? false : true;
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class VendorApiLevel1Impl {
        private final PredicateAdapter predicateAdapter;

        public VendorApiLevel1Impl(PredicateAdapter predicateAdapter) {
            this.predicateAdapter = predicateAdapter;
        }

        public static Pair translateSplitAttributesCompatInternal(SplitAttributes splitAttributes) {
            double value$window = splitAttributes.getSplitType().getValue$window();
            int i = 3;
            if (0.0d <= value$window && value$window <= 1.0d && splitAttributes.getSplitType().getValue$window() != 1.0f) {
                SplitAttributes.LayoutDirection layoutDirection = SplitAttributes.LayoutDirection.LEFT_TO_RIGHT;
                SplitAttributes.LayoutDirection layoutDirection2 = SplitAttributes.LayoutDirection.RIGHT_TO_LEFT;
                SplitAttributes.LayoutDirection layoutDirection3 = SplitAttributes.LayoutDirection.LOCALE;
                if (ArraysKt___ArraysKt.contains(new SplitAttributes.LayoutDirection[]{layoutDirection, layoutDirection2, layoutDirection3}, splitAttributes.getLayoutDirection())) {
                    Float fValueOf = Float.valueOf(splitAttributes.getSplitType().getValue$window());
                    SplitAttributes.LayoutDirection layoutDirection4 = splitAttributes.getLayoutDirection();
                    if (!Intrinsics.areEqual(layoutDirection4, layoutDirection3)) {
                        if (Intrinsics.areEqual(layoutDirection4, layoutDirection)) {
                            i = 0;
                        } else {
                            if (!Intrinsics.areEqual(layoutDirection4, layoutDirection2)) {
                                Path$$ExternalSyntheticBUOutline0.m$1("Unsupported layout direction must be covered in @isSplitAttributesSupported!");
                                return null;
                            }
                            i = 1;
                        }
                    }
                    return new Pair(fValueOf, Integer.valueOf(i));
                }
            }
            return new Pair(Float.valueOf(0.0f), 3);
        }

        public final PredicateAdapter getPredicateAdapter() {
            return this.predicateAdapter;
        }

        public final SplitAttributes getSplitAttributesCompat(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            return new SplitAttributes.Builder().setSplitType(SplitAttributes.SplitType.Companion.buildSplitTypeFromValue$window(splitInfo.getSplitRatio())).setLayoutDirection(SplitAttributes.LayoutDirection.LOCALE).build();
        }

        public final androidx.window.extensions.embedding.ActivityRule translateActivityRuleCompat(ActivityRule activityRule, Class<?> cls) throws NoSuchMethodException, SecurityException {
            Constructor constructor = ActivityRule.Builder.class.getConstructor(cls, cls);
            Set<ActivityFilter> filters = activityRule.getFilters();
            PredicateAdapter predicateAdapter = this.predicateAdapter;
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Activity.class);
            EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0 embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0 = new EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0(1);
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0.f$0 = filters;
            VarHandle.storeStoreFence();
            Object objBuildPredicate = predicateAdapter.buildPredicate(orCreateKotlinClass, embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0);
            Set<ActivityFilter> filters2 = activityRule.getFilters();
            PredicateAdapter predicateAdapter2 = this.predicateAdapter;
            ClassReference orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Intent.class);
            EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0 embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda02 = new EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0(0);
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda02.f$0 = filters2;
            VarHandle.storeStoreFence();
            return ((ActivityRule.Builder) constructor.newInstance(objBuildPredicate, predicateAdapter2.buildPredicate(orCreateKotlinClass2, embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda02))).setShouldAlwaysExpand(activityRule.getAlwaysExpand()).build();
        }

        public final SplitInfo translateCompat(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            return new SplitInfo(translateCompat(splitInfo.getPrimaryActivityStack()), translateCompat(splitInfo.getSecondaryActivityStack()), getSplitAttributesCompat(splitInfo));
        }

        public final androidx.window.extensions.embedding.SplitPairRule translateSplitPairRuleCompat(Context context, SplitPairRule splitPairRule, Class<?> cls) throws NoSuchMethodException, SecurityException {
            Constructor constructor = SplitPairRule.Builder.class.getConstructor(cls, cls, cls);
            Set<SplitPairFilter> filters = splitPairRule.getFilters();
            PredicateAdapter predicateAdapter = this.predicateAdapter;
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Activity.class);
            ClassReference orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Activity.class);
            EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda2 embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda2 = new EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda2(1);
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda2.f$0 = filters;
            VarHandle.storeStoreFence();
            Object objBuildPairPredicate = predicateAdapter.buildPairPredicate(orCreateKotlinClass, orCreateKotlinClass2, embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda2);
            Set<SplitPairFilter> filters2 = splitPairRule.getFilters();
            PredicateAdapter predicateAdapter2 = this.predicateAdapter;
            ClassReference orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Activity.class);
            ClassReference orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Intent.class);
            EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda2 embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda22 = new EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda2(0);
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda22.f$0 = filters2;
            VarHandle.storeStoreFence();
            Object objBuildPairPredicate2 = predicateAdapter2.buildPairPredicate(orCreateKotlinClass3, orCreateKotlinClass4, embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda22);
            PredicateAdapter predicateAdapter3 = this.predicateAdapter;
            ClassReference orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(WindowMetrics.class);
            EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1 embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1 = new EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1();
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1.f$0 = splitPairRule;
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1.f$1 = context;
            VarHandle.storeStoreFence();
            SplitPairRule.Builder builder = (SplitPairRule.Builder) constructor.newInstance(objBuildPairPredicate, objBuildPairPredicate2, predicateAdapter3.buildPredicate(orCreateKotlinClass5, embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1));
            Pair pairTranslateSplitAttributesCompatInternal = translateSplitAttributesCompatInternal(splitPairRule.getDefaultSplitAttributes());
            float fFloatValue = ((Number) pairTranslateSplitAttributesCompatInternal.component1()).floatValue();
            int iIntValue = ((Number) pairTranslateSplitAttributesCompatInternal.component2()).intValue();
            builder.setSplitRatio(fFloatValue);
            builder.setLayoutDirection(iIntValue);
            SplitPairRule.Builder shouldClearTop = builder.setShouldClearTop(splitPairRule.getClearTop());
            SplitRule.FinishBehavior finishPrimaryWithSecondary = splitPairRule.getFinishPrimaryWithSecondary();
            EmbeddingAdapter embeddingAdapter = EmbeddingAdapter.this;
            return shouldClearTop.setFinishPrimaryWithSecondary(embeddingAdapter.translateFinishBehavior(finishPrimaryWithSecondary)).setFinishSecondaryWithPrimary(embeddingAdapter.translateFinishBehavior(splitPairRule.getFinishSecondaryWithPrimary())).build();
        }

        public final androidx.window.extensions.embedding.SplitPlaceholderRule translateSplitPlaceholderRuleCompat(Context context, SplitPlaceholderRule splitPlaceholderRule, Class<?> cls) throws NoSuchMethodException, SecurityException {
            Constructor constructor = SplitPlaceholderRule.Builder.class.getConstructor(Intent.class, cls, cls, cls);
            Intent placeholderIntent = splitPlaceholderRule.getPlaceholderIntent();
            Set<ActivityFilter> filters = splitPlaceholderRule.getFilters();
            PredicateAdapter predicateAdapter = this.predicateAdapter;
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Activity.class);
            EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0 embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0 = new EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0(1);
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0.f$0 = filters;
            VarHandle.storeStoreFence();
            Object objBuildPredicate = predicateAdapter.buildPredicate(orCreateKotlinClass, embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0);
            Set<ActivityFilter> filters2 = splitPlaceholderRule.getFilters();
            PredicateAdapter predicateAdapter2 = this.predicateAdapter;
            ClassReference orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Intent.class);
            EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0 embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda02 = new EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0(0);
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda02.f$0 = filters2;
            VarHandle.storeStoreFence();
            Object objBuildPredicate2 = predicateAdapter2.buildPredicate(orCreateKotlinClass2, embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda02);
            PredicateAdapter predicateAdapter3 = this.predicateAdapter;
            ClassReference orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(WindowMetrics.class);
            EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1 embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1 = new EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1();
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1.f$0 = splitPlaceholderRule;
            embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1.f$1 = context;
            VarHandle.storeStoreFence();
            SplitPlaceholderRule.Builder finishPrimaryWithSecondary = ((SplitPlaceholderRule.Builder) constructor.newInstance(placeholderIntent, objBuildPredicate, objBuildPredicate2, predicateAdapter3.buildPredicate(orCreateKotlinClass3, embeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1))).setSticky(splitPlaceholderRule.isSticky).setFinishPrimaryWithSecondary(EmbeddingAdapter.this.translateFinishBehavior(splitPlaceholderRule.getFinishPrimaryWithPlaceholder()));
            Pair pairTranslateSplitAttributesCompatInternal = translateSplitAttributesCompatInternal(splitPlaceholderRule.getDefaultSplitAttributes());
            float fFloatValue = ((Number) pairTranslateSplitAttributesCompatInternal.component1()).floatValue();
            int iIntValue = ((Number) pairTranslateSplitAttributesCompatInternal.component2()).intValue();
            finishPrimaryWithSecondary.setSplitRatio(fFloatValue);
            finishPrimaryWithSecondary.setLayoutDirection(iIntValue);
            return finishPrimaryWithSecondary.build();
        }

        public final ActivityStack translateCompat(androidx.window.extensions.embedding.ActivityStack activityStack) {
            return new ActivityStack(activityStack.getActivities(), activityStack.isEmpty());
        }
    }

    public final List<ActivityStack> translate$window(List<? extends androidx.window.extensions.embedding.ActivityStack> list) {
        List<? extends androidx.window.extensions.embedding.ActivityStack> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(translate$window((androidx.window.extensions.embedding.ActivityStack) it.next()));
        }
        return arrayList;
    }

    public final ActivityStack translate$window(androidx.window.extensions.embedding.ActivityStack activityStack) {
        int extensionVersion = getExtensionVersion();
        if (1 <= extensionVersion && extensionVersion < 5) {
            return this.api1Impl.translateCompat(activityStack);
        }
        return new ActivityStack(activityStack.getActivities(), activityStack.isEmpty(), activityStack.getActivityStackToken());
    }

    @SuppressLint({"NewApi"})
    @RequiresWindowSdkExtension
    public final ParentContainerInfo translate$window(androidx.window.extensions.embedding.ParentContainerInfo parentContainerInfo) {
        Configuration configuration = parentContainerInfo.getConfiguration();
        float fDensity = DensityCompatHelper.Companion.getInstance().density(parentContainerInfo.getConfiguration(), parentContainerInfo.getWindowMetrics());
        androidx.window.layout.WindowMetrics windowMetricsTranslateWindowMetrics$window = WindowMetricsCalculator.Companion.translateWindowMetrics$window(parentContainerInfo.getWindowMetrics(), fDensity);
        return new ParentContainerInfo(new Bounds(windowMetricsTranslateWindowMetrics$window.getBounds()), ExtensionsWindowLayoutInfoAdapter.INSTANCE.translate$window(windowMetricsTranslateWindowMetrics$window, parentContainerInfo.getWindowLayoutInfo()), configuration, fDensity);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.window.embedding.SplitAttributesCalculatorParams translate(androidx.window.extensions.embedding.SplitAttributesCalculatorParams r9) {
        /*
            r8 = this;
            android.view.WindowMetrics r0 = r9.getParentWindowMetrics()
            android.content.res.Configuration r3 = r9.getParentConfiguration()
            androidx.window.extensions.layout.WindowLayoutInfo r1 = r9.getParentWindowLayoutInfo()
            androidx.window.extensions.embedding.SplitAttributes r2 = r9.getDefaultSplitAttributes()
            boolean r6 = r9.areDefaultConstraintsSatisfied()
            java.lang.String r4 = r9.getSplitRuleTag()
            if (r4 == 0) goto L30
            androidx.window.embedding.EmbeddingAdapter$Companion r4 = androidx.window.embedding.EmbeddingAdapter.Companion
            java.lang.String r5 = r9.getSplitRuleTag()
            r5.getClass()
            boolean r4 = r4.isTagGenerated(r5)
            if (r4 == 0) goto L2a
            goto L30
        L2a:
            java.lang.String r9 = r9.getSplitRuleTag()
        L2e:
            r7 = r9
            goto L32
        L30:
            r9 = 0
            goto L2e
        L32:
            androidx.window.layout.util.DensityCompatHelper$Companion r9 = androidx.window.layout.util.DensityCompatHelper.Companion
            androidx.window.layout.util.DensityCompatHelper r9 = r9.getInstance()
            float r9 = r9.density(r3, r0)
            androidx.window.layout.WindowMetricsCalculator$Companion r4 = androidx.window.layout.WindowMetricsCalculator.Companion
            androidx.window.layout.WindowMetrics r9 = r4.translateWindowMetrics$window(r0, r9)
            r0 = r1
            androidx.window.embedding.SplitAttributesCalculatorParams r1 = new androidx.window.embedding.SplitAttributesCalculatorParams
            androidx.window.layout.adapter.extensions.ExtensionsWindowLayoutInfoAdapter r4 = androidx.window.layout.adapter.extensions.ExtensionsWindowLayoutInfoAdapter.INSTANCE
            androidx.window.layout.WindowLayoutInfo r4 = r4.translate$window(r9, r0)
            androidx.window.embedding.SplitAttributes r5 = r8.translate$window(r2)
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.embedding.EmbeddingAdapter.translate(androidx.window.extensions.embedding.SplitAttributesCalculatorParams):androidx.window.embedding.SplitAttributesCalculatorParams");
    }

    public final List<SplitInfo> translate(List<? extends androidx.window.extensions.embedding.SplitInfo> list) {
        SplitInfo splitInfo;
        List<? extends androidx.window.extensions.embedding.SplitInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (androidx.window.extensions.embedding.SplitInfo splitInfo2 : list2) {
            int extensionVersion = getExtensionVersion();
            if (extensionVersion == 1) {
                splitInfo = this.api1Impl.translateCompat(splitInfo2);
            } else if (extensionVersion == 2) {
                splitInfo = this.api2Impl.translateCompat(splitInfo2);
            } else if (3 <= extensionVersion && extensionVersion < 5) {
                splitInfo = this.api3Impl.translateCompat(splitInfo2);
            } else {
                splitInfo = new SplitInfo(translate$window(splitInfo2.getPrimaryActivityStack()), translate$window(splitInfo2.getSecondaryActivityStack()), translate$window(splitInfo2.getSplitAttributes()), splitInfo2.getSplitInfoToken());
            }
            arrayList.add(splitInfo);
        }
        return arrayList;
    }
}
