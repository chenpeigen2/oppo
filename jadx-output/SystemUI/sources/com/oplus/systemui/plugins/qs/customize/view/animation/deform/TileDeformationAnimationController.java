package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileBackgroundShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileIconBackgroundShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileIconBoundShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileLabelBoundShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileLabelFadeShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileRadiusTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedBackgroundColorShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedBoundShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedIconBackgroundColorShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedIconScaleShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedLabelTextFadeShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedRadiusShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.BoundShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TileDeformationAnimationController extends BaseDeformationAnimationController implements BaseDeformationAnimationController.OnAnimateListener {
    public static final Companion Companion = new Companion();
    private static final SpanSize SIZE1X1_SIZE;
    private static final SpanSize SIZE2X2_SIZE;
    private static final String TAG = "TileDeformationAnimationController";
    private BoundShareTransitionProperty bgBoundTransitionProperty;
    private final Lazy sortedSizeList$delegate = LazyKt__LazyJVMKt.lazy(new TileDeformationAnimationController$$ExternalSyntheticLambda2());
    private final Rect rectHost = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final SpanSize getSIZE1X1_SIZE() {
            return TileDeformationAnimationController.SIZE1X1_SIZE;
        }

        public final SpanSize getSIZE2X2_SIZE() {
            return TileDeformationAnimationController.SIZE2X2_SIZE;
        }
    }

    static {
        SpanCache spanCache = SpanCache.INSTANCE;
        SIZE2X2_SIZE = spanCache.spanSize(2, 2);
        SIZE1X1_SIZE = spanCache.spanSize(1, 1);
    }

    private final List<Pair<SpanSize, Size>> getSortedSizeList() {
        return (List) this.sortedSizeList$delegate.getValue();
    }

    private final int getTileBgId() {
        return R.id.qs_tile_bg;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f9 A[Catch: all -> 0x01a9, TryCatch #1 {all -> 0x01a9, blocks: (B:75:0x017d, B:76:0x018a, B:78:0x0190, B:85:0x01ad, B:86:0x01b9, B:88:0x01bf, B:92:0x01de, B:94:0x01e2, B:108:0x0228, B:97:0x01eb, B:98:0x01f3, B:100:0x01f9, B:103:0x0217, B:105:0x021b, B:106:0x021f, B:107:0x0223, B:81:0x01a6), top: B:151:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021b A[Catch: all -> 0x01a9, TryCatch #1 {all -> 0x01a9, blocks: (B:75:0x017d, B:76:0x018a, B:78:0x0190, B:85:0x01ad, B:86:0x01b9, B:88:0x01bf, B:92:0x01de, B:94:0x01e2, B:108:0x0228, B:97:0x01eb, B:98:0x01f3, B:100:0x01f9, B:103:0x0217, B:105:0x021b, B:106:0x021f, B:107:0x0223, B:81:0x01a6), top: B:151:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0223 A[Catch: all -> 0x01a9, TryCatch #1 {all -> 0x01a9, blocks: (B:75:0x017d, B:76:0x018a, B:78:0x0190, B:85:0x01ad, B:86:0x01b9, B:88:0x01bf, B:92:0x01de, B:94:0x01e2, B:108:0x0228, B:97:0x01eb, B:98:0x01f3, B:100:0x01f9, B:103:0x0217, B:105:0x021b, B:106:0x021f, B:107:0x0223, B:81:0x01a6), top: B:151:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0217 A[EDGE_INSN: B:166:0x0217->B:103:0x0217 BREAK  A[LOOP:5: B:98:0x01f3->B:168:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0190 A[Catch: all -> 0x01a9, TryCatch #1 {all -> 0x01a9, blocks: (B:75:0x017d, B:76:0x018a, B:78:0x0190, B:85:0x01ad, B:86:0x01b9, B:88:0x01bf, B:92:0x01de, B:94:0x01e2, B:108:0x0228, B:97:0x01eb, B:98:0x01f3, B:100:0x01f9, B:103:0x0217, B:105:0x021b, B:106:0x021f, B:107:0x0223, B:81:0x01a6), top: B:151:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bf A[Catch: all -> 0x01a9, TryCatch #1 {all -> 0x01a9, blocks: (B:75:0x017d, B:76:0x018a, B:78:0x0190, B:85:0x01ad, B:86:0x01b9, B:88:0x01bf, B:92:0x01de, B:94:0x01e2, B:108:0x0228, B:97:0x01eb, B:98:0x01f3, B:100:0x01f9, B:103:0x0217, B:105:0x021b, B:106:0x021f, B:107:0x0223, B:81:0x01a6), top: B:151:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01eb A[Catch: all -> 0x01a9, TryCatch #1 {all -> 0x01a9, blocks: (B:75:0x017d, B:76:0x018a, B:78:0x0190, B:85:0x01ad, B:86:0x01b9, B:88:0x01bf, B:92:0x01de, B:94:0x01e2, B:108:0x0228, B:97:0x01eb, B:98:0x01f3, B:100:0x01f9, B:103:0x0217, B:105:0x021b, B:106:0x021f, B:107:0x0223, B:81:0x01a6), top: B:151:0x017d }] */
    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController, com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController.ComputeResult calculateAnimationStartAndEndView(int r17, int r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.view.animation.deform.TileDeformationAnimationController.calculateAnimationStartAndEndView(int, int, int, int):com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController$ComputeResult");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController
    public Map<ShareTransitionProperty, ViewGroup> createShareTransitionProperties(ViewGroup viewGroup, Map<SpanSize, ? extends ViewGroup> map) {
        SpanCache spanCache = SpanCache.INSTANCE;
        ViewGroup viewGroup2 = map.get(spanCache.spanSize(2, 1));
        int tileBgId = getTileBgId();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("createShareTransitionProperties: tileBgId=", tileBgId, R.id.label_container, " label_container=", " qs_tile_icon_view=");
        RectList$$ExternalSyntheticOutline0.m(R.id.qs_tile_icon_view, R.id.left_view, "left_view=", " icon=", sbM);
        RectList$$ExternalSyntheticOutline0.m(R.id.qs_icon, R.id.label_container_two_x_two, " label_container_two_x_two=", "oplus_separate_qs_resizeable_tile_container=", sbM);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, Fragment$5$$ExternalSyntheticOutline0.m(sbM, R.id.oplus_separate_qs_resizeable_tile_container, R.id.oplus_qs_tile_icon_bg, "oplus_qs_tile_icon_bg="), null, 8);
        if (this.isForDrag) {
            Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
            if (viewGroup2 == null) {
                this.bgBoundTransitionProperty = new BoundShareTransitionProperty(viewGroup, tileBgId, false);
            } else {
                this.bgBoundTransitionProperty = new BoundShareTransitionProperty(viewGroup, tileBgId, false);
                mapCreateMapBuilder.put(new TileLabelFadeShareTransitionProperty(viewGroup, R.id.label_container), viewGroup2);
                mapCreateMapBuilder.put(new TileBackgroundShareTransitionProperty(viewGroup, tileBgId), viewGroup2);
                mapCreateMapBuilder.put(new TileIconBackgroundShareTransitionProperty(viewGroup, R.id.qs_tile_icon_view), viewGroup2);
                mapCreateMapBuilder.put(new TileIconBoundShareTransitionProperty(viewGroup, R.id.left_view, false), viewGroup2);
                mapCreateMapBuilder.put(new TileIconBoundShareTransitionProperty(viewGroup, R.id.qs_tile_icon_view, true), viewGroup2);
                mapCreateMapBuilder.put(new TileIconBoundShareTransitionProperty(viewGroup, R.id.qs_icon, true), viewGroup2);
                mapCreateMapBuilder.put(new TileRadiusTransitionProperty(viewGroup, R.id.qs_icon), viewGroup2);
                ViewGroup viewGroup3 = map.get(spanCache.spanSize(2, 2));
                if (viewGroup3 != null) {
                    mapCreateMapBuilder.put(new TileLabelFadeShareTransitionProperty(viewGroup, R.id.label_container_two_x_two), viewGroup3);
                    mapCreateMapBuilder.put(new TileLabelBoundShareTransitionProperty(viewGroup, R.id.label_container_two_x_two), viewGroup3);
                }
            }
            return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
        }
        if (viewGroup2 == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        Map mapCreateMapBuilder2 = MapsKt__MapsJVMKt.createMapBuilder();
        TileFixedBoundShareTransitionProperty tileFixedBoundShareTransitionProperty = new TileFixedBoundShareTransitionProperty(viewGroup, R.id.oplus_separate_qs_resizeable_tile_container, false);
        tileFixedBoundShareTransitionProperty.setOnAnimateListener(this);
        mapCreateMapBuilder2.put(tileFixedBoundShareTransitionProperty, viewGroup2);
        this.bgBoundTransitionProperty = new BoundShareTransitionProperty(viewGroup, tileBgId, false);
        mapCreateMapBuilder2.put(new TileFixedBackgroundColorShareTransitionProperty(viewGroup, tileBgId), viewGroup2);
        mapCreateMapBuilder2.put(new TileFixedIconBackgroundColorShareTransitionProperty(viewGroup, R.id.oplus_qs_tile_icon_bg), viewGroup2);
        mapCreateMapBuilder2.put(new TileFixedIconScaleShareTransitionProperty(viewGroup, R.id.left_view), viewGroup2);
        mapCreateMapBuilder2.put(new TileFixedIconScaleShareTransitionProperty(viewGroup, R.id.qs_tile_icon_view), viewGroup2);
        mapCreateMapBuilder2.put(new TileFixedIconScaleShareTransitionProperty(viewGroup, R.id.oplus_qs_tile_icon_bg), viewGroup2);
        mapCreateMapBuilder2.put(new TileFixedIconScaleShareTransitionProperty(viewGroup, R.id.qs_icon), viewGroup2);
        mapCreateMapBuilder2.put(new TileFixedLabelTextFadeShareTransitionProperty(viewGroup, R.id.label_container), viewGroup2);
        mapCreateMapBuilder2.put(new TileFixedRadiusShareTransitionProperty(viewGroup, tileBgId), viewGroup2);
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder2);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController.OnAnimateListener
    public final void onAnimationEnd(boolean z) {
        BaseDeformationAnimationController.OnAnimateListener onAnimateListener = getOnAnimateListener();
        if (onAnimateListener != null) {
            onAnimateListener.onAnimationEnd(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController, com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    public void onFlingStarted(ViewGroup viewGroup, SpanSize spanSize) throws NoSuchFieldException {
        TileFixedBoundShareTransitionProperty next;
        super.onFlingStarted(viewGroup, spanSize);
        Iterator it = getShareTransitionProperties().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            }
            next = it.next();
            ShareTransitionProperty shareTransitionProperty = (ShareTransitionProperty) next;
            if ((shareTransitionProperty instanceof TileFixedBoundShareTransitionProperty) && ((TileFixedBoundShareTransitionProperty) shareTransitionProperty).getSharedElementId() == R.id.oplus_separate_qs_resizeable_tile_container) {
                break;
            }
        }
        TileFixedBoundShareTransitionProperty tileFixedBoundShareTransitionProperty = next instanceof TileFixedBoundShareTransitionProperty ? next : null;
        if (tileFixedBoundShareTransitionProperty != null) {
            tileFixedBoundShareTransitionProperty.setOnAnimateListener(this);
        }
        this.bgBoundTransitionProperty = new BoundShareTransitionProperty(viewGroup, getTileBgId(), false);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController.OnAnimateListener
    public final void onViewHostBoundChanged() {
        BaseDeformationAnimationController.OnAnimateListener onAnimateListener = getOnAnimateListener();
        if (onAnimateListener != null) {
            onAnimateListener.onViewHostBoundChanged();
        }
        ViewGroup currTargetViewHost = getCurrTargetViewHost();
        if (currTargetViewHost != null) {
            this.rectHost.set(0, 0, currTargetViewHost.getWidth(), currTargetViewHost.getHeight());
            BoundShareTransitionProperty boundShareTransitionProperty = this.bgBoundTransitionProperty;
            if (boundShareTransitionProperty != null) {
                boundShareTransitionProperty.setValue(this.rectHost);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController, com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    public void prepare(ViewGroup viewGroup, Map<SpanSize, ? extends ViewGroup> map, Map<SpanSize, Size> map2, boolean z, boolean z2) throws NoSuchFieldException {
        super.prepare(viewGroup, map, map2, z, z2);
        getSortedSizeList().clear();
        final int i = 0;
        final int i2 = 1;
        getSortedSizeList().addAll(CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(map2), ComparisonsKt__ComparisonsKt.compareBy(new Function1() { // from class: com.oplus.systemui.plugins.qs.customize.view.animation.deform.TileDeformationAnimationController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair = (Pair) obj;
                switch (i) {
                    case 0:
                        return Integer.valueOf(((SpanSize) pair.getFirst()).getColSpan());
                    default:
                        return Integer.valueOf(((SpanSize) pair.getFirst()).getRowSpan());
                }
            }
        }, new Function1() { // from class: com.oplus.systemui.plugins.qs.customize.view.animation.deform.TileDeformationAnimationController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair = (Pair) obj;
                switch (i2) {
                    case 0:
                        return Integer.valueOf(((SpanSize) pair.getFirst()).getColSpan());
                    default:
                        return Integer.valueOf(((SpanSize) pair.getFirst()).getRowSpan());
                }
            }
        })));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileDeformationAnimationController-->".concat("[prepare] sortedSizeList = " + getSortedSizeList() + " "));
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    public final void squeezeOrStretch(int i, int i2, int i3) throws NoSuchFieldException {
        ViewGroup currTargetViewHost = getCurrTargetViewHost();
        if (currTargetViewHost != null) {
            ShareTransitionProperty.Companion companion = ShareTransitionProperty.Companion;
            View viewFindViewByIdUseCache = companion.findViewByIdUseCache(currTargetViewHost, R.id.label_container, true);
            View viewFindViewByIdUseCache2 = companion.findViewByIdUseCache(currTargetViewHost, R.id.label_container_two_x_two, true);
            View viewFindViewByIdUseCache3 = companion.findViewByIdUseCache(currTargetViewHost, R.id.left_view, true);
            int height = currTargetViewHost.getHeight();
            Map<SpanSize, Size> allValidSize = getAllValidSize();
            SpanSize spanSize = SIZE1X1_SIZE;
            Size size = allValidSize.get(spanSize);
            int height2 = height - (size != null ? size.getHeight() : 0);
            Map<SpanSize, Size> allValidSize2 = getAllValidSize();
            SpanSize spanSize2 = SIZE2X2_SIZE;
            Size size2 = allValidSize2.get(spanSize2);
            int height3 = size2 != null ? size2.getHeight() : 0;
            Size size3 = getAllValidSize().get(spanSize);
            boolean z = getAllValidSize().containsKey(spanSize2) && ((float) (height2 / (height3 - (size3 != null ? size3.getHeight() : 0)))) >= 0.5f;
            if (viewFindViewByIdUseCache != null) {
                viewFindViewByIdUseCache.setTranslationX(i);
            }
            if (viewFindViewByIdUseCache != null) {
                viewFindViewByIdUseCache.setTranslationY(i2);
            }
            if (viewFindViewByIdUseCache2 != null) {
                viewFindViewByIdUseCache2.setTranslationX(i);
            }
            if (viewFindViewByIdUseCache2 != null) {
                viewFindViewByIdUseCache2.setTranslationY(i2);
            }
            if (viewFindViewByIdUseCache3 != null) {
                viewFindViewByIdUseCache3.setTranslationX(i);
            }
            if (z) {
                if (viewFindViewByIdUseCache3 != null) {
                    viewFindViewByIdUseCache3.setTranslationY(i2 / 2);
                }
            } else if (viewFindViewByIdUseCache3 != null) {
                viewFindViewByIdUseCache3.setTranslationY(i2);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController, com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    public void stop(Function1 function1) throws NoSuchFieldException {
        ViewGroup currTargetViewHost = getCurrTargetViewHost();
        ViewParent parent = currTargetViewHost != null ? currTargetViewHost.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.suppressLayout(false);
        }
        super.stop(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController, com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController
    public void transferFrom(IDeformationAnimationController iDeformationAnimationController, ViewGroup viewGroup, Map<SpanSize, ? extends ViewGroup> map, Map<SpanSize, Size> map2) throws NoSuchFieldException {
        TileFixedBoundShareTransitionProperty next;
        Size size;
        if (iDeformationAnimationController instanceof TileDeformationAnimationController) {
            TileDeformationAnimationController tileDeformationAnimationController = (TileDeformationAnimationController) iDeformationAnimationController;
            ViewGroup currTargetViewHost = tileDeformationAnimationController.getCurrTargetViewHost();
            setCurrTargetViewHost(viewGroup);
            Iterator it = tileDeformationAnimationController.getShareTransitionProperties().iterator();
            while (it.hasNext()) {
                ((ShareTransitionProperty) it.next()).onTransitionEnd(false);
            }
            if (currTargetViewHost != null) {
                resetChildrenFromOverlay(currTargetViewHost);
            }
            getAllSupportHost().clear();
            getAllSupportHost().putAll(map);
            getAllValidSize().clear();
            getAllValidSize().putAll(map2);
            for (Map.Entry<SpanSize, ? extends ViewGroup> entry : map.entrySet()) {
                if (!Intrinsics.areEqual(entry.getValue(), viewGroup) && (size = map2.get(entry.getKey())) != null) {
                    entry.getValue().measure(View.MeasureSpec.makeMeasureSpec(size.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size.getHeight(), 1073741824));
                    entry.getValue().layout(0, 0, size.getWidth(), size.getHeight());
                }
            }
            ViewGroup currTargetViewHost2 = getCurrTargetViewHost();
            ViewParent parent = currTargetViewHost2 != null ? currTargetViewHost2.getParent() : null;
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.suppressLayout(true);
            }
            Set<ShareTransitionProperty> shareTransitionProperties = tileDeformationAnimationController.getShareTransitionProperties();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(shareTransitionProperties, 10));
            Iterator it2 = shareTransitionProperties.iterator();
            while (it2.hasNext()) {
                arrayList.add(((ShareTransitionProperty) it2.next()).moveTo(viewGroup));
            }
            getShareTransitionProperties().clear();
            getShareTransitionProperties().addAll(arrayList);
            Iterator it3 = getShareTransitionProperties().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = 0;
                    break;
                }
                next = it3.next();
                ShareTransitionProperty shareTransitionProperty = (ShareTransitionProperty) next;
                if ((shareTransitionProperty instanceof TileFixedBoundShareTransitionProperty) && ((TileFixedBoundShareTransitionProperty) shareTransitionProperty).getSharedElementId() == R.id.oplus_separate_qs_resizeable_tile_container) {
                    break;
                }
            }
            TileFixedBoundShareTransitionProperty tileFixedBoundShareTransitionProperty = next instanceof TileFixedBoundShareTransitionProperty ? next : null;
            if (tileFixedBoundShareTransitionProperty != null) {
                tileFixedBoundShareTransitionProperty.setOnAnimateListener(this);
            }
            this.bgBoundTransitionProperty = new BoundShareTransitionProperty(viewGroup, getTileBgId(), false);
            ViewGroup currTargetViewHost3 = getCurrTargetViewHost();
            if (currTargetViewHost3 != null) {
                this.rectHost.set(0, 0, currTargetViewHost3.getWidth(), currTargetViewHost3.getHeight());
                BoundShareTransitionProperty boundShareTransitionProperty = this.bgBoundTransitionProperty;
                if (boundShareTransitionProperty != null) {
                    boundShareTransitionProperty.setValue(this.rectHost);
                }
            }
            if (iDeformationAnimationController != this) {
                tileDeformationAnimationController.onAnimationEnd(true);
            }
        }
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
