package androidx.window.embedding;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import androidx.window.R;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.DividerAttributes;
import androidx.window.embedding.EmbeddingAnimationParams;
import androidx.window.embedding.EmbeddingAspectRatio;
import androidx.window.embedding.SplitAttributes;
import androidx.window.embedding.SplitPairRule;
import androidx.window.embedding.SplitPlaceholderRule;
import androidx.window.embedding.SplitRule;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RuleParser {
    public static final RuleParser INSTANCE = new RuleParser();

    private RuleParser() {
    }

    public static void addRuleWithDuplicatedTagCheck(HashSet hashSet, EmbeddingRule embeddingRule) {
        String tag = embeddingRule.getTag();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            EmbeddingRule embeddingRule2 = (EmbeddingRule) it.next();
            if (tag != null && tag.equals(embeddingRule2.getTag())) {
                Fragment$$ExternalSyntheticBUOutline0.m("Duplicated tag: ", tag, " for ", embeddingRule, ". The tag must be unique in XML rule definition.");
                return;
            }
        }
        hashSet.add(embeddingRule);
    }

    public static ComponentName buildClassName(CharSequence charSequence, String str) {
        if (charSequence == null || ((String) charSequence).length() == 0) {
            Path$$ExternalSyntheticBUOutline0.m("Activity name must not be null");
            return null;
        }
        String string = charSequence.toString();
        if (string.charAt(0) == '.') {
            return new ComponentName(str, Bundler$$ExternalSyntheticOutline0.m(str, string));
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, '/', 0, false, 6);
        if (iIndexOf$default > 0) {
            str = string.substring(0, iIndexOf$default);
            string = string.substring(iIndexOf$default + 1);
        }
        if (string.equals("*") || StringsKt__StringsKt.indexOf$default((CharSequence) string, '.', 0, false, 6) >= 0) {
            return new ComponentName(str, string);
        }
        return new ComponentName(str, str + '.' + string);
    }

    public final Set<EmbeddingRule> parseRules$window(Context context, int i) throws Resources.NotFoundException {
        XmlResourceParser xmlResourceParser;
        int i2;
        SplitPlaceholderRule splitPlaceholderRuleBuild;
        SplitPairRule splitPairRuleBuild;
        ActivityRule activityRulePlus$window;
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            HashSet hashSet = new HashSet();
            int depth = xml.getDepth();
            int next = xml.next();
            SplitPairRule splitPairRule = null;
            ActivityRule activityRule = null;
            SplitPlaceholderRule splitPlaceholderRule = null;
            while (next != 1 && (next != 3 || xml.getDepth() > depth)) {
                if (xml.getEventType() != 2 || "split-config".equals(xml.getName())) {
                    xmlResourceParser = xml;
                    i2 = depth;
                    next = xmlResourceParser.next();
                } else {
                    String name = xml.getName();
                    if (name != null) {
                        switch (name.hashCode()) {
                            case 304713008:
                                xmlResourceParser = xml;
                                i2 = depth;
                                if (name.equals("DividerAttributes")) {
                                    if (splitPairRule != null || splitPlaceholderRule != null) {
                                        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(xmlResourceParser, R.styleable.DividerAttributes, 0, 0);
                                        int i3 = typedArrayObtainStyledAttributes.getInt(3, 0);
                                        DividerAttributes.Companion companion = DividerAttributes.Companion;
                                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(1);
                                        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(0);
                                        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(5);
                                        companion.getClass();
                                        if (i3 != 1) {
                                            if (!zHasValue) {
                                                if (!zHasValue2) {
                                                    if (zHasValue3) {
                                                        Path$$ExternalSyntheticBUOutline0.m("Fixed divider does not allow attribute isDraggingToFullscreenAllowed!");
                                                        break;
                                                    }
                                                } else {
                                                    Path$$ExternalSyntheticBUOutline0.m("Fixed divider does not allow attribute dragRangeMaxRatio!");
                                                    break;
                                                }
                                            } else {
                                                Path$$ExternalSyntheticBUOutline0.m("Fixed divider does not allow attribute dragRangeMinRatio!");
                                                break;
                                            }
                                        }
                                        DividerAttributes dividerAttributesCreateDividerAttributes$window = companion.createDividerAttributes$window(i3, typedArrayObtainStyledAttributes.getInt(4, -1), typedArrayObtainStyledAttributes.getColor(2, -16777216), typedArrayObtainStyledAttributes.getFloat(1, -1.0f), typedArrayObtainStyledAttributes.getFloat(0, -1.0f), typedArrayObtainStyledAttributes.getBoolean(5, false));
                                        if (splitPairRule == null) {
                                            if (splitPlaceholderRule != null) {
                                                hashSet.remove(splitPlaceholderRule);
                                                splitPlaceholderRuleBuild = new SplitPlaceholderRule.Builder(splitPlaceholderRule).setDefaultSplitAttributes(new SplitAttributes.Builder(splitPlaceholderRule.getDefaultSplitAttributes()).setDividerAttributes(dividerAttributesCreateDividerAttributes$window).build()).build();
                                                addRuleWithDuplicatedTagCheck(hashSet, splitPlaceholderRuleBuild);
                                                splitPlaceholderRule = splitPlaceholderRuleBuild;
                                                break;
                                            }
                                        } else {
                                            hashSet.remove(splitPairRule);
                                            splitPairRuleBuild = new SplitPairRule.Builder(splitPairRule).setDefaultSplitAttributes(new SplitAttributes.Builder(splitPairRule.getDefaultSplitAttributes()).setDividerAttributes(dividerAttributesCreateDividerAttributes$window).build()).build();
                                            addRuleWithDuplicatedTagCheck(hashSet, splitPairRuleBuild);
                                            splitPairRule = splitPairRuleBuild;
                                            break;
                                        }
                                    } else {
                                        Path$$ExternalSyntheticBUOutline0.m("Found orphaned DividerAttributes");
                                        break;
                                    }
                                }
                                break;
                            case 511422343:
                                xmlResourceParser = xml;
                                i2 = depth;
                                if (name.equals("ActivityFilter")) {
                                    if (activityRule != null || splitPlaceholderRule != null) {
                                        TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(xmlResourceParser, R.styleable.ActivityFilter, 0, 0);
                                        String string = typedArrayObtainStyledAttributes2.getString(1);
                                        String string2 = typedArrayObtainStyledAttributes2.getString(0);
                                        String packageName = context.getApplicationContext().getPackageName();
                                        packageName.getClass();
                                        ActivityFilter activityFilter = new ActivityFilter(buildClassName(string, packageName), string2);
                                        if (activityRule == null) {
                                            if (splitPlaceholderRule != null) {
                                                hashSet.remove(splitPlaceholderRule);
                                                splitPlaceholderRuleBuild = splitPlaceholderRule.plus$window(activityFilter);
                                                addRuleWithDuplicatedTagCheck(hashSet, splitPlaceholderRuleBuild);
                                                splitPlaceholderRule = splitPlaceholderRuleBuild;
                                                break;
                                            }
                                        } else {
                                            hashSet.remove(activityRule);
                                            activityRulePlus$window = activityRule.plus$window(activityFilter);
                                            addRuleWithDuplicatedTagCheck(hashSet, activityRulePlus$window);
                                            activityRule = activityRulePlus$window;
                                            break;
                                        }
                                    } else {
                                        Path$$ExternalSyntheticBUOutline0.m("Found orphaned ActivityFilter");
                                        break;
                                    }
                                }
                                break;
                            case 520447504:
                                xmlResourceParser = xml;
                                i2 = depth;
                                if (name.equals("SplitPairRule")) {
                                    TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(xmlResourceParser, R.styleable.SplitPairRule, 0, 0);
                                    String string3 = typedArrayObtainStyledAttributes3.getString(14);
                                    float f = typedArrayObtainStyledAttributes3.getFloat(13, 0.5f);
                                    int integer = typedArrayObtainStyledAttributes3.getInteger(11, 600);
                                    int integer2 = typedArrayObtainStyledAttributes3.getInteger(9, 600);
                                    int integer3 = typedArrayObtainStyledAttributes3.getInteger(10, 600);
                                    float f2 = typedArrayObtainStyledAttributes3.getFloat(8, SplitRule.SPLIT_MAX_ASPECT_RATIO_PORTRAIT_DEFAULT.getValue$window());
                                    float f3 = typedArrayObtainStyledAttributes3.getFloat(7, SplitRule.SPLIT_MAX_ASPECT_RATIO_LANDSCAPE_DEFAULT.getValue$window());
                                    int i4 = typedArrayObtainStyledAttributes3.getInt(6, SplitAttributes.LayoutDirection.LOCALE.getValue$window());
                                    int i5 = typedArrayObtainStyledAttributes3.getInt(2, SplitRule.FinishBehavior.NEVER.getValue$window());
                                    int i6 = typedArrayObtainStyledAttributes3.getInt(3, SplitRule.FinishBehavior.ALWAYS.getValue$window());
                                    boolean z = typedArrayObtainStyledAttributes3.getBoolean(1, false);
                                    int color = typedArrayObtainStyledAttributes3.getColor(0, 0);
                                    EmbeddingAnimationParams.AnimationSpec animationSpec = EmbeddingAnimationParams.AnimationSpec.DEFAULT;
                                    int i7 = typedArrayObtainStyledAttributes3.getInt(12, animationSpec.getValue$window());
                                    HashSet hashSet2 = hashSet;
                                    int i8 = typedArrayObtainStyledAttributes3.getInt(5, animationSpec.getValue$window());
                                    int i9 = typedArrayObtainStyledAttributes3.getInt(4, animationSpec.getValue$window());
                                    typedArrayObtainStyledAttributes3.recycle();
                                    EmbeddingAnimationParams.Builder animationBackground = new EmbeddingAnimationParams.Builder().setAnimationBackground(EmbeddingAnimationBackground.Companion.buildFromValue$window(color));
                                    EmbeddingAnimationParams.AnimationSpec.Companion companion2 = EmbeddingAnimationParams.AnimationSpec.Companion;
                                    SplitAttributes splitAttributesBuild = new SplitAttributes.Builder().setSplitType(SplitAttributes.SplitType.Companion.buildSplitTypeFromValue$window(f)).setLayoutDirection(SplitAttributes.LayoutDirection.Companion.getLayoutDirectionFromValue$window(i4)).setAnimationParams(animationBackground.setOpenAnimation(companion2.getAnimationSpecFromValue$window(i7)).setCloseAnimation(companion2.getAnimationSpecFromValue$window(i8)).setChangeAnimation(companion2.getAnimationSpecFromValue$window(i9)).build()).build();
                                    SplitPairRule.Builder minSmallestWidthDp = new SplitPairRule.Builder((Set<SplitPairFilter>) SetsKt__SetsKt.emptySet()).setTag(string3).setMinWidthDp(integer).setMinHeightDp(integer2).setMinSmallestWidthDp(integer3);
                                    EmbeddingAspectRatio.Companion companion3 = EmbeddingAspectRatio.Companion;
                                    SplitPairRule.Builder maxAspectRatioInLandscape = minSmallestWidthDp.setMaxAspectRatioInPortrait(companion3.buildAspectRatioFromValue$window(f2)).setMaxAspectRatioInLandscape(companion3.buildAspectRatioFromValue$window(f3));
                                    SplitRule.FinishBehavior.Companion companion4 = SplitRule.FinishBehavior.Companion;
                                    splitPairRuleBuild = maxAspectRatioInLandscape.setFinishPrimaryWithSecondary(companion4.getFinishBehaviorFromValue$window(i5)).setFinishSecondaryWithPrimary(companion4.getFinishBehaviorFromValue$window(i6)).setClearTop(z).setDefaultSplitAttributes(splitAttributesBuild).build();
                                    hashSet = hashSet2;
                                    addRuleWithDuplicatedTagCheck(hashSet, splitPairRuleBuild);
                                    activityRule = null;
                                    splitPlaceholderRule = null;
                                    splitPairRule = splitPairRuleBuild;
                                    break;
                                }
                                break;
                            case 1579230604:
                                xmlResourceParser = xml;
                                i2 = depth;
                                if (name.equals("SplitPairFilter")) {
                                    if (splitPairRule == null) {
                                        Path$$ExternalSyntheticBUOutline0.m("Found orphaned SplitPairFilter outside of SplitPairRule");
                                        break;
                                    } else {
                                        TypedArray typedArrayObtainStyledAttributes4 = context.getTheme().obtainStyledAttributes(xmlResourceParser, R.styleable.SplitPairFilter, 0, 0);
                                        String string4 = typedArrayObtainStyledAttributes4.getString(0);
                                        String string5 = typedArrayObtainStyledAttributes4.getString(2);
                                        String string6 = typedArrayObtainStyledAttributes4.getString(1);
                                        String packageName2 = context.getApplicationContext().getPackageName();
                                        packageName2.getClass();
                                        SplitPairFilter splitPairFilter = new SplitPairFilter(buildClassName(string4, packageName2), buildClassName(string5, packageName2), string6);
                                        hashSet.remove(splitPairRule);
                                        splitPairRuleBuild = splitPairRule.plus$window(splitPairFilter);
                                        addRuleWithDuplicatedTagCheck(hashSet, splitPairRuleBuild);
                                        splitPairRule = splitPairRuleBuild;
                                        break;
                                    }
                                }
                                break;
                            case 1793077963:
                                xmlResourceParser = xml;
                                i2 = depth;
                                if (name.equals("ActivityRule")) {
                                    TypedArray typedArrayObtainStyledAttributes5 = context.getTheme().obtainStyledAttributes(xmlResourceParser, R.styleable.ActivityRule, 0, 0);
                                    String string7 = typedArrayObtainStyledAttributes5.getString(1);
                                    boolean z2 = typedArrayObtainStyledAttributes5.getBoolean(0, false);
                                    typedArrayObtainStyledAttributes5.recycle();
                                    ActivityRule.Builder alwaysExpand = new ActivityRule.Builder(SetsKt__SetsKt.emptySet()).setAlwaysExpand(z2);
                                    if (string7 != null) {
                                        alwaysExpand.setTag(string7);
                                    }
                                    activityRulePlus$window = alwaysExpand.build();
                                    addRuleWithDuplicatedTagCheck(hashSet, activityRulePlus$window);
                                    splitPairRule = null;
                                    splitPlaceholderRule = null;
                                    activityRule = activityRulePlus$window;
                                    break;
                                }
                                break;
                            case 2050988213:
                                if (name.equals("SplitPlaceholderRule")) {
                                    TypedArray typedArrayObtainStyledAttributes6 = context.getTheme().obtainStyledAttributes(xml, R.styleable.SplitPlaceholderRule, 0, 0);
                                    String string8 = typedArrayObtainStyledAttributes6.getString(14);
                                    String string9 = typedArrayObtainStyledAttributes6.getString(2);
                                    boolean z3 = typedArrayObtainStyledAttributes6.getBoolean(13, false);
                                    int i10 = typedArrayObtainStyledAttributes6.getInt(1, SplitRule.FinishBehavior.ALWAYS.getValue$window());
                                    if (i10 == SplitRule.FinishBehavior.NEVER.getValue$window()) {
                                        Path$$ExternalSyntheticBUOutline0.m("Never is not a valid configuration for Placeholder activities. Please use FINISH_ALWAYS or FINISH_ADJACENT instead or refer to the current API");
                                        break;
                                    } else {
                                        float f4 = typedArrayObtainStyledAttributes6.getFloat(12, 0.5f);
                                        int integer4 = typedArrayObtainStyledAttributes6.getInteger(10, 600);
                                        int integer5 = typedArrayObtainStyledAttributes6.getInteger(8, 600);
                                        int integer6 = typedArrayObtainStyledAttributes6.getInteger(9, 600);
                                        float f5 = typedArrayObtainStyledAttributes6.getFloat(7, SplitRule.SPLIT_MAX_ASPECT_RATIO_PORTRAIT_DEFAULT.getValue$window());
                                        float f6 = typedArrayObtainStyledAttributes6.getFloat(6, SplitRule.SPLIT_MAX_ASPECT_RATIO_LANDSCAPE_DEFAULT.getValue$window());
                                        xmlResourceParser = xml;
                                        int i11 = typedArrayObtainStyledAttributes6.getInt(5, SplitAttributes.LayoutDirection.LOCALE.getValue$window());
                                        int color2 = typedArrayObtainStyledAttributes6.getColor(0, 0);
                                        EmbeddingAnimationParams.AnimationSpec animationSpec2 = EmbeddingAnimationParams.AnimationSpec.DEFAULT;
                                        i2 = depth;
                                        int i12 = typedArrayObtainStyledAttributes6.getInt(11, animationSpec2.getValue$window());
                                        HashSet hashSet3 = hashSet;
                                        int i13 = typedArrayObtainStyledAttributes6.getInt(4, animationSpec2.getValue$window());
                                        int i14 = typedArrayObtainStyledAttributes6.getInt(3, animationSpec2.getValue$window());
                                        typedArrayObtainStyledAttributes6.recycle();
                                        EmbeddingAnimationParams.Builder animationBackground2 = new EmbeddingAnimationParams.Builder().setAnimationBackground(EmbeddingAnimationBackground.Companion.buildFromValue$window(color2));
                                        EmbeddingAnimationParams.AnimationSpec.Companion companion5 = EmbeddingAnimationParams.AnimationSpec.Companion;
                                        SplitAttributes splitAttributesBuild2 = new SplitAttributes.Builder().setSplitType(SplitAttributes.SplitType.Companion.buildSplitTypeFromValue$window(f4)).setLayoutDirection(SplitAttributes.LayoutDirection.Companion.getLayoutDirectionFromValue$window(i11)).setAnimationParams(animationBackground2.setOpenAnimation(companion5.getAnimationSpecFromValue$window(i12)).setCloseAnimation(companion5.getAnimationSpecFromValue$window(i13)).setChangeAnimation(companion5.getAnimationSpecFromValue$window(i14)).build()).build();
                                        String packageName3 = context.getApplicationContext().getPackageName();
                                        RuleParser ruleParser = INSTANCE;
                                        packageName3.getClass();
                                        ruleParser.getClass();
                                        SplitPlaceholderRule.Builder minSmallestWidthDp2 = new SplitPlaceholderRule.Builder(SetsKt__SetsKt.emptySet(), new Intent().setComponent(buildClassName(string9, packageName3))).setTag(string8).setMinWidthDp(integer4).setMinHeightDp(integer5).setMinSmallestWidthDp(integer6);
                                        EmbeddingAspectRatio.Companion companion6 = EmbeddingAspectRatio.Companion;
                                        splitPlaceholderRuleBuild = minSmallestWidthDp2.setMaxAspectRatioInPortrait(companion6.buildAspectRatioFromValue$window(f5)).setMaxAspectRatioInLandscape(companion6.buildAspectRatioFromValue$window(f6)).setSticky(z3).setFinishPrimaryWithPlaceholder(SplitRule.FinishBehavior.Companion.getFinishBehaviorFromValue$window(i10)).setDefaultSplitAttributes(splitAttributesBuild2).build();
                                        hashSet = hashSet3;
                                        addRuleWithDuplicatedTagCheck(hashSet, splitPlaceholderRuleBuild);
                                        splitPairRule = null;
                                        activityRule = null;
                                        splitPlaceholderRule = splitPlaceholderRuleBuild;
                                        break;
                                    }
                                }
                            default:
                                xmlResourceParser = xml;
                                i2 = depth;
                                break;
                        }
                        return null;
                    }
                    xmlResourceParser = xml;
                    i2 = depth;
                    next = xmlResourceParser.next();
                }
                xml = xmlResourceParser;
                depth = i2;
            }
            return hashSet;
        }
    }
}
