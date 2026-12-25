package com.coui.animatekit.progressive.internal;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.coui.animatekit.progressive.ProgressiveRegistration;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.GroupingKt__GroupingJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressiveParameterSnapshot {
    public static final Companion Companion = new Companion();
    public long lastIndexScanUptimeMs;
    private final Function0 logEnabled;
    public int triggerIndex;
    private View triggerView;
    private final IdentityHashMap<View, Integer> indexByView = new IdentityHashMap<>();
    private final IdentityHashMap<View, View> memberToPrimary = new IdentityHashMap<>();
    private final LinkedHashMap<Integer, List<View>> tempRowBuckets = new LinkedHashMap<>();
    private final int[] screenLocTmp = new int[2];
    private final IdentityHashMap<View, Integer> probeBaselineY = new IdentityHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ProgressiveParameterSnapshot(Function0 function0) {
        this.logEnabled = function0;
    }

    public final void addGroup(View view, View... viewArr) {
        for (View view2 : viewArr) {
            if (view2 != view) {
                this.memberToPrimary.put(view2, view);
            }
        }
    }

    public final void buildAtDown(Collection<? extends View> collection, Float f) {
        Object next;
        View view;
        Resources resources;
        DisplayMetrics displayMetrics;
        this.indexByView.clear();
        this.triggerView = null;
        this.triggerIndex = 0;
        int iGroupViewsByRowIndexFromScreenCenterY = ProgressiveRegistration.INSTANCE.groupViewsByRowIndexFromScreenCenterY(collection, this.tempRowBuckets, this.memberToPrimary, f);
        for (Map.Entry<Integer, List<View>> entry : this.tempRowBuckets.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Iterator<T> it = entry.getValue().iterator();
            while (it.hasNext()) {
                this.indexByView.put((View) it.next(), Integer.valueOf(iIntValue));
            }
        }
        if (f != null) {
            float fFloatValue = f.floatValue();
            Collection<? extends View> collection2 = collection;
            View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull(collection2);
            if (view2 == null || (resources = view2.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                view = null;
            } else {
                float f2 = displayMetrics.heightPixels;
                float f3 = Float.MAX_VALUE;
                view = null;
                View view3 = null;
                float f4 = Float.MAX_VALUE;
                for (View view4 : collection2) {
                    if (view4.getWidth() > 0 && view4.getHeight() > 0) {
                        view4.getLocationOnScreen(this.screenLocTmp);
                        float f5 = this.screenLocTmp[1];
                        float height = view4.getHeight() + f5;
                        if (height > 0.0f && f5 < f2) {
                            float fAbs = Math.abs(f5 - fFloatValue);
                            if (f5 > fFloatValue || fFloatValue > height) {
                                if (fAbs < f3) {
                                    view3 = view4;
                                    f3 = fAbs;
                                }
                            } else if (fAbs < f4) {
                                view = view4;
                                f4 = fAbs;
                            }
                        }
                    }
                }
                if (view == null) {
                    view = view3;
                }
            }
            if (view != null) {
                View view5 = this.memberToPrimary.get(view);
                if (view5 != null) {
                    view = view5;
                }
                this.triggerView = view;
            }
        }
        View view6 = this.triggerView;
        this.triggerIndex = view6 != null ? parameterIndexOf(view6, iGroupViewsByRowIndexFromScreenCenterY) : iGroupViewsByRowIndexFromScreenCenterY;
        this.probeBaselineY.clear();
        if (!this.tempRowBuckets.isEmpty()) {
            List listSorted = CollectionsKt___CollectionsKt.sorted(this.tempRowBuckets.keySet());
            int size = listSorted.size() - 1;
            int i = Integer.MIN_VALUE;
            for (int i2 = 0; i2 < 5; i2++) {
                int iIntValue2 = ((Number) listSorted.get(size <= 0 ? 0 : (size * i2) / 4)).intValue();
                if (iIntValue2 != i) {
                    List<View> list = this.tempRowBuckets.get(Integer.valueOf(iIntValue2));
                    if (list != null) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((View) next).getHeight() > 0) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        View view7 = (View) next;
                        if (view7 != null) {
                            view7.getLocationOnScreen(this.screenLocTmp);
                            this.probeBaselineY.put(view7, Integer.valueOf(this.screenLocTmp[1]));
                        }
                    }
                    i = iIntValue2;
                }
            }
        }
        if (((Boolean) this.logEnabled.invoke()).booleanValue()) {
            Collection<Integer> collectionValues = this.indexByView.values();
            ProgressiveParameterSnapshot$buildAtDown$$inlined$groupingBy$1 progressiveParameterSnapshot$buildAtDown$$inlined$groupingBy$1 = new ProgressiveParameterSnapshot$buildAtDown$$inlined$groupingBy$1();
            progressiveParameterSnapshot$buildAtDown$$inlined$groupingBy$1.$this_groupingBy = collectionValues;
            VarHandle.storeStoreFence();
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.sortedWith(GroupingKt__GroupingJVMKt.eachCount(progressiveParameterSnapshot$buildAtDown$$inlined$groupingBy$1).entrySet(), new ProgressiveParameterSnapshot$buildAtDown$$inlined$sortedBy$1()), ",", null, null, new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveParameterSnapshot$buildAtDown$indexSummary$3
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(Map.Entry<Integer, Integer> entry2) {
                    return entry2.getKey() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + entry2.getValue();
                }
            }, 30);
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            int size2 = collection.size();
            int size3 = this.indexByView.size();
            int i3 = this.triggerIndex;
            View view8 = this.triggerView;
            String strViewTag = view8 != null ? progressiveDebugLog.viewTag(view8) : null;
            int size4 = this.memberToPrimary.size();
            int size5 = this.probeBaselineY.size();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("buildAtDown views=", size2, size3, " indices=", " triggerIndex=");
            BluetoothUtils$$ExternalSyntheticOutline0.m(i3, " trigger=", strViewTag, " groupedTrigger=", sbM);
            sbM.append(iGroupViewsByRowIndexFromScreenCenterY);
            sbM.append(" touchY=");
            sbM.append(f);
            sbM.append(" groups=");
            BluetoothUtils$$ExternalSyntheticOutline0.m(size4, " indexDist=[", strJoinToString$default, "] probes=", sbM);
            sbM.append(size5);
            progressiveDebugLog.d(true, sbM.toString());
        }
    }

    public final void clear() {
        this.indexByView.clear();
        this.triggerView = null;
        this.triggerIndex = 0;
        this.probeBaselineY.clear();
        this.lastIndexScanUptimeMs = 0L;
    }

    public final int currentTriggerIndex() {
        View view = this.triggerView;
        int i = this.triggerIndex;
        return view != null ? parameterIndexOf(view, i) : i;
    }

    public final IdentityHashMap<View, Integer> getIndexByView() {
        return this.indexByView;
    }

    public final IdentityHashMap<View, View> getMemberToPrimary() {
        return this.memberToPrimary;
    }

    public final int getTriggerIndex() {
        return this.triggerIndex;
    }

    public final View getTriggerView() {
        return this.triggerView;
    }

    public final boolean maybeRebuildForDrag(Collection<? extends View> collection, Float f, View view, long j) {
        View key;
        if (this.probeBaselineY.isEmpty() || j - this.lastIndexScanUptimeMs < 32) {
            return false;
        }
        this.lastIndexScanUptimeMs = j;
        Iterator<Map.Entry<View, Integer>> it = this.probeBaselineY.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                key = null;
                break;
            }
            Map.Entry<View, Integer> next = it.next();
            key = next.getKey();
            Integer value = next.getValue();
            if (key.getHeight() > 0 && key.isAttachedToWindow()) {
                key.getLocationOnScreen(this.screenLocTmp);
                int i = this.screenLocTmp[1];
                int iAbs = Math.abs(i - value.intValue());
                int height = (int) (key.getHeight() * 0.5f);
                if (height < 1) {
                    height = 1;
                }
                if (iAbs >= height) {
                    ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
                    boolean zBooleanValue = ((Boolean) this.logEnabled.invoke()).booleanValue();
                    String strViewTag = progressiveDebugLog.viewTag(key);
                    int height2 = key.getHeight();
                    StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "indexScanRebuild anchor=", strViewTag, " sy=", " base=");
                    sbM4621m.append(value);
                    sbM4621m.append(" delta=");
                    sbM4621m.append(iAbs);
                    sbM4621m.append(" threshold=");
                    progressiveDebugLog.d(zBooleanValue, Fragment$5$$ExternalSyntheticOutline0.m(sbM4621m, height, height2, " h="));
                    break;
                }
            }
        }
        if (key == null) {
            return false;
        }
        rebuildIndices(collection, f, view == null ? this.triggerView : view);
        return true;
    }

    public final int parameterIndexOf(View view, int i) {
        View view2 = this.memberToPrimary.get(view);
        if (view2 == null) {
            view2 = view;
        }
        Integer num = this.indexByView.get(view2);
        if (num == null) {
            num = this.indexByView.get(view);
        }
        return num == null ? i : num.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void rebuildIndices(java.util.Collection<? extends android.view.View> r5, java.lang.Float r6, android.view.View r7) {
        /*
            r4 = this;
            r0 = 0
            if (r7 == 0) goto L23
            r1 = r5
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L10
            goto L23
        L10:
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L23
            java.lang.Object r2 = r1.next()
            android.view.View r2 = (android.view.View) r2
            if (r2 != r7) goto L14
            goto L24
        L23:
            r7 = r0
        L24:
            r4.buildAtDown(r5, r6)
            if (r7 == 0) goto L6c
            java.util.IdentityHashMap<android.view.View, android.view.View> r6 = r4.memberToPrimary
            java.lang.Object r6 = r6.get(r7)
            android.view.View r6 = (android.view.View) r6
            if (r6 != 0) goto L34
            goto L35
        L34:
            r7 = r6
        L35:
            r4.triggerView = r7
            int r6 = r4.triggerIndex
            int r6 = r4.parameterIndexOf(r7, r6)
            r4.triggerIndex = r6
            com.coui.animatekit.progressive.internal.ProgressiveDebugLog r6 = com.coui.animatekit.progressive.internal.ProgressiveDebugLog.INSTANCE
            kotlin.jvm.functions.Function0 r0 = r4.logEnabled
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r7 = r6.viewTag(r7)
            int r4 = r4.triggerIndex
            int r5 = r5.size()
            java.lang.String r1 = " index="
            java.lang.String r2 = " views="
            java.lang.String r3 = "rebuildIndicesKeepTrigger trigger="
            java.lang.StringBuilder r4 = androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0.m4621m(r4, r3, r7, r1, r2)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r6.d(r0, r4)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.animatekit.progressive.internal.ProgressiveParameterSnapshot.rebuildIndices(java.util.Collection, java.lang.Float, android.view.View):void");
    }

    public final boolean removeGroup(final View view) {
        return CollectionsKt__MutableCollectionsKt.removeAll(this.memberToPrimary.entrySet(), new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveParameterSnapshot.removeGroup.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Map.Entry<View, View> entry) {
                return Boolean.valueOf(entry.getValue() == view);
            }
        });
    }

    public final View representativeProgressView(Collection<? extends View> collection) {
        Object next;
        View view = this.triggerView;
        if (view != null && this.indexByView.containsKey(view)) {
            return view;
        }
        int iCurrentTriggerIndex = currentTriggerIndex();
        Collection<? extends View> collection2 = collection;
        Iterator<T> it = collection2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = this.indexByView.get((View) next);
            if (num != null && num.intValue() == iCurrentTriggerIndex) {
                break;
            }
        }
        View view2 = (View) next;
        return view2 == null ? (View) CollectionsKt___CollectionsKt.firstOrNull(collection2) : view2;
    }
}
