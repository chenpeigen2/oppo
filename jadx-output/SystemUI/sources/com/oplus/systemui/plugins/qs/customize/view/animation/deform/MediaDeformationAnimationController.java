package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableMediaViewHolder;
import com.oplus.systemui.qs.base.shareanimation.BoundShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.FadeXShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaDeformationAnimationController extends BaseDeformationAnimationController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaDeformationAnimationController";
    private BoundShareTransitionProperty bgBoundTransitionProperty;
    private final Lazy lazySharedElementIdMutableSet$delegate;
    private final Lazy lazyViewIds$delegate;
    private final Rect rectHost = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public MediaDeformationAnimationController() {
        final int i = 0;
        this.lazySharedElementIdMutableSet$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.plugins.qs.customize.view.animation.deform.MediaDeformationAnimationController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return SetsKt__SetsKt.mutableSetOf(Integer.valueOf(R.id.bg), Integer.valueOf(R.id.ll_container), Integer.valueOf(R.id.oplus_media_output_switch_btn), Integer.valueOf(R.id.oplus_media_panel_title), Integer.valueOf(R.id.oplus_media_panel_text), Integer.valueOf(R.id.oplus_media_panel_defaulttip), Integer.valueOf(R.id.oplus_media_cover_image), Integer.valueOf(R.id.oplus_media_panel_action_pre), Integer.valueOf(R.id.oplus_media_panel_action_play_or_pause), Integer.valueOf(R.id.oplus_media_panel_action_next), Integer.valueOf(R.id.oplus_dot_animation));
                    default:
                        return new int[][]{new int[]{R.id.oplus_media_panel_defaulttip, R.id.oplus_media_panel_title, R.id.oplus_media_panel_text}, new int[]{R.id.oplus_media_cover_image, R.id.oplus_media_output_switch_btn}, new int[]{R.id.oplus_media_panel_container_time, R.id.oplus_media_panel_container_progress, R.id.oplus_media_panel_container_all_time}, new int[]{R.id.oplus_media_panel_action_pre, R.id.oplus_media_panel_action_play_or_pause, R.id.oplus_dot_animation, R.id.oplus_media_panel_action_next}};
                }
            }
        });
        final int i2 = 1;
        this.lazyViewIds$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.plugins.qs.customize.view.animation.deform.MediaDeformationAnimationController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return SetsKt__SetsKt.mutableSetOf(Integer.valueOf(R.id.bg), Integer.valueOf(R.id.ll_container), Integer.valueOf(R.id.oplus_media_output_switch_btn), Integer.valueOf(R.id.oplus_media_panel_title), Integer.valueOf(R.id.oplus_media_panel_text), Integer.valueOf(R.id.oplus_media_panel_defaulttip), Integer.valueOf(R.id.oplus_media_cover_image), Integer.valueOf(R.id.oplus_media_panel_action_pre), Integer.valueOf(R.id.oplus_media_panel_action_play_or_pause), Integer.valueOf(R.id.oplus_media_panel_action_next), Integer.valueOf(R.id.oplus_dot_animation));
                    default:
                        return new int[][]{new int[]{R.id.oplus_media_panel_defaulttip, R.id.oplus_media_panel_title, R.id.oplus_media_panel_text}, new int[]{R.id.oplus_media_cover_image, R.id.oplus_media_output_switch_btn}, new int[]{R.id.oplus_media_panel_container_time, R.id.oplus_media_panel_container_progress, R.id.oplus_media_panel_container_all_time}, new int[]{R.id.oplus_media_panel_action_pre, R.id.oplus_media_panel_action_play_or_pause, R.id.oplus_dot_animation, R.id.oplus_media_panel_action_next}};
                }
            }
        });
    }

    private final Set<Integer> getLazySharedElementIdMutableSet() {
        return (Set) this.lazySharedElementIdMutableSet$delegate.getValue();
    }

    private final int[][] getLazyViewIds() {
        return (int[][]) this.lazyViewIds$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController, com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    public IDeformationAnimationController.ComputeResult calculateAnimationStartAndEndView(int i, int i2, int i3, int i4) {
        Object next;
        SpanSize default_size;
        Map<SpanSize, Size> allValidSize = getAllValidSize();
        EditableMediaViewHolder.Companion companion = EditableMediaViewHolder.Companion;
        if (!allValidSize.containsKey(companion.getDEFAULT_SIZE()) || !getAllValidSize().containsKey(companion.getBIGGER_SIZE())) {
            return getComputeResult();
        }
        getComputeResult().reset();
        int i5 = i3 - i;
        if (i5 == 0) {
            return getComputeResult();
        }
        ViewGroup viewGroup = getAllSupportHost().get(companion.getBIGGER_SIZE());
        ViewGroup viewGroup2 = getAllSupportHost().get(companion.getDEFAULT_SIZE());
        ViewGroup currTargetViewHost = getCurrTargetViewHost();
        Object next2 = null;
        SpanSize size = currTargetViewHost != null ? DeformationFrameLayout.Companion.getSize(currTargetViewHost) : null;
        if (viewGroup == null || viewGroup2 == null || size == null) {
            return getComputeResult();
        }
        Iterator<T> it = getAllValidSize().values().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int width = ((Size) next).getWidth();
                do {
                    Object next3 = it.next();
                    int width2 = ((Size) next3).getWidth();
                    if (width > width2) {
                        next = next3;
                        width = width2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Size size2 = (Size) next;
        int width3 = size2 != null ? size2.getWidth() : 0;
        Iterator<T> it2 = getAllValidSize().values().iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                int width4 = ((Size) next2).getWidth();
                do {
                    Object next4 = it2.next();
                    int width5 = ((Size) next4).getWidth();
                    if (width4 < width5) {
                        next2 = next4;
                        width4 = width5;
                    }
                } while (it2.hasNext());
            }
        }
        Size size3 = (Size) next2;
        int width6 = size3 != null ? size3.getWidth() : 0;
        if (i5 > 0 && i3 > width3) {
            default_size = EditableMediaViewHolder.Companion.getBIGGER_SIZE();
        } else {
            if (i5 >= 0 || i3 >= width6) {
                return getComputeResult();
            }
            default_size = EditableMediaViewHolder.Companion.getDEFAULT_SIZE();
        }
        Size size4 = getAllValidSize().get(default_size);
        if (size4 != null) {
            float fComputeProgress = DeformUtils.computeProgress(i, size4.getWidth(), i3);
            IDeformationAnimationController.ComputeResult computeResult = getComputeResult();
            computeResult.setEndHost(getAllSupportHost().get(default_size));
            computeResult.setXProgressFromCurr(fComputeProgress);
            computeResult.setYProgressFromCurr(fComputeProgress);
        }
        IDeformationAnimationController.ComputeResult computeResult2 = getComputeResult();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "MediaDeformationAnimationController-->".concat("[calculateAnimationStartAndEndView] return " + computeResult2));
        }
        return computeResult2;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController
    public Map<ShareTransitionProperty, ViewGroup> createShareTransitionProperties(ViewGroup viewGroup, Map<SpanSize, ? extends ViewGroup> map) {
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        ViewGroup viewGroup2 = map.get(EditableMediaViewHolder.Companion.getBIGGER_SIZE());
        if (viewGroup2 == null) {
            BoundShareTransitionProperty boundShareTransitionProperty = new BoundShareTransitionProperty(viewGroup, R.id.bg, false);
            this.bgBoundTransitionProperty = boundShareTransitionProperty;
            mapCreateMapBuilder.put(boundShareTransitionProperty, viewGroup);
        } else {
            Iterator<T> it = getLazySharedElementIdMutableSet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue == R.id.ll_container) {
                    mapCreateMapBuilder.put(new FadeXShareTransitionProperty(viewGroup, iIntValue), viewGroup2);
                } else {
                    BoundShareTransitionProperty boundShareTransitionProperty2 = new BoundShareTransitionProperty(viewGroup, iIntValue, false);
                    if (iIntValue == R.id.bg) {
                        this.bgBoundTransitionProperty = boundShareTransitionProperty2;
                    }
                }
            }
        }
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController, com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    public void onFlingStarted(ViewGroup viewGroup, SpanSize spanSize) throws NoSuchFieldException {
        BoundShareTransitionProperty next;
        super.onFlingStarted(viewGroup, spanSize);
        Iterator it = getShareTransitionProperties().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            }
            next = it.next();
            ShareTransitionProperty shareTransitionProperty = (ShareTransitionProperty) next;
            if ((shareTransitionProperty instanceof BoundShareTransitionProperty) && ((BoundShareTransitionProperty) shareTransitionProperty).getSharedElementId() == R.id.bg) {
                break;
            }
        }
        this.bgBoundTransitionProperty = next instanceof BoundShareTransitionProperty ? next : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void squeezeOrStretch(int r11, int r12, int r13) throws java.lang.NoSuchFieldException {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.view.animation.deform.MediaDeformationAnimationController.squeezeOrStretch(int, int, int):void");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController, com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    public void updateFrame(IDeformationAnimationController.ComputeResult computeResult) {
        super.updateFrame(computeResult);
        ViewGroup currTargetViewHost = getCurrTargetViewHost();
        if (currTargetViewHost != null) {
            this.rectHost.set(0, 0, currTargetViewHost.getWidth(), currTargetViewHost.getHeight());
            BoundShareTransitionProperty boundShareTransitionProperty = this.bgBoundTransitionProperty;
            if (boundShareTransitionProperty != null) {
                boundShareTransitionProperty.setValue(this.rectHost);
            }
        }
    }
}
