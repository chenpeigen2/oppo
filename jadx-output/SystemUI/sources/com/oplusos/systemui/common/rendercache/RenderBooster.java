package com.oplusos.systemui.common.rendercache;

import android.os.Trace;
import android.util.ArraySet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RenderBooster {
    private static final String TAG = "RenderBooster";
    public int backupInvalidateType;
    public int invalidateType;
    public boolean isDirty;
    private final Function1 isRenderExpensiveView;
    private final RenderBooster$onAttachStateChangeListener$1 onAttachStateChangeListener;
    private final View targetView;
    public static final Companion Companion = new Companion();
    private static final ArraySet<View> hwCollectExcludedScratch = new ArraySet<>(64);
    private static final ArrayList<View> hwCollectPathScratch = new ArrayList<>(32);
    private static final ArrayList<Object> hwCollectDfsStack = new ArrayList<>(50);
    private static final Object HW_COLLECT_DFS_EXIT_MARKER = new Object();
    private static final ArraySet<View> candidateScratch = new ArraySet<>(16);
    private static final ArrayList<RenderBooster> boosterApplyOrder = new ArrayList<>(8);
    private static int[] boosterDepthScratch = new int[8];
    private static final ArrayList<View> cachedViewNonWeakRef = new ArrayList<>(20);
    private final Set<WeakReference<View>> cachedViews = new LinkedHashSet();
    public boolean onlyScanVisible = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final void access$addBoosterTarget(Companion companion, ViewRootImpl viewRootImpl, RenderBooster renderBooster) {
            ArrayList<WeakReference<RenderBooster>> arrayListBoosterViews = companion.boosterViews(viewRootImpl);
            if (arrayListBoosterViews == null || !arrayListBoosterViews.isEmpty()) {
                int size = arrayListBoosterViews.size();
                int i = 0;
                while (i < size) {
                    WeakReference<RenderBooster> weakReference = arrayListBoosterViews.get(i);
                    i++;
                    if (Intrinsics.areEqual(weakReference.get(), renderBooster)) {
                        return;
                    }
                }
            }
            arrayListBoosterViews.add(new WeakReference<>(renderBooster));
        }

        public static final void access$applyRenderBoosterOnPreDraw(Companion companion, ViewRootImpl viewRootImpl) {
            companion.getClass();
            Object tag = viewRootImpl.getView().getTag(R.id.tag_render_booster_action);
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = tag instanceof ViewTreeObserver.OnPreDrawListener ? (ViewTreeObserver.OnPreDrawListener) tag : null;
            if (companion.boosterViews(viewRootImpl).isEmpty()) {
                viewRootImpl.getView().setTag(R.id.tag_render_booster_action, null);
                if (onPreDrawListener != null) {
                    viewRootImpl.getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
                    return;
                }
                return;
            }
            if (onPreDrawListener != null) {
                return;
            }
            RenderBooster$Companion$applyRenderBoosterOnPreDraw$onPreDrawListener$1 renderBooster$Companion$applyRenderBoosterOnPreDraw$onPreDrawListener$1 = new RenderBooster$Companion$applyRenderBoosterOnPreDraw$onPreDrawListener$1();
            renderBooster$Companion$applyRenderBoosterOnPreDraw$onPreDrawListener$1.$this_applyRenderBoosterOnPreDraw = viewRootImpl;
            VarHandle.storeStoreFence();
            viewRootImpl.getView().getViewTreeObserver().addOnPreDrawListener(renderBooster$Companion$applyRenderBoosterOnPreDraw$onPreDrawListener$1);
            viewRootImpl.getView().setTag(R.id.tag_render_booster_action, renderBooster$Companion$applyRenderBoosterOnPreDraw$onPreDrawListener$1);
        }

        public static void addChildToDfsStack(ViewGroup viewGroup, boolean z) {
            int childCount = viewGroup.getChildCount();
            while (true) {
                childCount--;
                if (-1 >= childCount) {
                    return;
                }
                if (viewGroup.getChildAt(childCount).getVisibility() == 0 || !z) {
                    RenderBooster.hwCollectDfsStack.add(viewGroup.getChildAt(childCount));
                }
            }
        }

        public static boolean canResueCache(int i) {
            return (i & 24) == 0;
        }

        public static final boolean collectHardwareLayerCandidates$isSubtreeBlocker(ArrayList arrayList, List list, View view) {
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (Intrinsics.areEqual(((RenderBooster) obj).getTargetView(), view)) {
                        return true;
                    }
                }
            }
            return (view.getLayerType() == 0 || list.contains(view)) ? false : true;
        }

        public static /* synthetic */ RenderBooster ensureRenderBooster$default(Companion companion, View view, Function1 function1, int i) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            return companion.ensureRenderBooster(view, false, function1);
        }

        public final ArrayList<WeakReference<RenderBooster>> boosterViews(ViewRootImpl viewRootImpl) {
            Object tag = viewRootImpl.getView().getTag(R.id.tag_render_booster_views);
            ArrayList<WeakReference<RenderBooster>> arrayList = tag instanceof ArrayList ? (ArrayList) tag : null;
            if (arrayList != null) {
                return arrayList;
            }
            ArrayList<WeakReference<RenderBooster>> arrayList2 = new ArrayList<>();
            viewRootImpl.getView().setTag(R.id.tag_render_booster_views, arrayList2);
            return arrayList2;
        }

        public final RenderBooster ensureRenderBooster(View view, boolean z, Function1 function1) {
            Object tag = view.getTag(R.id.tag_render_booster_instance);
            RenderBooster renderBooster = tag instanceof RenderBooster ? (RenderBooster) tag : null;
            if (renderBooster != null) {
                return renderBooster;
            }
            RenderBooster renderBooster2 = new RenderBooster(view, function1, z);
            view.setTag(R.id.tag_render_booster_instance, renderBooster2);
            return renderBooster2;
        }

        public final RenderBooster renderBooster(View view) {
            Object tag = view.getTag(R.id.tag_render_booster_instance);
            if (tag instanceof RenderBooster) {
                return (RenderBooster) tag;
            }
            return null;
        }
    }

    public RenderBooster(View view, Function1 function1, boolean z) {
        this.targetView = view;
        this.isRenderExpensiveView = function1;
        RenderBooster$onAttachStateChangeListener$1 renderBooster$onAttachStateChangeListener$1 = new RenderBooster$onAttachStateChangeListener$1();
        renderBooster$onAttachStateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onAttachStateChangeListener = renderBooster$onAttachStateChangeListener$1;
        if (z) {
            view.addOnAttachStateChangeListener(renderBooster$onAttachStateChangeListener$1);
        }
    }

    public static void requestBooster$default(RenderBooster renderBooster, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        renderBooster.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            StringBuilder sb = new StringBuilder("[requestBooster], isBoosted=");
            PromptIconState$$ExternalSyntheticOutline0.m(i, ", type=", " for ", sb, renderBooster.invalidateType != 0);
            sb.append(renderBooster);
            Log.d("SystemUi--Common", "RenderBooster-->".concat(sb.toString()));
        }
        View view = renderBooster.targetView;
        if (!view.isAttachedToWindow()) {
            RenderBooster$requestBooster$$inlined$doOnAttach$1 renderBooster$requestBooster$$inlined$doOnAttach$1 = new RenderBooster$requestBooster$$inlined$doOnAttach$1();
            renderBooster$requestBooster$$inlined$doOnAttach$1.$this_doOnAttach = view;
            renderBooster$requestBooster$$inlined$doOnAttach$1.this$0 = renderBooster;
            renderBooster$requestBooster$$inlined$doOnAttach$1.$type$inlined = i;
            renderBooster$requestBooster$$inlined$doOnAttach$1.$onlyScanVisible$inlined = z;
            VarHandle.storeStoreFence();
            view.addOnAttachStateChangeListener(renderBooster$requestBooster$$inlined$doOnAttach$1);
            return;
        }
        ViewRootImpl viewRootImpl = renderBooster.getTargetView().getViewRootImpl();
        if (viewRootImpl == null) {
            return;
        }
        int invalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon = renderBooster.getInvalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon();
        renderBooster.invalidateType = i | renderBooster.getInvalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon();
        if (renderBooster.getInvalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon() != 0) {
            if (invalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon != 0) {
                Companion.getClass();
                if (Companion.canResueCache(invalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon) == Companion.canResueCache(renderBooster.getInvalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon())) {
                    return;
                }
            }
            renderBooster.onlyScanVisible = z;
            renderBooster.markAncestorsDirty(true);
            Companion companion = Companion;
            Companion.access$applyRenderBoosterOnPreDraw(companion, viewRootImpl);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "RenderBooster-->".concat("[requestBooster] request rebuild boost network from " + renderBooster));
            }
            if (invalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon == 0) {
                Companion.access$addBoosterTarget(companion, viewRootImpl, renderBooster);
            }
            renderBooster.setDirty$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon(true);
        }
    }

    public static void setLayerType(View view, boolean z) {
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setHardwareLayer ", " for ", z);
        sbM.append(view.getClass().getSimpleName());
        sbM.append('@');
        sbM.append(view.hashCode());
        Trace.traceBegin(8L, sbM.toString());
        view.setLayerType(z ? 2 : 0, null);
        Trace.traceEnd(8L);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void apply$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon() {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.rendercache.RenderBooster.apply$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon():void");
    }

    public final int getInvalidateType$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon() {
        return this.invalidateType;
    }

    public final View getTargetView() {
        return this.targetView;
    }

    public final void markAncestorsDirty(boolean z) {
        Object parent = this.targetView.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            RenderBooster renderBooster = Companion.renderBooster(view);
            if (renderBooster != null) {
                renderBooster.isDirty = true;
                if (z) {
                    Iterator<T> it = renderBooster.cachedViews.iterator();
                    while (it.hasNext()) {
                        View view2 = (View) ((WeakReference) it.next()).get();
                        if (view2 != null) {
                            setLayerType(view2, false);
                        }
                    }
                    renderBooster.cachedViews.clear();
                    return;
                }
                return;
            }
            parent = view.getParent();
        }
    }

    public final void requestStop(int i) {
        ViewRootImpl viewRootImpl;
        if (this.invalidateType == 0 || (viewRootImpl = this.targetView.getViewRootImpl()) == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            StringBuilder sb = new StringBuilder("[requestStop]isBoosted=");
            sb.append(this.invalidateType != 0);
            sb.append(",lastType=");
            RectList$$ExternalSyntheticOutline0.m(this.invalidateType, i, ",type=", " for ", sb);
            sb.append(this);
            Log.d("SystemUi--Common", "RenderBooster-->".concat(sb.toString()));
        }
        int i2 = this.invalidateType;
        if (i2 != i && (i2 & i) != 0) {
            this.invalidateType = (~i) & i2;
            Companion companion = Companion;
            companion.getClass();
            if (Companion.canResueCache(i2) == Companion.canResueCache(this.invalidateType)) {
                return;
            }
            Companion.access$applyRenderBoosterOnPreDraw(companion, viewRootImpl);
            this.isDirty = true;
            return;
        }
        if (i == 0 || (i & i2) != 0) {
            Iterator<T> it = this.cachedViews.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    setLayerType(view, false);
                }
            }
            this.cachedViews.clear();
            markAncestorsDirty(false);
            Companion companion2 = Companion;
            ArrayList<WeakReference<RenderBooster>> arrayListBoosterViews = companion2.boosterViews(viewRootImpl);
            RenderBooster$Companion$removeBoosterTarget$1 renderBooster$Companion$removeBoosterTarget$1 = new RenderBooster$Companion$removeBoosterTarget$1();
            renderBooster$Companion$removeBoosterTarget$1.$target = this;
            VarHandle.storeStoreFence();
            arrayListBoosterViews.removeIf(renderBooster$Companion$removeBoosterTarget$1);
            Companion.access$applyRenderBoosterOnPreDraw(companion2, viewRootImpl);
            this.invalidateType = 0;
            this.isDirty = false;
        }
    }

    public final void setDirty$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon(boolean z) {
        this.isDirty = z;
    }

    public String toString() {
        View view = this.targetView;
        return "RenderBooster(" + (view.getClass().getSimpleName() + '@' + view.hashCode() + '[' + view.getWidth() + ',' + view.getHeight() + ']') + ')';
    }
}
