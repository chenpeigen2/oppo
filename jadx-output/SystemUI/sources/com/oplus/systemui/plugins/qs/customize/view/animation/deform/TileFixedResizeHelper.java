package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import android.util.Log;
import android.util.Size;
import android.view.GhostView;
import android.view.View;
import android.view.ViewGroup;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.coui.appcompat.animation.COUISpringDragHelper;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.callback.IFixedResizeHelperCallback;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout$fixedResizeHelperCallback$1;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TileFixedResizeHelper {
    public static final Companion Companion = new Companion();
    private static final SpanSize SIZE_1X1;
    private static final SpanSize SIZE_2X1;
    private static final String TAG = "TileResizeHelper";
    private IDeformationAnimationController animationController;
    private final ViewGroup cellHostView;
    public ViewGroup currHostView;
    private SpanSize currentFromSize;
    private final IFixedResizeHelperCallback resizeCallback;
    private final Lazy computeResult$delegate = LazyKt__LazyJVMKt.lazy(new TileFixedResizeHelper$$ExternalSyntheticLambda0());
    private final Map<SpanSize, Size> validSizeMap = new LinkedHashMap();
    private final Map<SpanSize, ViewGroup> allSupportHost = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final SpanSize getSIZE_1X1() {
            return TileFixedResizeHelper.SIZE_1X1;
        }

        public final SpanSize getSIZE_2X1() {
            return TileFixedResizeHelper.SIZE_2X1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.animation.deform.TileFixedResizeHelper$sizeTransform$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements BaseDeformationAnimationController.OnAnimateListener {
        public /* synthetic */ ViewGroup $currHostView;
        public /* synthetic */ Function1 $onAnimationEnd;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ TileFixedResizeHelper this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController.OnAnimateListener
        public final void onAnimationEnd(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    TileFixedResizeHelper tileFixedResizeHelper = this.this$0;
                    Function1 function1 = this.$onAnimationEnd;
                    if (function1 != null) {
                        if (z) {
                            tileFixedResizeHelper.onEnd();
                        }
                        function1.invoke(Boolean.valueOf(z));
                        break;
                    } else {
                        tileFixedResizeHelper.onEnd();
                        break;
                    }
                default:
                    Function1 function12 = this.$onAnimationEnd;
                    TileFixedResizeHelper tileFixedResizeHelper2 = this.this$0;
                    ViewGroup viewGroup = tileFixedResizeHelper2.currHostView;
                    if (viewGroup == null) {
                        viewGroup = null;
                    }
                    LogUtil.i$default(LogUtil.TAG_QS, TileFixedResizeHelper.TAG, "currentHostView: " + viewGroup + " continueAnimation onAnimationEnd", null, 8);
                    if (function12 != null) {
                        if (z) {
                            tileFixedResizeHelper2.onEnd();
                        }
                        function12.invoke(Boolean.valueOf(z));
                        break;
                    } else {
                        tileFixedResizeHelper2.onEnd();
                        break;
                    }
            }
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController.OnAnimateListener
        public final void onViewHostBoundChanged() {
            switch (this.$r8$classId) {
                case 0:
                    TileFixedResizeHelper tileFixedResizeHelper = this.this$0;
                    int width = this.$currHostView.getWidth();
                    this.$currHostView.getHeight();
                    TileFixedResizeHelper.access$onSizeChange(tileFixedResizeHelper, width);
                    break;
                default:
                    TileFixedResizeHelper tileFixedResizeHelper2 = this.this$0;
                    int width2 = this.$currHostView.getWidth();
                    this.$currHostView.getHeight();
                    TileFixedResizeHelper.access$onSizeChange(tileFixedResizeHelper2, width2);
                    break;
            }
        }
    }

    public static Unit $r8$lambda$IWd2vk266DBTmker7k6HA96cyPQ(TileFixedResizeHelper tileFixedResizeHelper, ViewGroup viewGroup) {
        ViewGroup viewGroup2 = tileFixedResizeHelper.currHostView;
        if (viewGroup2 == null) {
            viewGroup2 = null;
        }
        if (!Intrinsics.areEqual(viewGroup, viewGroup2)) {
            ((DeformationFrameLayout$fixedResizeHelperCallback$1) tileFixedResizeHelper.resizeCallback).recycle(viewGroup);
        }
        return Unit.INSTANCE;
    }

    static {
        SpanCache spanCache = SpanCache.INSTANCE;
        SIZE_1X1 = spanCache.spanSize(1, 1);
        SIZE_2X1 = spanCache.spanSize(2, 1);
    }

    public TileFixedResizeHelper(ViewGroup viewGroup, IFixedResizeHelperCallback iFixedResizeHelperCallback) {
        this.cellHostView = viewGroup;
        this.resizeCallback = iFixedResizeHelperCallback;
    }

    public static final void access$onSizeChange(TileFixedResizeHelper tileFixedResizeHelper, int i) {
        IFixedResizeHelperCallback iFixedResizeHelperCallback = tileFixedResizeHelper.resizeCallback;
        float width = ((tileFixedResizeHelper.validSizeMap.get(SIZE_2X1) != null ? r1.getWidth() : 0) - i) / 2.0f;
        if (tileFixedResizeHelper.cellHostView.isLayoutRtl()) {
            width = (tileFixedResizeHelper.cellHostView.getWidth() - tileFixedResizeHelper.cellHostView.getMeasuredWidth()) - width;
        }
        ((DeformationFrameLayout$fixedResizeHelperCallback$1) iFixedResizeHelperCallback).setRemoveIconTranslationX(width);
        ViewGroup viewGroup = tileFixedResizeHelper.currHostView;
        if (viewGroup == null) {
            viewGroup = null;
        }
        if (viewGroup.getParent() == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "TileResizeHelper-->onSizeChange  currHostView.parent == null ");
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = tileFixedResizeHelper.currHostView;
        ViewGroup viewGroup3 = (ViewGroup) (viewGroup2 != null ? viewGroup2 : null).getParent();
        if (GhostView.getGhost(viewGroup3) != null) {
            viewGroup3.invalidate();
        }
    }

    private final IDeformationAnimationController.ComputeResult getComputeResult() {
        return (IDeformationAnimationController.ComputeResult) this.computeResult$delegate.getValue();
    }

    private final void setStableSizeList(Map<SpanSize, Size> map) {
        this.validSizeMap.clear();
        this.validSizeMap.putAll(map);
        Collection<Size> collectionValues = map.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        for (Size size : collectionValues) {
            arrayList.add(new COUISpringDragHelper.Vec2(size.getWidth(), size.getHeight()));
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileResizeHelper-->".concat("setValidSize -- " + arrayList));
        }
    }

    public final void continueAnimation(IDeformationAnimationController iDeformationAnimationController, ViewGroup viewGroup, Map<SpanSize, Size> map, Function1 function1) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "continueAnimation controller:" + iDeformationAnimationController + ",  targetHostView:" + viewGroup, null, 8);
        int i = 1;
        ((DeformationFrameLayout$fixedResizeHelperCallback$1) this.resizeCallback).setDeforming(true);
        this.currHostView = viewGroup;
        this.allSupportHost.clear();
        setStableSizeList(map);
        Iterator<Map.Entry<SpanSize, Size>> it = this.validSizeMap.entrySet().iterator();
        while (it.hasNext()) {
            SpanSize key = it.next().getKey();
            View innerViewAttachedData = ((DeformationFrameLayout$fixedResizeHelperCallback$1) this.resizeCallback).getInnerViewAttachedData(key);
            ViewGroup viewGroup2 = innerViewAttachedData instanceof ViewGroup ? (ViewGroup) innerViewAttachedData : null;
            if (viewGroup2 != null) {
                this.allSupportHost.put(key, viewGroup2);
            }
        }
        IDeformationAnimationController iDeformationAnimationController2 = this.animationController;
        if (iDeformationAnimationController2 == null) {
            LogUtil.e$default(LogUtil.TAG_QS, TAG, "continueAnimation failed: animationController is null", null, 8);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileResizeHelper-->continueAnimation ");
        }
        iDeformationAnimationController2.transferFrom(iDeformationAnimationController, viewGroup, this.allSupportHost, this.validSizeMap);
        BaseDeformationAnimationController baseDeformationAnimationController = iDeformationAnimationController2 instanceof BaseDeformationAnimationController ? (BaseDeformationAnimationController) iDeformationAnimationController2 : null;
        if (baseDeformationAnimationController != null) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(i);
            anonymousClass3.this$0 = this;
            anonymousClass3.$currHostView = viewGroup;
            anonymousClass3.$onAnimationEnd = function1;
            VarHandle.storeStoreFence();
            baseDeformationAnimationController.setOnAnimateListener(anonymousClass3);
        }
    }

    public final IDeformationAnimationController getAnimationController() {
        return this.animationController;
    }

    public final void onEnd() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            ViewGroup viewGroup = this.currHostView;
            if (viewGroup == null) {
                viewGroup = null;
            }
            Log.d("SystemUi--QuickSettings", "TileResizeHelper-->".concat("[onEnd] currHostView=" + viewGroup));
        }
        this.cellHostView.suppressLayout(false);
        this.cellHostView.setElevation(0.0f);
        IDeformationAnimationController iDeformationAnimationController = this.animationController;
        if (iDeformationAnimationController != null) {
            TileFixedResizeHelper$$ExternalSyntheticLambda1 tileFixedResizeHelper$$ExternalSyntheticLambda1 = new TileFixedResizeHelper$$ExternalSyntheticLambda1();
            tileFixedResizeHelper$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            iDeformationAnimationController.stop(tileFixedResizeHelper$$ExternalSyntheticLambda1);
        }
        ((DeformationFrameLayout$fixedResizeHelperCallback$1) this.resizeCallback).setRemoveIconTranslationX(0.0f);
        IDeformationAnimationController iDeformationAnimationController2 = this.animationController;
        BaseDeformationAnimationController baseDeformationAnimationController = iDeformationAnimationController2 instanceof BaseDeformationAnimationController ? (BaseDeformationAnimationController) iDeformationAnimationController2 : null;
        if (baseDeformationAnimationController != null) {
            baseDeformationAnimationController.setOnAnimateListener(null);
        }
        this.allSupportHost.clear();
        this.validSizeMap.clear();
        ((DeformationFrameLayout$fixedResizeHelperCallback$1) this.resizeCallback).setDeforming(false);
    }

    public final void setAnimationController(IDeformationAnimationController iDeformationAnimationController) {
        this.animationController = iDeformationAnimationController;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void sizeTransform(ViewGroup viewGroup, SpanSize spanSize, SpanSize spanSize2, Map<SpanSize, Size> map, Function1 function1) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileResizeHelper-->".concat("sizeTransform transferFrom controller :" + this.animationController + ", currHostView:" + viewGroup));
        }
        this.currentFromSize = spanSize;
        ((DeformationFrameLayout$fixedResizeHelperCallback$1) this.resizeCallback).setDeforming(true);
        this.currHostView = viewGroup;
        this.allSupportHost.clear();
        setStableSizeList(map);
        IDeformationAnimationController iDeformationAnimationController = this.animationController;
        if (iDeformationAnimationController != null) {
            Map<SpanSize, Size> map2 = this.validSizeMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
            Iterator<T> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ViewGroup viewGroup2 = (ViewGroup) ((DeformationFrameLayout$fixedResizeHelperCallback$1) this.resizeCallback).getInnerViewAttachedData((SpanSize) entry.getKey());
                this.allSupportHost.put(entry.getKey(), viewGroup2);
                linkedHashMap.put(key, viewGroup2);
            }
            iDeformationAnimationController.prepare(viewGroup, linkedHashMap, this.validSizeMap, viewGroup.isLayoutRtl(), false);
        }
        this.cellHostView.setElevation(1.0f);
        this.cellHostView.suppressLayout(true);
        IDeformationAnimationController iDeformationAnimationController2 = this.animationController;
        BaseDeformationAnimationController baseDeformationAnimationController = iDeformationAnimationController2 instanceof BaseDeformationAnimationController ? (BaseDeformationAnimationController) iDeformationAnimationController2 : null;
        if (baseDeformationAnimationController != null) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
            anonymousClass3.this$0 = this;
            anonymousClass3.$currHostView = viewGroup;
            anonymousClass3.$onAnimationEnd = function1;
            VarHandle.storeStoreFence();
            baseDeformationAnimationController.setOnAnimateListener(anonymousClass3);
        }
        IDeformationAnimationController iDeformationAnimationController3 = this.animationController;
        if (iDeformationAnimationController3 != null) {
            getComputeResult().reset();
            IDeformationAnimationController.ComputeResult computeResult = getComputeResult();
            computeResult.setStartHost(this.allSupportHost.get(spanSize));
            computeResult.setEndHost(this.allSupportHost.get(spanSize2));
            computeResult.setXProgressFromCurr(0.0f);
            computeResult.setYProgressFromCurr(0.0f);
            computeResult.setXProgress(0.0f);
            computeResult.setYProgress(0.0f);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sb = new StringBuilder("TileResizeHelper-->");
                ViewGroup startHost = computeResult.getStartHost();
                String strSimpleNameAndHash = startHost != null ? ShareTransitionProperty.Companion.simpleNameAndHash(startHost) : null;
                ViewGroup endHost = computeResult.getEndHost();
                ExifInterface$$ExternalSyntheticOutline1.m(sb, CarZone$$ExternalSyntheticOutline0.m("updateComputeResult FrameData[start=", strSimpleNameAndHash, ", end=", endHost != null ? ShareTransitionProperty.Companion.simpleNameAndHash(endHost) : null, "]"), "SystemUi--QuickSettings");
            }
            iDeformationAnimationController3.updateFrame(getComputeResult());
        }
    }
}
