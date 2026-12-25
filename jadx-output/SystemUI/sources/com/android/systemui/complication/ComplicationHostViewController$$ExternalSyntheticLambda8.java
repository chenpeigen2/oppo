package com.android.systemui.complication;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import com.android.systemui.complication.Complication;
import com.android.systemui.complication.ComplicationLayoutEngine;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.touch.TouchInsetManager$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComplicationHostViewController$$ExternalSyntheticLambda8 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComplicationHostViewController f$0;

    public /* synthetic */ ComplicationHostViewController$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ComplicationHostViewController complicationHostViewController = this.f$0;
        switch (i) {
            case 0:
                ComplicationViewModel complicationViewModel = (ComplicationViewModel) obj;
                boolean z = ComplicationHostViewController.DEBUG;
                ComplicationId id = complicationViewModel.getId();
                Complication.ViewHolder viewHolderCreateView = complicationViewModel.getComplication().createView();
                View view = viewHolderCreateView.getView();
                if (view == null) {
                    Log.e("ComplicationHostVwCtrl", "invalid complication view. null view supplied by ViewHolder");
                    break;
                } else {
                    if (!complicationHostViewController.mDreamOverlayStateController.containsState(4) && complicationHostViewController.mIsAnimationEnabled) {
                        view.setVisibility(4);
                    }
                    complicationHostViewController.mComplications.put(id, viewHolderCreateView);
                    if (view.getParent() != null) {
                        Log.e("ComplicationHostVwCtrl", "View for complication " + complicationViewModel.getComplication().getClass() + " already has a parent. Make sure not to reuse complication views!");
                    }
                    ComplicationLayoutEngine complicationLayoutEngine = complicationHostViewController.mLayoutEngine;
                    ComplicationLayoutParams layoutParams = viewHolderCreateView.getLayoutParams();
                    int category = viewHolderCreateView.getCategory();
                    Log.d("ComplicationLayoutEng", "@" + Integer.toHexString(complicationLayoutEngine.hashCode()) + " addComplication: " + id);
                    if (complicationLayoutEngine.mEntries.containsKey(id)) {
                        complicationLayoutEngine.removeComplication(id);
                    }
                    TouchInsetManager.TouchInsetSession touchInsetSession = complicationLayoutEngine.mSession;
                    ComplicationLayoutEngine.ViewEntry.Builder builder = new ComplicationLayoutEngine.ViewEntry.Builder();
                    builder.mView = view;
                    builder.mLayoutParams = layoutParams;
                    builder.mCategory = category;
                    builder.mTouchSession = touchInsetSession;
                    VarHandle.storeStoreFence();
                    int position = layoutParams.getPosition();
                    if (!complicationLayoutEngine.mPositions.containsKey(Integer.valueOf(position))) {
                        HashMap map = complicationLayoutEngine.mPositions;
                        Integer numValueOf = Integer.valueOf(position);
                        int iIntValue = ((Integer) complicationLayoutEngine.mDefaultDirectionalSpacingProvider.get()).intValue();
                        HashMap map2 = (HashMap) complicationLayoutEngine.mPositionDirectionMarginMapping.get(Integer.valueOf(layoutParams.getPosition()));
                        ComplicationLayoutEngine.PositionGroup positionGroup = new ComplicationLayoutEngine.PositionGroup();
                        positionGroup.mDirectionGroups = new HashMap();
                        positionGroup.mDefaultDirectionalSpacing = iIntValue;
                        positionGroup.mDirectionalMargins = map2;
                        VarHandle.storeStoreFence();
                        map.put(numValueOf, positionGroup);
                    }
                    ComplicationLayoutEngine.PositionGroup positionGroup2 = (ComplicationLayoutEngine.PositionGroup) complicationLayoutEngine.mPositions.get(Integer.valueOf(position));
                    positionGroup2.getClass();
                    int direction = builder.getLayoutParams().getDirection();
                    if (!positionGroup2.mDirectionGroups.containsKey(Integer.valueOf(direction))) {
                        HashMap map3 = positionGroup2.mDirectionGroups;
                        Integer numValueOf2 = Integer.valueOf(direction);
                        ComplicationLayoutEngine.DirectionGroup directionGroup = new ComplicationLayoutEngine.DirectionGroup();
                        directionGroup.mViews = new ArrayList();
                        directionGroup.mParent = positionGroup2;
                        VarHandle.storeStoreFence();
                        map3.put(numValueOf2, directionGroup);
                    }
                    ComplicationLayoutEngine.DirectionGroup directionGroup2 = (ComplicationLayoutEngine.DirectionGroup) positionGroup2.mDirectionGroups.get(Integer.valueOf(direction));
                    directionGroup2.getClass();
                    ComplicationLayoutEngine.ViewEntry.Builder parent = builder.setParent(directionGroup2);
                    parent.getClass();
                    View view2 = parent.mView;
                    ComplicationLayoutParams complicationLayoutParams = parent.mLayoutParams;
                    TouchInsetManager.TouchInsetSession touchInsetSession2 = parent.mTouchSession;
                    int i2 = parent.mCategory;
                    ComplicationLayoutEngine.ViewEntry.Parent parent2 = parent.mParent;
                    ComplicationLayoutEngine.ViewEntry viewEntry = new ComplicationLayoutEngine.ViewEntry();
                    viewEntry.mView = view2;
                    view2.setId(View.generateViewId());
                    viewEntry.mLayoutParams = complicationLayoutParams;
                    viewEntry.mTouchInsetSession = touchInsetSession2;
                    viewEntry.mCategory = i2;
                    viewEntry.mParent = parent2;
                    Executor executor = touchInsetSession2.mExecutor;
                    TouchInsetManager$$ExternalSyntheticLambda0 touchInsetManager$$ExternalSyntheticLambda0 = new TouchInsetManager$$ExternalSyntheticLambda0(2);
                    touchInsetManager$$ExternalSyntheticLambda0.f$1 = touchInsetSession2;
                    touchInsetManager$$ExternalSyntheticLambda0.f$0 = view2;
                    VarHandle.storeStoreFence();
                    executor.execute(touchInsetManager$$ExternalSyntheticLambda0);
                    VarHandle.storeStoreFence();
                    directionGroup2.mViews.add(viewEntry);
                    directionGroup2.mViews.sort(Collections.reverseOrder());
                    directionGroup2.mParent.onEntriesChanged();
                    complicationLayoutEngine.mEntries.put(id, viewEntry);
                    complicationLayoutEngine.mLayout.addView(viewEntry.getView());
                    break;
                }
                break;
            case 1:
                Rect rect = (Rect) obj;
                Map map4 = (Map) complicationHostViewController.mComplications.entrySet().stream().collect(Collectors.toMap(new ComplicationHostViewController$$ExternalSyntheticLambda2(0), new ComplicationHostViewController$$ExternalSyntheticLambda2(1)));
                ComplicationLayoutEngine complicationLayoutEngine2 = complicationHostViewController.mLayoutEngine;
                complicationLayoutEngine2.getClass();
                if (rect.width() != complicationLayoutEngine2.mScreenBounds.width() || rect.height() != complicationLayoutEngine2.mScreenBounds.height()) {
                    complicationLayoutEngine2.mScreenBounds = rect;
                    ComplicationLayoutEngine.updatePositionDirectionalMarginsMapping(complicationLayoutEngine2.mPositionDirectionMarginMapping, (ComplicationLayoutEngine.Margins) complicationLayoutEngine2.mComplicationMarginsProvider.get());
                    for (Map.Entry entry : map4.entrySet()) {
                        ComplicationLayoutEngine.ViewEntry viewEntry2 = (ComplicationLayoutEngine.ViewEntry) complicationLayoutEngine2.mEntries.get(entry.getKey());
                        if (viewEntry2 != null) {
                            viewEntry2.mLayoutParams = (ComplicationLayoutParams) entry.getValue();
                        }
                    }
                    for (Integer num : complicationLayoutEngine2.mPositions.keySet()) {
                        ComplicationLayoutEngine.PositionGroup positionGroup3 = (ComplicationLayoutEngine.PositionGroup) complicationLayoutEngine2.mPositions.get(num);
                        Map map5 = (Map) complicationLayoutEngine2.mPositionDirectionMarginMapping.get(num);
                        positionGroup3.getClass();
                        if (map5.keySet().containsAll(positionGroup3.mDirectionalMargins.keySet())) {
                            HashMap map6 = positionGroup3.mDirectionalMargins;
                            ComplicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0 complicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0 = new ComplicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0();
                            complicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0.f$0 = map5;
                            VarHandle.storeStoreFence();
                            map6.replaceAll(complicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0);
                        } else {
                            Log.e("ComplicationLayoutEng", "Directional margins map does not have the same keys");
                        }
                        positionGroup3.mDefaultDirectionalSpacing = ((Integer) complicationLayoutEngine2.mDefaultDirectionalSpacingProvider.get()).intValue();
                        Iterator it = positionGroup3.mDirectionGroups.values().iterator();
                        while (it.hasNext()) {
                            ((ComplicationLayoutEngine.DirectionGroup) it.next()).mViews.sort(Collections.reverseOrder());
                        }
                        positionGroup3.onEntriesChanged();
                    }
                    Log.d("ComplicationLayoutEng", "Updated position for complications as screen size changed to width = " + rect.width() + "px, height = " + rect.height() + "px.");
                    break;
                }
                break;
            case 2:
                ComplicationId complicationId = (ComplicationId) obj;
                boolean z2 = ComplicationHostViewController.DEBUG;
                complicationHostViewController.mLayoutEngine.removeComplication(complicationId);
                complicationHostViewController.mComplications.remove(complicationId);
                break;
            default:
                ComplicationId complicationId2 = (ComplicationId) obj;
                boolean z3 = ComplicationHostViewController.DEBUG;
                complicationHostViewController.mLayoutEngine.removeComplication(complicationId2);
                complicationHostViewController.mComplications.remove(complicationId2);
                break;
        }
    }
}
