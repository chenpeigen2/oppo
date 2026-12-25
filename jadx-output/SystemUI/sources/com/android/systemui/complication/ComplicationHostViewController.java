package com.android.systemui.complication;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Debug;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.complication.ComplicationLayoutEngine;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ComplicationHostViewController extends ViewController {
    public static final boolean DEBUG = Log.isLoggable("ComplicationHostVwCtrl", 3);
    public final CoroutineScope mApplicationScope;
    public final ComplicationCollectionViewModel mComplicationCollectionViewModel;
    public final AnonymousClass1 mComplicationViewModelObserver;
    public final HashMap mComplications;
    public final ConfigurationInteractor mConfigurationInteractor;
    public final DreamOverlayStateController mDreamOverlayStateController;
    public final ArrayList mFlows;

    @VisibleForTesting
    boolean mIsAnimationEnabled;
    public final ComplicationLayoutEngine mLayoutEngine;
    public final LifecycleOwner mLifecycleOwner;
    public final CoroutineDispatcher mMainDispatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.complication.ComplicationHostViewController$1, reason: invalid class name */
    public final class AnonymousClass1 implements Observer {
        public /* synthetic */ ComplicationHostViewController this$0;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            Collection collection = (Collection) obj;
            ComplicationHostViewController complicationHostViewController = this.this$0;
            if (ComplicationHostViewController.DEBUG) {
                Log.d("ComplicationHostVwCtrl", "updateComplications called. Callers = " + Debug.getCallers(25));
                Log.d("ComplicationHostVwCtrl", "    mComplications = " + complicationHostViewController.mComplications.toString());
                Log.d("ComplicationHostVwCtrl", "    complications = " + collection.toString());
            }
            Collection collection2 = (Collection) collection.stream().map(new ComplicationHostViewController$$ExternalSyntheticLambda2(2)).collect(Collectors.toSet());
            Stream stream = complicationHostViewController.mComplications.keySet().stream();
            ComplicationHostViewController$$ExternalSyntheticLambda5 complicationHostViewController$$ExternalSyntheticLambda5 = new ComplicationHostViewController$$ExternalSyntheticLambda5(0);
            complicationHostViewController$$ExternalSyntheticLambda5.f$0 = collection2;
            VarHandle.storeStoreFence();
            Collection collection3 = (Collection) stream.filter(complicationHostViewController$$ExternalSyntheticLambda5).collect(Collectors.toSet());
            ComplicationHostViewController$$ExternalSyntheticLambda8 complicationHostViewController$$ExternalSyntheticLambda8 = new ComplicationHostViewController$$ExternalSyntheticLambda8(2);
            complicationHostViewController$$ExternalSyntheticLambda8.f$0 = complicationHostViewController;
            VarHandle.storeStoreFence();
            collection3.forEach(complicationHostViewController$$ExternalSyntheticLambda8);
            Stream stream2 = collection.stream();
            ComplicationHostViewController$$ExternalSyntheticLambda5 complicationHostViewController$$ExternalSyntheticLambda52 = new ComplicationHostViewController$$ExternalSyntheticLambda5(1);
            complicationHostViewController$$ExternalSyntheticLambda52.f$0 = complicationHostViewController;
            VarHandle.storeStoreFence();
            Collection collection4 = (Collection) stream2.filter(complicationHostViewController$$ExternalSyntheticLambda52).collect(Collectors.toSet());
            ComplicationHostViewController$$ExternalSyntheticLambda8 complicationHostViewController$$ExternalSyntheticLambda82 = new ComplicationHostViewController$$ExternalSyntheticLambda8(0);
            complicationHostViewController$$ExternalSyntheticLambda82.f$0 = complicationHostViewController;
            VarHandle.storeStoreFence();
            collection4.forEach(complicationHostViewController$$ExternalSyntheticLambda82);
        }
    }

    public ComplicationHostViewController(ConstraintLayout constraintLayout, ComplicationLayoutEngine complicationLayoutEngine, DreamOverlayStateController dreamOverlayStateController, LifecycleOwner lifecycleOwner, ComplicationCollectionViewModel complicationCollectionViewModel, SecureSettings secureSettings, ConfigurationInteractor configurationInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        super(constraintLayout);
        this.mComplications = new HashMap();
        this.mFlows = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mComplicationViewModelObserver = anonymousClass1;
        this.mLayoutEngine = complicationLayoutEngine;
        this.mLifecycleOwner = lifecycleOwner;
        this.mComplicationCollectionViewModel = complicationCollectionViewModel;
        this.mDreamOverlayStateController = dreamOverlayStateController;
        this.mIsAnimationEnabled = secureSettings.getFloatForUser(VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f, -2) != 0.0f;
        this.mConfigurationInteractor = configurationInteractor;
        this.mMainDispatcher = coroutineDispatcher;
        this.mApplicationScope = coroutineScope;
    }

    @Override // com.android.systemui.util.ViewController
    public final void destroy() {
        this.mLayoutEngine.mDestroyed = true;
        Set set = (Set) this.mComplications.keySet().stream().collect(Collectors.toSet());
        ComplicationHostViewController$$ExternalSyntheticLambda8 complicationHostViewController$$ExternalSyntheticLambda8 = new ComplicationHostViewController$$ExternalSyntheticLambda8(3);
        complicationHostViewController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        set.forEach(complicationHostViewController$$ExternalSyntheticLambda8);
        super.destroy();
    }

    @VisibleForTesting
    public int getComplicationCount() {
        return this.mComplications.size();
    }

    public Region getTouchRegions() {
        Region region = new Region();
        Rect rect = new Rect();
        int childCount = ((ConstraintLayout) this.mView).getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((ConstraintLayout) this.mView).getChildAt(i).getGlobalVisibleRect(rect)) {
                region.op(rect, Region.Op.UNION);
            }
        }
        return region;
    }

    public View getView() {
        return this.mView;
    }

    public final List getViewsAtPosition(int i) {
        Stream stream = this.mLayoutEngine.mPositions.entrySet().stream();
        ComplicationLayoutEngine$$ExternalSyntheticLambda0 complicationLayoutEngine$$ExternalSyntheticLambda0 = new ComplicationLayoutEngine$$ExternalSyntheticLambda0();
        complicationLayoutEngine$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        Stream streamFilter = stream.filter(complicationLayoutEngine$$ExternalSyntheticLambda0);
        final int i2 = 0;
        Stream streamFlatMap = streamFilter.flatMap(new Function() { // from class: com.android.systemui.complication.ComplicationLayoutEngine$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                switch (i2) {
                    case 0:
                        return ((ComplicationLayoutEngine.PositionGroup) ((Map.Entry) obj).getValue()).getViews().stream();
                    default:
                        return ((ComplicationLayoutEngine.ViewEntry) obj).getView();
                }
            }
        });
        final int i3 = 1;
        return (List) streamFlatMap.map(new Function() { // from class: com.android.systemui.complication.ComplicationLayoutEngine$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                switch (i3) {
                    case 0:
                        return ((ComplicationLayoutEngine.PositionGroup) ((Map.Entry) obj).getValue()).getViews().stream();
                    default:
                        return ((ComplicationLayoutEngine.ViewEntry) obj).getView();
                }
            }
        }).collect(Collectors.toList());
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mComplicationCollectionViewModel.getComplications().observe(this.mLifecycleOwner, this.mComplicationViewModelObserver);
        Flow maxBounds = this.mConfigurationInteractor.getMaxBounds();
        ComplicationHostViewController$$ExternalSyntheticLambda8 complicationHostViewController$$ExternalSyntheticLambda8 = new ComplicationHostViewController$$ExternalSyntheticLambda8(1);
        complicationHostViewController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        Job jobCollectFlow = JavaAdapterKt.collectFlow(this.mApplicationScope, this.mMainDispatcher, maxBounds, complicationHostViewController$$ExternalSyntheticLambda8);
        ArrayList arrayList = this.mFlows;
        ComplicationHostViewController$$ExternalSyntheticLambda1 complicationHostViewController$$ExternalSyntheticLambda1 = new ComplicationHostViewController$$ExternalSyntheticLambda1();
        complicationHostViewController$$ExternalSyntheticLambda1.f$0 = jobCollectFlow;
        VarHandle.storeStoreFence();
        arrayList.add(complicationHostViewController$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mComplicationCollectionViewModel.getComplications().removeObserver(this.mComplicationViewModelObserver);
        ArrayList arrayList = this.mFlows;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((DisposableHandle) obj).dispose();
        }
        this.mFlows.clear();
    }
}
