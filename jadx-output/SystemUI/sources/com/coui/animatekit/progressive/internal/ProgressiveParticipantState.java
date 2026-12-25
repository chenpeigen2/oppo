package com.coui.animatekit.progressive.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.coui.animatekit.progressive.ViewGroupProgressiveChildren;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressiveParticipantState {
    private List<? extends ViewGroup> containers;
    private final Function0 logEnabled;
    private Function0 onMarkedDirty;
    private Function0 onParticipantsChanged;
    public boolean participantUpdatePosted;
    private final LinkedHashSet<View> activeViews = new LinkedHashSet<>();
    private final LinkedHashSet<View> registeredViews = new LinkedHashSet<>();
    private final LinkedHashSet<ViewGroup> registeredContainers = new LinkedHashSet<>();
    private final LinkedHashSet<View> excludedViews = new LinkedHashSet<>();
    private final IdentityHashMap<ViewGroup, View> containerToExcludedParent = new IdentityHashMap<>();
    public boolean dirty = true;
    private final ArrayList<ViewGroup> pendingContainersWithoutChildren = new ArrayList<>();
    private final LinkedHashSet<View> tempDesired = new LinkedHashSet<>();
    private final IdentityHashMap<ViewGroup, ViewGroup.OnHierarchyChangeListener> watchedContainerListeners = new IdentityHashMap<>();
    private Function0 hasActiveSession = new Function0() { // from class: com.coui.animatekit.progressive.internal.ProgressiveParticipantState$hasActiveSession$1
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    };

    public static void $r8$lambda$hHaXXrHakzdYeWcOSgKlx8A9w6c(ProgressiveParticipantState progressiveParticipantState, Function0 function0, long j, Function0 function02) {
        progressiveParticipantState.participantUpdatePosted = false;
        if (((Boolean) function0.invoke()).booleanValue() && j == ((Number) function02.invoke()).longValue()) {
            ProgressiveDebugLog.INSTANCE.d(((Boolean) progressiveParticipantState.logEnabled.invoke()).booleanValue(), "scheduleParticipantUpdateFire gen=" + j);
            Function0 function03 = progressiveParticipantState.onParticipantsChanged;
            if (function03 != null) {
                function03.invoke();
                return;
            }
            return;
        }
        ProgressiveDebugLog.INSTANCE.d(((Boolean) progressiveParticipantState.logEnabled.invoke()).booleanValue(), "scheduleParticipantUpdateDropped hasSession=" + function0.invoke() + " gen=" + j + " currentGen=" + function02.invoke());
    }

    public ProgressiveParticipantState(List<? extends ViewGroup> list, Function0 function0) {
        this.logEnabled = function0;
        this.containers = CollectionsKt___CollectionsKt.toList(list);
    }

    public final ParticipantChanges applyChangesIfDirty() {
        if (!this.dirty) {
            return new ParticipantChanges(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        collectDesired(this.tempDesired);
        LinkedHashSet<View> linkedHashSet = this.activeViews;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (!this.tempDesired.contains((View) obj)) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet<View> linkedHashSet2 = this.tempDesired;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : linkedHashSet2) {
            if (!this.activeViews.contains((View) obj2)) {
                arrayList2.add(obj2);
            }
        }
        this.activeViews.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
        this.activeViews.addAll(arrayList2);
        this.dirty = false;
        if (((Boolean) this.logEnabled.invoke()).booleanValue() && (!arrayList2.isEmpty() || !arrayList.isEmpty())) {
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            int size = arrayList2.size();
            int size2 = arrayList.size();
            int size3 = this.activeViews.size();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("applyParticipantChanges added=", size, size2, " removed=", " active=");
            sbM.append(size3);
            progressiveDebugLog.d(true, sbM.toString());
        }
        return new ParticipantChanges(arrayList2, arrayList);
    }

    public final void clearSessionViews() {
        this.activeViews.clear();
        this.pendingContainersWithoutChildren.clear();
        this.dirty = true;
    }

    public final void collectDesired(Set set) {
        set.clear();
        this.pendingContainersWithoutChildren.clear();
        Set set2 = set;
        this.pendingContainersWithoutChildren.addAll(ViewGroupProgressiveChildren.collectViewsFromContainersTo(set2, this.containers));
        if (!this.registeredContainers.isEmpty()) {
            this.pendingContainersWithoutChildren.addAll(ViewGroupProgressiveChildren.collectViewsFromContainersTo(set2, this.registeredContainers));
        }
        set.addAll(this.registeredViews);
        if (this.excludedViews.isEmpty()) {
            return;
        }
        set.removeAll(this.excludedViews);
    }

    public final LinkedHashSet<View> getActiveViews() {
        return this.activeViews;
    }

    public final IdentityHashMap<ViewGroup, View> getContainerToExcludedParent() {
        return this.containerToExcludedParent;
    }

    public final boolean getDirty() {
        return this.dirty;
    }

    public final LinkedHashSet<View> getExcludedViews() {
        return this.excludedViews;
    }

    public final Function0 getHasActiveSession() {
        return this.hasActiveSession;
    }

    public final Function0 getOnMarkedDirty() {
        return this.onMarkedDirty;
    }

    public final Function0 getOnParticipantsChanged() {
        return this.onParticipantsChanged;
    }

    public final LinkedHashSet<ViewGroup> getRegisteredContainers() {
        return this.registeredContainers;
    }

    public final LinkedHashSet<View> getRegisteredViews() {
        return this.registeredViews;
    }

    public final void markDirty() {
        this.dirty = true;
        Function0 function0 = this.onMarkedDirty;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final ParticipantChanges rebuildActiveViews() {
        collectDesired(this.tempDesired);
        LinkedHashSet<View> linkedHashSet = this.activeViews;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (!this.tempDesired.contains((View) obj)) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet<View> linkedHashSet2 = this.tempDesired;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : linkedHashSet2) {
            if (!this.activeViews.contains((View) obj2)) {
                arrayList2.add(obj2);
            }
        }
        this.activeViews.clear();
        this.activeViews.addAll(this.tempDesired);
        this.dirty = false;
        return new ParticipantChanges(arrayList2, arrayList);
    }

    public final boolean register(View... viewArr) {
        boolean z = false;
        for (View view : viewArr) {
            if (this.registeredViews.add(view)) {
                z = true;
            }
        }
        if (z) {
            markDirty();
        }
        return z;
    }

    public final boolean registerContainer(ViewGroup viewGroup, View view) {
        boolean zAdd = this.registeredContainers.add(viewGroup);
        if (view != null) {
            this.containerToExcludedParent.put(viewGroup, view);
            if (this.excludedViews.add(view)) {
                zAdd = true;
            }
        }
        watchContainer(viewGroup);
        if (zAdd) {
            markDirty();
        }
        return zAdd;
    }

    public final void scheduleUpdateIfNeeded(Function0 function0, long j, Function0 function02) {
        if (this.dirty && ((Boolean) function0.invoke()).booleanValue() && !this.participantUpdatePosted) {
            ViewGroup viewGroup = (ViewGroup) CollectionsKt___CollectionsKt.firstOrNull((List) this.containers);
            if (viewGroup == null && (viewGroup = (ViewGroup) CollectionsKt___CollectionsKt.firstOrNull(this.registeredContainers)) == null) {
                return;
            }
            this.participantUpdatePosted = true;
            ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), "scheduleParticipantUpdate gen=" + j);
            ProgressiveParticipantState$$ExternalSyntheticLambda0 progressiveParticipantState$$ExternalSyntheticLambda0 = new ProgressiveParticipantState$$ExternalSyntheticLambda0();
            progressiveParticipantState$$ExternalSyntheticLambda0.f$0 = this;
            progressiveParticipantState$$ExternalSyntheticLambda0.f$1 = function0;
            progressiveParticipantState$$ExternalSyntheticLambda0.f$2 = j;
            progressiveParticipantState$$ExternalSyntheticLambda0.f$3 = function02;
            VarHandle.storeStoreFence();
            viewGroup.postOnAnimation(progressiveParticipantState$$ExternalSyntheticLambda0);
        }
    }

    public final void setHasActiveSession(Function0 function0) {
        this.hasActiveSession = function0;
    }

    public final void setOnMarkedDirty(Function0 function0) {
        this.onMarkedDirty = function0;
    }

    public final void setOnParticipantsChanged(Function0 function0) {
        this.onParticipantsChanged = function0;
    }

    public final boolean unregister(View... viewArr) {
        boolean z = false;
        for (View view : viewArr) {
            if (this.registeredViews.remove(view)) {
                z = true;
            }
        }
        if (z) {
            markDirty();
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean unregisterContainer(android.view.ViewGroup r4) {
        /*
            r3 = this;
            java.util.LinkedHashSet<android.view.ViewGroup> r0 = r3.registeredContainers
            boolean r0 = r0.remove(r4)
            java.util.IdentityHashMap<android.view.ViewGroup, android.view.View> r1 = r3.containerToExcludedParent
            java.lang.Object r1 = r1.remove(r4)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L19
            java.util.LinkedHashSet<android.view.View> r2 = r3.excludedViews
            boolean r1 = r2.remove(r1)
            if (r1 == 0) goto L19
            r0 = 1
        L19:
            java.util.List<? extends android.view.ViewGroup> r1 = r3.containers
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L2b
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L2b
            goto L3e
        L2b:
            java.util.Iterator r1 = r1.iterator()
        L2f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r1.next()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            if (r2 != r4) goto L2f
            goto L4a
        L3e:
            java.util.IdentityHashMap<android.view.ViewGroup, android.view.ViewGroup$OnHierarchyChangeListener> r1 = r3.watchedContainerListeners
            java.lang.Object r1 = r1.remove(r4)
            if (r1 == 0) goto L4a
            r1 = 0
            r4.setOnHierarchyChangeListener(r1)
        L4a:
            if (r0 == 0) goto L4f
            r3.markDirty()
        L4f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.animatekit.progressive.internal.ProgressiveParticipantState.unregisterContainer(android.view.ViewGroup):boolean");
    }

    public final void updateMainContainers(List<? extends ViewGroup> list) {
        List<? extends ViewGroup> list2 = CollectionsKt___CollectionsKt.toList(list);
        for (ViewGroup viewGroup : this.containers) {
            List<? extends ViewGroup> list3 = list2;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    if (((ViewGroup) it.next()) == viewGroup) {
                        break;
                    }
                }
            }
            LinkedHashSet<ViewGroup> linkedHashSet = this.registeredContainers;
            if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
                Iterator<T> it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    if (((ViewGroup) it2.next()) == viewGroup) {
                        break;
                    }
                }
            }
            if (this.watchedContainerListeners.remove(viewGroup) != null) {
                viewGroup.setOnHierarchyChangeListener(null);
            }
        }
        this.containers = list2;
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            watchContainer((ViewGroup) it3.next());
        }
        this.participantUpdatePosted = false;
        markDirty();
    }

    public final void watchContainer(ViewGroup viewGroup) {
        if (this.watchedContainerListeners.containsKey(viewGroup)) {
            return;
        }
        ProgressiveParticipantState$watchContainer$listener$1 progressiveParticipantState$watchContainer$listener$1 = new ProgressiveParticipantState$watchContainer$listener$1();
        progressiveParticipantState$watchContainer$listener$1.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnHierarchyChangeListener(progressiveParticipantState$watchContainer$listener$1);
        this.watchedContainerListeners.put(viewGroup, progressiveParticipantState$watchContainer$listener$1);
    }

    public final void watchMainContainers() {
        Iterator<T> it = this.containers.iterator();
        while (it.hasNext()) {
            watchContainer((ViewGroup) it.next());
        }
    }
}
