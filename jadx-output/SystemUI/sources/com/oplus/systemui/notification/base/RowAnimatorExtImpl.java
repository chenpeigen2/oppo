package com.oplus.systemui.notification.base;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.AlphaOptimizedView;
import com.android.systemui.statusbar.notification.OplusPhysicsProperty;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.OplusPropertyData;
import com.android.systemui.statusbar.notification.PropertyData;
import com.android.systemui.statusbar.notification.mergeanimator.OplusMergedAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.kotlin.UtilsKt;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RowAnimatorExtImpl extends RowAnimatorExt {
    private static final String TAG = "RowAnimatorExtImpl";
    private final ConfigurationController configurationController;
    private final Context context;
    private final Lazy oplusLockscreenShadeTransitionController;
    public int screenHeight;
    public static final Companion Companion = new Companion();
    public static final boolean DEBUG = Build.IS_DEBUGGABLE;
    private static final int[] ANIMATOR_TYPE_TAGS = {R.id.translation_y_animator_tag, R.id.translation_z_animator_tag, R.id.translation_x_animator_tag, R.id.scale_x_animator_tag, R.id.scale_y_animator_tag, R.id.alpha_animator_tag, R.id.height_animator_tag, R.id.top_inset_animator_tag, R.id.bottom_inset_animator_tag, R.id.clip_width_inset_animator_tag, R.id.animation_capsule_progress_animator_tag, R.id.stacked_notification_covered_progress_animator_tag, R.id.width_animator_tag, R.id.notification_group_expansion_progress_animator_tag, R.id.notification_group_expand_header_alpha_animator_tag, R.id.notification_group_expand_content_alpha_animator_tag, R.id.blur_ratio_animator_tag, R.id.animation_corner_radius_animator_tag, R.id.animation_immersive_progress_animator_tag, R.id.press_animator_tag, R.id.content_width_animator_tag, R.id.content_scale_animator_tag, R.id.animation_color_transition_progress_animator_tag};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.base.RowAnimatorExtImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ RowAnimatorExtImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            RowAnimatorExtImpl rowAnimatorExtImpl = this.this$0;
            rowAnimatorExtImpl.screenHeight = UtilsKt.toPx(rowAnimatorExtImpl.context.getResources().getConfiguration().screenHeightDp, rowAnimatorExtImpl.context);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.base.RowAnimatorExtImpl$onAnimatorStart$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements Animator.AnimatorListener {
        public /* synthetic */ Animator $animator;
        public /* synthetic */ String $tagId;
        public /* synthetic */ String $typeS;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            String str = this.$tagId;
            String str2 = this.$typeS;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("cancel:", str, ",", str2, "RowAnimatorExtImpl-->"));
            }
            this.$animator.removeListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            String str = this.$tagId;
            String str2 = this.$typeS;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("end:", str, ",", str2, "RowAnimatorExtImpl-->"));
            }
            this.$animator.removeListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            String str = this.$tagId;
            String str2 = this.$typeS;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("start:", str, ",", str2, "RowAnimatorExtImpl-->"));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.base.RowAnimatorExtImpl$onAnimatorStart$5, reason: invalid class name */
    public final class AnonymousClass5 implements Animator.AnimatorListener {
        public /* synthetic */ Animator $animator;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.$animator.removeListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.$animator.removeListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.base.RowAnimatorExtImpl$onCouiSpringAnimatorStart$2, reason: invalid class name */
    public final class AnonymousClass2 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ COUISpringAnimation $animator;
        public /* synthetic */ String $tagId;
        public /* synthetic */ String $typeS;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            String str = this.$typeS;
            String str2 = this.$tagId;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("end:couispring ", str, " ", str2, "RowAnimatorExtImpl-->"));
            }
            this.$animator.removeEndListener(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.base.RowAnimatorExtImpl$onSpringAnimatorStart$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C21042 implements DynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ SpringAnimation $animator;
        public /* synthetic */ String $tagId;
        public /* synthetic */ String $typeS;

        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            String str = this.$typeS;
            String str2 = this.$tagId;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("end:spring ", str, " ", str2, "RowAnimatorExtImpl-->"));
            }
            this.$animator.removeEndListener(this);
        }
    }

    public RowAnimatorExtImpl(Context context, ConfigurationController configurationController, Lazy lazy) {
        this.context = context;
        this.configurationController = configurationController;
        this.oplusLockscreenShadeTransitionController = lazy;
        this.screenHeight = UtilsKt.toPx(context.getResources().getConfiguration().screenHeightDp, context);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
    }

    public static void collectRunningAnimatorLines(View view, Set set, List list) {
        List listEmptyList;
        int[] iArr;
        int i;
        int i2;
        int i3;
        Iterator it;
        String string;
        List list2;
        int[] iArr2 = ANIMATOR_TYPE_TAGS;
        int length = iArr2.length;
        int i4 = 0;
        while (i4 < length) {
            int i5 = iArr2[i4];
            View view2 = view;
            Object tag = view2.getTag(i5);
            if (tag != null) {
                if (tag instanceof Animator) {
                    listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(tag);
                } else if (tag instanceof PropertyData) {
                    listEmptyList = CollectionsKt__CollectionsKt.listOfNotNull(((PropertyData) tag).getAnimator());
                } else if (tag instanceof OplusPropertyData) {
                    OplusPropertyData oplusPropertyData = (OplusPropertyData) tag;
                    COUISpringAnimation animator = oplusPropertyData.getAnimator();
                    OplusMergedAnimator mergedAnimator = oplusPropertyData.getMergedAnimator();
                    listEmptyList = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new COUISpringAnimation[]{animator, mergedAnimator != null ? mergedAnimator.getAnimation() : null});
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator it2 = listEmptyList.iterator();
                while (it2.hasNext()) {
                    if (set.remove(it2.next())) {
                        String strTypeToString = typeToString(i5);
                        String strTagId = RowAnimatorExtImplKt.tagId(view2);
                        if (tag instanceof ObjectAnimator) {
                            ObjectAnimator objectAnimator = (ObjectAnimator) tag;
                            Object objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objectAnimator.getValues());
                            iArr = iArr2;
                            i = length;
                            long currentPlayTime = objectAnimator.getCurrentPlayTime();
                            i2 = i4;
                            i3 = i5;
                            long duration = objectAnimator.getDuration();
                            boolean zIsStarted = objectAnimator.isStarted();
                            StringBuilder sb = new StringBuilder();
                            sb.append(strTypeToString);
                            sb.append(",");
                            sb.append(strTagId);
                            sb.append(",");
                            sb.append(objFirstOrNull);
                            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",play=", currentPlayTime, "/");
                            sb.append(duration);
                            sb.append(",started=");
                            sb.append(zIsStarted);
                            string = sb.toString();
                            list2 = list;
                            it = it2;
                        } else {
                            iArr = iArr2;
                            i = length;
                            i2 = i4;
                            i3 = i5;
                            if (tag instanceof ValueAnimator) {
                                ValueAnimator valueAnimator = (ValueAnimator) tag;
                                Object objFirstOrNull2 = ArraysKt___ArraysKt.firstOrNull(valueAnimator.getValues());
                                long currentPlayTime2 = valueAnimator.getCurrentPlayTime();
                                it = it2;
                                long duration2 = valueAnimator.getDuration();
                                boolean zIsStarted2 = valueAnimator.isStarted();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(strTypeToString);
                                sb2.append(",");
                                sb2.append(strTagId);
                                sb2.append(",");
                                sb2.append(objFirstOrNull2);
                                DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb2, ",play=", currentPlayTime2, "/");
                                sb2.append(duration2);
                                sb2.append(",started=");
                                sb2.append(zIsStarted2);
                                string = sb2.toString();
                            } else {
                                it = it2;
                                if (tag instanceof OplusPropertyData) {
                                    OplusPropertyData oplusPropertyData2 = (OplusPropertyData) tag;
                                    float offset = oplusPropertyData2.getOffset() + oplusPropertyData2.getFinalValue();
                                    float finalValue = oplusPropertyData2.getFinalValue();
                                    boolean zIsRunning = oplusPropertyData2.isRunning();
                                    boolean z = oplusPropertyData2.getMergedAnimator() != null;
                                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("couispring:", strTypeToString, ",", strTagId, ",");
                                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, offset, " -> ", finalValue, ",running=");
                                    string = KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, zIsRunning, ",merged=", z);
                                } else if (tag instanceof PropertyData) {
                                    PropertyData propertyData = (PropertyData) tag;
                                    float startOffset = propertyData.getStartOffset() + propertyData.getFinalValue();
                                    float finalValue2 = propertyData.getFinalValue();
                                    SpringAnimation animator2 = propertyData.getAnimator();
                                    Boolean boolValueOf = animator2 != null ? Boolean.valueOf(animator2.isRunning()) : null;
                                    StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("spring:", strTypeToString, ",", strTagId, ",");
                                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM2, startOffset, " -> ", finalValue2, ",running=");
                                    sbM2.append(boolValueOf);
                                    string = sbM2.toString();
                                } else {
                                    string = strTypeToString + "," + strTagId + "," + tag;
                                }
                            }
                            list2 = list;
                        }
                        list2.add(string);
                        it2 = it;
                        iArr2 = iArr;
                        length = i;
                        i4 = i2;
                        i5 = i3;
                        view2 = view;
                    } else {
                        view2 = view;
                        length = length;
                    }
                }
            }
            i4++;
            iArr2 = iArr2;
            length = length;
        }
    }

    public static String typeToString(int i) {
        return i == R.id.translation_y_animator_tag ? "tY" : i == R.id.translation_z_animator_tag ? "tZ" : i == R.id.translation_x_animator_tag ? "tx" : i == R.id.scale_x_animator_tag ? "sX" : i == R.id.scale_y_animator_tag ? "sY" : i == R.id.alpha_animator_tag ? "alpha" : i == R.id.height_animator_tag ? "height" : i == R.id.top_inset_animator_tag ? "clipT" : i == R.id.bottom_inset_animator_tag ? "clipB" : i == R.id.clip_width_inset_animator_tag ? "clipW" : i == R.id.animation_capsule_progress_animator_tag ? "capsuleP" : i == R.id.stacked_notification_covered_progress_animator_tag ? "stackedCover" : i == R.id.width_animator_tag ? "width" : i == R.id.notification_group_expansion_progress_animator_tag ? "groupExpansionProgress" : i == R.id.notification_group_expand_header_alpha_animator_tag ? "groupHeaderAlpha" : i == R.id.notification_group_expand_content_alpha_animator_tag ? "groupContentAlpha" : i == R.id.blur_ratio_animator_tag ? "blurRadio" : i == R.id.animation_corner_radius_animator_tag ? "animationCornerRadius" : i == R.id.animation_immersive_progress_animator_tag ? "immersiveP" : i == R.id.press_animator_tag ? "capsulePressP" : i == R.id.content_width_animator_tag ? "capsuleContentW" : i == R.id.content_scale_animator_tag ? "capsuleContentS" : i == R.id.animation_color_transition_progress_animator_tag ? "colorTransitionProgress" : String.valueOf(i);
    }

    @Override // com.oplus.systemui.notification.base.RowAnimatorExt
    public ArrayList<String> formatAnimatorDumpString(Collection<?> collection, ViewGroup viewGroup) {
        List<ExpandableNotificationRow> attachedChildren;
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt___CollectionsKt.filterNotNull(collection));
        ArrayList<String> arrayList = new ArrayList<>();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                collectRunningAnimatorLines(childAt, mutableSet, arrayList);
                if (childAt instanceof ExpandableNotificationRow) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                    if (expandableNotificationRow.mIsSummaryWithChildren && (attachedChildren = expandableNotificationRow.getAttachedChildren()) != null) {
                        for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren) {
                            expandableNotificationRow2.getClass();
                            collectRunningAnimatorLines(expandableNotificationRow2, mutableSet, arrayList);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.systemui.notification.base.RowAnimatorExt
    public long getSingleHeightAnimDuration(ExpandableView expandableView, long j) {
        if (((OplusLockscreenShadeTransitionControllerExImpl) this.oplusLockscreenShadeTransitionController.get()).isAnimatingToCollapse() && (expandableView instanceof ExpandableNotificationRow)) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                OplusExpandableViewStateEx oplusExpandableViewStateEx = expandableNotificationRow.getViewState().mExpandableViewStateEx;
                if ((oplusExpandableViewStateEx != null ? oplusExpandableViewStateEx.getNotificationStackedProgress() : 0.0f) > 0.0f && expandableNotificationRow.getTranslationY() + expandableNotificationRow.getActualHeight() > this.screenHeight) {
                    if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        return 250L;
                    }
                    Log.d("SystemUi--Notification", "RowAnimatorExtImpl-->customize height anim duration");
                    return 250L;
                }
            }
        }
        return j;
    }

    @Override // com.oplus.systemui.notification.base.RowAnimatorExt
    public void onAnimatorStart(View view, Animator animator, int i) {
        if (view instanceof AlphaOptimizedView) {
            return;
        }
        if (DEBUG) {
            String strTagId = RowAnimatorExtImplKt.tagId(view);
            String strTypeToString = typeToString(i);
            if (animator instanceof ObjectAnimator) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    PropertyValuesHolder propertyValuesHolder = ((ObjectAnimator) animator).getValues()[0];
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("init:", strTypeToString, ",", strTagId, ",");
                    sbM.append(propertyValuesHolder);
                    Log.d("SystemUi--Notification", "RowAnimatorExtImpl-->".concat(sbM.toString()));
                }
            } else if (animator instanceof ValueAnimator) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    PropertyValuesHolder propertyValuesHolder2 = ((ValueAnimator) animator).getValues()[0];
                    StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("init:", strTypeToString, ",", strTagId, ",");
                    sbM2.append(propertyValuesHolder2);
                    Log.d("SystemUi--Notification", "RowAnimatorExtImpl-->".concat(sbM2.toString()));
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sbM3 = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "init:", ",", strTagId, ",");
                sbM3.append(animator);
                Log.d("SystemUi--Notification", "RowAnimatorExtImpl-->".concat(sbM3.toString()));
            }
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.$tagId = strTagId;
            anonymousClass4.$typeS = strTypeToString;
            anonymousClass4.$animator = animator;
            VarHandle.storeStoreFence();
            animator.addListener(anonymousClass4);
        }
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$animator = animator;
        VarHandle.storeStoreFence();
        animator.addListener(anonymousClass5);
    }

    @Override // com.oplus.systemui.notification.base.RowAnimatorExt
    public void onCouiSpringAnimatorStart(View view, COUISpringAnimation cOUISpringAnimation, OplusPhysicsProperty oplusPhysicsProperty, AnimationProperties animationProperties, OplusPropertyData oplusPropertyData, long j, boolean z) {
        if (DEBUG) {
            String strTagId = RowAnimatorExtImplKt.tagId(view);
            String strTypeToString = typeToString(oplusPhysicsProperty.getTag());
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Pair<Float, Float> bounceAndResponse = OplusPhysicsPropertyAnimator.INSTANCE.getBounceAndResponse(animationProperties, view, oplusPhysicsProperty);
                float fFloatValue = ((Number) bounceAndResponse.component1()).floatValue();
                float fFloatValue2 = ((Number) bounceAndResponse.component2()).floatValue();
                float offset = oplusPropertyData.getOffset() + oplusPropertyData.getFinalValue();
                float finalValue = oplusPropertyData.getFinalValue();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("init:couispring:", strTypeToString, ",", strTagId, ",");
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, offset, " -> ", finalValue, ",delay:");
                sbM.append(j);
                sbM.append(",b=");
                sbM.append(fFloatValue);
                sbM.append(",r=");
                sbM.append(fFloatValue2);
                Log.d("SystemUi--Notification", "RowAnimatorExtImpl-->".concat(sbM.toString()));
            }
            if (z) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$animator = cOUISpringAnimation;
                anonymousClass2.$typeS = strTypeToString;
                anonymousClass2.$tagId = strTagId;
                VarHandle.storeStoreFence();
                cOUISpringAnimation.addEndListener(anonymousClass2);
            }
        }
    }

    @Override // com.oplus.systemui.notification.base.RowAnimatorExt
    public void onSpringAnimatorStart(View view, SpringAnimation springAnimation, int i, PropertyData propertyData) {
        if (DEBUG) {
            String strTagId = RowAnimatorExtImplKt.tagId(view);
            String strTypeToString = typeToString(i);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", KeyguardVFXController$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("init:spring:", strTypeToString, ",", strTagId, ","), propertyData.getStartOffset() + propertyData.getFinalValue(), " -> ", propertyData.getFinalValue(), "RowAnimatorExtImpl-->"));
            }
            C21042 c21042 = new C21042();
            c21042.$animator = springAnimation;
            c21042.$typeS = strTypeToString;
            c21042.$tagId = strTagId;
            VarHandle.storeStoreFence();
            springAnimation.addEndListener(c21042);
        }
    }
}
