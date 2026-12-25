package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.ArrayMap;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconInfo;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.kotlin.MapUtilsKt;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1 implements FlowCollector {
    public /* synthetic */ CoroutineScope $$this$coroutineScope$inlined;
    public /* synthetic */ Function3 $bindIcon$inlined;
    public /* synthetic */ ArrayMap $boundViewsByNotifKey$inlined;
    public /* synthetic */ Set $failedBindings$inlined;
    public /* synthetic */ StateFlow $layoutParams$inlined;
    public /* synthetic */ Lazy $lazyTag;
    public /* synthetic */ String $logTag$inlined;
    public /* synthetic */ Function1 $notifyBindingFailures$inlined;
    public /* synthetic */ Ref$ObjectRef $prevIcons$inlined;
    public /* synthetic */ NotificationIconContainer $view$inlined;
    public /* synthetic */ NotificationIconContainerViewBinder.IconViewStore $viewStore$inlined;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        boolean z;
        ?? r8;
        NotificationIconsViewData.Diff diffComputeDifference;
        long j;
        int visibility;
        int size;
        int iconLimit;
        int i;
        int i2;
        int size2;
        int iconLimit2;
        long j2;
        boolean z2;
        String str;
        Job job;
        String str2 = this.$logTag$inlined;
        StateFlow stateFlow = this.$layoutParams$inlined;
        Ref$ObjectRef ref$ObjectRef = this.$prevIcons$inlined;
        ArrayMap arrayMap = this.$boundViewsByNotifKey$inlined;
        NotificationIconContainer notificationIconContainer = this.$view$inlined;
        String str3 = Trace.isTagEnabled(4096L) ? (String) this.$lazyTag.getValue() : null;
        boolean z3 = str3 != null;
        if (z3) {
            TraceUtilsKt.beginSlice(4096L, str3);
        }
        try {
            r8 = (NotificationIconsViewData) obj;
            diffComputeDifference = NotificationIconsViewData.Companion.computeDifference(r8, (NotificationIconsViewData) ref$ObjectRef.element);
            j = 4096;
            visibility = notificationIconContainer.getVisibility();
            size = r8.getVisibleIcons().size();
            iconLimit = r8.getIconLimit();
            i = ((FrameLayout.LayoutParams) stateFlow.getValue()).width;
            i2 = ((FrameLayout.LayoutParams) stateFlow.getValue()).height;
            size2 = ((NotificationIconsViewData) ref$ObjectRef.element).getVisibleIcons().size();
            z = z3;
        } catch (Throwable th) {
            th = th;
            z = z3;
        }
        try {
            String str4 = str2;
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "NotifIconContainerViewBinder", "Icons().visibility: " + visibility + ", notificationsNum: " + size + ", maxIconSize: " + iconLimit + ", layoutParams: " + i + " " + i2 + "prevIcons.size: " + size2 + ", icons.width: " + notificationIconContainer.getWidth(), null, 8);
            JankUtils.gfxSceneEnd(notificationIconContainer.getContext(), 45);
            ref$ObjectRef.element = r8;
            Map<String, String> groupReplacements = diffComputeDifference.getGroupReplacements();
            ArrayMap arrayMap2 = new ArrayMap(0);
            NotificationIconContainerViewBinder$bindIcons$5$2$replacingIcons$1 notificationIconContainerViewBinder$bindIcons$5$2$replacingIcons$1 = new NotificationIconContainerViewBinder$bindIcons$5$2$replacingIcons$1();
            notificationIconContainerViewBinder$bindIcons$5$2$replacingIcons$1.$boundViewsByNotifKey = arrayMap;
            VarHandle.storeStoreFence();
            notificationIconContainer.setReplacingIcons((ArrayMap) MapUtilsKt.mapValuesNotNullTo(groupReplacements, arrayMap2, notificationIconContainerViewBinder$bindIcons$5$2$replacingIcons$1));
            for (String str5 : diffComputeDifference.getRemoved()) {
                this.$failedBindings$inlined.remove(str5);
                Pair pair = (Pair) arrayMap.remove(str5);
                if (pair != null) {
                    StatusBarIconView statusBarIconView = (StatusBarIconView) pair.component1();
                    Job job2 = (Job) pair.component2();
                    String str6 = "removeIcon";
                    if (!Trace.isTagEnabled(j)) {
                        str6 = null;
                    }
                    z2 = str6 != null;
                    if (z2) {
                        TraceUtilsKt.beginSlice(j, str6);
                    }
                    try {
                        notificationIconContainer.removeView(statusBarIconView);
                        Job.Key key = Job.Key;
                        job2.cancel(null);
                        if (z2) {
                            Trace.traceEnd(4096L);
                        }
                        j = 4096;
                    } finally {
                        if (z2) {
                            Trace.traceEnd(4096L);
                        }
                    }
                }
            }
            for (String str7 : SequencesKt___SequencesKt.plus(CollectionsKt___CollectionsKt.asSequence(diffComputeDifference.getAdded()), (Iterable) CollectionsKt___CollectionsKt.toList(this.$failedBindings$inlined))) {
                StatusBarIconView statusBarIconViewIconView = this.$viewStore$inlined.iconView(str7);
                Set set = this.$failedBindings$inlined;
                if (statusBarIconViewIconView == null) {
                    set.add(str7);
                } else {
                    set.remove(str7);
                    String str8 = "addIcon";
                    if (!Trace.isTagEnabled(4096L)) {
                        str8 = null;
                    }
                    z2 = str8 != null;
                    if (z2) {
                        TraceUtilsKt.beginSlice(4096L, str8);
                    }
                    try {
                        ViewParent parent = statusBarIconViewIconView.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            if (viewGroup != notificationIconContainer) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("[");
                                str = str4;
                                sb.append(str);
                                sb.append("] SBIV(");
                                sb.append(str7);
                                sb.append(") has an unexpected parent");
                                Log.wtf("NotifIconContainerViewBinder", sb.toString());
                            } else {
                                str = str4;
                            }
                            viewGroup.removeView(statusBarIconViewIconView);
                            viewGroup.removeTransientView(statusBarIconViewIconView);
                        } else {
                            str = str4;
                        }
                        notificationIconContainer.addView(statusBarIconViewIconView, (ViewGroup.LayoutParams) stateFlow.getValue());
                        Pair pair2 = (Pair) arrayMap.remove(str7);
                        if (pair2 != null && (job = (Job) pair2.getSecond()) != null) {
                            Job.Key key2 = Job.Key;
                            job.cancel(null);
                        }
                        arrayMap.put(str7, new Pair(statusBarIconViewIconView, CoroutineTracingKt.launchTraced$default(this.$$this$coroutineScope$inlined, null, null, null, new NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2(this.$bindIcon$inlined, str7, statusBarIconViewIconView, this.$layoutParams$inlined, this.$logTag$inlined, null), 7)));
                        if (z2) {
                            Trace.traceEnd(4096L);
                        }
                        str4 = str;
                    } finally {
                    }
                }
            }
            String str9 = str4;
            int iOrdinal = r8.getLimitType().ordinal();
            if (iOrdinal == 0) {
                iconLimit2 = r8.getIconLimit();
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                Iterator<Object> it = SequencesKt___SequencesKt.take(CollectionsKt___CollectionsKt.asSequence(r8.getVisibleIcons()), r8.getIconLimit()).iterator();
                iconLimit2 = 0;
                while (it.hasNext()) {
                    if (arrayMap.containsKey(((NotificationIconInfo) it.next()).getNotifKey()) && (iconLimit2 = iconLimit2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            }
            notificationIconContainer.setMaxIconsAmount(iconLimit2);
            this.$notifyBindingFailures$inlined.invoke(this.$failedBindings$inlined);
            notificationIconContainer.setChangingViewPositions(true);
            String str10 = "re-sort";
            if (!Trace.isTagEnabled(4096L)) {
                str10 = null;
            }
            boolean z4 = str10 != null;
            if (z4) {
                TraceUtilsKt.beginSlice(4096L, str10);
            }
            try {
                List<NotificationIconInfo> visibleIcons = r8.getVisibleIcons();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = visibleIcons.iterator();
                while (it2.hasNext()) {
                    Pair pair3 = (Pair) arrayMap.get(((NotificationIconInfo) it2.next()).getNotifKey());
                    StatusBarIconView statusBarIconView2 = pair3 != null ? (StatusBarIconView) pair3.getFirst() : null;
                    if (statusBarIconView2 != null) {
                        arrayList.add(statusBarIconView2);
                    }
                }
                int childCount = notificationIconContainer.getChildCount();
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = notificationIconContainer.getChildAt(i3);
                    StatusBarIconView statusBarIconView3 = (StatusBarIconView) CollectionsKt___CollectionsKt.getOrNull(arrayList, i3);
                    if (statusBarIconView3 == null) {
                        Log.wtf("NotifIconContainerViewBinder", "[" + str9 + "] Unexpected child " + childAt);
                        childAt.getClass();
                        arrayList2.add(childAt);
                    } else if (childAt != statusBarIconView3) {
                        if (statusBarIconView3.getParent() != notificationIconContainer) {
                            ViewParent parent2 = statusBarIconView3.getParent();
                            throw new IllegalStateException(("re-sort[" + str9 + "]: View parent mismatch!\nactual parent = " + (parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) + ", expected parent = " + notificationIconContainer + ", child = " + statusBarIconView3).toString());
                        }
                        notificationIconContainer.removeView(statusBarIconView3);
                        notificationIconContainer.addView(statusBarIconView3, i3);
                    }
                }
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    notificationIconContainer.removeView((View) obj2);
                }
                if (z4) {
                    j2 = 4096;
                    Trace.traceEnd(4096L);
                } else {
                    j2 = 4096;
                }
                notificationIconContainer.setChangingViewPositions(false);
                notificationIconContainer.setReplacingIcons(null);
                if (z) {
                    Trace.traceEnd(j2);
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                if (z4) {
                    Trace.traceEnd(4096L);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
