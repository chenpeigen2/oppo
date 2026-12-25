package com.android.systemui.headline.ui.viewmodel;

import android.widget.ImageView;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateSet;
import androidx.compose.ui.geometry.Rect;
import com.android.compose.animation.scene.HoistedSceneTransitionLayoutState;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutStateKt;
import com.android.compose.animation.scene.SceneTransitionLayoutStateKt$$ExternalSyntheticLambda1;
import com.android.compose.animation.scene.SceneTransitionLayoutStateKt$$ExternalSyntheticLambda3;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableHeadlineViewModelImpl implements MutableHeadlineViewModel {
    private final SnapshotStateList _items;
    private final List<HeadlineItem> items;
    private final SnapshotStateSet keysToPrune;
    private final HoistedSceneTransitionLayoutState state;
    private final MutableState uiBounds$delegate;

    public static boolean $r8$lambda$pznTjMNwwNjFCmCKtAfYiof2S4Q(MutableHeadlineViewModelImpl mutableHeadlineViewModelImpl, SceneKey sceneKey) {
        return !mutableHeadlineViewModelImpl.keysToPrune.contains(new HeadlineItemKey(HeadlineViewModelKt.toHeadlineItemKey(sceneKey)));
    }

    public MutableHeadlineViewModelImpl() {
        SceneKey goneScene = HeadlineViewModel.Companion.getGoneScene();
        MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0 mutableHeadlineViewModelImpl$$ExternalSyntheticLambda0 = new MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0(0);
        mutableHeadlineViewModelImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0 mutableHeadlineViewModelImpl$$ExternalSyntheticLambda02 = new MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0(1);
        mutableHeadlineViewModelImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0 mutableHeadlineViewModelImpl$$ExternalSyntheticLambda03 = new MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0(2);
        mutableHeadlineViewModelImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.state = SceneTransitionLayoutStateKt.HoistedSceneTransitionLayoutState(goneScene, SetsKt__SetsKt.emptySet(), mutableHeadlineViewModelImpl$$ExternalSyntheticLambda0, new SceneTransitionLayoutStateKt$$ExternalSyntheticLambda1(1), new SceneTransitionLayoutStateKt$$ExternalSyntheticLambda1(1), new SceneTransitionLayoutStateKt$$ExternalSyntheticLambda3(), new SceneTransitionLayoutStateKt$$ExternalSyntheticLambda1(5), mutableHeadlineViewModelImpl$$ExternalSyntheticLambda02, mutableHeadlineViewModelImpl$$ExternalSyntheticLambda03, false);
        SnapshotStateList snapshotStateListMutableStateListOf = SnapshotStateKt.mutableStateListOf();
        this._items = snapshotStateListMutableStateListOf;
        this.keysToPrune = SnapshotStateKt.mutableStateSetOf();
        this.items = snapshotStateListMutableStateListOf;
        this.uiBounds$delegate = SnapshotStateKt.mutableStateOf(Rect.Companion.getZero(), SnapshotStateKt.structuralEqualityPolicy());
    }

    public final void animateOrSnapTo(SceneKey sceneKey) {
        if (sceneKey == null) {
            sceneKey = HeadlineViewModel.Companion.getGoneScene();
        }
        MutableSceneTransitionLayoutState uiBoundState = getState().getUiBoundState();
        if (uiBoundState != null) {
            MutableSceneTransitionLayoutState.setTargetScene$default(uiBoundState, sceneKey, null, 6);
        } else {
            HoistedSceneTransitionLayoutState state = getState();
            state.snapTo(sceneKey, state.getTransitionState().getCurrentOverlays());
        }
    }

    @Override // com.android.systemui.headline.ui.viewmodel.MutableHeadlineViewModel, com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public List<HeadlineItem> getItems() {
        return this.items;
    }

    @Override // com.android.systemui.headline.ui.viewmodel.MutableHeadlineViewModel, com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public HoistedSceneTransitionLayoutState getState() {
        return this.state;
    }

    @Override // com.android.systemui.headline.ui.viewmodel.MutableHeadlineViewModel, com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public Rect getUiBounds() {
        return (Rect) this.uiBounds$delegate.getValue();
    }

    @Override // com.android.systemui.headline.ui.viewmodel.MutableHeadlineViewModel, com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public ImageView iconView(String str) {
        return null;
    }

    @Override // com.android.systemui.headline.ui.viewmodel.MutableHeadlineViewModel, com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public void onItemClicked(HeadlineItem headlineItem) {
        animateOrSnapTo(HeadlineItemKey.m5801toSceneKeyimpl(((HeadlineItemImpl) headlineItem).mo5799getKeyZHqxNPE()));
    }

    public final void pruneItems() {
        List<HeadlineItem> items = getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            HeadlineItemImpl headlineItemImpl = (HeadlineItemImpl) ((HeadlineItem) obj);
            if (this.keysToPrune.contains(new HeadlineItemKey(headlineItemImpl.mo5799getKeyZHqxNPE())) && !willItemSceneBeComposed(headlineItemImpl)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(new HeadlineItemKey(((HeadlineItemImpl) ((HeadlineItem) obj2)).mo5799getKeyZHqxNPE()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
        SnapshotStateList snapshotStateList = this._items;
        MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0 mutableHeadlineViewModelImpl$$ExternalSyntheticLambda0 = new MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0(3);
        mutableHeadlineViewModelImpl$$ExternalSyntheticLambda0.f$0 = set;
        VarHandle.storeStoreFence();
        CollectionsKt__MutableCollectionsKt.removeAll((List) snapshotStateList, (Function1) mutableHeadlineViewModelImpl$$ExternalSyntheticLambda0);
        this.keysToPrune.removeAll(set);
    }

    @Override // com.android.systemui.headline.ui.viewmodel.MutableHeadlineViewModel, com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public void setUiBounds(Rect rect) {
        this.uiBounds$delegate.setValue(rect);
    }

    @Override // com.android.systemui.headline.ui.viewmodel.MutableHeadlineViewModel
    public void updateItems(List<? extends HeadlineItem> list) {
        SceneKey goneScene;
        List<? extends HeadlineItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new HeadlineItemKey(((HeadlineItemImpl) ((HeadlineItem) it.next())).mo5799getKeyZHqxNPE()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        SnapshotStateList snapshotStateList = this._items;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : snapshotStateList) {
            HeadlineItemImpl headlineItemImpl = (HeadlineItemImpl) ((HeadlineItem) obj);
            if (!set.contains(new HeadlineItemKey(headlineItemImpl.mo5799getKeyZHqxNPE())) && willItemSceneBeComposed(headlineItemImpl)) {
                arrayList2.add(obj);
            }
        }
        SnapshotStateList snapshotStateList2 = this._items;
        snapshotStateList2.clear();
        snapshotStateList2.addAll(list);
        snapshotStateList2.addAll(arrayList2);
        SnapshotStateSet snapshotStateSet = this.keysToPrune;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList3.add(new HeadlineItemKey(((HeadlineItemImpl) ((HeadlineItem) obj2)).mo5799getKeyZHqxNPE()));
        }
        snapshotStateSet.addAll(arrayList3);
        HeadlineItem headlineItem = (HeadlineItem) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (headlineItem == null || (goneScene = HeadlineItemKey.m5801toSceneKeyimpl(((HeadlineItemImpl) headlineItem).mo5799getKeyZHqxNPE())) == null) {
            goneScene = HeadlineViewModel.Companion.getGoneScene();
        }
        animateOrSnapTo(goneScene);
    }

    public final boolean willItemSceneBeComposed(HeadlineItemImpl headlineItemImpl) {
        SceneKey sceneKeyM5801toSceneKeyimpl = HeadlineItemKey.m5801toSceneKeyimpl(headlineItemImpl.mo5799getKeyZHqxNPE());
        if (Intrinsics.areEqual(sceneKeyM5801toSceneKeyimpl, getState().getCurrentScene())) {
            return true;
        }
        List currentTransitions = getState().getCurrentTransitions();
        int size = currentTransitions.size();
        for (int i = 0; i < size; i++) {
            TransitionState.Transition transition = (TransitionState.Transition) currentTransitions.get(i);
            if (Intrinsics.areEqual(transition.getFromContent(), sceneKeyM5801toSceneKeyimpl) || Intrinsics.areEqual(transition.getToContent(), sceneKeyM5801toSceneKeyimpl)) {
                return true;
            }
        }
        return false;
    }
}
