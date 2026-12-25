package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutItemAnimator {
    private DrawModifierNode displayingNode;
    public int firstVisibleIndex;
    private LazyLayoutKeyIndexMap keyIndexMap;
    private final MutableScatterMap keyToItemInfoMap = ScatterMapKt.mutableScatterMapOf();
    private final MutableScatterSet movingAwayKeys = ScatterSetKt.mutableScatterSetOf();
    private final List<LazyLayoutMeasuredItem> movingInFromStartBound = new ArrayList();
    private final List<LazyLayoutMeasuredItem> movingInFromEndBound = new ArrayList();
    private final List<LazyLayoutMeasuredItem> movingAwayToStartBound = new ArrayList();
    private final List<LazyLayoutMeasuredItem> movingAwayToEndBound = new ArrayList();
    private final List<LazyLayoutItemAnimation> disappearingItems = new ArrayList();
    private final Modifier modifier = new DisplayingDisappearingItemsElement(this);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DisplayingDisappearingItemsNode extends Modifier.Node implements DrawModifierNode {
        private LazyLayoutItemAnimator animator;

        public DisplayingDisappearingItemsNode(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        public final DisplayingDisappearingItemsNode copy(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            return new DisplayingDisappearingItemsNode(lazyLayoutItemAnimator);
        }

        @Override // androidx.compose.ui.node.DrawModifierNode
        public void draw(ContentDrawScope contentDrawScope) {
            List list = this.animator.disappearingItems;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                LazyLayoutItemAnimation lazyLayoutItemAnimation = (LazyLayoutItemAnimation) list.get(i);
                GraphicsLayer layer = lazyLayoutItemAnimation.getLayer();
                if (layer != null) {
                    float fM577getFinalOffsetnOccac = (int) (lazyLayoutItemAnimation.m577getFinalOffsetnOccac() >> 32);
                    float fM3274getTopLeftnOccac = fM577getFinalOffsetnOccac - ((int) (layer.m3274getTopLeftnOccac() >> 32));
                    float fM577getFinalOffsetnOccac2 = ((int) (lazyLayoutItemAnimation.m577getFinalOffsetnOccac() & 4294967295L)) - ((int) (layer.m3274getTopLeftnOccac() & 4294967295L));
                    ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(fM3274getTopLeftnOccac, fM577getFinalOffsetnOccac2);
                    try {
                        GraphicsLayerKt.drawLayer(contentDrawScope, layer);
                    } finally {
                        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(-fM3274getTopLeftnOccac, -fM577getFinalOffsetnOccac2);
                    }
                }
            }
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplayingDisappearingItemsNode) && Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsNode) obj).animator);
        }

        public final int hashCode() {
            return this.animator.hashCode();
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onAttach() {
            this.animator.displayingNode = this;
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onDetach() {
            this.animator.reset();
        }

        public final void setAnimator(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            if (Intrinsics.areEqual(this.animator, lazyLayoutItemAnimator) || !getNode().isAttached) {
                return;
            }
            this.animator.reset();
            lazyLayoutItemAnimator.displayingNode = this;
            this.animator = lazyLayoutItemAnimator;
        }

        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.animator + ')';
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ItemInfo {
        private Constraints constraints;
        public int crossAxisOffset;
        public int lane;
        public int layoutMaxOffset;
        public int layoutMinOffset;
        private LazyLayoutItemAnimation[] animations = LazyLayoutItemAnimatorKt.EmptyArray;
        public int span = 1;

        public ItemInfo() {
        }

        public static void updateAnimation$default(ItemInfo itemInfo, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, CoroutineScope coroutineScope, GraphicsContext graphicsContext, int i, int i2) {
            long jMo550getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo550getOffsetBjo55l4(0);
            itemInfo.updateAnimation(lazyLayoutMeasuredItem, coroutineScope, graphicsContext, i, i2, (int) (!lazyLayoutMeasuredItem.isVertical() ? jMo550getOffsetBjo55l4 & 4294967295L : jMo550getOffsetBjo55l4 >> 32));
        }

        public final LazyLayoutItemAnimation[] getAnimations() {
            return this.animations;
        }

        /* renamed from: getConstraints-DWUhwKw, reason: not valid java name */
        public final Constraints m586getConstraintsDWUhwKw() {
            return this.constraints;
        }

        public final int getCrossAxisOffset() {
            return this.crossAxisOffset;
        }

        public final int getLane() {
            return this.lane;
        }

        public final int getLayoutMaxOffset() {
            return this.layoutMaxOffset;
        }

        public final int getLayoutMinOffset() {
            return this.layoutMinOffset;
        }

        public final int getSpan() {
            return this.span;
        }

        /* renamed from: setConstraints-_Sx5XlM, reason: not valid java name */
        public final void m587setConstraints_Sx5XlM(Constraints constraints) {
            this.constraints = constraints;
        }

        public final void setCrossAxisOffset(int i) {
            this.crossAxisOffset = i;
        }

        public final void setLane(int i) {
            this.lane = i;
        }

        public final void setSpan(int i) {
            this.span = i;
        }

        public final void updateAnimation(LazyLayoutMeasuredItem lazyLayoutMeasuredItem, CoroutineScope coroutineScope, GraphicsContext graphicsContext, int i, int i2, int i3) {
            LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr;
            LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr2 = this.animations;
            int length = lazyLayoutItemAnimationArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    this.layoutMinOffset = i;
                    this.layoutMaxOffset = i2;
                    break;
                } else {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation = lazyLayoutItemAnimationArr2[i4];
                    if (lazyLayoutItemAnimation != null && lazyLayoutItemAnimation.isRunningMovingAwayAnimation) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            int placeablesCount = lazyLayoutMeasuredItem.getPlaceablesCount();
            int length2 = this.animations.length;
            while (true) {
                lazyLayoutItemAnimationArr = this.animations;
                if (placeablesCount >= length2) {
                    break;
                }
                LazyLayoutItemAnimation lazyLayoutItemAnimation2 = lazyLayoutItemAnimationArr[placeablesCount];
                if (lazyLayoutItemAnimation2 != null) {
                    lazyLayoutItemAnimation2.release();
                }
                placeablesCount++;
            }
            if (lazyLayoutItemAnimationArr.length != lazyLayoutMeasuredItem.getPlaceablesCount()) {
                this.animations = (LazyLayoutItemAnimation[]) Arrays.copyOf(this.animations, lazyLayoutMeasuredItem.getPlaceablesCount());
            }
            this.constraints = Constraints.m4489boximpl(lazyLayoutMeasuredItem.mo548getConstraintsmsEJaDk());
            this.crossAxisOffset = i3;
            this.lane = lazyLayoutMeasuredItem.getLane();
            this.span = lazyLayoutMeasuredItem.getSpan();
            int placeablesCount2 = lazyLayoutMeasuredItem.getPlaceablesCount();
            for (int i5 = 0; i5 < placeablesCount2; i5++) {
                Object parentData = lazyLayoutMeasuredItem.getParentData(i5);
                LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode = parentData instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) parentData : null;
                LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr3 = this.animations;
                if (lazyLayoutAnimationSpecsNode == null) {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation3 = lazyLayoutItemAnimationArr3[i5];
                    if (lazyLayoutItemAnimation3 != null) {
                        lazyLayoutItemAnimation3.release();
                    }
                    this.animations[i5] = null;
                } else {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation4 = lazyLayoutItemAnimationArr3[i5];
                    if (lazyLayoutItemAnimation4 == null) {
                        LazyLayoutItemAnimator$ItemInfo$$ExternalSyntheticLambda0 lazyLayoutItemAnimator$ItemInfo$$ExternalSyntheticLambda0 = new LazyLayoutItemAnimator$ItemInfo$$ExternalSyntheticLambda0();
                        lazyLayoutItemAnimator$ItemInfo$$ExternalSyntheticLambda0.f$0 = LazyLayoutItemAnimator.this;
                        VarHandle.storeStoreFence();
                        lazyLayoutItemAnimation4 = new LazyLayoutItemAnimation(coroutineScope, graphicsContext, lazyLayoutItemAnimator$ItemInfo$$ExternalSyntheticLambda0);
                        this.animations[i5] = lazyLayoutItemAnimation4;
                    }
                    lazyLayoutItemAnimation4.setFadeInSpec(lazyLayoutAnimationSpecsNode.getFadeInSpec());
                    lazyLayoutItemAnimation4.setPlacementSpec(lazyLayoutAnimationSpecsNode.getPlacementSpec());
                    lazyLayoutItemAnimation4.setFadeOutSpec(lazyLayoutAnimationSpecsNode.getFadeOutSpec());
                }
            }
        }
    }

    public static void initializeAnimation(LazyLayoutMeasuredItem lazyLayoutMeasuredItem, int i, ItemInfo itemInfo) {
        int i2 = 0;
        long jMo550getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo550getOffsetBjo55l4(0);
        long jM4548copyiSbpLlY$default = lazyLayoutMeasuredItem.isVertical() ? IntOffset.m4548copyiSbpLlY$default(0, i, 1, jMo550getOffsetBjo55l4) : IntOffset.m4548copyiSbpLlY$default(i, 0, 2, jMo550getOffsetBjo55l4);
        LazyLayoutItemAnimation[] animations = itemInfo.getAnimations();
        int length = animations.length;
        int i3 = 0;
        while (i2 < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = animations[i2];
            int i4 = i3 + 1;
            if (lazyLayoutItemAnimation != null) {
                lazyLayoutItemAnimation.m583setRawOffsetgyyYBs(IntOffset.m4551plusqkQi6aY(jM4548copyiSbpLlY$default, IntOffset.m4550minusqkQi6aY(lazyLayoutMeasuredItem.mo550getOffsetBjo55l4(i3), jMo550getOffsetBjo55l4)));
            }
            i2++;
            i3 = i4;
        }
    }

    public static int updateAndReturnOffsetFor(int[] iArr, LazyLayoutMeasuredItem lazyLayoutMeasuredItem) {
        int lane = lazyLayoutMeasuredItem.getLane();
        int span = lazyLayoutMeasuredItem.getSpan() + lane;
        int iMax = 0;
        while (lane < span) {
            int mainAxisSizeWithSpacings = lazyLayoutMeasuredItem.getMainAxisSizeWithSpacings() + iArr[lane];
            iArr[lane] = mainAxisSizeWithSpacings;
            iMax = Math.max(iMax, mainAxisSizeWithSpacings);
            lane++;
        }
        return iMax;
    }

    public final LazyLayoutItemAnimation getAnimation(Object obj, int i) {
        LazyLayoutItemAnimation[] animations;
        ItemInfo itemInfo = (ItemInfo) this.keyToItemInfoMap.get(obj);
        if (itemInfo == null || (animations = itemInfo.getAnimations()) == null) {
            return null;
        }
        return animations[i];
    }

    /* renamed from: getMinSizeToFitDisappearingItems-YbymL2g, reason: not valid java name */
    public final long m585getMinSizeToFitDisappearingItemsYbymL2g() {
        long jM4577getZeroYbymL2g = IntSize.Companion.m4577getZeroYbymL2g();
        List<LazyLayoutItemAnimation> list = this.disappearingItems;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = list.get(i);
            GraphicsLayer layer = lazyLayoutItemAnimation.getLayer();
            if (layer != null) {
                jM4577getZeroYbymL2g = (Math.max((int) (jM4577getZeroYbymL2g & 4294967295L), ((int) (lazyLayoutItemAnimation.m580getRawOffsetnOccac() & 4294967295L)) + ((int) (layer.m3272getSizeYbymL2g() & 4294967295L))) & 4294967295L) | (Math.max((int) (jM4577getZeroYbymL2g >> 32), ((int) (lazyLayoutItemAnimation.m580getRawOffsetnOccac() >> 32)) + ((int) (layer.m3272getSizeYbymL2g() >> 32))) << 32);
            }
        }
        return jM4577getZeroYbymL2g;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final void onMeasured(int i, int i2, int i3, List<LazyLayoutMeasuredItem> list, LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap, LazyLayoutMeasuredItemProvider lazyLayoutMeasuredItemProvider, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, CoroutineScope coroutineScope, GraphicsContext graphicsContext) {
        Object obj;
        List<LazyLayoutMeasuredItem> list2;
        int i7;
        int i8;
        int layoutMinOffset;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        long j;
        int i9;
        LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z4;
        long j2;
        int i15;
        List<LazyLayoutMeasuredItem> list3;
        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = this.keyIndexMap;
        this.keyIndexMap = lazyLayoutKeyIndexMap;
        List<LazyLayoutMeasuredItem> list4 = list;
        int size = list4.size();
        int i16 = 0;
        loop0: while (true) {
            if (i16 < size) {
                LazyLayoutMeasuredItem lazyLayoutMeasuredItem = list.get(i16);
                int placeablesCount = lazyLayoutMeasuredItem.getPlaceablesCount();
                for (int i17 = 0; i17 < placeablesCount; i17++) {
                    obj = null;
                    Object parentData = lazyLayoutMeasuredItem.getParentData(i17);
                    if ((parentData instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) parentData : null) != null) {
                        break loop0;
                    }
                }
                i16++;
            } else {
                obj = null;
                if (this.keyToItemInfoMap.isEmpty()) {
                    releaseAnimations();
                    return;
                }
            }
        }
        int i18 = this.firstVisibleIndex;
        LazyLayoutMeasuredItem lazyLayoutMeasuredItem2 = (LazyLayoutMeasuredItem) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        this.firstVisibleIndex = lazyLayoutMeasuredItem2 != null ? lazyLayoutMeasuredItem2.getIndex() : 0;
        long j3 = z ? i & 4294967295L : i << 32;
        boolean z5 = z2 || !z3;
        MutableScatterMap mutableScatterMap = this.keyToItemInfoMap;
        Object[] objArr3 = mutableScatterMap.keys;
        long[] jArr3 = mutableScatterMap.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i19 = 0;
            while (true) {
                long j4 = jArr3[i19];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i20 = 8 - ((~(i19 - length)) >>> 31);
                    int i21 = 0;
                    while (i21 < i20) {
                        if ((j4 & 255) < 128) {
                            i15 = i21;
                            list3 = list4;
                            this.movingAwayKeys.add(objArr3[(i19 << 3) + i21]);
                        } else {
                            i15 = i21;
                            list3 = list4;
                        }
                        j4 >>= 8;
                        i21 = i15 + 1;
                        list4 = list3;
                    }
                    list2 = list4;
                    if (i20 != 8) {
                        break;
                    }
                } else {
                    list2 = list4;
                }
                if (i19 == length) {
                    break;
                }
                i19++;
                list4 = list2;
            }
        } else {
            list2 = list4;
        }
        int size2 = list2.size();
        int i22 = 0;
        while (i22 < size2) {
            LazyLayoutMeasuredItem lazyLayoutMeasuredItem3 = list.get(i22);
            this.movingAwayKeys.remove(lazyLayoutMeasuredItem3.getKey());
            int placeablesCount2 = lazyLayoutMeasuredItem3.getPlaceablesCount();
            int i23 = 0;
            while (true) {
                if (i23 >= placeablesCount2) {
                    i11 = size2;
                    i12 = i22;
                    i13 = i18;
                    removeInfoForKey(lazyLayoutMeasuredItem3.getKey());
                    break;
                }
                Object parentData2 = lazyLayoutMeasuredItem3.getParentData(i23);
                if ((parentData2 instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) parentData2 : obj) != null) {
                    ItemInfo itemInfo = (ItemInfo) this.keyToItemInfoMap.get(lazyLayoutMeasuredItem3.getKey());
                    int index = lazyLayoutKeyIndexMap2 != null ? lazyLayoutKeyIndexMap2.getIndex(lazyLayoutMeasuredItem3.getKey()) : -1;
                    boolean z6 = index == -1 && lazyLayoutKeyIndexMap2 != null;
                    if (itemInfo == null) {
                        ItemInfo itemInfo2 = new ItemInfo();
                        ItemInfo.updateAnimation$default(itemInfo2, lazyLayoutMeasuredItem3, coroutineScope, graphicsContext, i5, i6);
                        i11 = size2;
                        this.keyToItemInfoMap.set(lazyLayoutMeasuredItem3.getKey(), itemInfo2);
                        if (lazyLayoutMeasuredItem3.getIndex() == index || index == -1) {
                            long jMo550getOffsetBjo55l4 = lazyLayoutMeasuredItem3.mo550getOffsetBjo55l4(0);
                            if (lazyLayoutMeasuredItem3.isVertical()) {
                                i12 = i22;
                                j2 = jMo550getOffsetBjo55l4 & 4294967295L;
                            } else {
                                i12 = i22;
                                j2 = jMo550getOffsetBjo55l4 >> 32;
                            }
                            initializeAnimation(lazyLayoutMeasuredItem3, (int) j2, itemInfo2);
                            if (z6) {
                                for (LazyLayoutItemAnimation lazyLayoutItemAnimation : itemInfo2.getAnimations()) {
                                    if (lazyLayoutItemAnimation != null) {
                                        lazyLayoutItemAnimation.animateAppearance();
                                    }
                                }
                            }
                        } else {
                            if (index < i18) {
                                this.movingInFromStartBound.add(lazyLayoutMeasuredItem3);
                            } else {
                                this.movingInFromEndBound.add(lazyLayoutMeasuredItem3);
                            }
                            i12 = i22;
                        }
                    } else {
                        i11 = size2;
                        i12 = i22;
                        if (z5) {
                            ItemInfo.updateAnimation$default(itemInfo, lazyLayoutMeasuredItem3, coroutineScope, graphicsContext, i5, i6);
                            LazyLayoutItemAnimation[] animations = itemInfo.getAnimations();
                            int length2 = animations.length;
                            int i24 = 0;
                            while (i24 < length2) {
                                LazyLayoutItemAnimation lazyLayoutItemAnimation2 = animations[i24];
                                LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr2 = animations;
                                int i25 = length2;
                                if (lazyLayoutItemAnimation2 != null) {
                                    i14 = i18;
                                    z4 = z6;
                                    if (!IntOffset.m4549equalsimpl0(lazyLayoutItemAnimation2.m580getRawOffsetnOccac(), LazyLayoutItemAnimation.Companion.m584getNotInitializednOccac())) {
                                        lazyLayoutItemAnimation2.m583setRawOffsetgyyYBs(IntOffset.m4551plusqkQi6aY(lazyLayoutItemAnimation2.m580getRawOffsetnOccac(), j3));
                                    }
                                } else {
                                    i14 = i18;
                                    z4 = z6;
                                }
                                i24++;
                                animations = lazyLayoutItemAnimationArr2;
                                length2 = i25;
                                i18 = i14;
                                z6 = z4;
                            }
                            i13 = i18;
                            if (z6) {
                                for (LazyLayoutItemAnimation lazyLayoutItemAnimation3 : itemInfo.getAnimations()) {
                                    if (lazyLayoutItemAnimation3 != null) {
                                        if (lazyLayoutItemAnimation3.isDisappearanceAnimationInProgress()) {
                                            this.disappearingItems.remove(lazyLayoutItemAnimation3);
                                            DrawModifierNode drawModifierNode = this.displayingNode;
                                            if (drawModifierNode != null) {
                                                DrawModifierNodeKt.invalidateDraw(drawModifierNode);
                                            }
                                        }
                                        lazyLayoutItemAnimation3.animateAppearance();
                                    }
                                }
                            }
                            startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem3, false);
                        }
                    }
                    i13 = i18;
                } else {
                    i23++;
                }
            }
            i22 = i12 + 1;
            i18 = i13;
            size2 = i11;
        }
        int[] iArr = new int[i4];
        if (z5 && lazyLayoutKeyIndexMap2 != null) {
            if (this.movingInFromStartBound.isEmpty()) {
                i10 = 0;
            } else {
                List<LazyLayoutMeasuredItem> list5 = this.movingInFromStartBound;
                if (list5.size() > 1) {
                    LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1 lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1 = new LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1(2);
                    lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1.$previousKeyToIndexMap$inlined = lazyLayoutKeyIndexMap2;
                    VarHandle.storeStoreFence();
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(list5, lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1);
                }
                List<LazyLayoutMeasuredItem> list6 = this.movingInFromStartBound;
                int size3 = list6.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    LazyLayoutMeasuredItem lazyLayoutMeasuredItem4 = list6.get(i26);
                    int iUpdateAndReturnOffsetFor = i5 - updateAndReturnOffsetFor(iArr, lazyLayoutMeasuredItem4);
                    Object obj2 = this.keyToItemInfoMap.get(lazyLayoutMeasuredItem4.getKey());
                    obj2.getClass();
                    initializeAnimation(lazyLayoutMeasuredItem4, iUpdateAndReturnOffsetFor, (ItemInfo) obj2);
                    startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem4, false);
                }
                i10 = 0;
                ArraysKt___ArraysJvmKt.fill(iArr, 0, 0, i4);
            }
            if (!this.movingInFromEndBound.isEmpty()) {
                List<LazyLayoutMeasuredItem> list7 = this.movingInFromEndBound;
                if (list7.size() > 1) {
                    LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1 lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$12 = new LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1(i10);
                    lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$12.$previousKeyToIndexMap$inlined = lazyLayoutKeyIndexMap2;
                    VarHandle.storeStoreFence();
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(list7, lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$12);
                }
                List<LazyLayoutMeasuredItem> list8 = this.movingInFromEndBound;
                int size4 = list8.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    LazyLayoutMeasuredItem lazyLayoutMeasuredItem5 = list8.get(i27);
                    int iUpdateAndReturnOffsetFor2 = (updateAndReturnOffsetFor(iArr, lazyLayoutMeasuredItem5) + i6) - lazyLayoutMeasuredItem5.getMainAxisSizeWithSpacings();
                    Object obj3 = this.keyToItemInfoMap.get(lazyLayoutMeasuredItem5.getKey());
                    obj3.getClass();
                    initializeAnimation(lazyLayoutMeasuredItem5, iUpdateAndReturnOffsetFor2, (ItemInfo) obj3);
                    startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem5, false);
                }
                ArraysKt___ArraysJvmKt.fill(iArr, 0, 0, i4);
            }
        }
        MutableScatterSet mutableScatterSet = this.movingAwayKeys;
        Object[] objArr4 = mutableScatterSet.elements;
        long[] jArr4 = mutableScatterSet.metadata;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i28 = 0;
            while (true) {
                long j5 = jArr4[i28];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i29 = 8 - ((~(i28 - length3)) >>> 31);
                    int i30 = 0;
                    while (i30 < i29) {
                        if ((j5 & 255) < 128) {
                            Object obj4 = objArr4[(i28 << 3) + i30];
                            jArr2 = jArr4;
                            ItemInfo itemInfo3 = (ItemInfo) this.keyToItemInfoMap.get(obj4);
                            if (itemInfo3 != null) {
                                objArr2 = objArr4;
                                int index2 = lazyLayoutKeyIndexMap.getIndex(obj4);
                                j = j5;
                                itemInfo3.setSpan(Math.min(i4, itemInfo3.getSpan()));
                                itemInfo3.setLane(Math.min(i4 - itemInfo3.getSpan(), itemInfo3.getLane()));
                                if (index2 == -1) {
                                    LazyLayoutItemAnimation[] animations2 = itemInfo3.getAnimations();
                                    int length4 = animations2.length;
                                    int i31 = 0;
                                    boolean z7 = false;
                                    int i32 = 0;
                                    while (i31 < length4) {
                                        ItemInfo itemInfo4 = itemInfo3;
                                        LazyLayoutItemAnimation lazyLayoutItemAnimation4 = animations2[i31];
                                        int i33 = i32 + 1;
                                        if (lazyLayoutItemAnimation4 != null) {
                                            if (lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress()) {
                                                lazyLayoutItemAnimationArr = animations2;
                                            } else if (lazyLayoutItemAnimation4.isDisappearanceAnimationFinished()) {
                                                lazyLayoutItemAnimation4.release();
                                                itemInfo4.getAnimations()[i32] = obj;
                                                lazyLayoutItemAnimationArr = animations2;
                                                this.disappearingItems.remove(lazyLayoutItemAnimation4);
                                                DrawModifierNode drawModifierNode2 = this.displayingNode;
                                                if (drawModifierNode2 != null) {
                                                    DrawModifierNodeKt.invalidateDraw(drawModifierNode2);
                                                }
                                            } else {
                                                lazyLayoutItemAnimationArr = animations2;
                                                if (lazyLayoutItemAnimation4.getLayer() != null) {
                                                    lazyLayoutItemAnimation4.animateDisappearance();
                                                }
                                                if (lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress()) {
                                                    this.disappearingItems.add(lazyLayoutItemAnimation4);
                                                    DrawModifierNode drawModifierNode3 = this.displayingNode;
                                                    if (drawModifierNode3 != null) {
                                                        DrawModifierNodeKt.invalidateDraw(drawModifierNode3);
                                                    }
                                                } else {
                                                    lazyLayoutItemAnimation4.release();
                                                    itemInfo4.getAnimations()[i32] = obj;
                                                }
                                            }
                                            z7 = true;
                                        } else {
                                            lazyLayoutItemAnimationArr = animations2;
                                        }
                                        i31++;
                                        itemInfo3 = itemInfo4;
                                        i32 = i33;
                                        animations2 = lazyLayoutItemAnimationArr;
                                    }
                                    if (!z7) {
                                        removeInfoForKey(obj4);
                                    }
                                } else {
                                    Constraints constraintsM586getConstraintsDWUhwKw = itemInfo3.m586getConstraintsDWUhwKw();
                                    constraintsM586getConstraintsDWUhwKw.getClass();
                                    LazyLayoutMeasuredItem lazyLayoutMeasuredItemMo551getAndMeasurehBUhpc = lazyLayoutMeasuredItemProvider.mo551getAndMeasurehBUhpc(index2, itemInfo3.getLane(), itemInfo3.getSpan(), constraintsM586getConstraintsDWUhwKw.value);
                                    lazyLayoutMeasuredItemMo551getAndMeasurehBUhpc.setNonScrollableItem(true);
                                    LazyLayoutItemAnimation[] animations3 = itemInfo3.getAnimations();
                                    int length5 = animations3.length;
                                    int i34 = 0;
                                    while (true) {
                                        if (i34 < length5) {
                                            LazyLayoutItemAnimation lazyLayoutItemAnimation5 = animations3[i34];
                                            int i35 = i34;
                                            if (lazyLayoutItemAnimation5 != null) {
                                                boolean zIsPlacementAnimationInProgress = lazyLayoutItemAnimation5.isPlacementAnimationInProgress();
                                                i9 = length5;
                                                if (zIsPlacementAnimationInProgress) {
                                                    break;
                                                }
                                            } else {
                                                i9 = length5;
                                            }
                                            i34 = i35 + 1;
                                            length5 = i9;
                                        } else if (lazyLayoutKeyIndexMap2 == null || index2 != lazyLayoutKeyIndexMap2.getIndex(obj4)) {
                                            break;
                                        } else {
                                            removeInfoForKey(obj4);
                                        }
                                    }
                                    itemInfo3.updateAnimation(lazyLayoutMeasuredItemMo551getAndMeasurehBUhpc, coroutineScope, graphicsContext, i5, i6, itemInfo3.getCrossAxisOffset());
                                    if (index2 < this.firstVisibleIndex) {
                                        this.movingAwayToStartBound.add(lazyLayoutMeasuredItemMo551getAndMeasurehBUhpc);
                                    } else {
                                        this.movingAwayToEndBound.add(lazyLayoutMeasuredItemMo551getAndMeasurehBUhpc);
                                    }
                                }
                            }
                            j5 = j >> 8;
                            i30++;
                            jArr4 = jArr2;
                            objArr4 = objArr2;
                        } else {
                            jArr2 = jArr4;
                        }
                        objArr2 = objArr4;
                        j = j5;
                        j5 = j >> 8;
                        i30++;
                        jArr4 = jArr2;
                        objArr4 = objArr2;
                    }
                    jArr = jArr4;
                    objArr = objArr4;
                    if (i29 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    objArr = objArr4;
                }
                if (i28 == length3) {
                    break;
                }
                i28++;
                jArr4 = jArr;
                objArr4 = objArr;
            }
        }
        if (this.movingAwayToStartBound.isEmpty()) {
            i7 = i2;
            i8 = i3;
        } else {
            List<LazyLayoutMeasuredItem> list9 = this.movingAwayToStartBound;
            if (list9.size() > 1) {
                LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1 lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$13 = new LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1(3);
                lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$13.$previousKeyToIndexMap$inlined = lazyLayoutKeyIndexMap;
                VarHandle.storeStoreFence();
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list9, lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$13);
            }
            List<LazyLayoutMeasuredItem> list10 = this.movingAwayToStartBound;
            int size5 = list10.size();
            for (int i36 = 0; i36 < size5; i36++) {
                LazyLayoutMeasuredItem lazyLayoutMeasuredItem6 = list10.get(i36);
                Object obj5 = this.keyToItemInfoMap.get(lazyLayoutMeasuredItem6.getKey());
                obj5.getClass();
                ItemInfo itemInfo5 = (ItemInfo) obj5;
                int iUpdateAndReturnOffsetFor3 = updateAndReturnOffsetFor(iArr, lazyLayoutMeasuredItem6);
                if (z2) {
                    LazyLayoutMeasuredItem lazyLayoutMeasuredItem7 = (LazyLayoutMeasuredItem) CollectionsKt___CollectionsKt.first((List) list);
                    long jMo550getOffsetBjo55l42 = lazyLayoutMeasuredItem7.mo550getOffsetBjo55l4(0);
                    layoutMinOffset = (int) (lazyLayoutMeasuredItem7.isVertical() ? jMo550getOffsetBjo55l42 & 4294967295L : jMo550getOffsetBjo55l42 >> 32);
                } else {
                    layoutMinOffset = itemInfo5.getLayoutMinOffset();
                }
                lazyLayoutMeasuredItem6.position(layoutMinOffset - iUpdateAndReturnOffsetFor3, itemInfo5.getCrossAxisOffset(), i2, i3);
                if (z5) {
                    startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem6, true);
                }
            }
            i7 = i2;
            i8 = i3;
            ArraysKt___ArraysJvmKt.fill(iArr, 0, 0, i4);
        }
        if (!this.movingAwayToEndBound.isEmpty()) {
            List<LazyLayoutMeasuredItem> list11 = this.movingAwayToEndBound;
            if (list11.size() > 1) {
                LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1 lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$14 = new LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1(1);
                lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$14.$previousKeyToIndexMap$inlined = lazyLayoutKeyIndexMap;
                VarHandle.storeStoreFence();
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list11, lazyLayoutItemAnimator$onMeasured$$inlined$sortBy$14);
            }
            List<LazyLayoutMeasuredItem> list12 = this.movingAwayToEndBound;
            int size6 = list12.size();
            for (int i37 = 0; i37 < size6; i37++) {
                LazyLayoutMeasuredItem lazyLayoutMeasuredItem8 = list12.get(i37);
                Object obj6 = this.keyToItemInfoMap.get(lazyLayoutMeasuredItem8.getKey());
                obj6.getClass();
                ItemInfo itemInfo6 = (ItemInfo) obj6;
                lazyLayoutMeasuredItem8.position((itemInfo6.getLayoutMaxOffset() - lazyLayoutMeasuredItem8.getMainAxisSizeWithSpacings()) + updateAndReturnOffsetFor(iArr, lazyLayoutMeasuredItem8), itemInfo6.getCrossAxisOffset(), i7, i8);
                if (z5) {
                    startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem8, true);
                }
            }
        }
        List<LazyLayoutMeasuredItem> list13 = this.movingAwayToStartBound;
        CollectionsKt___CollectionsJvmKt.reverse(list13);
        list.addAll(0, list13);
        list.addAll(this.movingAwayToEndBound);
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void releaseAnimations() {
        /*
            r14 = this;
            androidx.collection.MutableScatterMap r0 = r14.keyToItemInfoMap
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L63
            androidx.collection.MutableScatterMap r0 = r14.keyToItemInfoMap
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L5e
            r3 = 0
            r4 = r3
        L15:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L59
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2f:
            if (r9 >= r7) goto L57
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L53
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r10 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r10
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r10 = r10.getAnimations()
            int r11 = r10.length
            r12 = r3
        L47:
            if (r12 >= r11) goto L53
            r13 = r10[r12]
            if (r13 == 0) goto L50
            r13.release()
        L50:
            int r12 = r12 + 1
            goto L47
        L53:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2f
        L57:
            if (r7 != r8) goto L5e
        L59:
            if (r4 == r2) goto L5e
            int r4 = r4 + 1
            goto L15
        L5e:
            androidx.collection.MutableScatterMap r14 = r14.keyToItemInfoMap
            r14.clear()
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.releaseAnimations():void");
    }

    public final void removeInfoForKey(Object obj) {
        LazyLayoutItemAnimation[] animations;
        ItemInfo itemInfo = (ItemInfo) this.keyToItemInfoMap.remove(obj);
        if (itemInfo == null || (animations = itemInfo.getAnimations()) == null) {
            return;
        }
        for (LazyLayoutItemAnimation lazyLayoutItemAnimation : animations) {
            if (lazyLayoutItemAnimation != null) {
                lazyLayoutItemAnimation.release();
            }
        }
    }

    public final void reset() {
        releaseAnimations();
        this.keyIndexMap = null;
        this.firstVisibleIndex = -1;
    }

    public final void startPlacementAnimationsIfNeeded(LazyLayoutMeasuredItem lazyLayoutMeasuredItem, boolean z) {
        Object obj = this.keyToItemInfoMap.get(lazyLayoutMeasuredItem.getKey());
        obj.getClass();
        LazyLayoutItemAnimation[] animations = ((ItemInfo) obj).getAnimations();
        int length = animations.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = animations[i];
            int i3 = i2 + 1;
            if (lazyLayoutItemAnimation != null) {
                long jMo550getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo550getOffsetBjo55l4(i2);
                long jM580getRawOffsetnOccac = lazyLayoutItemAnimation.m580getRawOffsetnOccac();
                if (!IntOffset.m4549equalsimpl0(jM580getRawOffsetnOccac, LazyLayoutItemAnimation.Companion.m584getNotInitializednOccac()) && !IntOffset.m4549equalsimpl0(jM580getRawOffsetnOccac, jMo550getOffsetBjo55l4)) {
                    lazyLayoutItemAnimation.m576animatePlacementDeltaar5cAso(IntOffset.m4550minusqkQi6aY(jMo550getOffsetBjo55l4, jM580getRawOffsetnOccac), z);
                }
                lazyLayoutItemAnimation.m583setRawOffsetgyyYBs(jMo550getOffsetBjo55l4);
            }
            i++;
            i2 = i3;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DisplayingDisappearingItemsElement extends ModifierNodeElement {
        private final LazyLayoutItemAnimator animator;

        public DisplayingDisappearingItemsElement(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
            return super.all(function1);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
            return super.any(function1);
        }

        public final DisplayingDisappearingItemsElement copy(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            return new DisplayingDisappearingItemsElement(lazyLayoutItemAnimator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public DisplayingDisappearingItemsNode create() {
            return new DisplayingDisappearingItemsNode(this.animator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplayingDisappearingItemsElement) && Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsElement) obj).animator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
            return super.foldIn(obj, function2);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
            return super.foldOut(obj, function2);
        }

        public final int hashCode() {
            return this.animator.hashCode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void inspectableProperties(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("DisplayingDisappearingItemsElement");
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
            return super.then(modifier);
        }

        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void update(DisplayingDisappearingItemsNode displayingDisappearingItemsNode) {
            displayingDisappearingItemsNode.setAnimator(this.animator);
        }
    }
}
